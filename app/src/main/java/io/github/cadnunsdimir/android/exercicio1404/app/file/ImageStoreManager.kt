package io.github.cadnunsdimir.android.exercicio1404.app.file

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.UUID

class ImageStoreManager(
    private val context: Context
) {
    suspend fun downloadAndSaveImage(
        url: String
    ): String? {

        return withContext(Dispatchers.IO) {
            try {
                val url = URL(url)
                val connection = url.openConnection() as HttpURLConnection
                connection.connectTimeout = 10_000
                connection.readTimeout = 10_000
                connection.requestMethod = "GET"
                connection.doInput = true
                connection.connect()

                if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                    connection.disconnect()
                    return@withContext null
                }

                val inputStream = connection.getInputStream()

                val fileName = "img_${UUID.randomUUID()}.jpg"
                val file = File(context.filesDir, fileName)

                val outputStream = FileOutputStream(file)
                inputStream.copyTo(outputStream)

                outputStream.flush()
                outputStream.close()
                inputStream.close()
                connection.disconnect()

                return@withContext file.absolutePath
            } catch (e: Exception) {
                e.printStackTrace()
                return@withContext null
            }
        }

    }
}