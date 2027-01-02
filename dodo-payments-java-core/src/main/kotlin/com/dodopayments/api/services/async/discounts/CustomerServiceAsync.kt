// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.discounts

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.discounts.customers.CustomerAttachParams
import com.dodopayments.api.models.discounts.customers.CustomerAttachResponse
import com.dodopayments.api.models.discounts.customers.CustomerDetachParams
import com.dodopayments.api.models.discounts.customers.CustomerListPageAsync
import com.dodopayments.api.models.discounts.customers.CustomerListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CustomerServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CustomerServiceAsync

    /** GET /discounts/{discount_id}/customers */
    fun list(discountId: String): CompletableFuture<CustomerListPageAsync> =
        list(discountId, CustomerListParams.none())

    /** @see list */
    fun list(
        discountId: String,
        params: CustomerListParams = CustomerListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CustomerListPageAsync> =
        list(params.toBuilder().discountId(discountId).build(), requestOptions)

    /** @see list */
    fun list(
        discountId: String,
        params: CustomerListParams = CustomerListParams.none(),
    ): CompletableFuture<CustomerListPageAsync> = list(discountId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: CustomerListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CustomerListPageAsync>

    /** @see list */
    fun list(params: CustomerListParams): CompletableFuture<CustomerListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        discountId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CustomerListPageAsync> =
        list(discountId, CustomerListParams.none(), requestOptions)

    /**
     * Idempotently attaches customers to a discount's allowlist (backs `customer_eligibility =
     * 'specific'`). All `customer_ids` must already exist in the caller's business; unknown/foreign
     * ids reject the whole request with 422.
     */
    fun attach(
        discountId: String,
        params: CustomerAttachParams,
    ): CompletableFuture<CustomerAttachResponse> = attach(discountId, params, RequestOptions.none())

    /** @see attach */
    fun attach(
        discountId: String,
        params: CustomerAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CustomerAttachResponse> =
        attach(params.toBuilder().discountId(discountId).build(), requestOptions)

    /** @see attach */
    fun attach(params: CustomerAttachParams): CompletableFuture<CustomerAttachResponse> =
        attach(params, RequestOptions.none())

    /** @see attach */
    fun attach(
        params: CustomerAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CustomerAttachResponse>

    /** DELETE /discounts/{discount_id}/customers/{customer_id} */
    fun detach(customerId: String, params: CustomerDetachParams): CompletableFuture<Void?> =
        detach(customerId, params, RequestOptions.none())

    /** @see detach */
    fun detach(
        customerId: String,
        params: CustomerDetachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        detach(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see detach */
    fun detach(params: CustomerDetachParams): CompletableFuture<Void?> =
        detach(params, RequestOptions.none())

    /** @see detach */
    fun detach(
        params: CustomerDetachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * A view of [CustomerServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CustomerServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /discounts/{discount_id}/customers`, but is
         * otherwise the same as [CustomerServiceAsync.list].
         */
        fun list(discountId: String): CompletableFuture<HttpResponseFor<CustomerListPageAsync>> =
            list(discountId, CustomerListParams.none())

        /** @see list */
        fun list(
            discountId: String,
            params: CustomerListParams = CustomerListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CustomerListPageAsync>> =
            list(params.toBuilder().discountId(discountId).build(), requestOptions)

        /** @see list */
        fun list(
            discountId: String,
            params: CustomerListParams = CustomerListParams.none(),
        ): CompletableFuture<HttpResponseFor<CustomerListPageAsync>> =
            list(discountId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: CustomerListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CustomerListPageAsync>>

        /** @see list */
        fun list(
            params: CustomerListParams
        ): CompletableFuture<HttpResponseFor<CustomerListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            discountId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CustomerListPageAsync>> =
            list(discountId, CustomerListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /discounts/{discount_id}/customers`, but is
         * otherwise the same as [CustomerServiceAsync.attach].
         */
        fun attach(
            discountId: String,
            params: CustomerAttachParams,
        ): CompletableFuture<HttpResponseFor<CustomerAttachResponse>> =
            attach(discountId, params, RequestOptions.none())

        /** @see attach */
        fun attach(
            discountId: String,
            params: CustomerAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CustomerAttachResponse>> =
            attach(params.toBuilder().discountId(discountId).build(), requestOptions)

        /** @see attach */
        fun attach(
            params: CustomerAttachParams
        ): CompletableFuture<HttpResponseFor<CustomerAttachResponse>> =
            attach(params, RequestOptions.none())

        /** @see attach */
        fun attach(
            params: CustomerAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CustomerAttachResponse>>

        /**
         * Returns a raw HTTP response for `delete
         * /discounts/{discount_id}/customers/{customer_id}`, but is otherwise the same as
         * [CustomerServiceAsync.detach].
         */
        fun detach(
            customerId: String,
            params: CustomerDetachParams,
        ): CompletableFuture<HttpResponse> = detach(customerId, params, RequestOptions.none())

        /** @see detach */
        fun detach(
            customerId: String,
            params: CustomerDetachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            detach(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see detach */
        fun detach(params: CustomerDetachParams): CompletableFuture<HttpResponse> =
            detach(params, RequestOptions.none())

        /** @see detach */
        fun detach(
            params: CustomerDetachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>
    }
}
