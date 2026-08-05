package com.wartelsuspas.billing.service

import android.content.Context
import android.util.Log
import com.wartelsuspas.billing.download.ApkDownloader
import com.wartelsuspas.billing.installer.ApkInstaller
import com.wartelsuspas.billing.manager.UpdateManager
import com.wartelsuspas.billing.model.UpdateInfo
import com.wartelsuspas.billing.network.response.LatestReleaseResponse
import com.wartelsuspas.billing.security.ChecksumUtil
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

object StartupService {

    fun start(

        context: Context,

        onStatus: (String) -> Unit,

        onProgress: (Int) -> Unit,

        onFinished: () -> Unit

    ) {

        onStatus("Memeriksa pembaruan...")

        OtaService.latest(

            object : Callback<LatestReleaseResponse> {

                override fun onResponse(

                    call: Call<LatestReleaseResponse>,

                    response: Response<LatestReleaseResponse>

                ) {

                    if (!response.isSuccessful) {

                        onFinished()

                        return

                    }

                    val body = response.body()

                    if (body == null || !body.success) {

                        onFinished()

                        return

                    }

                    val latest = body.data ?: run {

                        onFinished()

                        return

                    }

                    val currentVersion =

                        context.packageManager

                            .getPackageInfo(

                                context.packageName,

                                0

                            )

                            .longVersionCode

                            .toInt()

                    if (latest.version_code <= currentVersion) {

                        onStatus("Aplikasi sudah versi terbaru.")

                        onFinished()

                        return

                    }

                    onStatus("Mengunduh pembaruan...")

                    Thread {

                        val apk = ApkDownloader.download(

                            context,

                            latest.download_url

                        ) { progress ->

                            onProgress(progress)

                        }

                        if (apk == null) {

                            onStatus("Download gagal.")

                            onFinished()

                            return@Thread

                        }

                        onStatus("Memverifikasi APK...")

                        if (apk.length() != latest.apk_size) {

                            apk.delete()

                            onStatus("Ukuran APK tidak sesuai.")

                            onFinished()

                            return@Thread

                        }

                        val checksum =

                            ChecksumUtil.sha256(apk)

                        if (!checksum.equals(latest.checksum, true)) {

                            apk.delete()

                            onStatus("Checksum APK tidak valid.")

                            onFinished()

                            return@Thread

                        }

                        Log.d(

                            "OTA",

                            apk.absolutePath

                        )

                        onProgress(100)

                        UpdateManager.set(

                            UpdateInfo(

                                latest.version,

                                latest.version_code,

                                apk

                            )

                        )

                        onStatus("Pembaruan siap dipasang.")

                        onFinished()

                    }.start()

                }

                override fun onFailure(

                    call: Call<LatestReleaseResponse>,

                    t: Throwable

                ) {

                    onStatus("Server tidak dapat dihubungi.")

                    onFinished()

                }

            }

        )

    }

}