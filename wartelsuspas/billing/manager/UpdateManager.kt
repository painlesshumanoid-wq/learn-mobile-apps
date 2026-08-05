package com.wartelsuspas.billing.manager

import com.wartelsuspas.billing.model.UpdateInfo

object UpdateManager {

    private var update: UpdateInfo? = null

    fun set(updateInfo: UpdateInfo) {

        update = updateInfo

    }

    fun get(): UpdateInfo? {

        return update

    }

    fun clear() {

        update = null

    }

}