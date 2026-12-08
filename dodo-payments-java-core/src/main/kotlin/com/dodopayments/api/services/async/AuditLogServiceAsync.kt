// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.auditlogs.AuditEntry
import com.dodopayments.api.models.auditlogs.AuditLogListPageAsync
import com.dodopayments.api.models.auditlogs.AuditLogListParams
import com.dodopayments.api.models.auditlogs.AuditLogRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface AuditLogServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AuditLogServiceAsync

    /** Gives one entry of the Audit Log, with its bodies and its headers. */
    fun retrieve(id: String): CompletableFuture<AuditEntry> =
        retrieve(id, AuditLogRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: AuditLogRetrieveParams = AuditLogRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AuditEntry> = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: AuditLogRetrieveParams = AuditLogRetrieveParams.none(),
    ): CompletableFuture<AuditEntry> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: AuditLogRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AuditEntry>

    /** @see retrieve */
    fun retrieve(params: AuditLogRetrieveParams): CompletableFuture<AuditEntry> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): CompletableFuture<AuditEntry> =
        retrieve(id, AuditLogRetrieveParams.none(), requestOptions)

    /** Gives one page of the Audit Log of the business in the mode of the API key, newest first. */
    fun list(): CompletableFuture<AuditLogListPageAsync> = list(AuditLogListParams.none())

    /** @see list */
    fun list(
        params: AuditLogListParams = AuditLogListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AuditLogListPageAsync>

    /** @see list */
    fun list(
        params: AuditLogListParams = AuditLogListParams.none()
    ): CompletableFuture<AuditLogListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<AuditLogListPageAsync> =
        list(AuditLogListParams.none(), requestOptions)

    /**
     * A view of [AuditLogServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AuditLogServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /audit-logs/{id}`, but is otherwise the same as
         * [AuditLogServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<AuditEntry>> =
            retrieve(id, AuditLogRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: AuditLogRetrieveParams = AuditLogRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AuditEntry>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: AuditLogRetrieveParams = AuditLogRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<AuditEntry>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: AuditLogRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AuditEntry>>

        /** @see retrieve */
        fun retrieve(
            params: AuditLogRetrieveParams
        ): CompletableFuture<HttpResponseFor<AuditEntry>> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AuditEntry>> =
            retrieve(id, AuditLogRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /audit-logs`, but is otherwise the same as
         * [AuditLogServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<AuditLogListPageAsync>> =
            list(AuditLogListParams.none())

        /** @see list */
        fun list(
            params: AuditLogListParams = AuditLogListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AuditLogListPageAsync>>

        /** @see list */
        fun list(
            params: AuditLogListParams = AuditLogListParams.none()
        ): CompletableFuture<HttpResponseFor<AuditLogListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<AuditLogListPageAsync>> =
            list(AuditLogListParams.none(), requestOptions)
    }
}
