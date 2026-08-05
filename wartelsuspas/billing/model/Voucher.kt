package com.wartelsuspas.billing.model

data class Voucher(

    val code: String,

    var remaining: Int

) {

    fun canStartSession(): Boolean {

        return remaining > 0

    }

    fun deduct(second: Int) {

        remaining -= second

        if (remaining < 0) {

            remaining = 0

        }

    }

    fun isEmpty(): Boolean {

        return remaining <= 0

    }

}