package com.wartelsuspas.billing.installer

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import java.io.File

object ApkInstaller {

    fun install(

        context: Context,

        apk: File

    ) {

        val uri = FileProvider.getUriForFile(

            context,

            context.packageName + ".provider",

            apk

        )

        val intent = Intent(

            Intent.ACTION_VIEW

        )

        intent.setDataAndType(

            uri,

            "application/vnd.android.package-archive"

        )

        intent.flags =
            Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_GRANT_READ_URI_PERMISSION

        context.startActivity(intent)

    }

}