package com.bh571.florafix.data.ml

import android.content.Context
import android.graphics.Bitmap
import android.os.SystemClock
import com.google.mediapipe.framework.image.BitmapImageBuilder
import com.google.mediapipe.tasks.core.BaseOptions
import com.google.mediapipe.tasks.vision.core.ImageProcessingOptions
import com.google.mediapipe.tasks.vision.core.RunningMode
import com.google.mediapipe.tasks.vision.imageclassifier.ImageClassifier
import com.google.mediapipe.tasks.vision.imageclassifier.ImageClassifierResult

class ImageClassifierHelper(
    private val context: Context,
    private val threshold: Float = 0.5f,
    private val maxResults: Int = 3,
    private val modelPath: String = "plant_disease_model.tflite",
    private val classifierListener: ClassifierListener? = null
) {
    private var imageClassifier: ImageClassifier? = null

    init {
        setupImageClassifier()
    }

    private fun setupImageClassifier() {
        val baseOptionsBuilder = BaseOptions.builder()
            .setModelAssetPath(modelPath)

        val optionsBuilder = ImageClassifier.ImageClassifierOptions.builder()
            .setBaseOptions(baseOptionsBuilder.build())
            .setScoreThreshold(threshold)
            .setMaxResults(maxResults)
            .setRunningMode(RunningMode.LIVE_STREAM)
            .setResultListener { result, _ ->
                classifierListener?.onResults(result)
            }
            .setErrorListener { error ->
                classifierListener?.onError(error.message ?: "Unknown error")
            }

        try {
            imageClassifier = ImageClassifier.createFromOptions(context, optionsBuilder.build())
        } catch (e: IllegalStateException) {
            classifierListener?.onError("Image classifier failed to initialize. See error logs for details")
        }
    }

    fun classify(bitmap: Bitmap, rotation: Int) {
        val frameTime = SystemClock.uptimeMillis()
        val mpImage = BitmapImageBuilder(bitmap).build()
        
        val imageProcessingOptions = ImageProcessingOptions.builder()
            .setRotationDegrees(rotation)
            .build()
            
        imageClassifier?.classifyAsync(mpImage, imageProcessingOptions, frameTime)
    }

    fun close() {
        imageClassifier?.close()
        imageClassifier = null
    }

    interface ClassifierListener {
        fun onError(error: String)
        fun onResults(results: ImageClassifierResult)
    }
}
