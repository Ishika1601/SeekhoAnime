package com.application.animechannel.data

import retrofit2.Call

open class BaseEndpoint<T> {

    protected lateinit var call : Call<T>

    open fun cancel() {
        if (this::call.isInitialized) {
            call.cancel()
        }
    }
}