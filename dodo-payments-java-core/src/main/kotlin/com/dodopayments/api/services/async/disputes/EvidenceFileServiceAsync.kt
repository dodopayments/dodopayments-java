// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.disputes

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.disputes.evidencefiles.EvidenceFileCreateParams
import com.dodopayments.api.models.disputes.evidencefiles.EvidenceFileUpload
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface EvidenceFileServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): EvidenceFileServiceAsync

    /**
     * Create an upload URL for one evidence file of the dispute. Upload the file to this URL. Then
     * send its `file_id` in the challenge request.
     */
    fun create(disputeId: String): CompletableFuture<EvidenceFileUpload> =
        create(disputeId, EvidenceFileCreateParams.none())

    /** @see create */
    fun create(
        disputeId: String,
        params: EvidenceFileCreateParams = EvidenceFileCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvidenceFileUpload> =
        create(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see create */
    fun create(
        disputeId: String,
        params: EvidenceFileCreateParams = EvidenceFileCreateParams.none(),
    ): CompletableFuture<EvidenceFileUpload> = create(disputeId, params, RequestOptions.none())

    /** @see create */
    fun create(
        params: EvidenceFileCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvidenceFileUpload>

    /** @see create */
    fun create(params: EvidenceFileCreateParams): CompletableFuture<EvidenceFileUpload> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        disputeId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<EvidenceFileUpload> =
        create(disputeId, EvidenceFileCreateParams.none(), requestOptions)

    /**
     * A view of [EvidenceFileServiceAsync] that provides access to raw HTTP responses for each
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
        ): EvidenceFileServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /disputes/{dispute_id}/evidence-files`, but is
         * otherwise the same as [EvidenceFileServiceAsync.create].
         */
        fun create(disputeId: String): CompletableFuture<HttpResponseFor<EvidenceFileUpload>> =
            create(disputeId, EvidenceFileCreateParams.none())

        /** @see create */
        fun create(
            disputeId: String,
            params: EvidenceFileCreateParams = EvidenceFileCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvidenceFileUpload>> =
            create(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see create */
        fun create(
            disputeId: String,
            params: EvidenceFileCreateParams = EvidenceFileCreateParams.none(),
        ): CompletableFuture<HttpResponseFor<EvidenceFileUpload>> =
            create(disputeId, params, RequestOptions.none())

        /** @see create */
        fun create(
            params: EvidenceFileCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvidenceFileUpload>>

        /** @see create */
        fun create(
            params: EvidenceFileCreateParams
        ): CompletableFuture<HttpResponseFor<EvidenceFileUpload>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            disputeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<EvidenceFileUpload>> =
            create(disputeId, EvidenceFileCreateParams.none(), requestOptions)
    }
}
