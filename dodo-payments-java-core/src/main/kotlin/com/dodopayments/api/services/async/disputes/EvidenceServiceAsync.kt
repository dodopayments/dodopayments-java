// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.disputes

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.disputes.evidences.DisputeEvidence
import com.dodopayments.api.models.disputes.evidences.EvidenceListPageAsync
import com.dodopayments.api.models.disputes.evidences.EvidenceListParams
import com.dodopayments.api.models.disputes.evidences.EvidenceRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface EvidenceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): EvidenceServiceAsync

    /** Get one evidence of a dispute. */
    fun retrieve(
        evidenceId: String,
        params: EvidenceRetrieveParams,
    ): CompletableFuture<DisputeEvidence> = retrieve(evidenceId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        evidenceId: String,
        params: EvidenceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DisputeEvidence> =
        retrieve(params.toBuilder().evidenceId(evidenceId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: EvidenceRetrieveParams): CompletableFuture<DisputeEvidence> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: EvidenceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DisputeEvidence>

    /** List the evidences of a dispute, newest first. */
    fun list(disputeId: String): CompletableFuture<EvidenceListPageAsync> =
        list(disputeId, EvidenceListParams.none())

    /** @see list */
    fun list(
        disputeId: String,
        params: EvidenceListParams = EvidenceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvidenceListPageAsync> =
        list(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see list */
    fun list(
        disputeId: String,
        params: EvidenceListParams = EvidenceListParams.none(),
    ): CompletableFuture<EvidenceListPageAsync> = list(disputeId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: EvidenceListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EvidenceListPageAsync>

    /** @see list */
    fun list(params: EvidenceListParams): CompletableFuture<EvidenceListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        disputeId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<EvidenceListPageAsync> =
        list(disputeId, EvidenceListParams.none(), requestOptions)

    /**
     * A view of [EvidenceServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EvidenceServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /disputes/{dispute_id}/evidences/{evidence_id}`, but
         * is otherwise the same as [EvidenceServiceAsync.retrieve].
         */
        fun retrieve(
            evidenceId: String,
            params: EvidenceRetrieveParams,
        ): CompletableFuture<HttpResponseFor<DisputeEvidence>> =
            retrieve(evidenceId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            evidenceId: String,
            params: EvidenceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DisputeEvidence>> =
            retrieve(params.toBuilder().evidenceId(evidenceId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: EvidenceRetrieveParams
        ): CompletableFuture<HttpResponseFor<DisputeEvidence>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: EvidenceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DisputeEvidence>>

        /**
         * Returns a raw HTTP response for `get /disputes/{dispute_id}/evidences`, but is otherwise
         * the same as [EvidenceServiceAsync.list].
         */
        fun list(disputeId: String): CompletableFuture<HttpResponseFor<EvidenceListPageAsync>> =
            list(disputeId, EvidenceListParams.none())

        /** @see list */
        fun list(
            disputeId: String,
            params: EvidenceListParams = EvidenceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvidenceListPageAsync>> =
            list(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see list */
        fun list(
            disputeId: String,
            params: EvidenceListParams = EvidenceListParams.none(),
        ): CompletableFuture<HttpResponseFor<EvidenceListPageAsync>> =
            list(disputeId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: EvidenceListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EvidenceListPageAsync>>

        /** @see list */
        fun list(
            params: EvidenceListParams
        ): CompletableFuture<HttpResponseFor<EvidenceListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            disputeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<EvidenceListPageAsync>> =
            list(disputeId, EvidenceListParams.none(), requestOptions)
    }
}
