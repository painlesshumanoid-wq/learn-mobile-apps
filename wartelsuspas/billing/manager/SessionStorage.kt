package com.wartelsuspas.billing.manager

import com.google.gson.Gson
import com.wartelsuspas.billing.model.Session

class SessionStorage(
    private val prefManager: PrefManager
) {

    private val gson = Gson()

    fun save(session: Session) {

        prefManager.putString(
            "CURRENT_SESSION",
            gson.toJson(session)
        )

    }

    fun load(): Session? {

        val json =
            prefManager.getString(
                "CURRENT_SESSION"
            )

        if (json.isEmpty()) {

            return null

        }

        return gson.fromJson(
            json,
            Session::class.java
        )

    }

    fun clear() {

        prefManager.remove(
            "CURRENT_SESSION"
        )

    }

}