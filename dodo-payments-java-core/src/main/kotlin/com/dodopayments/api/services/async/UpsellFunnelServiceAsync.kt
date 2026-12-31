// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.upsellfunnels.UpsellFunnel
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelArchiveParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelCreateParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelListPageAsync
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelListParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelPublishParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRestoreParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveProductOptionsParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveReportParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUnpublishParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUpdateDraftParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUpdateParams
import com.dodopayments.api.models.upsellfunnels.UpsellProductOptions
import com.dodopayments.api.models.upsellfunnels.UpsellReport
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface UpsellFunnelServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UpsellFunnelServiceAsync

    /** Adds a funnel with the status `draft` and an empty draft. */
    fun create(params: UpsellFunnelCreateParams): CompletableFuture<UpsellFunnel> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: UpsellFunnelCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel>

    /** Gives one funnel with its live version and its draft. */
    fun retrieve(id: String): CompletableFuture<UpsellFunnel> =
        retrieve(id, UpsellFunnelRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel> = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
    ): CompletableFuture<UpsellFunnel> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: UpsellFunnelRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel>

    /** @see retrieve */
    fun retrieve(params: UpsellFunnelRetrieveParams): CompletableFuture<UpsellFunnel> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): CompletableFuture<UpsellFunnel> =
        retrieve(id, UpsellFunnelRetrieveParams.none(), requestOptions)

    /** Changes the name of the funnel. The versions do not change. */
    fun update(id: String, params: UpsellFunnelUpdateParams): CompletableFuture<UpsellFunnel> =
        update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        params: UpsellFunnelUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel> = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(params: UpsellFunnelUpdateParams): CompletableFuture<UpsellFunnel> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: UpsellFunnelUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel>

    /** Lists the funnels of the business, the newest first. */
    fun list(): CompletableFuture<UpsellFunnelListPageAsync> = list(UpsellFunnelListParams.none())

    /** @see list */
    fun list(
        params: UpsellFunnelListParams = UpsellFunnelListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnelListPageAsync>

    /** @see list */
    fun list(
        params: UpsellFunnelListParams = UpsellFunnelListParams.none()
    ): CompletableFuture<UpsellFunnelListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<UpsellFunnelListPageAsync> =
        list(UpsellFunnelListParams.none(), requestOptions)

    /**
     * Archives the funnel. A live funnel stops its offers. The funnel keeps its offers for a
     * restore.
     */
    fun archive(id: String): CompletableFuture<UpsellFunnel> =
        archive(id, UpsellFunnelArchiveParams.none())

    /** @see archive */
    fun archive(
        id: String,
        params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel> = archive(params.toBuilder().id(id).build(), requestOptions)

    /** @see archive */
    fun archive(
        id: String,
        params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
    ): CompletableFuture<UpsellFunnel> = archive(id, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: UpsellFunnelArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel>

    /** @see archive */
    fun archive(params: UpsellFunnelArchiveParams): CompletableFuture<UpsellFunnel> =
        archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(id: String, requestOptions: RequestOptions): CompletableFuture<UpsellFunnel> =
        archive(id, UpsellFunnelArchiveParams.none(), requestOptions)

    /** Makes the draft the live version of the funnel. */
    fun publish(id: String): CompletableFuture<UpsellFunnel> =
        publish(id, UpsellFunnelPublishParams.none())

    /** @see publish */
    fun publish(
        id: String,
        params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel> = publish(params.toBuilder().id(id).build(), requestOptions)

    /** @see publish */
    fun publish(
        id: String,
        params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
    ): CompletableFuture<UpsellFunnel> = publish(id, params, RequestOptions.none())

    /** @see publish */
    fun publish(
        params: UpsellFunnelPublishParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel>

    /** @see publish */
    fun publish(params: UpsellFunnelPublishParams): CompletableFuture<UpsellFunnel> =
        publish(params, RequestOptions.none())

    /** @see publish */
    fun publish(id: String, requestOptions: RequestOptions): CompletableFuture<UpsellFunnel> =
        publish(id, UpsellFunnelPublishParams.none(), requestOptions)

    /** Puts an archived funnel back to `draft`. */
    fun restore(id: String): CompletableFuture<UpsellFunnel> =
        restore(id, UpsellFunnelRestoreParams.none())

    /** @see restore */
    fun restore(
        id: String,
        params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel> = restore(params.toBuilder().id(id).build(), requestOptions)

    /** @see restore */
    fun restore(
        id: String,
        params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
    ): CompletableFuture<UpsellFunnel> = restore(id, params, RequestOptions.none())

    /** @see restore */
    fun restore(
        params: UpsellFunnelRestoreParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel>

    /** @see restore */
    fun restore(params: UpsellFunnelRestoreParams): CompletableFuture<UpsellFunnel> =
        restore(params, RequestOptions.none())

    /** @see restore */
    fun restore(id: String, requestOptions: RequestOptions): CompletableFuture<UpsellFunnel> =
        restore(id, UpsellFunnelRestoreParams.none(), requestOptions)

    /**
     * Gives the products and the collections that live funnels hold, and the products that can be
     * an upgrade of `upgrade_from`. A publish can still refuse a product.
     */
    fun retrieveProductOptions(): CompletableFuture<UpsellProductOptions> =
        retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none())

    /** @see retrieveProductOptions */
    fun retrieveProductOptions(
        params: UpsellFunnelRetrieveProductOptionsParams =
            UpsellFunnelRetrieveProductOptionsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellProductOptions>

    /** @see retrieveProductOptions */
    fun retrieveProductOptions(
        params: UpsellFunnelRetrieveProductOptionsParams =
            UpsellFunnelRetrieveProductOptionsParams.none()
    ): CompletableFuture<UpsellProductOptions> =
        retrieveProductOptions(params, RequestOptions.none())

    /** @see retrieveProductOptions */
    fun retrieveProductOptions(
        requestOptions: RequestOptions
    ): CompletableFuture<UpsellProductOptions> =
        retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none(), requestOptions)

    /**
     * Gives the result of each offer of one version, and the paths of the customers. The counts can
     * be some minutes late.
     */
    fun retrieveReport(id: String): CompletableFuture<UpsellReport> =
        retrieveReport(id, UpsellFunnelRetrieveReportParams.none())

    /** @see retrieveReport */
    fun retrieveReport(
        id: String,
        params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellReport> =
        retrieveReport(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieveReport */
    fun retrieveReport(
        id: String,
        params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
    ): CompletableFuture<UpsellReport> = retrieveReport(id, params, RequestOptions.none())

    /** @see retrieveReport */
    fun retrieveReport(
        params: UpsellFunnelRetrieveReportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellReport>

    /** @see retrieveReport */
    fun retrieveReport(params: UpsellFunnelRetrieveReportParams): CompletableFuture<UpsellReport> =
        retrieveReport(params, RequestOptions.none())

    /** @see retrieveReport */
    fun retrieveReport(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<UpsellReport> =
        retrieveReport(id, UpsellFunnelRetrieveReportParams.none(), requestOptions)

    /** Stops the offers of a live funnel. The funnel goes back to `draft` and keeps its offers. */
    fun unpublish(id: String): CompletableFuture<UpsellFunnel> =
        unpublish(id, UpsellFunnelUnpublishParams.none())

    /** @see unpublish */
    fun unpublish(
        id: String,
        params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel> =
        unpublish(params.toBuilder().id(id).build(), requestOptions)

    /** @see unpublish */
    fun unpublish(
        id: String,
        params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
    ): CompletableFuture<UpsellFunnel> = unpublish(id, params, RequestOptions.none())

    /** @see unpublish */
    fun unpublish(
        params: UpsellFunnelUnpublishParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel>

    /** @see unpublish */
    fun unpublish(params: UpsellFunnelUnpublishParams): CompletableFuture<UpsellFunnel> =
        unpublish(params, RequestOptions.none())

    /** @see unpublish */
    fun unpublish(id: String, requestOptions: RequestOptions): CompletableFuture<UpsellFunnel> =
        unpublish(id, UpsellFunnelUnpublishParams.none(), requestOptions)

    /**
     * Replaces the draft of the funnel. The live version does not change until the next publish.
     * The response has new offer IDs, which the next request can use as offer keys.
     */
    fun updateDraft(
        id: String,
        params: UpsellFunnelUpdateDraftParams,
    ): CompletableFuture<UpsellFunnel> = updateDraft(id, params, RequestOptions.none())

    /** @see updateDraft */
    fun updateDraft(
        id: String,
        params: UpsellFunnelUpdateDraftParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel> =
        updateDraft(params.toBuilder().id(id).build(), requestOptions)

    /** @see updateDraft */
    fun updateDraft(params: UpsellFunnelUpdateDraftParams): CompletableFuture<UpsellFunnel> =
        updateDraft(params, RequestOptions.none())

    /** @see updateDraft */
    fun updateDraft(
        params: UpsellFunnelUpdateDraftParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<UpsellFunnel>

    /**
     * A view of [UpsellFunnelServiceAsync] that provides access to raw HTTP responses for each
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
        ): UpsellFunnelServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /upsell-funnels`, but is otherwise the same as
         * [UpsellFunnelServiceAsync.create].
         */
        fun create(
            params: UpsellFunnelCreateParams
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> = create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: UpsellFunnelCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>>

        /**
         * Returns a raw HTTP response for `get /upsell-funnels/{id}`, but is otherwise the same as
         * [UpsellFunnelServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            retrieve(id, UpsellFunnelRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: UpsellFunnelRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>>

        /** @see retrieve */
        fun retrieve(
            params: UpsellFunnelRetrieveParams
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            retrieve(id, UpsellFunnelRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /upsell-funnels/{id}`, but is otherwise the same
         * as [UpsellFunnelServiceAsync.update].
         */
        fun update(
            id: String,
            params: UpsellFunnelUpdateParams,
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            update(id, params, RequestOptions.none())

        /** @see update */
        fun update(
            id: String,
            params: UpsellFunnelUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        fun update(
            params: UpsellFunnelUpdateParams
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> = update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: UpsellFunnelUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>>

        /**
         * Returns a raw HTTP response for `get /upsell-funnels`, but is otherwise the same as
         * [UpsellFunnelServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<UpsellFunnelListPageAsync>> =
            list(UpsellFunnelListParams.none())

        /** @see list */
        fun list(
            params: UpsellFunnelListParams = UpsellFunnelListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnelListPageAsync>>

        /** @see list */
        fun list(
            params: UpsellFunnelListParams = UpsellFunnelListParams.none()
        ): CompletableFuture<HttpResponseFor<UpsellFunnelListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<UpsellFunnelListPageAsync>> =
            list(UpsellFunnelListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/archive`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.archive].
         */
        fun archive(id: String): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            archive(id, UpsellFunnelArchiveParams.none())

        /** @see archive */
        fun archive(
            id: String,
            params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            archive(params.toBuilder().id(id).build(), requestOptions)

        /** @see archive */
        fun archive(
            id: String,
            params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            archive(id, params, RequestOptions.none())

        /** @see archive */
        fun archive(
            params: UpsellFunnelArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>>

        /** @see archive */
        fun archive(
            params: UpsellFunnelArchiveParams
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> = archive(params, RequestOptions.none())

        /** @see archive */
        fun archive(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            archive(id, UpsellFunnelArchiveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/publish`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.publish].
         */
        fun publish(id: String): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            publish(id, UpsellFunnelPublishParams.none())

        /** @see publish */
        fun publish(
            id: String,
            params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            publish(params.toBuilder().id(id).build(), requestOptions)

        /** @see publish */
        fun publish(
            id: String,
            params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            publish(id, params, RequestOptions.none())

        /** @see publish */
        fun publish(
            params: UpsellFunnelPublishParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>>

        /** @see publish */
        fun publish(
            params: UpsellFunnelPublishParams
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> = publish(params, RequestOptions.none())

        /** @see publish */
        fun publish(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            publish(id, UpsellFunnelPublishParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/restore`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.restore].
         */
        fun restore(id: String): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            restore(id, UpsellFunnelRestoreParams.none())

        /** @see restore */
        fun restore(
            id: String,
            params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            restore(params.toBuilder().id(id).build(), requestOptions)

        /** @see restore */
        fun restore(
            id: String,
            params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            restore(id, params, RequestOptions.none())

        /** @see restore */
        fun restore(
            params: UpsellFunnelRestoreParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>>

        /** @see restore */
        fun restore(
            params: UpsellFunnelRestoreParams
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> = restore(params, RequestOptions.none())

        /** @see restore */
        fun restore(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            restore(id, UpsellFunnelRestoreParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /upsell-funnels/product-options`, but is otherwise
         * the same as [UpsellFunnelServiceAsync.retrieveProductOptions].
         */
        fun retrieveProductOptions(): CompletableFuture<HttpResponseFor<UpsellProductOptions>> =
            retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none())

        /** @see retrieveProductOptions */
        fun retrieveProductOptions(
            params: UpsellFunnelRetrieveProductOptionsParams =
                UpsellFunnelRetrieveProductOptionsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellProductOptions>>

        /** @see retrieveProductOptions */
        fun retrieveProductOptions(
            params: UpsellFunnelRetrieveProductOptionsParams =
                UpsellFunnelRetrieveProductOptionsParams.none()
        ): CompletableFuture<HttpResponseFor<UpsellProductOptions>> =
            retrieveProductOptions(params, RequestOptions.none())

        /** @see retrieveProductOptions */
        fun retrieveProductOptions(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<UpsellProductOptions>> =
            retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /upsell-funnels/{id}/report`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.retrieveReport].
         */
        fun retrieveReport(id: String): CompletableFuture<HttpResponseFor<UpsellReport>> =
            retrieveReport(id, UpsellFunnelRetrieveReportParams.none())

        /** @see retrieveReport */
        fun retrieveReport(
            id: String,
            params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellReport>> =
            retrieveReport(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieveReport */
        fun retrieveReport(
            id: String,
            params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
        ): CompletableFuture<HttpResponseFor<UpsellReport>> =
            retrieveReport(id, params, RequestOptions.none())

        /** @see retrieveReport */
        fun retrieveReport(
            params: UpsellFunnelRetrieveReportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellReport>>

        /** @see retrieveReport */
        fun retrieveReport(
            params: UpsellFunnelRetrieveReportParams
        ): CompletableFuture<HttpResponseFor<UpsellReport>> =
            retrieveReport(params, RequestOptions.none())

        /** @see retrieveReport */
        fun retrieveReport(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UpsellReport>> =
            retrieveReport(id, UpsellFunnelRetrieveReportParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/unpublish`, but is otherwise
         * the same as [UpsellFunnelServiceAsync.unpublish].
         */
        fun unpublish(id: String): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            unpublish(id, UpsellFunnelUnpublishParams.none())

        /** @see unpublish */
        fun unpublish(
            id: String,
            params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            unpublish(params.toBuilder().id(id).build(), requestOptions)

        /** @see unpublish */
        fun unpublish(
            id: String,
            params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            unpublish(id, params, RequestOptions.none())

        /** @see unpublish */
        fun unpublish(
            params: UpsellFunnelUnpublishParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>>

        /** @see unpublish */
        fun unpublish(
            params: UpsellFunnelUnpublishParams
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            unpublish(params, RequestOptions.none())

        /** @see unpublish */
        fun unpublish(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            unpublish(id, UpsellFunnelUnpublishParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /upsell-funnels/{id}/draft`, but is otherwise the
         * same as [UpsellFunnelServiceAsync.updateDraft].
         */
        fun updateDraft(
            id: String,
            params: UpsellFunnelUpdateDraftParams,
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            updateDraft(id, params, RequestOptions.none())

        /** @see updateDraft */
        fun updateDraft(
            id: String,
            params: UpsellFunnelUpdateDraftParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            updateDraft(params.toBuilder().id(id).build(), requestOptions)

        /** @see updateDraft */
        fun updateDraft(
            params: UpsellFunnelUpdateDraftParams
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>> =
            updateDraft(params, RequestOptions.none())

        /** @see updateDraft */
        fun updateDraft(
            params: UpsellFunnelUpdateDraftParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<UpsellFunnel>>
    }
}
