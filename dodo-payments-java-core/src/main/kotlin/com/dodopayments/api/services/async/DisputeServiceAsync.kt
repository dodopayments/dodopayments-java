// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.disputes.DisputeAcceptParams
import com.dodopayments.api.models.disputes.DisputeChallengeParams
import com.dodopayments.api.models.disputes.DisputeListPageAsync
import com.dodopayments.api.models.disputes.DisputeListParams
import com.dodopayments.api.models.disputes.DisputeRetrieveParams
import com.dodopayments.api.models.disputes.GetDispute
import com.dodopayments.api.services.async.disputes.EvidenceFileServiceAsync
import com.dodopayments.api.services.async.disputes.EvidenceServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface DisputeServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): DisputeServiceAsync

    fun evidences(): EvidenceServiceAsync

    fun evidenceFiles(): EvidenceFileServiceAsync

    fun retrieve(disputeId: String): CompletableFuture<GetDispute> =
        retrieve(disputeId, DisputeRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        disputeId: String,
        params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetDispute> =
        retrieve(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        disputeId: String,
        params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
    ): CompletableFuture<GetDispute> = retrieve(disputeId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: DisputeRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetDispute>

    /** @see retrieve */
    fun retrieve(params: DisputeRetrieveParams): CompletableFuture<GetDispute> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(disputeId: String, requestOptions: RequestOptions): CompletableFuture<GetDispute> =
        retrieve(disputeId, DisputeRetrieveParams.none(), requestOptions)

    fun list(): CompletableFuture<DisputeListPageAsync> = list(DisputeListParams.none())

    /** @see list */
    fun list(
        params: DisputeListParams = DisputeListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DisputeListPageAsync>

    /** @see list */
    fun list(
        params: DisputeListParams = DisputeListParams.none()
    ): CompletableFuture<DisputeListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<DisputeListPageAsync> =
        list(DisputeListParams.none(), requestOptions)

    /** Accept an open dispute. */
    fun accept(disputeId: String): CompletableFuture<GetDispute> =
        accept(disputeId, DisputeAcceptParams.none())

    /** @see accept */
    fun accept(
        disputeId: String,
        params: DisputeAcceptParams = DisputeAcceptParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetDispute> =
        accept(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see accept */
    fun accept(
        disputeId: String,
        params: DisputeAcceptParams = DisputeAcceptParams.none(),
    ): CompletableFuture<GetDispute> = accept(disputeId, params, RequestOptions.none())

    /** @see accept */
    fun accept(
        params: DisputeAcceptParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetDispute>

    /** @see accept */
    fun accept(params: DisputeAcceptParams): CompletableFuture<GetDispute> =
        accept(params, RequestOptions.none())

    /** @see accept */
    fun accept(disputeId: String, requestOptions: RequestOptions): CompletableFuture<GetDispute> =
        accept(disputeId, DisputeAcceptParams.none(), requestOptions)

    /**
     * If the dispute has a draft evidence from the dashboard, the draft becomes the evidence. Each
     * field that you send replaces the draft value. Each field that you do not send keeps the draft
     * value. A `files` list replaces the draft files.
     */
    fun challenge(disputeId: String): CompletableFuture<GetDispute> =
        challenge(disputeId, DisputeChallengeParams.none())

    /** @see challenge */
    fun challenge(
        disputeId: String,
        params: DisputeChallengeParams = DisputeChallengeParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetDispute> =
        challenge(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see challenge */
    fun challenge(
        disputeId: String,
        params: DisputeChallengeParams = DisputeChallengeParams.none(),
    ): CompletableFuture<GetDispute> = challenge(disputeId, params, RequestOptions.none())

    /** @see challenge */
    fun challenge(
        params: DisputeChallengeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GetDispute>

    /** @see challenge */
    fun challenge(params: DisputeChallengeParams): CompletableFuture<GetDispute> =
        challenge(params, RequestOptions.none())

    /** @see challenge */
    fun challenge(
        disputeId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<GetDispute> =
        challenge(disputeId, DisputeChallengeParams.none(), requestOptions)

    /**
     * A view of [DisputeServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DisputeServiceAsync.WithRawResponse

        fun evidences(): EvidenceServiceAsync.WithRawResponse

        fun evidenceFiles(): EvidenceFileServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /disputes/{dispute_id}`, but is otherwise the same
         * as [DisputeServiceAsync.retrieve].
         */
        fun retrieve(disputeId: String): CompletableFuture<HttpResponseFor<GetDispute>> =
            retrieve(disputeId, DisputeRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            disputeId: String,
            params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetDispute>> =
            retrieve(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            disputeId: String,
            params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<GetDispute>> =
            retrieve(disputeId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: DisputeRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetDispute>>

        /** @see retrieve */
        fun retrieve(
            params: DisputeRetrieveParams
        ): CompletableFuture<HttpResponseFor<GetDispute>> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            disputeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GetDispute>> =
            retrieve(disputeId, DisputeRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /disputes`, but is otherwise the same as
         * [DisputeServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<DisputeListPageAsync>> =
            list(DisputeListParams.none())

        /** @see list */
        fun list(
            params: DisputeListParams = DisputeListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DisputeListPageAsync>>

        /** @see list */
        fun list(
            params: DisputeListParams = DisputeListParams.none()
        ): CompletableFuture<HttpResponseFor<DisputeListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<DisputeListPageAsync>> =
            list(DisputeListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /disputes/{dispute_id}/accept`, but is otherwise
         * the same as [DisputeServiceAsync.accept].
         */
        fun accept(disputeId: String): CompletableFuture<HttpResponseFor<GetDispute>> =
            accept(disputeId, DisputeAcceptParams.none())

        /** @see accept */
        fun accept(
            disputeId: String,
            params: DisputeAcceptParams = DisputeAcceptParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetDispute>> =
            accept(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see accept */
        fun accept(
            disputeId: String,
            params: DisputeAcceptParams = DisputeAcceptParams.none(),
        ): CompletableFuture<HttpResponseFor<GetDispute>> =
            accept(disputeId, params, RequestOptions.none())

        /** @see accept */
        fun accept(
            params: DisputeAcceptParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetDispute>>

        /** @see accept */
        fun accept(params: DisputeAcceptParams): CompletableFuture<HttpResponseFor<GetDispute>> =
            accept(params, RequestOptions.none())

        /** @see accept */
        fun accept(
            disputeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GetDispute>> =
            accept(disputeId, DisputeAcceptParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /disputes/{dispute_id}/challenge`, but is otherwise
         * the same as [DisputeServiceAsync.challenge].
         */
        fun challenge(disputeId: String): CompletableFuture<HttpResponseFor<GetDispute>> =
            challenge(disputeId, DisputeChallengeParams.none())

        /** @see challenge */
        fun challenge(
            disputeId: String,
            params: DisputeChallengeParams = DisputeChallengeParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetDispute>> =
            challenge(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see challenge */
        fun challenge(
            disputeId: String,
            params: DisputeChallengeParams = DisputeChallengeParams.none(),
        ): CompletableFuture<HttpResponseFor<GetDispute>> =
            challenge(disputeId, params, RequestOptions.none())

        /** @see challenge */
        fun challenge(
            params: DisputeChallengeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GetDispute>>

        /** @see challenge */
        fun challenge(
            params: DisputeChallengeParams
        ): CompletableFuture<HttpResponseFor<GetDispute>> = challenge(params, RequestOptions.none())

        /** @see challenge */
        fun challenge(
            disputeId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GetDispute>> =
            challenge(disputeId, DisputeChallengeParams.none(), requestOptions)
    }
}
