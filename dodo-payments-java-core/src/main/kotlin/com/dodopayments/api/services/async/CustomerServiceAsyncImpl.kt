// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.checkPathParam
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.core.handlers.emptyHandler
import com.dodopayments.api.core.handlers.errorBodyHandler
import com.dodopayments.api.core.handlers.errorHandler
import com.dodopayments.api.core.handlers.jsonHandler
import com.dodopayments.api.core.http.HttpMethod
import com.dodopayments.api.core.http.HttpRequest
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponse.Handler
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.core.http.json
import com.dodopayments.api.core.http.parseable
import com.dodopayments.api.core.prepareAsync
import com.dodopayments.api.models.customers.Customer
import com.dodopayments.api.models.customers.CustomerCreateParams
import com.dodopayments.api.models.customers.CustomerDeletePaymentMethodParams
import com.dodopayments.api.models.customers.CustomerListCreditEntitlementsParams
import com.dodopayments.api.models.customers.CustomerListCreditEntitlementsResponse
import com.dodopayments.api.models.customers.CustomerListEntitlementGrantsPageAsync
import com.dodopayments.api.models.customers.CustomerListEntitlementGrantsPageResponse
import com.dodopayments.api.models.customers.CustomerListEntitlementGrantsParams
import com.dodopayments.api.models.customers.CustomerListEntitlementsParams
import com.dodopayments.api.models.customers.CustomerListEntitlementsResponse
import com.dodopayments.api.models.customers.CustomerListPageAsync
import com.dodopayments.api.models.customers.CustomerListPageResponse
import com.dodopayments.api.models.customers.CustomerListParams
import com.dodopayments.api.models.customers.CustomerRetrieveParams
import com.dodopayments.api.models.customers.CustomerRetrievePaymentMethodsParams
import com.dodopayments.api.models.customers.CustomerRetrievePaymentMethodsResponse
import com.dodopayments.api.models.customers.CustomerUpdateParams
import com.dodopayments.api.services.async.customers.CustomerPortalServiceAsync
import com.dodopayments.api.services.async.customers.CustomerPortalServiceAsyncImpl
import com.dodopayments.api.services.async.customers.EmailServiceAsync
import com.dodopayments.api.services.async.customers.EmailServiceAsyncImpl
import com.dodopayments.api.services.async.customers.WalletServiceAsync
import com.dodopayments.api.services.async.customers.WalletServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class CustomerServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    CustomerServiceAsync {

    private val withRawResponse: CustomerServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val customerPortal: CustomerPortalServiceAsync by lazy {
        CustomerPortalServiceAsyncImpl(clientOptions)
    }

    private val wallets: WalletServiceAsync by lazy { WalletServiceAsyncImpl(clientOptions) }

    private val emails: EmailServiceAsync by lazy { EmailServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): CustomerServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): CustomerServiceAsync =
        CustomerServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun customerPortal(): CustomerPortalServiceAsync = customerPortal

    override fun wallets(): WalletServiceAsync = wallets

    override fun emails(): EmailServiceAsync = emails

    override fun create(
        params: CustomerCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Customer> =
        // post /customers
        withRawResponse().create(params, requestOptions).thenApply { it.parse() }

    override fun retrieve(
        params: CustomerRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Customer> =
        // get /customers/{customer_id}
        withRawResponse().retrieve(params, requestOptions).thenApply { it.parse() }

    override fun update(
        params: CustomerUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Customer> =
        // patch /customers/{customer_id}
        withRawResponse().update(params, requestOptions).thenApply { it.parse() }

    override fun list(
        params: CustomerListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CustomerListPageAsync> =
        // get /customers
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun deletePaymentMethod(
        params: CustomerDeletePaymentMethodParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        // delete /customers/{customer_id}/payment-methods/{payment_method_id}
        withRawResponse().deletePaymentMethod(params, requestOptions).thenAccept {}

    override fun listCreditEntitlements(
        params: CustomerListCreditEntitlementsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CustomerListCreditEntitlementsResponse> =
        // get /customers/{customer_id}/credit-entitlements
        withRawResponse().listCreditEntitlements(params, requestOptions).thenApply { it.parse() }

    override fun listEntitlementGrants(
        params: CustomerListEntitlementGrantsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CustomerListEntitlementGrantsPageAsync> =
        // get /customers/{customer_id}/entitlement-grants
        withRawResponse().listEntitlementGrants(params, requestOptions).thenApply { it.parse() }

    override fun listEntitlements(
        params: CustomerListEntitlementsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CustomerListEntitlementsResponse> =
        // get /customers/{customer_id}/entitlements
        withRawResponse().listEntitlements(params, requestOptions).thenApply { it.parse() }

    override fun retrievePaymentMethods(
        params: CustomerRetrievePaymentMethodsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CustomerRetrievePaymentMethodsResponse> =
        // get /customers/{customer_id}/payment-methods
        withRawResponse().retrievePaymentMethods(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CustomerServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val customerPortal: CustomerPortalServiceAsync.WithRawResponse by lazy {
            CustomerPortalServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val wallets: WalletServiceAsync.WithRawResponse by lazy {
            WalletServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val emails: EmailServiceAsync.WithRawResponse by lazy {
            EmailServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CustomerServiceAsync.WithRawResponse =
            CustomerServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun customerPortal(): CustomerPortalServiceAsync.WithRawResponse = customerPortal

        override fun wallets(): WalletServiceAsync.WithRawResponse = wallets

        override fun emails(): EmailServiceAsync.WithRawResponse = emails

        private val createHandler: Handler<Customer> =
            jsonHandler<Customer>(clientOptions.jsonMapper)

        override fun create(
            params: CustomerCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Customer>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("customers")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveHandler: Handler<Customer> =
            jsonHandler<Customer>(clientOptions.jsonMapper)

        override fun retrieve(
            params: CustomerRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Customer>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("customerId", params.customerId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "customers",
                        checkPathParam("customerId", params._pathParam(0)),
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateHandler: Handler<Customer> =
            jsonHandler<Customer>(clientOptions.jsonMapper)

        override fun update(
            params: CustomerUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Customer>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("customerId", params.customerId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "customers",
                        checkPathParam("customerId", params._pathParam(0)),
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { updateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<CustomerListPageResponse> =
            jsonHandler<CustomerListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: CustomerListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CustomerListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("customers")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                CustomerListPageAsync.builder()
                                    .service(CustomerServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deletePaymentMethodHandler: Handler<Void?> = emptyHandler()

        override fun deletePaymentMethod(
            params: CustomerDeletePaymentMethodParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("paymentMethodId", params.paymentMethodId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "customers",
                        checkPathParam("customerId", params._pathParam(0)),
                        "payment-methods",
                        checkPathParam("paymentMethodId", params._pathParam(1)),
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response.use { deletePaymentMethodHandler.handle(it) }
                    }
                }
        }

        private val listCreditEntitlementsHandler: Handler<CustomerListCreditEntitlementsResponse> =
            jsonHandler<CustomerListCreditEntitlementsResponse>(clientOptions.jsonMapper)

        override fun listCreditEntitlements(
            params: CustomerListCreditEntitlementsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CustomerListCreditEntitlementsResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("customerId", params.customerId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "customers",
                        checkPathParam("customerId", params._pathParam(0)),
                        "credit-entitlements",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listCreditEntitlementsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listEntitlementGrantsHandler:
            Handler<CustomerListEntitlementGrantsPageResponse> =
            jsonHandler<CustomerListEntitlementGrantsPageResponse>(clientOptions.jsonMapper)

        override fun listEntitlementGrants(
            params: CustomerListEntitlementGrantsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CustomerListEntitlementGrantsPageAsync>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("customerId", params.customerId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "customers",
                        checkPathParam("customerId", params._pathParam(0)),
                        "entitlement-grants",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listEntitlementGrantsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                CustomerListEntitlementGrantsPageAsync.builder()
                                    .service(CustomerServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val listEntitlementsHandler: Handler<CustomerListEntitlementsResponse> =
            jsonHandler<CustomerListEntitlementsResponse>(clientOptions.jsonMapper)

        override fun listEntitlements(
            params: CustomerListEntitlementsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CustomerListEntitlementsResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("customerId", params.customerId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "customers",
                        checkPathParam("customerId", params._pathParam(0)),
                        "entitlements",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listEntitlementsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrievePaymentMethodsHandler: Handler<CustomerRetrievePaymentMethodsResponse> =
            jsonHandler<CustomerRetrievePaymentMethodsResponse>(clientOptions.jsonMapper)

        override fun retrievePaymentMethods(
            params: CustomerRetrievePaymentMethodsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CustomerRetrievePaymentMethodsResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("customerId", params.customerId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "customers",
                        checkPathParam("customerId", params._pathParam(0)),
                        "payment-methods",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrievePaymentMethodsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
