package com.wartelsuspas.billing.security

import java.io.File
import java.security.MessageDigest

object ChecksumUtil {

    fun sha256(
        file: File
    ): String {

        val md =
            MessageDigest.getInstance("SHA-256")

        file.inputStream().use {

            val buffer =
                ByteArray(8192)

            var read: Int

            while (

                it.read(buffer)

                    .also {

                        read = it

                    } > 0

            ) {

                md.update(

                    buffer,

                    0,

                    read

                )

            }

        }

        return md.digest()

            .joinToString("") {

                "%02x".format(it)

            }

    }

}