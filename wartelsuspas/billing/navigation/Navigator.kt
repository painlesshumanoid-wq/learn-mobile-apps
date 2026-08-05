package com.wartelsuspas.billing.navigation

import android.app.Activity
import android.content.Intent
import com.wartelsuspas.billing.activity.MainActivity

object Navigator {

    fun backToHome(activity: Activity) {

        val intent = Intent(
            activity,
            MainActivity::class.java
        )

        intent.addFlags(
            Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
        )

        activity.startActivity(intent)

        activity.finish()

    }

}