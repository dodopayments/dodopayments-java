// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.payouts.breakup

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
import com.dodopayments.api.core.http.parseable
import com.dodopayments.api.core.prepareAsync
import com.dodopayments.api.models.payouts.breakup.details.DetailDownloadCsvParams
import com.dodopayments.api.models.payouts.breakup.details.DetailDownloadXlsxParams
import com.dodopayments.api.models.payouts.breakup.details.DetailListPageAsync
import com.dodopayments.api.models.payouts.breakup.details.DetailListPageResponse
import com.dodopayments.api.models.payouts.breakup.details.DetailListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class DetailServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    DetailServiceAsync {

    private val withRawResponse: DetailServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): DetailServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): DetailServiceAsync =
        DetailServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: DetailListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DetailListPageAsync> =
        // get /payouts/{payout_id}/breakup/details
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun downloadCsv(
        params: DetailDownloadCsvParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        // get /payouts/{payout_id}/breakup/details/csv
        withRawResponse().downloadCsv(params, requestOptions).thenAccept {}

    override fun downloadXlsx(
        params: DetailDownloadXlsxParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> =
        // get /payouts/{payout_id}/breakup/details/xlsx
        withRawResponse().downloadXlsx(params, requestOptions)

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DetailServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DetailServiceAsync.WithRawResponse =
            DetailServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<DetailListPageResponse> =
            jsonHandler<DetailListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: DetailListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DetailListPageAsync>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("payoutId", params.payoutId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "payouts",
                        checkPathParam("payoutId", params._pathParam(0)),
                        "breakup",
                        "details",
                    )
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
                                DetailListPageAsync.builder()
                                    .service(DetailServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val downloadCsvHandler: Handler<Void?> = emptyHandler()

        override fun downloadCsv(
            params: DetailDownloadCsvParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("payoutId", params.payoutId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "payouts",
                        checkPathParam("payoutId", params._pathParam(0)),
                        "breakup",
                        "details",
                        "csv",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response.use { downloadCsvHandler.handle(it) }
                    }
                }
        }

        override fun downloadXlsx(
            params: DetailDownloadXlsxParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("payoutId", params.payoutId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "payouts",
                        checkPathParam("payoutId", params._pathParam(0)),
                        "breakup",
                        "details",
                        "xlsx",
                    )
                    .putHeader(
                        "Accept",
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                    )
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response -> errorHandler.handle(response) }
        }
    }
}
