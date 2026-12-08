// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.invoices.Invoice
import com.dodopayments.api.models.subscriptions.Subscription
import com.dodopayments.api.models.subscriptions.SubscriptionCancelChangePlanParams
import com.dodopayments.api.models.subscriptions.SubscriptionChangePlanParams
import com.dodopayments.api.models.subscriptions.SubscriptionChangePlanResponse
import com.dodopayments.api.models.subscriptions.SubscriptionChargeParams
import com.dodopayments.api.models.subscriptions.SubscriptionChargeResponse
import com.dodopayments.api.models.subscriptions.SubscriptionCreateParams
import com.dodopayments.api.models.subscriptions.SubscriptionCreateResponse
import com.dodopayments.api.models.subscriptions.SubscriptionListPageAsync
import com.dodopayments.api.models.subscriptions.SubscriptionListParams
import com.dodopayments.api.models.subscriptions.SubscriptionPreviewChangePlanParams
import com.dodopayments.api.models.subscriptions.SubscriptionPreviewChangePlanResponse
import com.dodopayments.api.models.subscriptions.SubscriptionRetrieveCreditUsageParams
import com.dodopayments.api.models.subscriptions.SubscriptionRetrieveCreditUsageResponse
import com.dodopayments.api.models.subscriptions.SubscriptionRetrieveParams
import com.dodopayments.api.models.subscriptions.SubscriptionRetrieveUpcomingInvoiceParams
import com.dodopayments.api.models.subscriptions.SubscriptionRetrieveUsageHistoryPageAsync
import com.dodopayments.api.models.subscriptions.SubscriptionRetrieveUsageHistoryParams
import com.dodopayments.api.models.subscriptions.SubscriptionStartTrialParams
import com.dodopayments.api.models.subscriptions.SubscriptionStartTrialResponse
import com.dodopayments.api.models.subscriptions.SubscriptionUpdateParams
import com.dodopayments.api.models.subscriptions.SubscriptionUpdatePaymentMethodParams
import com.dodopayments.api.models.subscriptions.SubscriptionUpdatePaymentMethodResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface SubscriptionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SubscriptionServiceAsync

    @Deprecated("deprecated")
    fun create(params: SubscriptionCreateParams): CompletableFuture<SubscriptionCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    @Deprecated("deprecated")
    fun create(
        params: SubscriptionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionCreateResponse>

    fun retrieve(subscriptionId: String): CompletableFuture<Subscription> =
        retrieve(subscriptionId, SubscriptionRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        subscriptionId: String,
        params: SubscriptionRetrieveParams = SubscriptionRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Subscription> =
        retrieve(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        subscriptionId: String,
        params: SubscriptionRetrieveParams = SubscriptionRetrieveParams.none(),
    ): CompletableFuture<Subscription> = retrieve(subscriptionId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: SubscriptionRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Subscription>

    /** @see retrieve */
    fun retrieve(params: SubscriptionRetrieveParams): CompletableFuture<Subscription> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        subscriptionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<Subscription> =
        retrieve(subscriptionId, SubscriptionRetrieveParams.none(), requestOptions)

    fun update(subscriptionId: String): CompletableFuture<Subscription> =
        update(subscriptionId, SubscriptionUpdateParams.none())

    /** @see update */
    fun update(
        subscriptionId: String,
        params: SubscriptionUpdateParams = SubscriptionUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Subscription> =
        update(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

    /** @see update */
    fun update(
        subscriptionId: String,
        params: SubscriptionUpdateParams = SubscriptionUpdateParams.none(),
    ): CompletableFuture<Subscription> = update(subscriptionId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: SubscriptionUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Subscription>

    /** @see update */
    fun update(params: SubscriptionUpdateParams): CompletableFuture<Subscription> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        subscriptionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<Subscription> =
        update(subscriptionId, SubscriptionUpdateParams.none(), requestOptions)

    fun list(): CompletableFuture<SubscriptionListPageAsync> = list(SubscriptionListParams.none())

    /** @see list */
    fun list(
        params: SubscriptionListParams = SubscriptionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionListPageAsync>

    /** @see list */
    fun list(
        params: SubscriptionListParams = SubscriptionListParams.none()
    ): CompletableFuture<SubscriptionListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<SubscriptionListPageAsync> =
        list(SubscriptionListParams.none(), requestOptions)

    fun cancelChangePlan(subscriptionId: String): CompletableFuture<Void?> =
        cancelChangePlan(subscriptionId, SubscriptionCancelChangePlanParams.none())

    /** @see cancelChangePlan */
    fun cancelChangePlan(
        subscriptionId: String,
        params: SubscriptionCancelChangePlanParams = SubscriptionCancelChangePlanParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        cancelChangePlan(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

    /** @see cancelChangePlan */
    fun cancelChangePlan(
        subscriptionId: String,
        params: SubscriptionCancelChangePlanParams = SubscriptionCancelChangePlanParams.none(),
    ): CompletableFuture<Void?> = cancelChangePlan(subscriptionId, params, RequestOptions.none())

    /** @see cancelChangePlan */
    fun cancelChangePlan(
        params: SubscriptionCancelChangePlanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see cancelChangePlan */
    fun cancelChangePlan(params: SubscriptionCancelChangePlanParams): CompletableFuture<Void?> =
        cancelChangePlan(params, RequestOptions.none())

    /** @see cancelChangePlan */
    fun cancelChangePlan(
        subscriptionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        cancelChangePlan(subscriptionId, SubscriptionCancelChangePlanParams.none(), requestOptions)

    fun changePlan(
        subscriptionId: String,
        params: SubscriptionChangePlanParams,
    ): CompletableFuture<SubscriptionChangePlanResponse> =
        changePlan(subscriptionId, params, RequestOptions.none())

    /** @see changePlan */
    fun changePlan(
        subscriptionId: String,
        params: SubscriptionChangePlanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionChangePlanResponse> =
        changePlan(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

    /** @see changePlan */
    fun changePlan(
        params: SubscriptionChangePlanParams
    ): CompletableFuture<SubscriptionChangePlanResponse> = changePlan(params, RequestOptions.none())

    /** @see changePlan */
    fun changePlan(
        params: SubscriptionChangePlanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionChangePlanResponse>

    fun charge(
        subscriptionId: String,
        params: SubscriptionChargeParams,
    ): CompletableFuture<SubscriptionChargeResponse> =
        charge(subscriptionId, params, RequestOptions.none())

    /** @see charge */
    fun charge(
        subscriptionId: String,
        params: SubscriptionChargeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionChargeResponse> =
        charge(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

    /** @see charge */
    fun charge(params: SubscriptionChargeParams): CompletableFuture<SubscriptionChargeResponse> =
        charge(params, RequestOptions.none())

    /** @see charge */
    fun charge(
        params: SubscriptionChargeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionChargeResponse>

    fun previewChangePlan(
        subscriptionId: String,
        params: SubscriptionPreviewChangePlanParams,
    ): CompletableFuture<SubscriptionPreviewChangePlanResponse> =
        previewChangePlan(subscriptionId, params, RequestOptions.none())

    /** @see previewChangePlan */
    fun previewChangePlan(
        subscriptionId: String,
        params: SubscriptionPreviewChangePlanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionPreviewChangePlanResponse> =
        previewChangePlan(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

    /** @see previewChangePlan */
    fun previewChangePlan(
        params: SubscriptionPreviewChangePlanParams
    ): CompletableFuture<SubscriptionPreviewChangePlanResponse> =
        previewChangePlan(params, RequestOptions.none())

    /** @see previewChangePlan */
    fun previewChangePlan(
        params: SubscriptionPreviewChangePlanParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionPreviewChangePlanResponse>

    fun retrieveCreditUsage(
        subscriptionId: String
    ): CompletableFuture<SubscriptionRetrieveCreditUsageResponse> =
        retrieveCreditUsage(subscriptionId, SubscriptionRetrieveCreditUsageParams.none())

    /** @see retrieveCreditUsage */
    fun retrieveCreditUsage(
        subscriptionId: String,
        params: SubscriptionRetrieveCreditUsageParams =
            SubscriptionRetrieveCreditUsageParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionRetrieveCreditUsageResponse> =
        retrieveCreditUsage(
            params.toBuilder().subscriptionId(subscriptionId).build(),
            requestOptions,
        )

    /** @see retrieveCreditUsage */
    fun retrieveCreditUsage(
        subscriptionId: String,
        params: SubscriptionRetrieveCreditUsageParams = SubscriptionRetrieveCreditUsageParams.none(),
    ): CompletableFuture<SubscriptionRetrieveCreditUsageResponse> =
        retrieveCreditUsage(subscriptionId, params, RequestOptions.none())

    /** @see retrieveCreditUsage */
    fun retrieveCreditUsage(
        params: SubscriptionRetrieveCreditUsageParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionRetrieveCreditUsageResponse>

    /** @see retrieveCreditUsage */
    fun retrieveCreditUsage(
        params: SubscriptionRetrieveCreditUsageParams
    ): CompletableFuture<SubscriptionRetrieveCreditUsageResponse> =
        retrieveCreditUsage(params, RequestOptions.none())

    /** @see retrieveCreditUsage */
    fun retrieveCreditUsage(
        subscriptionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SubscriptionRetrieveCreditUsageResponse> =
        retrieveCreditUsage(
            subscriptionId,
            SubscriptionRetrieveCreditUsageParams.none(),
            requestOptions,
        )

    /**
     * Prices the next cycle invoice of an invoice-led subscription. The invoice ID in the response
     * is not stored, so the response has no allowed actions and no editable fields.
     */
    fun retrieveUpcomingInvoice(subscriptionId: String): CompletableFuture<Invoice> =
        retrieveUpcomingInvoice(subscriptionId, SubscriptionRetrieveUpcomingInvoiceParams.none())

    /** @see retrieveUpcomingInvoice */
    fun retrieveUpcomingInvoice(
        subscriptionId: String,
        params: SubscriptionRetrieveUpcomingInvoiceParams =
            SubscriptionRetrieveUpcomingInvoiceParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice> =
        retrieveUpcomingInvoice(
            params.toBuilder().subscriptionId(subscriptionId).build(),
            requestOptions,
        )

    /** @see retrieveUpcomingInvoice */
    fun retrieveUpcomingInvoice(
        subscriptionId: String,
        params: SubscriptionRetrieveUpcomingInvoiceParams =
            SubscriptionRetrieveUpcomingInvoiceParams.none(),
    ): CompletableFuture<Invoice> =
        retrieveUpcomingInvoice(subscriptionId, params, RequestOptions.none())

    /** @see retrieveUpcomingInvoice */
    fun retrieveUpcomingInvoice(
        params: SubscriptionRetrieveUpcomingInvoiceParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Invoice>

    /** @see retrieveUpcomingInvoice */
    fun retrieveUpcomingInvoice(
        params: SubscriptionRetrieveUpcomingInvoiceParams
    ): CompletableFuture<Invoice> = retrieveUpcomingInvoice(params, RequestOptions.none())

    /** @see retrieveUpcomingInvoice */
    fun retrieveUpcomingInvoice(
        subscriptionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<Invoice> =
        retrieveUpcomingInvoice(
            subscriptionId,
            SubscriptionRetrieveUpcomingInvoiceParams.none(),
            requestOptions,
        )

    /**
     * Get detailed usage history for a subscription that includes usage-based billing (metered
     * components). This endpoint provides insights into customer usage patterns and billing
     * calculations over time.
     *
     * ## What You'll Get:
     * - **Billing periods**: Each item represents a billing cycle with start and end dates
     * - **Meter usage**: Detailed breakdown of usage for each meter configured on the subscription
     * - **Usage calculations**: Total units consumed, free threshold units, and chargeable units
     * - **Historical tracking**: Complete audit trail of usage-based charges
     *
     * ## Use Cases:
     * - **Customer support**: Investigate billing questions and usage discrepancies
     * - **Usage analytics**: Analyze customer consumption patterns over time
     * - **Billing transparency**: Provide customers with detailed usage breakdowns
     * - **Revenue optimization**: Identify usage trends to optimize pricing strategies
     *
     * ## Filtering Options:
     * - **Date range filtering**: Get usage history for specific time periods
     * - **Meter-specific filtering**: Focus on usage for a particular meter
     * - **Pagination**: Navigate through large usage histories efficiently
     *
     * ## Important Notes:
     * - Only returns data for subscriptions with usage-based (metered) components
     * - Usage history is organized by billing periods (subscription cycles)
     * - Free threshold units are calculated and displayed separately from chargeable units
     * - Historical data is preserved even if meter configurations change
     *
     * ## Example Query Patterns:
     * - Get last 3 months: `?start_date=2024-01-01T00:00:00Z&end_date=2024-03-31T23:59:59Z`
     * - Filter by meter: `?meter_id=mtr_api_requests`
     * - Paginate results: `?page_size=20&page_number=1`
     * - Recent usage: `?start_date=2024-03-01T00:00:00Z` (from March 1st to now)
     */
    fun retrieveUsageHistory(
        subscriptionId: String
    ): CompletableFuture<SubscriptionRetrieveUsageHistoryPageAsync> =
        retrieveUsageHistory(subscriptionId, SubscriptionRetrieveUsageHistoryParams.none())

    /** @see retrieveUsageHistory */
    fun retrieveUsageHistory(
        subscriptionId: String,
        params: SubscriptionRetrieveUsageHistoryParams =
            SubscriptionRetrieveUsageHistoryParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionRetrieveUsageHistoryPageAsync> =
        retrieveUsageHistory(
            params.toBuilder().subscriptionId(subscriptionId).build(),
            requestOptions,
        )

    /** @see retrieveUsageHistory */
    fun retrieveUsageHistory(
        subscriptionId: String,
        params: SubscriptionRetrieveUsageHistoryParams =
            SubscriptionRetrieveUsageHistoryParams.none(),
    ): CompletableFuture<SubscriptionRetrieveUsageHistoryPageAsync> =
        retrieveUsageHistory(subscriptionId, params, RequestOptions.none())

    /** @see retrieveUsageHistory */
    fun retrieveUsageHistory(
        params: SubscriptionRetrieveUsageHistoryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionRetrieveUsageHistoryPageAsync>

    /** @see retrieveUsageHistory */
    fun retrieveUsageHistory(
        params: SubscriptionRetrieveUsageHistoryParams
    ): CompletableFuture<SubscriptionRetrieveUsageHistoryPageAsync> =
        retrieveUsageHistory(params, RequestOptions.none())

    /** @see retrieveUsageHistory */
    fun retrieveUsageHistory(
        subscriptionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<SubscriptionRetrieveUsageHistoryPageAsync> =
        retrieveUsageHistory(
            subscriptionId,
            SubscriptionRetrieveUsageHistoryParams.none(),
            requestOptions,
        )

    /**
     * Creates an invoice-led subscription and a first invoice for the trial. A free trial gets a
     * paid $0 invoice. A paid trial gets an open invoice for the trial fee, and the subscription
     * starts when the customer pays it. The first invoice after the trial bills the full price at
     * `trial_ends_at`.
     */
    fun startTrial(
        params: SubscriptionStartTrialParams
    ): CompletableFuture<SubscriptionStartTrialResponse> = startTrial(params, RequestOptions.none())

    /** @see startTrial */
    fun startTrial(
        params: SubscriptionStartTrialParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionStartTrialResponse>

    /**
     * For an invoice-led subscription, billing charges the open invoices after the change, so the
     * response has no payment.
     */
    fun updatePaymentMethod(
        subscriptionId: String,
        params: SubscriptionUpdatePaymentMethodParams,
    ): CompletableFuture<SubscriptionUpdatePaymentMethodResponse> =
        updatePaymentMethod(subscriptionId, params, RequestOptions.none())

    /** @see updatePaymentMethod */
    fun updatePaymentMethod(
        subscriptionId: String,
        params: SubscriptionUpdatePaymentMethodParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionUpdatePaymentMethodResponse> =
        updatePaymentMethod(
            params.toBuilder().subscriptionId(subscriptionId).build(),
            requestOptions,
        )

    /** @see updatePaymentMethod */
    fun updatePaymentMethod(
        params: SubscriptionUpdatePaymentMethodParams
    ): CompletableFuture<SubscriptionUpdatePaymentMethodResponse> =
        updatePaymentMethod(params, RequestOptions.none())

    /** @see updatePaymentMethod */
    fun updatePaymentMethod(
        params: SubscriptionUpdatePaymentMethodParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SubscriptionUpdatePaymentMethodResponse>

    /**
     * A view of [SubscriptionServiceAsync] that provides access to raw HTTP responses for each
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
        ): SubscriptionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /subscriptions`, but is otherwise the same as
         * [SubscriptionServiceAsync.create].
         */
        @Deprecated("deprecated")
        fun create(
            params: SubscriptionCreateParams
        ): CompletableFuture<HttpResponseFor<SubscriptionCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        @Deprecated("deprecated")
        fun create(
            params: SubscriptionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /subscriptions/{subscription_id}`, but is otherwise
         * the same as [SubscriptionServiceAsync.retrieve].
         */
        fun retrieve(subscriptionId: String): CompletableFuture<HttpResponseFor<Subscription>> =
            retrieve(subscriptionId, SubscriptionRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            subscriptionId: String,
            params: SubscriptionRetrieveParams = SubscriptionRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Subscription>> =
            retrieve(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            subscriptionId: String,
            params: SubscriptionRetrieveParams = SubscriptionRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<Subscription>> =
            retrieve(subscriptionId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: SubscriptionRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Subscription>>

        /** @see retrieve */
        fun retrieve(
            params: SubscriptionRetrieveParams
        ): CompletableFuture<HttpResponseFor<Subscription>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            subscriptionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Subscription>> =
            retrieve(subscriptionId, SubscriptionRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /subscriptions/{subscription_id}`, but is
         * otherwise the same as [SubscriptionServiceAsync.update].
         */
        fun update(subscriptionId: String): CompletableFuture<HttpResponseFor<Subscription>> =
            update(subscriptionId, SubscriptionUpdateParams.none())

        /** @see update */
        fun update(
            subscriptionId: String,
            params: SubscriptionUpdateParams = SubscriptionUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Subscription>> =
            update(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

        /** @see update */
        fun update(
            subscriptionId: String,
            params: SubscriptionUpdateParams = SubscriptionUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<Subscription>> =
            update(subscriptionId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: SubscriptionUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Subscription>>

        /** @see update */
        fun update(
            params: SubscriptionUpdateParams
        ): CompletableFuture<HttpResponseFor<Subscription>> = update(params, RequestOptions.none())

        /** @see update */
        fun update(
            subscriptionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Subscription>> =
            update(subscriptionId, SubscriptionUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /subscriptions`, but is otherwise the same as
         * [SubscriptionServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<SubscriptionListPageAsync>> =
            list(SubscriptionListParams.none())

        /** @see list */
        fun list(
            params: SubscriptionListParams = SubscriptionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionListPageAsync>>

        /** @see list */
        fun list(
            params: SubscriptionListParams = SubscriptionListParams.none()
        ): CompletableFuture<HttpResponseFor<SubscriptionListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<SubscriptionListPageAsync>> =
            list(SubscriptionListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /subscriptions/{subscription_id}/change-plan/scheduled`, but is otherwise the same as
         * [SubscriptionServiceAsync.cancelChangePlan].
         */
        fun cancelChangePlan(subscriptionId: String): CompletableFuture<HttpResponse> =
            cancelChangePlan(subscriptionId, SubscriptionCancelChangePlanParams.none())

        /** @see cancelChangePlan */
        fun cancelChangePlan(
            subscriptionId: String,
            params: SubscriptionCancelChangePlanParams = SubscriptionCancelChangePlanParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            cancelChangePlan(
                params.toBuilder().subscriptionId(subscriptionId).build(),
                requestOptions,
            )

        /** @see cancelChangePlan */
        fun cancelChangePlan(
            subscriptionId: String,
            params: SubscriptionCancelChangePlanParams = SubscriptionCancelChangePlanParams.none(),
        ): CompletableFuture<HttpResponse> =
            cancelChangePlan(subscriptionId, params, RequestOptions.none())

        /** @see cancelChangePlan */
        fun cancelChangePlan(
            params: SubscriptionCancelChangePlanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see cancelChangePlan */
        fun cancelChangePlan(
            params: SubscriptionCancelChangePlanParams
        ): CompletableFuture<HttpResponse> = cancelChangePlan(params, RequestOptions.none())

        /** @see cancelChangePlan */
        fun cancelChangePlan(
            subscriptionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            cancelChangePlan(
                subscriptionId,
                SubscriptionCancelChangePlanParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post /subscriptions/{subscription_id}/change-plan`, but
         * is otherwise the same as [SubscriptionServiceAsync.changePlan].
         */
        fun changePlan(
            subscriptionId: String,
            params: SubscriptionChangePlanParams,
        ): CompletableFuture<HttpResponseFor<SubscriptionChangePlanResponse>> =
            changePlan(subscriptionId, params, RequestOptions.none())

        /** @see changePlan */
        fun changePlan(
            subscriptionId: String,
            params: SubscriptionChangePlanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionChangePlanResponse>> =
            changePlan(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

        /** @see changePlan */
        fun changePlan(
            params: SubscriptionChangePlanParams
        ): CompletableFuture<HttpResponseFor<SubscriptionChangePlanResponse>> =
            changePlan(params, RequestOptions.none())

        /** @see changePlan */
        fun changePlan(
            params: SubscriptionChangePlanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionChangePlanResponse>>

        /**
         * Returns a raw HTTP response for `post /subscriptions/{subscription_id}/charge`, but is
         * otherwise the same as [SubscriptionServiceAsync.charge].
         */
        fun charge(
            subscriptionId: String,
            params: SubscriptionChargeParams,
        ): CompletableFuture<HttpResponseFor<SubscriptionChargeResponse>> =
            charge(subscriptionId, params, RequestOptions.none())

        /** @see charge */
        fun charge(
            subscriptionId: String,
            params: SubscriptionChargeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionChargeResponse>> =
            charge(params.toBuilder().subscriptionId(subscriptionId).build(), requestOptions)

        /** @see charge */
        fun charge(
            params: SubscriptionChargeParams
        ): CompletableFuture<HttpResponseFor<SubscriptionChargeResponse>> =
            charge(params, RequestOptions.none())

        /** @see charge */
        fun charge(
            params: SubscriptionChargeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionChargeResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /subscriptions/{subscription_id}/change-plan/preview`, but is otherwise the same as
         * [SubscriptionServiceAsync.previewChangePlan].
         */
        fun previewChangePlan(
            subscriptionId: String,
            params: SubscriptionPreviewChangePlanParams,
        ): CompletableFuture<HttpResponseFor<SubscriptionPreviewChangePlanResponse>> =
            previewChangePlan(subscriptionId, params, RequestOptions.none())

        /** @see previewChangePlan */
        fun previewChangePlan(
            subscriptionId: String,
            params: SubscriptionPreviewChangePlanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionPreviewChangePlanResponse>> =
            previewChangePlan(
                params.toBuilder().subscriptionId(subscriptionId).build(),
                requestOptions,
            )

        /** @see previewChangePlan */
        fun previewChangePlan(
            params: SubscriptionPreviewChangePlanParams
        ): CompletableFuture<HttpResponseFor<SubscriptionPreviewChangePlanResponse>> =
            previewChangePlan(params, RequestOptions.none())

        /** @see previewChangePlan */
        fun previewChangePlan(
            params: SubscriptionPreviewChangePlanParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionPreviewChangePlanResponse>>

        /**
         * Returns a raw HTTP response for `get /subscriptions/{subscription_id}/credit-usage`, but
         * is otherwise the same as [SubscriptionServiceAsync.retrieveCreditUsage].
         */
        fun retrieveCreditUsage(
            subscriptionId: String
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveCreditUsageResponse>> =
            retrieveCreditUsage(subscriptionId, SubscriptionRetrieveCreditUsageParams.none())

        /** @see retrieveCreditUsage */
        fun retrieveCreditUsage(
            subscriptionId: String,
            params: SubscriptionRetrieveCreditUsageParams =
                SubscriptionRetrieveCreditUsageParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveCreditUsageResponse>> =
            retrieveCreditUsage(
                params.toBuilder().subscriptionId(subscriptionId).build(),
                requestOptions,
            )

        /** @see retrieveCreditUsage */
        fun retrieveCreditUsage(
            subscriptionId: String,
            params: SubscriptionRetrieveCreditUsageParams =
                SubscriptionRetrieveCreditUsageParams.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveCreditUsageResponse>> =
            retrieveCreditUsage(subscriptionId, params, RequestOptions.none())

        /** @see retrieveCreditUsage */
        fun retrieveCreditUsage(
            params: SubscriptionRetrieveCreditUsageParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveCreditUsageResponse>>

        /** @see retrieveCreditUsage */
        fun retrieveCreditUsage(
            params: SubscriptionRetrieveCreditUsageParams
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveCreditUsageResponse>> =
            retrieveCreditUsage(params, RequestOptions.none())

        /** @see retrieveCreditUsage */
        fun retrieveCreditUsage(
            subscriptionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveCreditUsageResponse>> =
            retrieveCreditUsage(
                subscriptionId,
                SubscriptionRetrieveCreditUsageParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `get /subscriptions/{subscription_id}/upcoming-invoice`,
         * but is otherwise the same as [SubscriptionServiceAsync.retrieveUpcomingInvoice].
         */
        fun retrieveUpcomingInvoice(
            subscriptionId: String
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            retrieveUpcomingInvoice(
                subscriptionId,
                SubscriptionRetrieveUpcomingInvoiceParams.none(),
            )

        /** @see retrieveUpcomingInvoice */
        fun retrieveUpcomingInvoice(
            subscriptionId: String,
            params: SubscriptionRetrieveUpcomingInvoiceParams =
                SubscriptionRetrieveUpcomingInvoiceParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            retrieveUpcomingInvoice(
                params.toBuilder().subscriptionId(subscriptionId).build(),
                requestOptions,
            )

        /** @see retrieveUpcomingInvoice */
        fun retrieveUpcomingInvoice(
            subscriptionId: String,
            params: SubscriptionRetrieveUpcomingInvoiceParams =
                SubscriptionRetrieveUpcomingInvoiceParams.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            retrieveUpcomingInvoice(subscriptionId, params, RequestOptions.none())

        /** @see retrieveUpcomingInvoice */
        fun retrieveUpcomingInvoice(
            params: SubscriptionRetrieveUpcomingInvoiceParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<Invoice>>

        /** @see retrieveUpcomingInvoice */
        fun retrieveUpcomingInvoice(
            params: SubscriptionRetrieveUpcomingInvoiceParams
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            retrieveUpcomingInvoice(params, RequestOptions.none())

        /** @see retrieveUpcomingInvoice */
        fun retrieveUpcomingInvoice(
            subscriptionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Invoice>> =
            retrieveUpcomingInvoice(
                subscriptionId,
                SubscriptionRetrieveUpcomingInvoiceParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `get /subscriptions/{subscription_id}/usage-history`, but
         * is otherwise the same as [SubscriptionServiceAsync.retrieveUsageHistory].
         */
        fun retrieveUsageHistory(
            subscriptionId: String
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveUsageHistoryPageAsync>> =
            retrieveUsageHistory(subscriptionId, SubscriptionRetrieveUsageHistoryParams.none())

        /** @see retrieveUsageHistory */
        fun retrieveUsageHistory(
            subscriptionId: String,
            params: SubscriptionRetrieveUsageHistoryParams =
                SubscriptionRetrieveUsageHistoryParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveUsageHistoryPageAsync>> =
            retrieveUsageHistory(
                params.toBuilder().subscriptionId(subscriptionId).build(),
                requestOptions,
            )

        /** @see retrieveUsageHistory */
        fun retrieveUsageHistory(
            subscriptionId: String,
            params: SubscriptionRetrieveUsageHistoryParams =
                SubscriptionRetrieveUsageHistoryParams.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveUsageHistoryPageAsync>> =
            retrieveUsageHistory(subscriptionId, params, RequestOptions.none())

        /** @see retrieveUsageHistory */
        fun retrieveUsageHistory(
            params: SubscriptionRetrieveUsageHistoryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveUsageHistoryPageAsync>>

        /** @see retrieveUsageHistory */
        fun retrieveUsageHistory(
            params: SubscriptionRetrieveUsageHistoryParams
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveUsageHistoryPageAsync>> =
            retrieveUsageHistory(params, RequestOptions.none())

        /** @see retrieveUsageHistory */
        fun retrieveUsageHistory(
            subscriptionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SubscriptionRetrieveUsageHistoryPageAsync>> =
            retrieveUsageHistory(
                subscriptionId,
                SubscriptionRetrieveUsageHistoryParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `post /billing/subscriptions`, but is otherwise the same
         * as [SubscriptionServiceAsync.startTrial].
         */
        fun startTrial(
            params: SubscriptionStartTrialParams
        ): CompletableFuture<HttpResponseFor<SubscriptionStartTrialResponse>> =
            startTrial(params, RequestOptions.none())

        /** @see startTrial */
        fun startTrial(
            params: SubscriptionStartTrialParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionStartTrialResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /subscriptions/{subscription_id}/update-payment-method`, but is otherwise the same as
         * [SubscriptionServiceAsync.updatePaymentMethod].
         */
        fun updatePaymentMethod(
            subscriptionId: String,
            params: SubscriptionUpdatePaymentMethodParams,
        ): CompletableFuture<HttpResponseFor<SubscriptionUpdatePaymentMethodResponse>> =
            updatePaymentMethod(subscriptionId, params, RequestOptions.none())

        /** @see updatePaymentMethod */
        fun updatePaymentMethod(
            subscriptionId: String,
            params: SubscriptionUpdatePaymentMethodParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionUpdatePaymentMethodResponse>> =
            updatePaymentMethod(
                params.toBuilder().subscriptionId(subscriptionId).build(),
                requestOptions,
            )

        /** @see updatePaymentMethod */
        fun updatePaymentMethod(
            params: SubscriptionUpdatePaymentMethodParams
        ): CompletableFuture<HttpResponseFor<SubscriptionUpdatePaymentMethodResponse>> =
            updatePaymentMethod(params, RequestOptions.none())

        /** @see updatePaymentMethod */
        fun updatePaymentMethod(
            params: SubscriptionUpdatePaymentMethodParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SubscriptionUpdatePaymentMethodResponse>>
    }
}
