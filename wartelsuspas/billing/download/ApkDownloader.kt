package com.wartelsuspas.billing.download

import android.content.Context
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File

object ApkDownloader {

    fun download(

        context: Context,

        url: String,

        onProgress: (Int) -> Unit

    ): File? {

        return try {

            val client = OkHttpClient()

            val request = Request.Builder()
                .url(url)
                .build()

            val response = client
                .newCall(request)
                .execute()

            if (!response.isSuccessful)
                return null

            val body =
                response.body ?: return null

            val total =
                body.contentLength()

            val input =
                body.byteStream()

            val dir = File(
                context.filesDir,
                "update"
            )

            if (!dir.exists())
                dir.mkdirs()

            val file = File(
                dir,
                "update.apk"
            )

            val output =
                file.outputStream()

            val buffer =
                ByteArray(8192)

            var downloaded = 0L

            while (true) {

                val read =
                    input.read(buffer)

                if (read == -1)
                    break

                output.write(
                    buffer,
                    0,
                    read
                )

                downloaded += read

                val progress =

                    ((downloaded * 100)

                            / total)

                        .toInt()

                onProgress(progress)

            }

            output.flush()

            output.close()

            input.close()

            file

        } catch (e: Exception) {

            null

        }

    }

}