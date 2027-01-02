// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking.discounts

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.discounts.customers.CustomerAttachParams
import com.dodopayments.api.models.discounts.customers.CustomerAttachResponse
import com.dodopayments.api.models.discounts.customers.CustomerDetachParams
import com.dodopayments.api.models.discounts.customers.CustomerListPage
import com.dodopayments.api.models.discounts.customers.CustomerListParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface CustomerService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CustomerService

    /** GET /discounts/{discount_id}/customers */
    fun list(discountId: String): CustomerListPage = list(discountId, CustomerListParams.none())

    /** @see list */
    fun list(
        discountId: String,
        params: CustomerListParams = CustomerListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerListPage = list(params.toBuilder().discountId(discountId).build(), requestOptions)

    /** @see list */
    fun list(
        discountId: String,
        params: CustomerListParams = CustomerListParams.none(),
    ): CustomerListPage = list(discountId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: CustomerListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerListPage

    /** @see list */
    fun list(params: CustomerListParams): CustomerListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(discountId: String, requestOptions: RequestOptions): CustomerListPage =
        list(discountId, CustomerListParams.none(), requestOptions)

    /**
     * Idempotently attaches customers to a discount's allowlist (backs `customer_eligibility =
     * 'specific'`). All `customer_ids` must already exist in the caller's business; unknown/foreign
     * ids reject the whole request with 422.
     */
    fun attach(discountId: String, params: CustomerAttachParams): CustomerAttachResponse =
        attach(discountId, params, RequestOptions.none())

    /** @see attach */
    fun attach(
        discountId: String,
        params: CustomerAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerAttachResponse =
        attach(params.toBuilder().discountId(discountId).build(), requestOptions)

    /** @see attach */
    fun attach(params: CustomerAttachParams): CustomerAttachResponse =
        attach(params, RequestOptions.none())

    /** @see attach */
    fun attach(
        params: CustomerAttachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CustomerAttachResponse

    /** DELETE /discounts/{discount_id}/customers/{customer_id} */
    fun detach(customerId: String, params: CustomerDetachParams) =
        detach(customerId, params, RequestOptions.none())

    /** @see detach */
    fun detach(
        customerId: String,
        params: CustomerDetachParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = detach(params.toBuilder().customerId(customerId).build(), requestOptions)

    /** @see detach */
    fun detach(params: CustomerDetachParams) = detach(params, RequestOptions.none())

    /** @see detach */
    fun detach(params: CustomerDetachParams, requestOptions: RequestOptions = RequestOptions.none())

    /** A view of [CustomerService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CustomerService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /discounts/{discount_id}/customers`, but is
         * otherwise the same as [CustomerService.list].
         */
        @MustBeClosed
        fun list(discountId: String): HttpResponseFor<CustomerListPage> =
            list(discountId, CustomerListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            discountId: String,
            params: CustomerListParams = CustomerListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerListPage> =
            list(params.toBuilder().discountId(discountId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            discountId: String,
            params: CustomerListParams = CustomerListParams.none(),
        ): HttpResponseFor<CustomerListPage> = list(discountId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: CustomerListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: CustomerListParams): HttpResponseFor<CustomerListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            discountId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CustomerListPage> =
            list(discountId, CustomerListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /discounts/{discount_id}/customers`, but is
         * otherwise the same as [CustomerService.attach].
         */
        @MustBeClosed
        fun attach(
            discountId: String,
            params: CustomerAttachParams,
        ): HttpResponseFor<CustomerAttachResponse> =
            attach(discountId, params, RequestOptions.none())

        /** @see attach */
        @MustBeClosed
        fun attach(
            discountId: String,
            params: CustomerAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerAttachResponse> =
            attach(params.toBuilder().discountId(discountId).build(), requestOptions)

        /** @see attach */
        @MustBeClosed
        fun attach(params: CustomerAttachParams): HttpResponseFor<CustomerAttachResponse> =
            attach(params, RequestOptions.none())

        /** @see attach */
        @MustBeClosed
        fun attach(
            params: CustomerAttachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CustomerAttachResponse>

        /**
         * Returns a raw HTTP response for `delete
         * /discounts/{discount_id}/customers/{customer_id}`, but is otherwise the same as
         * [CustomerService.detach].
         */
        @MustBeClosed
        fun detach(customerId: String, params: CustomerDetachParams): HttpResponse =
            detach(customerId, params, RequestOptions.none())

        /** @see detach */
        @MustBeClosed
        fun detach(
            customerId: String,
            params: CustomerDetachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = detach(params.toBuilder().customerId(customerId).build(), requestOptions)

        /** @see detach */
        @MustBeClosed
        fun detach(params: CustomerDetachParams): HttpResponse =
            detach(params, RequestOptions.none())

        /** @see detach */
        @MustBeClosed
        fun detach(
            params: CustomerDetachParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
