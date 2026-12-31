// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.upsellfunnels.UpsellFunnel
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelArchiveParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelCreateParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelListPage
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
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface UpsellFunnelService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UpsellFunnelService

    /** Adds a funnel with the status `draft` and an empty draft. */
    fun create(params: UpsellFunnelCreateParams): UpsellFunnel =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: UpsellFunnelCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** Gives one funnel with its live version and its draft. */
    fun retrieve(id: String): UpsellFunnel = retrieve(id, UpsellFunnelRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
    ): UpsellFunnel = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: UpsellFunnelRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see retrieve */
    fun retrieve(params: UpsellFunnelRetrieveParams): UpsellFunnel =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): UpsellFunnel =
        retrieve(id, UpsellFunnelRetrieveParams.none(), requestOptions)

    /** Changes the name of the funnel. The versions do not change. */
    fun update(id: String, params: UpsellFunnelUpdateParams): UpsellFunnel =
        update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        params: UpsellFunnelUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(params: UpsellFunnelUpdateParams): UpsellFunnel =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: UpsellFunnelUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** Lists the funnels of the business, the newest first. */
    fun list(): UpsellFunnelListPage = list(UpsellFunnelListParams.none())

    /** @see list */
    fun list(
        params: UpsellFunnelListParams = UpsellFunnelListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnelListPage

    /** @see list */
    fun list(params: UpsellFunnelListParams = UpsellFunnelListParams.none()): UpsellFunnelListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): UpsellFunnelListPage =
        list(UpsellFunnelListParams.none(), requestOptions)

    /**
     * Archives the funnel. A live funnel stops its offers. The funnel keeps its offers for a
     * restore.
     */
    fun archive(id: String): UpsellFunnel = archive(id, UpsellFunnelArchiveParams.none())

    /** @see archive */
    fun archive(
        id: String,
        params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = archive(params.toBuilder().id(id).build(), requestOptions)

    /** @see archive */
    fun archive(
        id: String,
        params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
    ): UpsellFunnel = archive(id, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: UpsellFunnelArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see archive */
    fun archive(params: UpsellFunnelArchiveParams): UpsellFunnel =
        archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(id: String, requestOptions: RequestOptions): UpsellFunnel =
        archive(id, UpsellFunnelArchiveParams.none(), requestOptions)

    /** Makes the draft the live version of the funnel. */
    fun publish(id: String): UpsellFunnel = publish(id, UpsellFunnelPublishParams.none())

    /** @see publish */
    fun publish(
        id: String,
        params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = publish(params.toBuilder().id(id).build(), requestOptions)

    /** @see publish */
    fun publish(
        id: String,
        params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
    ): UpsellFunnel = publish(id, params, RequestOptions.none())

    /** @see publish */
    fun publish(
        params: UpsellFunnelPublishParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see publish */
    fun publish(params: UpsellFunnelPublishParams): UpsellFunnel =
        publish(params, RequestOptions.none())

    /** @see publish */
    fun publish(id: String, requestOptions: RequestOptions): UpsellFunnel =
        publish(id, UpsellFunnelPublishParams.none(), requestOptions)

    /** Puts an archived funnel back to `draft`. */
    fun restore(id: String): UpsellFunnel = restore(id, UpsellFunnelRestoreParams.none())

    /** @see restore */
    fun restore(
        id: String,
        params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = restore(params.toBuilder().id(id).build(), requestOptions)

    /** @see restore */
    fun restore(
        id: String,
        params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
    ): UpsellFunnel = restore(id, params, RequestOptions.none())

    /** @see restore */
    fun restore(
        params: UpsellFunnelRestoreParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see restore */
    fun restore(params: UpsellFunnelRestoreParams): UpsellFunnel =
        restore(params, RequestOptions.none())

    /** @see restore */
    fun restore(id: String, requestOptions: RequestOptions): UpsellFunnel =
        restore(id, UpsellFunnelRestoreParams.none(), requestOptions)

    /**
     * Gives the products and the collections that live funnels hold, and the products that can be
     * an upgrade of `upgrade_from`. A publish can still refuse a product.
     */
    fun retrieveProductOptions(): UpsellProductOptions =
        retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none())

    /** @see retrieveProductOptions */
    fun retrieveProductOptions(
        params: UpsellFunnelRetrieveProductOptionsParams =
            UpsellFunnelRetrieveProductOptionsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellProductOptions

    /** @see retrieveProductOptions */
    fun retrieveProductOptions(
        params: UpsellFunnelRetrieveProductOptionsParams =
            UpsellFunnelRetrieveProductOptionsParams.none()
    ): UpsellProductOptions = retrieveProductOptions(params, RequestOptions.none())

    /** @see retrieveProductOptions */
    fun retrieveProductOptions(requestOptions: RequestOptions): UpsellProductOptions =
        retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none(), requestOptions)

    /**
     * Gives the result of each offer of one version, and the paths of the customers. The counts can
     * be some minutes late.
     */
    fun retrieveReport(id: String): UpsellReport =
        retrieveReport(id, UpsellFunnelRetrieveReportParams.none())

    /** @see retrieveReport */
    fun retrieveReport(
        id: String,
        params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellReport = retrieveReport(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieveReport */
    fun retrieveReport(
        id: String,
        params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
    ): UpsellReport = retrieveReport(id, params, RequestOptions.none())

    /** @see retrieveReport */
    fun retrieveReport(
        params: UpsellFunnelRetrieveReportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellReport

    /** @see retrieveReport */
    fun retrieveReport(params: UpsellFunnelRetrieveReportParams): UpsellReport =
        retrieveReport(params, RequestOptions.none())

    /** @see retrieveReport */
    fun retrieveReport(id: String, requestOptions: RequestOptions): UpsellReport =
        retrieveReport(id, UpsellFunnelRetrieveReportParams.none(), requestOptions)

    /** Stops the offers of a live funnel. The funnel goes back to `draft` and keeps its offers. */
    fun unpublish(id: String): UpsellFunnel = unpublish(id, UpsellFunnelUnpublishParams.none())

    /** @see unpublish */
    fun unpublish(
        id: String,
        params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = unpublish(params.toBuilder().id(id).build(), requestOptions)

    /** @see unpublish */
    fun unpublish(
        id: String,
        params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
    ): UpsellFunnel = unpublish(id, params, RequestOptions.none())

    /** @see unpublish */
    fun unpublish(
        params: UpsellFunnelUnpublishParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /** @see unpublish */
    fun unpublish(params: UpsellFunnelUnpublishParams): UpsellFunnel =
        unpublish(params, RequestOptions.none())

    /** @see unpublish */
    fun unpublish(id: String, requestOptions: RequestOptions): UpsellFunnel =
        unpublish(id, UpsellFunnelUnpublishParams.none(), requestOptions)

    /**
     * Replaces the draft of the funnel. The live version does not change until the next publish.
     * The response has new offer IDs, which the next request can use as offer keys.
     */
    fun updateDraft(id: String, params: UpsellFunnelUpdateDraftParams): UpsellFunnel =
        updateDraft(id, params, RequestOptions.none())

    /** @see updateDraft */
    fun updateDraft(
        id: String,
        params: UpsellFunnelUpdateDraftParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel = updateDraft(params.toBuilder().id(id).build(), requestOptions)

    /** @see updateDraft */
    fun updateDraft(params: UpsellFunnelUpdateDraftParams): UpsellFunnel =
        updateDraft(params, RequestOptions.none())

    /** @see updateDraft */
    fun updateDraft(
        params: UpsellFunnelUpdateDraftParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UpsellFunnel

    /**
     * A view of [UpsellFunnelService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): UpsellFunnelService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /upsell-funnels`, but is otherwise the same as
         * [UpsellFunnelService.create].
         */
        @MustBeClosed
        fun create(params: UpsellFunnelCreateParams): HttpResponseFor<UpsellFunnel> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: UpsellFunnelCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /**
         * Returns a raw HTTP response for `get /upsell-funnels/{id}`, but is otherwise the same as
         * [UpsellFunnelService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<UpsellFunnel> =
            retrieve(id, UpsellFunnelRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: UpsellFunnelRetrieveParams = UpsellFunnelRetrieveParams.none(),
        ): HttpResponseFor<UpsellFunnel> = retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: UpsellFunnelRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: UpsellFunnelRetrieveParams): HttpResponseFor<UpsellFunnel> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, requestOptions: RequestOptions): HttpResponseFor<UpsellFunnel> =
            retrieve(id, UpsellFunnelRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /upsell-funnels/{id}`, but is otherwise the same
         * as [UpsellFunnelService.update].
         */
        @MustBeClosed
        fun update(id: String, params: UpsellFunnelUpdateParams): HttpResponseFor<UpsellFunnel> =
            update(id, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: UpsellFunnelUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> = update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: UpsellFunnelUpdateParams): HttpResponseFor<UpsellFunnel> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: UpsellFunnelUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /**
         * Returns a raw HTTP response for `get /upsell-funnels`, but is otherwise the same as
         * [UpsellFunnelService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<UpsellFunnelListPage> = list(UpsellFunnelListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: UpsellFunnelListParams = UpsellFunnelListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnelListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: UpsellFunnelListParams = UpsellFunnelListParams.none()
        ): HttpResponseFor<UpsellFunnelListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<UpsellFunnelListPage> =
            list(UpsellFunnelListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/archive`, but is otherwise the
         * same as [UpsellFunnelService.archive].
         */
        @MustBeClosed
        fun archive(id: String): HttpResponseFor<UpsellFunnel> =
            archive(id, UpsellFunnelArchiveParams.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            id: String,
            params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            archive(params.toBuilder().id(id).build(), requestOptions)

        /** @see archive */
        @MustBeClosed
        fun archive(
            id: String,
            params: UpsellFunnelArchiveParams = UpsellFunnelArchiveParams.none(),
        ): HttpResponseFor<UpsellFunnel> = archive(id, params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: UpsellFunnelArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see archive */
        @MustBeClosed
        fun archive(params: UpsellFunnelArchiveParams): HttpResponseFor<UpsellFunnel> =
            archive(params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(id: String, requestOptions: RequestOptions): HttpResponseFor<UpsellFunnel> =
            archive(id, UpsellFunnelArchiveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/publish`, but is otherwise the
         * same as [UpsellFunnelService.publish].
         */
        @MustBeClosed
        fun publish(id: String): HttpResponseFor<UpsellFunnel> =
            publish(id, UpsellFunnelPublishParams.none())

        /** @see publish */
        @MustBeClosed
        fun publish(
            id: String,
            params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            publish(params.toBuilder().id(id).build(), requestOptions)

        /** @see publish */
        @MustBeClosed
        fun publish(
            id: String,
            params: UpsellFunnelPublishParams = UpsellFunnelPublishParams.none(),
        ): HttpResponseFor<UpsellFunnel> = publish(id, params, RequestOptions.none())

        /** @see publish */
        @MustBeClosed
        fun publish(
            params: UpsellFunnelPublishParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see publish */
        @MustBeClosed
        fun publish(params: UpsellFunnelPublishParams): HttpResponseFor<UpsellFunnel> =
            publish(params, RequestOptions.none())

        /** @see publish */
        @MustBeClosed
        fun publish(id: String, requestOptions: RequestOptions): HttpResponseFor<UpsellFunnel> =
            publish(id, UpsellFunnelPublishParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/restore`, but is otherwise the
         * same as [UpsellFunnelService.restore].
         */
        @MustBeClosed
        fun restore(id: String): HttpResponseFor<UpsellFunnel> =
            restore(id, UpsellFunnelRestoreParams.none())

        /** @see restore */
        @MustBeClosed
        fun restore(
            id: String,
            params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            restore(params.toBuilder().id(id).build(), requestOptions)

        /** @see restore */
        @MustBeClosed
        fun restore(
            id: String,
            params: UpsellFunnelRestoreParams = UpsellFunnelRestoreParams.none(),
        ): HttpResponseFor<UpsellFunnel> = restore(id, params, RequestOptions.none())

        /** @see restore */
        @MustBeClosed
        fun restore(
            params: UpsellFunnelRestoreParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see restore */
        @MustBeClosed
        fun restore(params: UpsellFunnelRestoreParams): HttpResponseFor<UpsellFunnel> =
            restore(params, RequestOptions.none())

        /** @see restore */
        @MustBeClosed
        fun restore(id: String, requestOptions: RequestOptions): HttpResponseFor<UpsellFunnel> =
            restore(id, UpsellFunnelRestoreParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /upsell-funnels/product-options`, but is otherwise
         * the same as [UpsellFunnelService.retrieveProductOptions].
         */
        @MustBeClosed
        fun retrieveProductOptions(): HttpResponseFor<UpsellProductOptions> =
            retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none())

        /** @see retrieveProductOptions */
        @MustBeClosed
        fun retrieveProductOptions(
            params: UpsellFunnelRetrieveProductOptionsParams =
                UpsellFunnelRetrieveProductOptionsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellProductOptions>

        /** @see retrieveProductOptions */
        @MustBeClosed
        fun retrieveProductOptions(
            params: UpsellFunnelRetrieveProductOptionsParams =
                UpsellFunnelRetrieveProductOptionsParams.none()
        ): HttpResponseFor<UpsellProductOptions> =
            retrieveProductOptions(params, RequestOptions.none())

        /** @see retrieveProductOptions */
        @MustBeClosed
        fun retrieveProductOptions(
            requestOptions: RequestOptions
        ): HttpResponseFor<UpsellProductOptions> =
            retrieveProductOptions(UpsellFunnelRetrieveProductOptionsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /upsell-funnels/{id}/report`, but is otherwise the
         * same as [UpsellFunnelService.retrieveReport].
         */
        @MustBeClosed
        fun retrieveReport(id: String): HttpResponseFor<UpsellReport> =
            retrieveReport(id, UpsellFunnelRetrieveReportParams.none())

        /** @see retrieveReport */
        @MustBeClosed
        fun retrieveReport(
            id: String,
            params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellReport> =
            retrieveReport(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieveReport */
        @MustBeClosed
        fun retrieveReport(
            id: String,
            params: UpsellFunnelRetrieveReportParams = UpsellFunnelRetrieveReportParams.none(),
        ): HttpResponseFor<UpsellReport> = retrieveReport(id, params, RequestOptions.none())

        /** @see retrieveReport */
        @MustBeClosed
        fun retrieveReport(
            params: UpsellFunnelRetrieveReportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellReport>

        /** @see retrieveReport */
        @MustBeClosed
        fun retrieveReport(
            params: UpsellFunnelRetrieveReportParams
        ): HttpResponseFor<UpsellReport> = retrieveReport(params, RequestOptions.none())

        /** @see retrieveReport */
        @MustBeClosed
        fun retrieveReport(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<UpsellReport> =
            retrieveReport(id, UpsellFunnelRetrieveReportParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /upsell-funnels/{id}/unpublish`, but is otherwise
         * the same as [UpsellFunnelService.unpublish].
         */
        @MustBeClosed
        fun unpublish(id: String): HttpResponseFor<UpsellFunnel> =
            unpublish(id, UpsellFunnelUnpublishParams.none())

        /** @see unpublish */
        @MustBeClosed
        fun unpublish(
            id: String,
            params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            unpublish(params.toBuilder().id(id).build(), requestOptions)

        /** @see unpublish */
        @MustBeClosed
        fun unpublish(
            id: String,
            params: UpsellFunnelUnpublishParams = UpsellFunnelUnpublishParams.none(),
        ): HttpResponseFor<UpsellFunnel> = unpublish(id, params, RequestOptions.none())

        /** @see unpublish */
        @MustBeClosed
        fun unpublish(
            params: UpsellFunnelUnpublishParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>

        /** @see unpublish */
        @MustBeClosed
        fun unpublish(params: UpsellFunnelUnpublishParams): HttpResponseFor<UpsellFunnel> =
            unpublish(params, RequestOptions.none())

        /** @see unpublish */
        @MustBeClosed
        fun unpublish(id: String, requestOptions: RequestOptions): HttpResponseFor<UpsellFunnel> =
            unpublish(id, UpsellFunnelUnpublishParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `put /upsell-funnels/{id}/draft`, but is otherwise the
         * same as [UpsellFunnelService.updateDraft].
         */
        @MustBeClosed
        fun updateDraft(
            id: String,
            params: UpsellFunnelUpdateDraftParams,
        ): HttpResponseFor<UpsellFunnel> = updateDraft(id, params, RequestOptions.none())

        /** @see updateDraft */
        @MustBeClosed
        fun updateDraft(
            id: String,
            params: UpsellFunnelUpdateDraftParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel> =
            updateDraft(params.toBuilder().id(id).build(), requestOptions)

        /** @see updateDraft */
        @MustBeClosed
        fun updateDraft(params: UpsellFunnelUpdateDraftParams): HttpResponseFor<UpsellFunnel> =
            updateDraft(params, RequestOptions.none())

        /** @see updateDraft */
        @MustBeClosed
        fun updateDraft(
            params: UpsellFunnelUpdateDraftParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UpsellFunnel>
    }
}
