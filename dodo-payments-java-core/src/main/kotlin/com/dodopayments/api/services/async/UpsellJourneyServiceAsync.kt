// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.upselljourneys.UpsellJourney
import com.dodopayments.api.models.upselljourneys.UpsellJourneyRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface UpsellJourneyServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UpsellJourneyServiceAsync

    /**
     * Gives the offers that a customer got after a first payment, with the payments of each offer.
     */
    fun retrieve(id: String): CompletableFuture<UpsellJourney> =
        retrieve(id, UpsellJourneyRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: UpsellJourneyRetrieveParams = UpsellJourneyRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellJourney> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: UpsellJourneyRetrieveParams = UpsellJourneyRetrieveParams.none(),
    ): CompletableFuture<UpsellJourney> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: UpsellJourneyRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellJourney>

    /** @see retrieve */
    fun retrieve(params: UpsellJourneyRetrieveParams): CompletableFuture<UpsellJourney> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): CompletableFuture<UpsellJourney> =
        retrieve(id, UpsellJourneyRetrieveParams.none(), requestOptions)

    /**
     * A view of [UpsellJourneyServiceAsync] that provides access to raw HTTP responses for each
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
        ): UpsellJourneyServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /upsell-journeys/{id}`, but is otherwise the same as
         * [UpsellJourneyServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<UpsellJourney>> =
            retrieve(id, UpsellJourneyRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: UpsellJourneyRetrieveParams = UpsellJourneyRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellJourney>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: UpsellJourneyRetrieveParams = UpsellJourneyRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<UpsellJourney>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: UpsellJourneyRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellJourney>>

        /** @see retrieve */
        fun retrieve(
            params: UpsellJourneyRetrieveParams
        ): CompletableFuture<HttpResponseFor<UpsellJourney>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UpsellJourney>> =
            retrieve(id, UpsellJourneyRetrieveParams.none(), requestOptions)
    }
}
