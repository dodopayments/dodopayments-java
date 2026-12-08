// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.securityhistory.SecurityHistoryListPageAsync
import com.dodopayments.api.models.securityhistory.SecurityHistoryListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface SecurityHistoryServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SecurityHistoryServiceAsync

    /** Gives one page of the Security History of the business, newest first. */
    fun list(): CompletableFuture<SecurityHistoryListPageAsync> =
        list(SecurityHistoryListParams.none())

    /** @see list */
    fun list(
        params: SecurityHistoryListParams = SecurityHistoryListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SecurityHistoryListPageAsync>

    /** @see list */
    fun list(
        params: SecurityHistoryListParams = SecurityHistoryListParams.none()
    ): CompletableFuture<SecurityHistoryListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<SecurityHistoryListPageAsync> =
        list(SecurityHistoryListParams.none(), requestOptions)

    /**
     * A view of [SecurityHistoryServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SecurityHistoryServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /security-history`, but is otherwise the same as
         * [SecurityHistoryServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<SecurityHistoryListPageAsync>> =
            list(SecurityHistoryListParams.none())

        /** @see list */
        fun list(
            params: SecurityHistoryListParams = SecurityHistoryListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SecurityHistoryListPageAsync>>

        /** @see list */
        fun list(
            params: SecurityHistoryListParams = SecurityHistoryListParams.none()
        ): CompletableFuture<HttpResponseFor<SecurityHistoryListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<SecurityHistoryListPageAsync>> =
            list(SecurityHistoryListParams.none(), requestOptions)
    }
}
