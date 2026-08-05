package com.wartelsuspas.billing.manager

object AppStateManager {

    private var initialized = false

    fun initialize() {

        initialized = true

    }

    fun isInitialized(): Boolean {

        return initialized

    }

}