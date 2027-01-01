// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.checkPathParam
import com.dodopayments.api.core.checkRequired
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
import com.dodopayments.api.models.disputes.DisputeAcceptParams
import com.dodopayments.api.models.disputes.DisputeChallengeParams
import com.dodopayments.api.models.disputes.DisputeListPageAsync
import com.dodopayments.api.models.disputes.DisputeListPageResponse
import com.dodopayments.api.models.disputes.DisputeListParams
import com.dodopayments.api.models.disputes.DisputeRetrieveParams
import com.dodopayments.api.models.disputes.GetDispute
import com.dodopayments.api.services.async.disputes.EvidenceFileServiceAsync
import com.dodopayments.api.services.async.disputes.EvidenceFileServiceAsyncImpl
import com.dodopayments.api.services.async.disputes.EvidenceServiceAsync
import com.dodopayments.api.services.async.disputes.EvidenceServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class DisputeServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    DisputeServiceAsync {

    private val withRawResponse: DisputeServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val evidences: EvidenceServiceAsync by lazy { EvidenceServiceAsyncImpl(clientOptions) }

    private val evidenceFiles: EvidenceFileServiceAsync by lazy {
        EvidenceFileServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): DisputeServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): DisputeServiceAsync =
        DisputeServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun evidences(): EvidenceServiceAsync = evidences

    override fun evidenceFiles(): EvidenceFileServiceAsync = evidenceFiles

    override fun retrieve(
        params: DisputeRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<GetDispute> =
        // get /disputes/{dispute_id}
        withRawResponse().retrieve(params, requestOptions).thenApply { it.parse() }

    override fun list(
        params: DisputeListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DisputeListPageAsync> =
        // get /disputes
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun accept(
        params: DisputeAcceptParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<GetDispute> =
        // post /disputes/{dispute_id}/accept
        withRawResponse().accept(params, requestOptions).thenApply { it.parse() }

    override fun challenge(
        params: DisputeChallengeParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<GetDispute> =
        // post /disputes/{dispute_id}/challenge
        withRawResponse().challenge(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DisputeServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val evidences: EvidenceServiceAsync.WithRawResponse by lazy {
            EvidenceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val evidenceFiles: EvidenceFileServiceAsync.WithRawResponse by lazy {
            EvidenceFileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DisputeServiceAsync.WithRawResponse =
            DisputeServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun evidences(): EvidenceServiceAsync.WithRawResponse = evidences

        override fun evidenceFiles(): EvidenceFileServiceAsync.WithRawResponse = evidenceFiles

        private val retrieveHandler: Handler<GetDispute> =
            jsonHandler<GetDispute>(clientOptions.jsonMapper)

        override fun retrieve(
            params: DisputeRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GetDispute>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("disputeId", params.disputeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("disputes", checkPathParam("disputeId", params._pathParam(0)))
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

        private val listHandler: Handler<DisputeListPageResponse> =
            jsonHandler<DisputeListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: DisputeListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DisputeListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("disputes")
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
                                DisputeListPageAsync.builder()
                                    .service(DisputeServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val acceptHandler: Handler<GetDispute> =
            jsonHandler<GetDispute>(clientOptions.jsonMapper)

        override fun accept(
            params: DisputeAcceptParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GetDispute>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("disputeId", params.disputeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "disputes",
                        checkPathParam("disputeId", params._pathParam(0)),
                        "accept",
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { acceptHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val challengeHandler: Handler<GetDispute> =
            jsonHandler<GetDispute>(clientOptions.jsonMapper)

        override fun challenge(
            params: DisputeChallengeParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GetDispute>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("disputeId", params.disputeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "disputes",
                        checkPathParam("disputeId", params._pathParam(0)),
                        "challenge",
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
                            .use { challengeHandler.handle(it) }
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
