package com.wartelsuspas.billing.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.wartelsuspas.billing.databinding.ActivityAdminBinding
import com.wartelsuspas.billing.manager.PrefManager
import androidx.appcompat.app.AlertDialog
import com.wartelsuspas.billing.manager.DeviceOwnerManager

class AdminActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityAdminBinding.inflate(layoutInflater)

        setContentView(binding.root)

        val pref = PrefManager(this)

        binding.btnSavePassword.setOnClickListener {

            val password =
                binding.etNewPassword.text.toString().trim()

            if (password.isEmpty()) {

                binding.etNewPassword.error =
                    "Password tidak boleh kosong"

                return@setOnClickListener

            }

            pref.savePassword(password)

            Toast.makeText(

                this,

                "Password berhasil disimpan",

                Toast.LENGTH_SHORT

            ).show()

        }

        binding.btnRegisterDevice.setOnClickListener {

            startActivity(

                Intent(

                    this,

                    RegisterDeviceActivity::class.java

                )

            )

        }

        binding.btnDeviceInfo.setOnClickListener {

            startActivity(

                Intent(

                    this,

                    DeviceInfoActivity::class.java

                )

            )

        }

        binding.btnDeviceOwner.setOnClickListener {

            val owner = DeviceOwnerManager(this)

            val message = buildString {

                append("Device Owner : ")
                append(owner.isDeviceOwner())

                append("\n")

                append("Device Admin : ")
                append(owner.isAdminActive())

            }

            AlertDialog.Builder(this)

                .setTitle("Status Device")

                .setMessage(message)

                .setPositiveButton("OK", null)

                .show()

        }


        binding.btnExitKiosk.setOnClickListener {

            try {

                stopLockTask()

                Toast.makeText(
                    this,
                    "Kiosk Mode dinonaktifkan",
                    Toast.LENGTH_SHORT
                ).show()

            } catch (e: Exception) {

                e.printStackTrace()

                Toast.makeText(
                    this,
                    e.message,
                    Toast.LENGTH_LONG
                ).show()

            }

        }

        binding.btnEnterKiosk.setOnClickListener {

            try {

                startLockTask()

            } catch (e: Exception) {

                e.printStackTrace()

            }

        }

    }

}