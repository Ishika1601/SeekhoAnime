package com.application.animechannel.service

import retrofit2.Call

sealed class ApiResponse<out T> {
    object Loading : ApiResponse<Nothing>()

    data class Success<T>(
        val data: T,
        val responseCode: Int = 200
    ) : ApiResponse<T>()

    data class Error<T>(
        val message: String,
        val errorBody: String? = null
    ) : ApiResponse<T>()
}

fun <T> Call<T>?.executeWithResponse(): ApiResponse<T> {
    var apiResponse: ApiResponse<T> = ApiResponse.Loading
    try {
        this?.execute()?.let { res ->
            apiResponse = if (res.isSuccessful) {
                ApiResponse.Success(
                    data = res.body()!!,
                    responseCode = res.code()
                )
            } else {
                ApiResponse.Error(
                    message = res.message(),
                    errorBody = res.errorBody().toString(),
                )
            }
        }
    } catch (e: Exception) {
        apiResponse = ApiResponse.Error(
            message = e.message ?: "Internal Server Error",
        )
    }

    return apiResponse
}