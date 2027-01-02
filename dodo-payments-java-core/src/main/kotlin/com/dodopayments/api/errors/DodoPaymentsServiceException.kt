// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.errors

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.core.http.Headers
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

abstract class DodoPaymentsServiceException
protected constructor(message: String, cause: Throwable? = null) :
    DodoPaymentsException(message, cause) {

    abstract fun statusCode(): Int

    abstract fun headers(): Headers

    abstract fun body(): JsonValue

    /**
     * The error code of the API, for example `NOT_FOUND`. Empty if the response has none, like most
     * `401` responses. The API can add new codes.
     */
    fun code(): Optional<String> =
        Optional.ofNullable(body().asObject().getOrNull()?.get("code")?.asString()?.getOrNull())
}
