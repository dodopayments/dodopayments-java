// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.brands

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.brands.policies.BrandPolicies
import com.dodopayments.api.models.brands.policies.PolicyRetrieveParams
import com.dodopayments.api.models.brands.policies.PolicyUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface PolicyServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): PolicyServiceAsync

    /** Get the current policy links of a brand. */
    fun retrieve(id: String): CompletableFuture<BrandPolicies> =
        retrieve(id, PolicyRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: PolicyRetrieveParams = PolicyRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BrandPolicies> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: PolicyRetrieveParams = PolicyRetrieveParams.none(),
    ): CompletableFuture<BrandPolicies> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: PolicyRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BrandPolicies>

    /** @see retrieve */
    fun retrieve(params: PolicyRetrieveParams): CompletableFuture<BrandPolicies> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): CompletableFuture<BrandPolicies> =
        retrieve(id, PolicyRetrieveParams.none(), requestOptions)

    /**
     * Add a version of the policy links of a brand. The checkout shows these links when the session
     * has `require_terms_acceptance`. A request equal to the current links adds no version.
     */
    fun update(id: String, params: PolicyUpdateParams): CompletableFuture<BrandPolicies> =
        update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        params: PolicyUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BrandPolicies> = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(params: PolicyUpdateParams): CompletableFuture<BrandPolicies> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: PolicyUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BrandPolicies>

    /**
     * A view of [PolicyServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): PolicyServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /brands/{id}/policies`, but is otherwise the same as
         * [PolicyServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<BrandPolicies>> =
            retrieve(id, PolicyRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: PolicyRetrieveParams = PolicyRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BrandPolicies>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: PolicyRetrieveParams = PolicyRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BrandPolicies>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: PolicyRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BrandPolicies>>

        /** @see retrieve */
        fun retrieve(
            params: PolicyRetrieveParams
        ): CompletableFuture<HttpResponseFor<BrandPolicies>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BrandPolicies>> =
            retrieve(id, PolicyRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /brands/{id}/policies`, but is otherwise the same as
         * [PolicyServiceAsync.update].
         */
        fun update(
            id: String,
            params: PolicyUpdateParams,
        ): CompletableFuture<HttpResponseFor<BrandPolicies>> =
            update(id, params, RequestOptions.none())

        /** @see update */
        fun update(
            id: String,
            params: PolicyUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BrandPolicies>> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        fun update(params: PolicyUpdateParams): CompletableFuture<HttpResponseFor<BrandPolicies>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: PolicyUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BrandPolicies>>
    }
}
