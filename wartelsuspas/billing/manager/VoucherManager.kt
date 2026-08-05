package com.wartelsuspas.billing.manager

import com.wartelsuspas.billing.model.Voucher

object VoucherManager {

    private var currentVoucher: Voucher? = null

    fun setVoucher(voucher: Voucher) {

        currentVoucher = voucher

    }

    fun getVoucher(): Voucher? {

        return currentVoucher

    }

    fun canStartSession(): Boolean {

        val voucher = currentVoucher ?: return false

        return voucher.canStartSession()

    }

    fun clearVoucher() {

        currentVoucher = null

    }

}