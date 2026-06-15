package com.bh571.florafix.ui.screens

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.core.SurfaceRequest
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.lifecycle.awaitInstance
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bh571.florafix.data.ml.ImageClassifierHelper
import com.google.mediapipe.tasks.vision.imageclassifier.ImageClassifierResult
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.concurrent.Executors

data class ScannerUiState(
    val results: List<DetectionResult> = emptyList(),
    val error: String? = null,
    val isProcessing: Boolean = false,
    val surfaceRequest: SurfaceRequest? = null
)

data class DetectionResult(
    val label: String,
    val confidence: Float
)

class ScannerViewModel : ViewModel(), ImageClassifierHelper.ClassifierListener {

    private val _uiState = MutableStateFlow(ScannerUiState())
    val uiState: StateFlow<ScannerUiState> = _uiState.asStateFlow()

    private var classifierHelper: ImageClassifierHelper? = null
    private val analysisExecutor = Executors.newSingleThreadExecutor()

    private val preview = Preview.Builder().build().apply {
        setSurfaceProvider { request ->
            _uiState.value = _uiState.value.copy(surfaceRequest = request)
        }
    }

    private val imageAnalysis = ImageAnalysis.Builder()
        .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
        .setOutputImageFormat(ImageAnalysis.OUTPUT_IMAGE_FORMAT_RGBA_8888)
        .build()

    fun initClassifier(context: Context) {
        if (classifierHelper == null) {
            classifierHelper = ImageClassifierHelper(
                context = context,
                classifierListener = this
            )
        }
    }

    fun bindToCamera(context: Context, lifecycleOwner: LifecycleOwner) {
        viewModelScope.launch {
            val cameraProvider = ProcessCameraProvider.awaitInstance(context)
            
            imageAnalysis.setAnalyzer(analysisExecutor) { imageProxy ->
                processImage(imageProxy)
            }

            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(
                    lifecycleOwner,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    imageAnalysis
                )
                awaitCancellation()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(error = e.message)
            } finally {
                cameraProvider.unbindAll()
            }
        }
    }

    private fun processImage(imageProxy: ImageProxy) {
        val bitmap = imageProxy.toBitmap()
        classifierHelper?.classify(bitmap, imageProxy.imageInfo.rotationDegrees)
        imageProxy.close()
    }

    override fun onResults(results: ImageClassifierResult) {
        val categories = results.classificationResult().classifications().firstOrNull()?.categories() ?: emptyList()
        val detectionResults = categories.map {
            DetectionResult(
                label = it.categoryName(),
                confidence = it.score()
            )
        }

        // Logic Refinement: If top prediction is a "Healthy" label or pest confidence < 40%, treat as Healthy
        val refinedResults = if (detectionResults.isNotEmpty()) {
            val top = detectionResults.first()
            val isPest = !top.label.contains("healthy", ignoreCase = true)
            if (isPest && top.confidence < 0.4f) {
                // If it's a pest but low confidence, try to find a healthy category or just label as "Unknown/Healthy"
                // For simplicity, let's just adjust the top result to "Healthy" if confidence is low
                val plantName = top.label.split("___").firstOrNull() ?: "Plant"
                listOf(DetectionResult(label = "${plantName}___healthy", confidence = top.confidence))
            } else {
                detectionResults
            }
        } else {
            detectionResults
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                results = refinedResults,
                isProcessing = false
            )
        }
    }

    override fun onError(error: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                error = error,
                isProcessing = false
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        classifierHelper?.close()
        analysisExecutor.shutdown()
    }
}
