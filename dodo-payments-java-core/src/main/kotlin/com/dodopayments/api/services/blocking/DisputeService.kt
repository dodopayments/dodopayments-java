// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.disputes.DisputeAcceptParams
import com.dodopayments.api.models.disputes.DisputeChallengeParams
import com.dodopayments.api.models.disputes.DisputeListPage
import com.dodopayments.api.models.disputes.DisputeListParams
import com.dodopayments.api.models.disputes.DisputeRetrieveParams
import com.dodopayments.api.models.disputes.GetDispute
import com.dodopayments.api.services.blocking.disputes.EvidenceFileService
import com.dodopayments.api.services.blocking.disputes.EvidenceService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface DisputeService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): DisputeService

    fun evidences(): EvidenceService

    fun evidenceFiles(): EvidenceFileService

    fun retrieve(disputeId: String): GetDispute = retrieve(disputeId, DisputeRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        disputeId: String,
        params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute = retrieve(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        disputeId: String,
        params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
    ): GetDispute = retrieve(disputeId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: DisputeRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute

    /** @see retrieve */
    fun retrieve(params: DisputeRetrieveParams): GetDispute =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(disputeId: String, requestOptions: RequestOptions): GetDispute =
        retrieve(disputeId, DisputeRetrieveParams.none(), requestOptions)

    fun list(): DisputeListPage = list(DisputeListParams.none())

    /** @see list */
    fun list(
        params: DisputeListParams = DisputeListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DisputeListPage

    /** @see list */
    fun list(params: DisputeListParams = DisputeListParams.none()): DisputeListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): DisputeListPage =
        list(DisputeListParams.none(), requestOptions)

    /** Accept an open dispute. */
    fun accept(disputeId: String): GetDispute = accept(disputeId, DisputeAcceptParams.none())

    /** @see accept */
    fun accept(
        disputeId: String,
        params: DisputeAcceptParams = DisputeAcceptParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute = accept(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see accept */
    fun accept(
        disputeId: String,
        params: DisputeAcceptParams = DisputeAcceptParams.none(),
    ): GetDispute = accept(disputeId, params, RequestOptions.none())

    /** @see accept */
    fun accept(
        params: DisputeAcceptParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute

    /** @see accept */
    fun accept(params: DisputeAcceptParams): GetDispute = accept(params, RequestOptions.none())

    /** @see accept */
    fun accept(disputeId: String, requestOptions: RequestOptions): GetDispute =
        accept(disputeId, DisputeAcceptParams.none(), requestOptions)

    /**
     * If the dispute has a draft evidence from the dashboard, the draft becomes the evidence. Each
     * field that you send replaces the draft value. Each field that you do not send keeps the draft
     * value. A `files` list replaces the draft files.
     */
    fun challenge(disputeId: String): GetDispute =
        challenge(disputeId, DisputeChallengeParams.none())

    /** @see challenge */
    fun challenge(
        disputeId: String,
        params: DisputeChallengeParams = DisputeChallengeParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute = challenge(params.toBuilder().disputeId(disputeId).build(), requestOptions)

    /** @see challenge */
    fun challenge(
        disputeId: String,
        params: DisputeChallengeParams = DisputeChallengeParams.none(),
    ): GetDispute = challenge(disputeId, params, RequestOptions.none())

    /** @see challenge */
    fun challenge(
        params: DisputeChallengeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GetDispute

    /** @see challenge */
    fun challenge(params: DisputeChallengeParams): GetDispute =
        challenge(params, RequestOptions.none())

    /** @see challenge */
    fun challenge(disputeId: String, requestOptions: RequestOptions): GetDispute =
        challenge(disputeId, DisputeChallengeParams.none(), requestOptions)

    /** A view of [DisputeService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): DisputeService.WithRawResponse

        fun evidences(): EvidenceService.WithRawResponse

        fun evidenceFiles(): EvidenceFileService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /disputes/{dispute_id}`, but is otherwise the same
         * as [DisputeService.retrieve].
         */
        @MustBeClosed
        fun retrieve(disputeId: String): HttpResponseFor<GetDispute> =
            retrieve(disputeId, DisputeRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            disputeId: String,
            params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute> =
            retrieve(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            disputeId: String,
            params: DisputeRetrieveParams = DisputeRetrieveParams.none(),
        ): HttpResponseFor<GetDispute> = retrieve(disputeId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: DisputeRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: DisputeRetrieveParams): HttpResponseFor<GetDispute> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            disputeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GetDispute> =
            retrieve(disputeId, DisputeRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /disputes`, but is otherwise the same as
         * [DisputeService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<DisputeListPage> = list(DisputeListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: DisputeListParams = DisputeListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DisputeListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: DisputeListParams = DisputeListParams.none()
        ): HttpResponseFor<DisputeListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<DisputeListPage> =
            list(DisputeListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /disputes/{dispute_id}/accept`, but is otherwise
         * the same as [DisputeService.accept].
         */
        @MustBeClosed
        fun accept(disputeId: String): HttpResponseFor<GetDispute> =
            accept(disputeId, DisputeAcceptParams.none())

        /** @see accept */
        @MustBeClosed
        fun accept(
            disputeId: String,
            params: DisputeAcceptParams = DisputeAcceptParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute> =
            accept(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see accept */
        @MustBeClosed
        fun accept(
            disputeId: String,
            params: DisputeAcceptParams = DisputeAcceptParams.none(),
        ): HttpResponseFor<GetDispute> = accept(disputeId, params, RequestOptions.none())

        /** @see accept */
        @MustBeClosed
        fun accept(
            params: DisputeAcceptParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute>

        /** @see accept */
        @MustBeClosed
        fun accept(params: DisputeAcceptParams): HttpResponseFor<GetDispute> =
            accept(params, RequestOptions.none())

        /** @see accept */
        @MustBeClosed
        fun accept(disputeId: String, requestOptions: RequestOptions): HttpResponseFor<GetDispute> =
            accept(disputeId, DisputeAcceptParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /disputes/{dispute_id}/challenge`, but is otherwise
         * the same as [DisputeService.challenge].
         */
        @MustBeClosed
        fun challenge(disputeId: String): HttpResponseFor<GetDispute> =
            challenge(disputeId, DisputeChallengeParams.none())

        /** @see challenge */
        @MustBeClosed
        fun challenge(
            disputeId: String,
            params: DisputeChallengeParams = DisputeChallengeParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute> =
            challenge(params.toBuilder().disputeId(disputeId).build(), requestOptions)

        /** @see challenge */
        @MustBeClosed
        fun challenge(
            disputeId: String,
            params: DisputeChallengeParams = DisputeChallengeParams.none(),
        ): HttpResponseFor<GetDispute> = challenge(disputeId, params, RequestOptions.none())

        /** @see challenge */
        @MustBeClosed
        fun challenge(
            params: DisputeChallengeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GetDispute>

        /** @see challenge */
        @MustBeClosed
        fun challenge(params: DisputeChallengeParams): HttpResponseFor<GetDispute> =
            challenge(params, RequestOptions.none())

        /** @see challenge */
        @MustBeClosed
        fun challenge(
            disputeId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<GetDispute> =
            challenge(disputeId, DisputeChallengeParams.none(), requestOptions)
    }
}
