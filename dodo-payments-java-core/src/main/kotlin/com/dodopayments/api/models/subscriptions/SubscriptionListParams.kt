// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.subscriptions

import com.dodopayments.api.core.Enum
import com.dodopayments.api.core.JsonField
import com.dodopayments.api.core.Params
import com.dodopayments.api.core.http.Headers
import com.dodopayments.api.core.http.QueryParams
import com.dodopayments.api.core.toImmutable
import com.dodopayments.api.errors.DodoPaymentsInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class SubscriptionListParams
private constructor(
    private val billingCountry: List<BillingCountry>?,
    private val brandId: String?,
    private val cancelAtNextBillingDate: Boolean?,
    private val createdAtGte: OffsetDateTime?,
    private val createdAtLte: OffsetDateTime?,
    private val currency: Currency?,
    private val customerId: String?,
    private val locale: String?,
    private val nextBillingDateGte: OffsetDateTime?,
    private val nextBillingDateLte: OffsetDateTime?,
    private val pageNumber: Int?,
    private val pageSize: Int?,
    private val paymentFrequencyInterval: List<PaymentFrequencyInterval>?,
    private val productId: String?,
    private val q: String?,
    private val recurringPreTaxAmountGte: Long?,
    private val recurringPreTaxAmountLte: Long?,
    private val sortBy: SortBy?,
    private val sortOrder: SortOrder?,
    private val status: Status?,
    private val statuses: List<Status>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Filter by the billing country. Each subscription in the list has one of these countries. */
    fun billingCountry(): Optional<List<BillingCountry>> = Optional.ofNullable(billingCountry)

    /** filter by Brand id */
    fun brandId(): Optional<String> = Optional.ofNullable(brandId)

    /** Filter by cancel_at_next_billing_date (subscriptions scheduled for cancellation) */
    fun cancelAtNextBillingDate(): Optional<Boolean> = Optional.ofNullable(cancelAtNextBillingDate)

    /** Get events after this created time */
    fun createdAtGte(): Optional<OffsetDateTime> = Optional.ofNullable(createdAtGte)

    /** Get events created before this time */
    fun createdAtLte(): Optional<OffsetDateTime> = Optional.ofNullable(createdAtLte)

    /** Filter by currency */
    fun currency(): Optional<Currency> = Optional.ofNullable(currency)

    /** Filter by customer id */
    fun customerId(): Optional<String> = Optional.ofNullable(customerId)

    /**
     * Shows the translated name, description and unit of the catalog entities in this locale. The
     * value must be a code from `GET /locales`, for example `fr`. A field with no translation, an
     * unknown code, or no code shows the base text.
     *
     * Do not send a text from a localized response back in a create or update request. The base
     * text then changes to the translated text.
     */
    fun locale(): Optional<String> = Optional.ofNullable(locale)

    /** Get the subscriptions with a next billing date at or after this time */
    fun nextBillingDateGte(): Optional<OffsetDateTime> = Optional.ofNullable(nextBillingDateGte)

    /** Get the subscriptions with a next billing date at or before this time */
    fun nextBillingDateLte(): Optional<OffsetDateTime> = Optional.ofNullable(nextBillingDateLte)

    /** Page number default is 0 */
    fun pageNumber(): Optional<Int> = Optional.ofNullable(pageNumber)

    /** Page size default is 10 max is 100 */
    fun pageSize(): Optional<Int> = Optional.ofNullable(pageSize)

    /**
     * Filter by the payment interval, for example `Month` or `Year`. Each subscription in the list
     * has one of these intervals.
     */
    fun paymentFrequencyInterval(): Optional<List<PaymentFrequencyInterval>> =
        Optional.ofNullable(paymentFrequencyInterval)

    /** Filter by product id */
    fun productId(): Optional<String> = Optional.ofNullable(productId)

    /**
     * Find the subscriptions that contain this text in the subscription id, the metadata, or the
     * id, name or email of the customer. The text has 3 to 100 characters.
     */
    fun q(): Optional<String> = Optional.ofNullable(q)

    /**
     * Get the subscriptions with a `recurring_pre_tax_amount` that is equal to or more than this
     * value, in the smallest unit of the subscription currency.
     */
    fun recurringPreTaxAmountGte(): Optional<Long> = Optional.ofNullable(recurringPreTaxAmountGte)

    /**
     * Get the subscriptions with a `recurring_pre_tax_amount` that is equal to or less than this
     * value, in the smallest unit of the subscription currency.
     */
    fun recurringPreTaxAmountLte(): Optional<Long> = Optional.ofNullable(recurringPreTaxAmountLte)

    /**
     * The field that sets the order of the list. The default is `created_at`. `amount` compares
     * `recurring_pre_tax_amount`, and it needs a `currency` filter. Subscriptions with the same
     * value are in `created_at` order, then in `subscription_id` order. These orders also follow
     * `sort_order`.
     */
    fun sortBy(): Optional<SortBy> = Optional.ofNullable(sortBy)

    /** The direction of the sort. The default is `desc`. */
    fun sortOrder(): Optional<SortOrder> = Optional.ofNullable(sortOrder)

    /** Filter by status */
    fun status(): Optional<Status> = Optional.ofNullable(status)

    /**
     * Filter by more than one status. Each subscription in the list has one of these statuses. With
     * `status`, each subscription must also have that status.
     */
    fun statuses(): Optional<List<Status>> = Optional.ofNullable(statuses)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): SubscriptionListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [SubscriptionListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SubscriptionListParams]. */
    class Builder internal constructor() {

        private var billingCountry: MutableList<BillingCountry>? = null
        private var brandId: String? = null
        private var cancelAtNextBillingDate: Boolean? = null
        private var createdAtGte: OffsetDateTime? = null
        private var createdAtLte: OffsetDateTime? = null
        private var currency: Currency? = null
        private var customerId: String? = null
        private var locale: String? = null
        private var nextBillingDateGte: OffsetDateTime? = null
        private var nextBillingDateLte: OffsetDateTime? = null
        private var pageNumber: Int? = null
        private var pageSize: Int? = null
        private var paymentFrequencyInterval: MutableList<PaymentFrequencyInterval>? = null
        private var productId: String? = null
        private var q: String? = null
        private var recurringPreTaxAmountGte: Long? = null
        private var recurringPreTaxAmountLte: Long? = null
        private var sortBy: SortBy? = null
        private var sortOrder: SortOrder? = null
        private var status: Status? = null
        private var statuses: MutableList<Status>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(subscriptionListParams: SubscriptionListParams) = apply {
            billingCountry = subscriptionListParams.billingCountry?.toMutableList()
            brandId = subscriptionListParams.brandId
            cancelAtNextBillingDate = subscriptionListParams.cancelAtNextBillingDate
            createdAtGte = subscriptionListParams.createdAtGte
            createdAtLte = subscriptionListParams.createdAtLte
            currency = subscriptionListParams.currency
            customerId = subscriptionListParams.customerId
            locale = subscriptionListParams.locale
            nextBillingDateGte = subscriptionListParams.nextBillingDateGte
            nextBillingDateLte = subscriptionListParams.nextBillingDateLte
            pageNumber = subscriptionListParams.pageNumber
            pageSize = subscriptionListParams.pageSize
            paymentFrequencyInterval =
                subscriptionListParams.paymentFrequencyInterval?.toMutableList()
            productId = subscriptionListParams.productId
            q = subscriptionListParams.q
            recurringPreTaxAmountGte = subscriptionListParams.recurringPreTaxAmountGte
            recurringPreTaxAmountLte = subscriptionListParams.recurringPreTaxAmountLte
            sortBy = subscriptionListParams.sortBy
            sortOrder = subscriptionListParams.sortOrder
            status = subscriptionListParams.status
            statuses = subscriptionListParams.statuses?.toMutableList()
            additionalHeaders = subscriptionListParams.additionalHeaders.toBuilder()
            additionalQueryParams = subscriptionListParams.additionalQueryParams.toBuilder()
        }

        /**
         * Filter by the billing country. Each subscription in the list has one of these countries.
         */
        fun billingCountry(billingCountry: List<BillingCountry>?) = apply {
            this.billingCountry = billingCountry?.toMutableList()
        }

        /** Alias for calling [Builder.billingCountry] with `billingCountry.orElse(null)`. */
        fun billingCountry(billingCountry: Optional<List<BillingCountry>>) =
            billingCountry(billingCountry.getOrNull())

        /**
         * Adds a single [BillingCountry] to [Builder.billingCountry].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBillingCountry(billingCountry: BillingCountry) = apply {
            this.billingCountry =
                (this.billingCountry ?: mutableListOf()).apply { add(billingCountry) }
        }

        /** filter by Brand id */
        fun brandId(brandId: String?) = apply { this.brandId = brandId }

        /** Alias for calling [Builder.brandId] with `brandId.orElse(null)`. */
        fun brandId(brandId: Optional<String>) = brandId(brandId.getOrNull())

        /** Filter by cancel_at_next_billing_date (subscriptions scheduled for cancellation) */
        fun cancelAtNextBillingDate(cancelAtNextBillingDate: Boolean?) = apply {
            this.cancelAtNextBillingDate = cancelAtNextBillingDate
        }

        /**
         * Alias for [Builder.cancelAtNextBillingDate].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun cancelAtNextBillingDate(cancelAtNextBillingDate: Boolean) =
            cancelAtNextBillingDate(cancelAtNextBillingDate as Boolean?)

        /**
         * Alias for calling [Builder.cancelAtNextBillingDate] with
         * `cancelAtNextBillingDate.orElse(null)`.
         */
        fun cancelAtNextBillingDate(cancelAtNextBillingDate: Optional<Boolean>) =
            cancelAtNextBillingDate(cancelAtNextBillingDate.getOrNull())

        /** Get events after this created time */
        fun createdAtGte(createdAtGte: OffsetDateTime?) = apply { this.createdAtGte = createdAtGte }

        /** Alias for calling [Builder.createdAtGte] with `createdAtGte.orElse(null)`. */
        fun createdAtGte(createdAtGte: Optional<OffsetDateTime>) =
            createdAtGte(createdAtGte.getOrNull())

        /** Get events created before this time */
        fun createdAtLte(createdAtLte: OffsetDateTime?) = apply { this.createdAtLte = createdAtLte }

        /** Alias for calling [Builder.createdAtLte] with `createdAtLte.orElse(null)`. */
        fun createdAtLte(createdAtLte: Optional<OffsetDateTime>) =
            createdAtLte(createdAtLte.getOrNull())

        /** Filter by currency */
        fun currency(currency: Currency?) = apply { this.currency = currency }

        /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
        fun currency(currency: Optional<Currency>) = currency(currency.getOrNull())

        /** Filter by customer id */
        fun customerId(customerId: String?) = apply { this.customerId = customerId }

        /** Alias for calling [Builder.customerId] with `customerId.orElse(null)`. */
        fun customerId(customerId: Optional<String>) = customerId(customerId.getOrNull())

        /**
         * Shows the translated name, description and unit of the catalog entities in this locale.
         * The value must be a code from `GET /locales`, for example `fr`. A field with no
         * translation, an unknown code, or no code shows the base text.
         *
         * Do not send a text from a localized response back in a create or update request. The base
         * text then changes to the translated text.
         */
        fun locale(locale: String?) = apply { this.locale = locale }

        /** Alias for calling [Builder.locale] with `locale.orElse(null)`. */
        fun locale(locale: Optional<String>) = locale(locale.getOrNull())

        /** Get the subscriptions with a next billing date at or after this time */
        fun nextBillingDateGte(nextBillingDateGte: OffsetDateTime?) = apply {
            this.nextBillingDateGte = nextBillingDateGte
        }

        /**
         * Alias for calling [Builder.nextBillingDateGte] with `nextBillingDateGte.orElse(null)`.
         */
        fun nextBillingDateGte(nextBillingDateGte: Optional<OffsetDateTime>) =
            nextBillingDateGte(nextBillingDateGte.getOrNull())

        /** Get the subscriptions with a next billing date at or before this time */
        fun nextBillingDateLte(nextBillingDateLte: OffsetDateTime?) = apply {
            this.nextBillingDateLte = nextBillingDateLte
        }

        /**
         * Alias for calling [Builder.nextBillingDateLte] with `nextBillingDateLte.orElse(null)`.
         */
        fun nextBillingDateLte(nextBillingDateLte: Optional<OffsetDateTime>) =
            nextBillingDateLte(nextBillingDateLte.getOrNull())

        /** Page number default is 0 */
        fun pageNumber(pageNumber: Int?) = apply { this.pageNumber = pageNumber }

        /**
         * Alias for [Builder.pageNumber].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageNumber(pageNumber: Int) = pageNumber(pageNumber as Int?)

        /** Alias for calling [Builder.pageNumber] with `pageNumber.orElse(null)`. */
        fun pageNumber(pageNumber: Optional<Int>) = pageNumber(pageNumber.getOrNull())

        /** Page size default is 10 max is 100 */
        fun pageSize(pageSize: Int?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Int) = pageSize(pageSize as Int?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Int>) = pageSize(pageSize.getOrNull())

        /**
         * Filter by the payment interval, for example `Month` or `Year`. Each subscription in the
         * list has one of these intervals.
         */
        fun paymentFrequencyInterval(paymentFrequencyInterval: List<PaymentFrequencyInterval>?) =
            apply {
                this.paymentFrequencyInterval = paymentFrequencyInterval?.toMutableList()
            }

        /**
         * Alias for calling [Builder.paymentFrequencyInterval] with
         * `paymentFrequencyInterval.orElse(null)`.
         */
        fun paymentFrequencyInterval(
            paymentFrequencyInterval: Optional<List<PaymentFrequencyInterval>>
        ) = paymentFrequencyInterval(paymentFrequencyInterval.getOrNull())

        /**
         * Adds a single [PaymentFrequencyInterval] to [Builder.paymentFrequencyInterval].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addPaymentFrequencyInterval(paymentFrequencyInterval: PaymentFrequencyInterval) =
            apply {
                this.paymentFrequencyInterval =
                    (this.paymentFrequencyInterval ?: mutableListOf()).apply {
                        add(paymentFrequencyInterval)
                    }
            }

        /** Filter by product id */
        fun productId(productId: String?) = apply { this.productId = productId }

        /** Alias for calling [Builder.productId] with `productId.orElse(null)`. */
        fun productId(productId: Optional<String>) = productId(productId.getOrNull())

        /**
         * Find the subscriptions that contain this text in the subscription id, the metadata, or
         * the id, name or email of the customer. The text has 3 to 100 characters.
         */
        fun q(q: String?) = apply { this.q = q }

        /** Alias for calling [Builder.q] with `q.orElse(null)`. */
        fun q(q: Optional<String>) = q(q.getOrNull())

        /**
         * Get the subscriptions with a `recurring_pre_tax_amount` that is equal to or more than
         * this value, in the smallest unit of the subscription currency.
         */
        fun recurringPreTaxAmountGte(recurringPreTaxAmountGte: Long?) = apply {
            this.recurringPreTaxAmountGte = recurringPreTaxAmountGte
        }

        /**
         * Alias for [Builder.recurringPreTaxAmountGte].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun recurringPreTaxAmountGte(recurringPreTaxAmountGte: Long) =
            recurringPreTaxAmountGte(recurringPreTaxAmountGte as Long?)

        /**
         * Alias for calling [Builder.recurringPreTaxAmountGte] with
         * `recurringPreTaxAmountGte.orElse(null)`.
         */
        fun recurringPreTaxAmountGte(recurringPreTaxAmountGte: Optional<Long>) =
            recurringPreTaxAmountGte(recurringPreTaxAmountGte.getOrNull())

        /**
         * Get the subscriptions with a `recurring_pre_tax_amount` that is equal to or less than
         * this value, in the smallest unit of the subscription currency.
         */
        fun recurringPreTaxAmountLte(recurringPreTaxAmountLte: Long?) = apply {
            this.recurringPreTaxAmountLte = recurringPreTaxAmountLte
        }

        /**
         * Alias for [Builder.recurringPreTaxAmountLte].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun recurringPreTaxAmountLte(recurringPreTaxAmountLte: Long) =
            recurringPreTaxAmountLte(recurringPreTaxAmountLte as Long?)

        /**
         * Alias for calling [Builder.recurringPreTaxAmountLte] with
         * `recurringPreTaxAmountLte.orElse(null)`.
         */
        fun recurringPreTaxAmountLte(recurringPreTaxAmountLte: Optional<Long>) =
            recurringPreTaxAmountLte(recurringPreTaxAmountLte.getOrNull())

        /**
         * The field that sets the order of the list. The default is `created_at`. `amount` compares
         * `recurring_pre_tax_amount`, and it needs a `currency` filter. Subscriptions with the same
         * value are in `created_at` order, then in `subscription_id` order. These orders also
         * follow `sort_order`.
         */
        fun sortBy(sortBy: SortBy?) = apply { this.sortBy = sortBy }

        /** Alias for calling [Builder.sortBy] with `sortBy.orElse(null)`. */
        fun sortBy(sortBy: Optional<SortBy>) = sortBy(sortBy.getOrNull())

        /** The direction of the sort. The default is `desc`. */
        fun sortOrder(sortOrder: SortOrder?) = apply { this.sortOrder = sortOrder }

        /** Alias for calling [Builder.sortOrder] with `sortOrder.orElse(null)`. */
        fun sortOrder(sortOrder: Optional<SortOrder>) = sortOrder(sortOrder.getOrNull())

        /** Filter by status */
        fun status(status: Status?) = apply { this.status = status }

        /** Alias for calling [Builder.status] with `status.orElse(null)`. */
        fun status(status: Optional<Status>) = status(status.getOrNull())

        /**
         * Filter by more than one status. Each subscription in the list has one of these statuses.
         * With `status`, each subscription must also have that status.
         */
        fun statuses(statuses: List<Status>?) = apply { this.statuses = statuses?.toMutableList() }

        /** Alias for calling [Builder.statuses] with `statuses.orElse(null)`. */
        fun statuses(statuses: Optional<List<Status>>) = statuses(statuses.getOrNull())

        /**
         * Adds a single [Status] to [statuses].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addStatus(status: Status) = apply {
            statuses = (statuses ?: mutableListOf()).apply { add(status) }
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [SubscriptionListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SubscriptionListParams =
            SubscriptionListParams(
                billingCountry?.toImmutable(),
                brandId,
                cancelAtNextBillingDate,
                createdAtGte,
                createdAtLte,
                currency,
                customerId,
                locale,
                nextBillingDateGte,
                nextBillingDateLte,
                pageNumber,
                pageSize,
                paymentFrequencyInterval?.toImmutable(),
                productId,
                q,
                recurringPreTaxAmountGte,
                recurringPreTaxAmountLte,
                sortBy,
                sortOrder,
                status,
                statuses?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                billingCountry?.forEach { put("billing_country", it.toString()) }
                brandId?.let { put("brand_id", it) }
                cancelAtNextBillingDate?.let { put("cancel_at_next_billing_date", it.toString()) }
                createdAtGte?.let {
                    put("created_at_gte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                createdAtLte?.let {
                    put("created_at_lte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                currency?.let { put("currency", it.toString()) }
                customerId?.let { put("customer_id", it) }
                locale?.let { put("locale", it) }
                nextBillingDateGte?.let {
                    put("next_billing_date_gte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                nextBillingDateLte?.let {
                    put("next_billing_date_lte", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                pageNumber?.let { put("page_number", it.toString()) }
                pageSize?.let { put("page_size", it.toString()) }
                paymentFrequencyInterval?.forEach {
                    put("payment_frequency_interval", it.toString())
                }
                productId?.let { put("product_id", it) }
                q?.let { put("q", it) }
                recurringPreTaxAmountGte?.let { put("recurring_pre_tax_amount_gte", it.toString()) }
                recurringPreTaxAmountLte?.let { put("recurring_pre_tax_amount_lte", it.toString()) }
                sortBy?.let { put("sort_by", it.toString()) }
                sortOrder?.let { put("sort_order", it.toString()) }
                status?.let { put("status", it.toString()) }
                statuses?.forEach { put("statuses", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /** ISO country code alpha2 variant */
    class BillingCountry @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val AF = of("AF")

            @JvmField val AX = of("AX")

            @JvmField val AL = of("AL")

            @JvmField val DZ = of("DZ")

            @JvmField val AS = of("AS")

            @JvmField val AD = of("AD")

            @JvmField val AO = of("AO")

            @JvmField val AI = of("AI")

            @JvmField val AQ = of("AQ")

            @JvmField val AG = of("AG")

            @JvmField val AR = of("AR")

            @JvmField val AM = of("AM")

            @JvmField val AW = of("AW")

            @JvmField val AU = of("AU")

            @JvmField val AT = of("AT")

            @JvmField val AZ = of("AZ")

            @JvmField val BS = of("BS")

            @JvmField val BH = of("BH")

            @JvmField val BD = of("BD")

            @JvmField val BB = of("BB")

            @JvmField val BY = of("BY")

            @JvmField val BE = of("BE")

            @JvmField val BZ = of("BZ")

            @JvmField val BJ = of("BJ")

            @JvmField val BM = of("BM")

            @JvmField val BT = of("BT")

            @JvmField val BO = of("BO")

            @JvmField val BQ = of("BQ")

            @JvmField val BA = of("BA")

            @JvmField val BW = of("BW")

            @JvmField val BV = of("BV")

            @JvmField val BR = of("BR")

            @JvmField val IO = of("IO")

            @JvmField val BN = of("BN")

            @JvmField val BG = of("BG")

            @JvmField val BF = of("BF")

            @JvmField val BI = of("BI")

            @JvmField val KH = of("KH")

            @JvmField val CM = of("CM")

            @JvmField val CA = of("CA")

            @JvmField val CV = of("CV")

            @JvmField val KY = of("KY")

            @JvmField val CF = of("CF")

            @JvmField val TD = of("TD")

            @JvmField val CL = of("CL")

            @JvmField val CN = of("CN")

            @JvmField val CX = of("CX")

            @JvmField val CC = of("CC")

            @JvmField val CO = of("CO")

            @JvmField val KM = of("KM")

            @JvmField val CG = of("CG")

            @JvmField val CD = of("CD")

            @JvmField val CK = of("CK")

            @JvmField val CR = of("CR")

            @JvmField val CI = of("CI")

            @JvmField val HR = of("HR")

            @JvmField val CU = of("CU")

            @JvmField val CW = of("CW")

            @JvmField val CY = of("CY")

            @JvmField val CZ = of("CZ")

            @JvmField val DK = of("DK")

            @JvmField val DJ = of("DJ")

            @JvmField val DM = of("DM")

            @JvmField val DO = of("DO")

            @JvmField val EC = of("EC")

            @JvmField val EG = of("EG")

            @JvmField val SV = of("SV")

            @JvmField val GQ = of("GQ")

            @JvmField val ER = of("ER")

            @JvmField val EE = of("EE")

            @JvmField val ET = of("ET")

            @JvmField val FK = of("FK")

            @JvmField val FO = of("FO")

            @JvmField val FJ = of("FJ")

            @JvmField val FI = of("FI")

            @JvmField val FR = of("FR")

            @JvmField val GF = of("GF")

            @JvmField val PF = of("PF")

            @JvmField val TF = of("TF")

            @JvmField val GA = of("GA")

            @JvmField val GM = of("GM")

            @JvmField val GE = of("GE")

            @JvmField val DE = of("DE")

            @JvmField val GH = of("GH")

            @JvmField val GI = of("GI")

            @JvmField val GR = of("GR")

            @JvmField val GL = of("GL")

            @JvmField val GD = of("GD")

            @JvmField val GP = of("GP")

            @JvmField val GU = of("GU")

            @JvmField val GT = of("GT")

            @JvmField val GG = of("GG")

            @JvmField val GN = of("GN")

            @JvmField val GW = of("GW")

            @JvmField val GY = of("GY")

            @JvmField val HT = of("HT")

            @JvmField val HM = of("HM")

            @JvmField val VA = of("VA")

            @JvmField val HN = of("HN")

            @JvmField val HK = of("HK")

            @JvmField val HU = of("HU")

            @JvmField val IS = of("IS")

            @JvmField val IN = of("IN")

            @JvmField val ID = of("ID")

            @JvmField val IR = of("IR")

            @JvmField val IQ = of("IQ")

            @JvmField val IE = of("IE")

            @JvmField val IM = of("IM")

            @JvmField val IL = of("IL")

            @JvmField val IT = of("IT")

            @JvmField val JM = of("JM")

            @JvmField val JP = of("JP")

            @JvmField val JE = of("JE")

            @JvmField val JO = of("JO")

            @JvmField val KZ = of("KZ")

            @JvmField val KE = of("KE")

            @JvmField val KI = of("KI")

            @JvmField val KP = of("KP")

            @JvmField val KR = of("KR")

            @JvmField val KW = of("KW")

            @JvmField val KG = of("KG")

            @JvmField val LA = of("LA")

            @JvmField val LV = of("LV")

            @JvmField val LB = of("LB")

            @JvmField val LS = of("LS")

            @JvmField val LR = of("LR")

            @JvmField val LY = of("LY")

            @JvmField val LI = of("LI")

            @JvmField val LT = of("LT")

            @JvmField val LU = of("LU")

            @JvmField val MO = of("MO")

            @JvmField val MK = of("MK")

            @JvmField val MG = of("MG")

            @JvmField val MW = of("MW")

            @JvmField val MY = of("MY")

            @JvmField val MV = of("MV")

            @JvmField val ML = of("ML")

            @JvmField val MT = of("MT")

            @JvmField val MH = of("MH")

            @JvmField val MQ = of("MQ")

            @JvmField val MR = of("MR")

            @JvmField val MU = of("MU")

            @JvmField val YT = of("YT")

            @JvmField val MX = of("MX")

            @JvmField val FM = of("FM")

            @JvmField val MD = of("MD")

            @JvmField val MC = of("MC")

            @JvmField val MN = of("MN")

            @JvmField val ME = of("ME")

            @JvmField val MS = of("MS")

            @JvmField val MA = of("MA")

            @JvmField val MZ = of("MZ")

            @JvmField val MM = of("MM")

            @JvmField val NA = of("NA")

            @JvmField val NR = of("NR")

            @JvmField val NP = of("NP")

            @JvmField val NL = of("NL")

            @JvmField val NC = of("NC")

            @JvmField val NZ = of("NZ")

            @JvmField val NI = of("NI")

            @JvmField val NE = of("NE")

            @JvmField val NG = of("NG")

            @JvmField val NU = of("NU")

            @JvmField val NF = of("NF")

            @JvmField val MP = of("MP")

            @JvmField val NO = of("NO")

            @JvmField val OM = of("OM")

            @JvmField val PK = of("PK")

            @JvmField val PW = of("PW")

            @JvmField val PS = of("PS")

            @JvmField val PA = of("PA")

            @JvmField val PG = of("PG")

            @JvmField val PY = of("PY")

            @JvmField val PE = of("PE")

            @JvmField val PH = of("PH")

            @JvmField val PN = of("PN")

            @JvmField val PL = of("PL")

            @JvmField val PT = of("PT")

            @JvmField val PR = of("PR")

            @JvmField val QA = of("QA")

            @JvmField val RE = of("RE")

            @JvmField val RO = of("RO")

            @JvmField val RU = of("RU")

            @JvmField val RW = of("RW")

            @JvmField val BL = of("BL")

            @JvmField val SH = of("SH")

            @JvmField val KN = of("KN")

            @JvmField val LC = of("LC")

            @JvmField val MF = of("MF")

            @JvmField val PM = of("PM")

            @JvmField val VC = of("VC")

            @JvmField val WS = of("WS")

            @JvmField val SM = of("SM")

            @JvmField val ST = of("ST")

            @JvmField val SA = of("SA")

            @JvmField val SN = of("SN")

            @JvmField val RS = of("RS")

            @JvmField val SC = of("SC")

            @JvmField val SL = of("SL")

            @JvmField val SG = of("SG")

            @JvmField val SX = of("SX")

            @JvmField val SK = of("SK")

            @JvmField val SI = of("SI")

            @JvmField val SB = of("SB")

            @JvmField val SO = of("SO")

            @JvmField val ZA = of("ZA")

            @JvmField val GS = of("GS")

            @JvmField val SS = of("SS")

            @JvmField val ES = of("ES")

            @JvmField val LK = of("LK")

            @JvmField val SD = of("SD")

            @JvmField val SR = of("SR")

            @JvmField val SJ = of("SJ")

            @JvmField val SZ = of("SZ")

            @JvmField val SE = of("SE")

            @JvmField val CH = of("CH")

            @JvmField val SY = of("SY")

            @JvmField val TW = of("TW")

            @JvmField val TJ = of("TJ")

            @JvmField val TZ = of("TZ")

            @JvmField val TH = of("TH")

            @JvmField val TL = of("TL")

            @JvmField val TG = of("TG")

            @JvmField val TK = of("TK")

            @JvmField val TO = of("TO")

            @JvmField val TT = of("TT")

            @JvmField val TN = of("TN")

            @JvmField val TR = of("TR")

            @JvmField val TM = of("TM")

            @JvmField val TC = of("TC")

            @JvmField val TV = of("TV")

            @JvmField val UG = of("UG")

            @JvmField val UA = of("UA")

            @JvmField val AE = of("AE")

            @JvmField val GB = of("GB")

            @JvmField val UM = of("UM")

            @JvmField val US = of("US")

            @JvmField val UY = of("UY")

            @JvmField val UZ = of("UZ")

            @JvmField val VU = of("VU")

            @JvmField val VE = of("VE")

            @JvmField val VN = of("VN")

            @JvmField val VG = of("VG")

            @JvmField val VI = of("VI")

            @JvmField val WF = of("WF")

            @JvmField val EH = of("EH")

            @JvmField val YE = of("YE")

            @JvmField val ZM = of("ZM")

            @JvmField val ZW = of("ZW")

            @JvmStatic fun of(value: String) = BillingCountry(JsonField.of(value))
        }

        /** An enum containing [BillingCountry]'s known values. */
        enum class Known {
            AF,
            AX,
            AL,
            DZ,
            AS,
            AD,
            AO,
            AI,
            AQ,
            AG,
            AR,
            AM,
            AW,
            AU,
            AT,
            AZ,
            BS,
            BH,
            BD,
            BB,
            BY,
            BE,
            BZ,
            BJ,
            BM,
            BT,
            BO,
            BQ,
            BA,
            BW,
            BV,
            BR,
            IO,
            BN,
            BG,
            BF,
            BI,
            KH,
            CM,
            CA,
            CV,
            KY,
            CF,
            TD,
            CL,
            CN,
            CX,
            CC,
            CO,
            KM,
            CG,
            CD,
            CK,
            CR,
            CI,
            HR,
            CU,
            CW,
            CY,
            CZ,
            DK,
            DJ,
            DM,
            DO,
            EC,
            EG,
            SV,
            GQ,
            ER,
            EE,
            ET,
            FK,
            FO,
            FJ,
            FI,
            FR,
            GF,
            PF,
            TF,
            GA,
            GM,
            GE,
            DE,
            GH,
            GI,
            GR,
            GL,
            GD,
            GP,
            GU,
            GT,
            GG,
            GN,
            GW,
            GY,
            HT,
            HM,
            VA,
            HN,
            HK,
            HU,
            IS,
            IN,
            ID,
            IR,
            IQ,
            IE,
            IM,
            IL,
            IT,
            JM,
            JP,
            JE,
            JO,
            KZ,
            KE,
            KI,
            KP,
            KR,
            KW,
            KG,
            LA,
            LV,
            LB,
            LS,
            LR,
            LY,
            LI,
            LT,
            LU,
            MO,
            MK,
            MG,
            MW,
            MY,
            MV,
            ML,
            MT,
            MH,
            MQ,
            MR,
            MU,
            YT,
            MX,
            FM,
            MD,
            MC,
            MN,
            ME,
            MS,
            MA,
            MZ,
            MM,
            NA,
            NR,
            NP,
            NL,
            NC,
            NZ,
            NI,
            NE,
            NG,
            NU,
            NF,
            MP,
            NO,
            OM,
            PK,
            PW,
            PS,
            PA,
            PG,
            PY,
            PE,
            PH,
            PN,
            PL,
            PT,
            PR,
            QA,
            RE,
            RO,
            RU,
            RW,
            BL,
            SH,
            KN,
            LC,
            MF,
            PM,
            VC,
            WS,
            SM,
            ST,
            SA,
            SN,
            RS,
            SC,
            SL,
            SG,
            SX,
            SK,
            SI,
            SB,
            SO,
            ZA,
            GS,
            SS,
            ES,
            LK,
            SD,
            SR,
            SJ,
            SZ,
            SE,
            CH,
            SY,
            TW,
            TJ,
            TZ,
            TH,
            TL,
            TG,
            TK,
            TO,
            TT,
            TN,
            TR,
            TM,
            TC,
            TV,
            UG,
            UA,
            AE,
            GB,
            UM,
            US,
            UY,
            UZ,
            VU,
            VE,
            VN,
            VG,
            VI,
            WF,
            EH,
            YE,
            ZM,
            ZW,
        }

        /**
         * An enum containing [BillingCountry]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [BillingCountry] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AF,
            AX,
            AL,
            DZ,
            AS,
            AD,
            AO,
            AI,
            AQ,
            AG,
            AR,
            AM,
            AW,
            AU,
            AT,
            AZ,
            BS,
            BH,
            BD,
            BB,
            BY,
            BE,
            BZ,
            BJ,
            BM,
            BT,
            BO,
            BQ,
            BA,
            BW,
            BV,
            BR,
            IO,
            BN,
            BG,
            BF,
            BI,
            KH,
            CM,
            CA,
            CV,
            KY,
            CF,
            TD,
            CL,
            CN,
            CX,
            CC,
            CO,
            KM,
            CG,
            CD,
            CK,
            CR,
            CI,
            HR,
            CU,
            CW,
            CY,
            CZ,
            DK,
            DJ,
            DM,
            DO,
            EC,
            EG,
            SV,
            GQ,
            ER,
            EE,
            ET,
            FK,
            FO,
            FJ,
            FI,
            FR,
            GF,
            PF,
            TF,
            GA,
            GM,
            GE,
            DE,
            GH,
            GI,
            GR,
            GL,
            GD,
            GP,
            GU,
            GT,
            GG,
            GN,
            GW,
            GY,
            HT,
            HM,
            VA,
            HN,
            HK,
            HU,
            IS,
            IN,
            ID,
            IR,
            IQ,
            IE,
            IM,
            IL,
            IT,
            JM,
            JP,
            JE,
            JO,
            KZ,
            KE,
            KI,
            KP,
            KR,
            KW,
            KG,
            LA,
            LV,
            LB,
            LS,
            LR,
            LY,
            LI,
            LT,
            LU,
            MO,
            MK,
            MG,
            MW,
            MY,
            MV,
            ML,
            MT,
            MH,
            MQ,
            MR,
            MU,
            YT,
            MX,
            FM,
            MD,
            MC,
            MN,
            ME,
            MS,
            MA,
            MZ,
            MM,
            NA,
            NR,
            NP,
            NL,
            NC,
            NZ,
            NI,
            NE,
            NG,
            NU,
            NF,
            MP,
            NO,
            OM,
            PK,
            PW,
            PS,
            PA,
            PG,
            PY,
            PE,
            PH,
            PN,
            PL,
            PT,
            PR,
            QA,
            RE,
            RO,
            RU,
            RW,
            BL,
            SH,
            KN,
            LC,
            MF,
            PM,
            VC,
            WS,
            SM,
            ST,
            SA,
            SN,
            RS,
            SC,
            SL,
            SG,
            SX,
            SK,
            SI,
            SB,
            SO,
            ZA,
            GS,
            SS,
            ES,
            LK,
            SD,
            SR,
            SJ,
            SZ,
            SE,
            CH,
            SY,
            TW,
            TJ,
            TZ,
            TH,
            TL,
            TG,
            TK,
            TO,
            TT,
            TN,
            TR,
            TM,
            TC,
            TV,
            UG,
            UA,
            AE,
            GB,
            UM,
            US,
            UY,
            UZ,
            VU,
            VE,
            VN,
            VG,
            VI,
            WF,
            EH,
            YE,
            ZM,
            ZW,
            /**
             * An enum member indicating that [BillingCountry] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                AF -> Value.AF
                AX -> Value.AX
                AL -> Value.AL
                DZ -> Value.DZ
                AS -> Value.AS
                AD -> Value.AD
                AO -> Value.AO
                AI -> Value.AI
                AQ -> Value.AQ
                AG -> Value.AG
                AR -> Value.AR
                AM -> Value.AM
                AW -> Value.AW
                AU -> Value.AU
                AT -> Value.AT
                AZ -> Value.AZ
                BS -> Value.BS
                BH -> Value.BH
                BD -> Value.BD
                BB -> Value.BB
                BY -> Value.BY
                BE -> Value.BE
                BZ -> Value.BZ
                BJ -> Value.BJ
                BM -> Value.BM
                BT -> Value.BT
                BO -> Value.BO
                BQ -> Value.BQ
                BA -> Value.BA
                BW -> Value.BW
                BV -> Value.BV
                BR -> Value.BR
                IO -> Value.IO
                BN -> Value.BN
                BG -> Value.BG
                BF -> Value.BF
                BI -> Value.BI
                KH -> Value.KH
                CM -> Value.CM
                CA -> Value.CA
                CV -> Value.CV
                KY -> Value.KY
                CF -> Value.CF
                TD -> Value.TD
                CL -> Value.CL
                CN -> Value.CN
                CX -> Value.CX
                CC -> Value.CC
                CO -> Value.CO
                KM -> Value.KM
                CG -> Value.CG
                CD -> Value.CD
                CK -> Value.CK
                CR -> Value.CR
                CI -> Value.CI
                HR -> Value.HR
                CU -> Value.CU
                CW -> Value.CW
                CY -> Value.CY
                CZ -> Value.CZ
                DK -> Value.DK
                DJ -> Value.DJ
                DM -> Value.DM
                DO -> Value.DO
                EC -> Value.EC
                EG -> Value.EG
                SV -> Value.SV
                GQ -> Value.GQ
                ER -> Value.ER
                EE -> Value.EE
                ET -> Value.ET
                FK -> Value.FK
                FO -> Value.FO
                FJ -> Value.FJ
                FI -> Value.FI
                FR -> Value.FR
                GF -> Value.GF
                PF -> Value.PF
                TF -> Value.TF
                GA -> Value.GA
                GM -> Value.GM
                GE -> Value.GE
                DE -> Value.DE
                GH -> Value.GH
                GI -> Value.GI
                GR -> Value.GR
                GL -> Value.GL
                GD -> Value.GD
                GP -> Value.GP
                GU -> Value.GU
                GT -> Value.GT
                GG -> Value.GG
                GN -> Value.GN
                GW -> Value.GW
                GY -> Value.GY
                HT -> Value.HT
                HM -> Value.HM
                VA -> Value.VA
                HN -> Value.HN
                HK -> Value.HK
                HU -> Value.HU
                IS -> Value.IS
                IN -> Value.IN
                ID -> Value.ID
                IR -> Value.IR
                IQ -> Value.IQ
                IE -> Value.IE
                IM -> Value.IM
                IL -> Value.IL
                IT -> Value.IT
                JM -> Value.JM
                JP -> Value.JP
                JE -> Value.JE
                JO -> Value.JO
                KZ -> Value.KZ
                KE -> Value.KE
                KI -> Value.KI
                KP -> Value.KP
                KR -> Value.KR
                KW -> Value.KW
                KG -> Value.KG
                LA -> Value.LA
                LV -> Value.LV
                LB -> Value.LB
                LS -> Value.LS
                LR -> Value.LR
                LY -> Value.LY
                LI -> Value.LI
                LT -> Value.LT
                LU -> Value.LU
                MO -> Value.MO
                MK -> Value.MK
                MG -> Value.MG
                MW -> Value.MW
                MY -> Value.MY
                MV -> Value.MV
                ML -> Value.ML
                MT -> Value.MT
                MH -> Value.MH
                MQ -> Value.MQ
                MR -> Value.MR
                MU -> Value.MU
                YT -> Value.YT
                MX -> Value.MX
                FM -> Value.FM
                MD -> Value.MD
                MC -> Value.MC
                MN -> Value.MN
                ME -> Value.ME
                MS -> Value.MS
                MA -> Value.MA
                MZ -> Value.MZ
                MM -> Value.MM
                NA -> Value.NA
                NR -> Value.NR
                NP -> Value.NP
                NL -> Value.NL
                NC -> Value.NC
                NZ -> Value.NZ
                NI -> Value.NI
                NE -> Value.NE
                NG -> Value.NG
                NU -> Value.NU
                NF -> Value.NF
                MP -> Value.MP
                NO -> Value.NO
                OM -> Value.OM
                PK -> Value.PK
                PW -> Value.PW
                PS -> Value.PS
                PA -> Value.PA
                PG -> Value.PG
                PY -> Value.PY
                PE -> Value.PE
                PH -> Value.PH
                PN -> Value.PN
                PL -> Value.PL
                PT -> Value.PT
                PR -> Value.PR
                QA -> Value.QA
                RE -> Value.RE
                RO -> Value.RO
                RU -> Value.RU
                RW -> Value.RW
                BL -> Value.BL
                SH -> Value.SH
                KN -> Value.KN
                LC -> Value.LC
                MF -> Value.MF
                PM -> Value.PM
                VC -> Value.VC
                WS -> Value.WS
                SM -> Value.SM
                ST -> Value.ST
                SA -> Value.SA
                SN -> Value.SN
                RS -> Value.RS
                SC -> Value.SC
                SL -> Value.SL
                SG -> Value.SG
                SX -> Value.SX
                SK -> Value.SK
                SI -> Value.SI
                SB -> Value.SB
                SO -> Value.SO
                ZA -> Value.ZA
                GS -> Value.GS
                SS -> Value.SS
                ES -> Value.ES
                LK -> Value.LK
                SD -> Value.SD
                SR -> Value.SR
                SJ -> Value.SJ
                SZ -> Value.SZ
                SE -> Value.SE
                CH -> Value.CH
                SY -> Value.SY
                TW -> Value.TW
                TJ -> Value.TJ
                TZ -> Value.TZ
                TH -> Value.TH
                TL -> Value.TL
                TG -> Value.TG
                TK -> Value.TK
                TO -> Value.TO
                TT -> Value.TT
                TN -> Value.TN
                TR -> Value.TR
                TM -> Value.TM
                TC -> Value.TC
                TV -> Value.TV
                UG -> Value.UG
                UA -> Value.UA
                AE -> Value.AE
                GB -> Value.GB
                UM -> Value.UM
                US -> Value.US
                UY -> Value.UY
                UZ -> Value.UZ
                VU -> Value.VU
                VE -> Value.VE
                VN -> Value.VN
                VG -> Value.VG
                VI -> Value.VI
                WF -> Value.WF
                EH -> Value.EH
                YE -> Value.YE
                ZM -> Value.ZM
                ZW -> Value.ZW
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                AF -> Known.AF
                AX -> Known.AX
                AL -> Known.AL
                DZ -> Known.DZ
                AS -> Known.AS
                AD -> Known.AD
                AO -> Known.AO
                AI -> Known.AI
                AQ -> Known.AQ
                AG -> Known.AG
                AR -> Known.AR
                AM -> Known.AM
                AW -> Known.AW
                AU -> Known.AU
                AT -> Known.AT
                AZ -> Known.AZ
                BS -> Known.BS
                BH -> Known.BH
                BD -> Known.BD
                BB -> Known.BB
                BY -> Known.BY
                BE -> Known.BE
                BZ -> Known.BZ
                BJ -> Known.BJ
                BM -> Known.BM
                BT -> Known.BT
                BO -> Known.BO
                BQ -> Known.BQ
                BA -> Known.BA
                BW -> Known.BW
                BV -> Known.BV
                BR -> Known.BR
                IO -> Known.IO
                BN -> Known.BN
                BG -> Known.BG
                BF -> Known.BF
                BI -> Known.BI
                KH -> Known.KH
                CM -> Known.CM
                CA -> Known.CA
                CV -> Known.CV
                KY -> Known.KY
                CF -> Known.CF
                TD -> Known.TD
                CL -> Known.CL
                CN -> Known.CN
                CX -> Known.CX
                CC -> Known.CC
                CO -> Known.CO
                KM -> Known.KM
                CG -> Known.CG
                CD -> Known.CD
                CK -> Known.CK
                CR -> Known.CR
                CI -> Known.CI
                HR -> Known.HR
                CU -> Known.CU
                CW -> Known.CW
                CY -> Known.CY
                CZ -> Known.CZ
                DK -> Known.DK
                DJ -> Known.DJ
                DM -> Known.DM
                DO -> Known.DO
                EC -> Known.EC
                EG -> Known.EG
                SV -> Known.SV
                GQ -> Known.GQ
                ER -> Known.ER
                EE -> Known.EE
                ET -> Known.ET
                FK -> Known.FK
                FO -> Known.FO
                FJ -> Known.FJ
                FI -> Known.FI
                FR -> Known.FR
                GF -> Known.GF
                PF -> Known.PF
                TF -> Known.TF
                GA -> Known.GA
                GM -> Known.GM
                GE -> Known.GE
                DE -> Known.DE
                GH -> Known.GH
                GI -> Known.GI
                GR -> Known.GR
                GL -> Known.GL
                GD -> Known.GD
                GP -> Known.GP
                GU -> Known.GU
                GT -> Known.GT
                GG -> Known.GG
                GN -> Known.GN
                GW -> Known.GW
                GY -> Known.GY
                HT -> Known.HT
                HM -> Known.HM
                VA -> Known.VA
                HN -> Known.HN
                HK -> Known.HK
                HU -> Known.HU
                IS -> Known.IS
                IN -> Known.IN
                ID -> Known.ID
                IR -> Known.IR
                IQ -> Known.IQ
                IE -> Known.IE
                IM -> Known.IM
                IL -> Known.IL
                IT -> Known.IT
                JM -> Known.JM
                JP -> Known.JP
                JE -> Known.JE
                JO -> Known.JO
                KZ -> Known.KZ
                KE -> Known.KE
                KI -> Known.KI
                KP -> Known.KP
                KR -> Known.KR
                KW -> Known.KW
                KG -> Known.KG
                LA -> Known.LA
                LV -> Known.LV
                LB -> Known.LB
                LS -> Known.LS
                LR -> Known.LR
                LY -> Known.LY
                LI -> Known.LI
                LT -> Known.LT
                LU -> Known.LU
                MO -> Known.MO
                MK -> Known.MK
                MG -> Known.MG
                MW -> Known.MW
                MY -> Known.MY
                MV -> Known.MV
                ML -> Known.ML
                MT -> Known.MT
                MH -> Known.MH
                MQ -> Known.MQ
                MR -> Known.MR
                MU -> Known.MU
                YT -> Known.YT
                MX -> Known.MX
                FM -> Known.FM
                MD -> Known.MD
                MC -> Known.MC
                MN -> Known.MN
                ME -> Known.ME
                MS -> Known.MS
                MA -> Known.MA
                MZ -> Known.MZ
                MM -> Known.MM
                NA -> Known.NA
                NR -> Known.NR
                NP -> Known.NP
                NL -> Known.NL
                NC -> Known.NC
                NZ -> Known.NZ
                NI -> Known.NI
                NE -> Known.NE
                NG -> Known.NG
                NU -> Known.NU
                NF -> Known.NF
                MP -> Known.MP
                NO -> Known.NO
                OM -> Known.OM
                PK -> Known.PK
                PW -> Known.PW
                PS -> Known.PS
                PA -> Known.PA
                PG -> Known.PG
                PY -> Known.PY
                PE -> Known.PE
                PH -> Known.PH
                PN -> Known.PN
                PL -> Known.PL
                PT -> Known.PT
                PR -> Known.PR
                QA -> Known.QA
                RE -> Known.RE
                RO -> Known.RO
                RU -> Known.RU
                RW -> Known.RW
                BL -> Known.BL
                SH -> Known.SH
                KN -> Known.KN
                LC -> Known.LC
                MF -> Known.MF
                PM -> Known.PM
                VC -> Known.VC
                WS -> Known.WS
                SM -> Known.SM
                ST -> Known.ST
                SA -> Known.SA
                SN -> Known.SN
                RS -> Known.RS
                SC -> Known.SC
                SL -> Known.SL
                SG -> Known.SG
                SX -> Known.SX
                SK -> Known.SK
                SI -> Known.SI
                SB -> Known.SB
                SO -> Known.SO
                ZA -> Known.ZA
                GS -> Known.GS
                SS -> Known.SS
                ES -> Known.ES
                LK -> Known.LK
                SD -> Known.SD
                SR -> Known.SR
                SJ -> Known.SJ
                SZ -> Known.SZ
                SE -> Known.SE
                CH -> Known.CH
                SY -> Known.SY
                TW -> Known.TW
                TJ -> Known.TJ
                TZ -> Known.TZ
                TH -> Known.TH
                TL -> Known.TL
                TG -> Known.TG
                TK -> Known.TK
                TO -> Known.TO
                TT -> Known.TT
                TN -> Known.TN
                TR -> Known.TR
                TM -> Known.TM
                TC -> Known.TC
                TV -> Known.TV
                UG -> Known.UG
                UA -> Known.UA
                AE -> Known.AE
                GB -> Known.GB
                UM -> Known.UM
                US -> Known.US
                UY -> Known.UY
                UZ -> Known.UZ
                VU -> Known.VU
                VE -> Known.VE
                VN -> Known.VN
                VG -> Known.VG
                VI -> Known.VI
                WF -> Known.WF
                EH -> Known.EH
                YE -> Known.YE
                ZM -> Known.ZM
                ZW -> Known.ZW
                else -> throw DodoPaymentsInvalidDataException("Unknown BillingCountry: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                DodoPaymentsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): BillingCountry = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is BillingCountry && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Filter by currency */
    class Currency @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val AED = of("AED")

            @JvmField val ALL = of("ALL")

            @JvmField val AMD = of("AMD")

            @JvmField val ANG = of("ANG")

            @JvmField val AOA = of("AOA")

            @JvmField val ARS = of("ARS")

            @JvmField val AUD = of("AUD")

            @JvmField val AWG = of("AWG")

            @JvmField val AZN = of("AZN")

            @JvmField val BAM = of("BAM")

            @JvmField val BBD = of("BBD")

            @JvmField val BDT = of("BDT")

            @JvmField val BGN = of("BGN")

            @JvmField val BHD = of("BHD")

            @JvmField val BIF = of("BIF")

            @JvmField val BMD = of("BMD")

            @JvmField val BND = of("BND")

            @JvmField val BOB = of("BOB")

            @JvmField val BRL = of("BRL")

            @JvmField val BSD = of("BSD")

            @JvmField val BWP = of("BWP")

            @JvmField val BYN = of("BYN")

            @JvmField val BZD = of("BZD")

            @JvmField val CAD = of("CAD")

            @JvmField val CHF = of("CHF")

            @JvmField val CLP = of("CLP")

            @JvmField val CNY = of("CNY")

            @JvmField val COP = of("COP")

            @JvmField val CRC = of("CRC")

            @JvmField val CUP = of("CUP")

            @JvmField val CVE = of("CVE")

            @JvmField val CZK = of("CZK")

            @JvmField val DJF = of("DJF")

            @JvmField val DKK = of("DKK")

            @JvmField val DOP = of("DOP")

            @JvmField val DZD = of("DZD")

            @JvmField val EGP = of("EGP")

            @JvmField val ETB = of("ETB")

            @JvmField val EUR = of("EUR")

            @JvmField val FJD = of("FJD")

            @JvmField val FKP = of("FKP")

            @JvmField val GBP = of("GBP")

            @JvmField val GEL = of("GEL")

            @JvmField val GHS = of("GHS")

            @JvmField val GIP = of("GIP")

            @JvmField val GMD = of("GMD")

            @JvmField val GNF = of("GNF")

            @JvmField val GTQ = of("GTQ")

            @JvmField val GYD = of("GYD")

            @JvmField val HKD = of("HKD")

            @JvmField val HNL = of("HNL")

            @JvmField val HRK = of("HRK")

            @JvmField val HTG = of("HTG")

            @JvmField val HUF = of("HUF")

            @JvmField val IDR = of("IDR")

            @JvmField val ILS = of("ILS")

            @JvmField val INR = of("INR")

            @JvmField val IQD = of("IQD")

            @JvmField val JMD = of("JMD")

            @JvmField val JOD = of("JOD")

            @JvmField val JPY = of("JPY")

            @JvmField val KES = of("KES")

            @JvmField val KGS = of("KGS")

            @JvmField val KHR = of("KHR")

            @JvmField val KMF = of("KMF")

            @JvmField val KRW = of("KRW")

            @JvmField val KWD = of("KWD")

            @JvmField val KYD = of("KYD")

            @JvmField val KZT = of("KZT")

            @JvmField val LAK = of("LAK")

            @JvmField val LBP = of("LBP")

            @JvmField val LKR = of("LKR")

            @JvmField val LRD = of("LRD")

            @JvmField val LSL = of("LSL")

            @JvmField val LYD = of("LYD")

            @JvmField val MAD = of("MAD")

            @JvmField val MDL = of("MDL")

            @JvmField val MGA = of("MGA")

            @JvmField val MKD = of("MKD")

            @JvmField val MMK = of("MMK")

            @JvmField val MNT = of("MNT")

            @JvmField val MOP = of("MOP")

            @JvmField val MRU = of("MRU")

            @JvmField val MUR = of("MUR")

            @JvmField val MVR = of("MVR")

            @JvmField val MWK = of("MWK")

            @JvmField val MXN = of("MXN")

            @JvmField val MYR = of("MYR")

            @JvmField val MZN = of("MZN")

            @JvmField val NAD = of("NAD")

            @JvmField val NGN = of("NGN")

            @JvmField val NIO = of("NIO")

            @JvmField val NOK = of("NOK")

            @JvmField val NPR = of("NPR")

            @JvmField val NZD = of("NZD")

            @JvmField val OMR = of("OMR")

            @JvmField val PAB = of("PAB")

            @JvmField val PEN = of("PEN")

            @JvmField val PGK = of("PGK")

            @JvmField val PHP = of("PHP")

            @JvmField val PKR = of("PKR")

            @JvmField val PLN = of("PLN")

            @JvmField val PYG = of("PYG")

            @JvmField val QAR = of("QAR")

            @JvmField val RON = of("RON")

            @JvmField val RSD = of("RSD")

            @JvmField val RUB = of("RUB")

            @JvmField val RWF = of("RWF")

            @JvmField val SAR = of("SAR")

            @JvmField val SBD = of("SBD")

            @JvmField val SCR = of("SCR")

            @JvmField val SEK = of("SEK")

            @JvmField val SGD = of("SGD")

            @JvmField val SHP = of("SHP")

            @JvmField val SLE = of("SLE")

            @JvmField val SLL = of("SLL")

            @JvmField val SOS = of("SOS")

            @JvmField val SRD = of("SRD")

            @JvmField val SSP = of("SSP")

            @JvmField val STN = of("STN")

            @JvmField val SVC = of("SVC")

            @JvmField val SZL = of("SZL")

            @JvmField val THB = of("THB")

            @JvmField val TND = of("TND")

            @JvmField val TOP = of("TOP")

            @JvmField val TRY = of("TRY")

            @JvmField val TTD = of("TTD")

            @JvmField val TWD = of("TWD")

            @JvmField val TZS = of("TZS")

            @JvmField val UAH = of("UAH")

            @JvmField val UGX = of("UGX")

            @JvmField val USD = of("USD")

            @JvmField val UYU = of("UYU")

            @JvmField val UZS = of("UZS")

            @JvmField val VES = of("VES")

            @JvmField val VND = of("VND")

            @JvmField val VUV = of("VUV")

            @JvmField val WST = of("WST")

            @JvmField val XAF = of("XAF")

            @JvmField val XCD = of("XCD")

            @JvmField val XOF = of("XOF")

            @JvmField val XPF = of("XPF")

            @JvmField val YER = of("YER")

            @JvmField val ZAR = of("ZAR")

            @JvmField val ZMW = of("ZMW")

            @JvmStatic fun of(value: String) = Currency(JsonField.of(value))
        }

        /** An enum containing [Currency]'s known values. */
        enum class Known {
            AED,
            ALL,
            AMD,
            ANG,
            AOA,
            ARS,
            AUD,
            AWG,
            AZN,
            BAM,
            BBD,
            BDT,
            BGN,
            BHD,
            BIF,
            BMD,
            BND,
            BOB,
            BRL,
            BSD,
            BWP,
            BYN,
            BZD,
            CAD,
            CHF,
            CLP,
            CNY,
            COP,
            CRC,
            CUP,
            CVE,
            CZK,
            DJF,
            DKK,
            DOP,
            DZD,
            EGP,
            ETB,
            EUR,
            FJD,
            FKP,
            GBP,
            GEL,
            GHS,
            GIP,
            GMD,
            GNF,
            GTQ,
            GYD,
            HKD,
            HNL,
            HRK,
            HTG,
            HUF,
            IDR,
            ILS,
            INR,
            IQD,
            JMD,
            JOD,
            JPY,
            KES,
            KGS,
            KHR,
            KMF,
            KRW,
            KWD,
            KYD,
            KZT,
            LAK,
            LBP,
            LKR,
            LRD,
            LSL,
            LYD,
            MAD,
            MDL,
            MGA,
            MKD,
            MMK,
            MNT,
            MOP,
            MRU,
            MUR,
            MVR,
            MWK,
            MXN,
            MYR,
            MZN,
            NAD,
            NGN,
            NIO,
            NOK,
            NPR,
            NZD,
            OMR,
            PAB,
            PEN,
            PGK,
            PHP,
            PKR,
            PLN,
            PYG,
            QAR,
            RON,
            RSD,
            RUB,
            RWF,
            SAR,
            SBD,
            SCR,
            SEK,
            SGD,
            SHP,
            SLE,
            SLL,
            SOS,
            SRD,
            SSP,
            STN,
            SVC,
            SZL,
            THB,
            TND,
            TOP,
            TRY,
            TTD,
            TWD,
            TZS,
            UAH,
            UGX,
            USD,
            UYU,
            UZS,
            VES,
            VND,
            VUV,
            WST,
            XAF,
            XCD,
            XOF,
            XPF,
            YER,
            ZAR,
            ZMW,
        }

        /**
         * An enum containing [Currency]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Currency] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AED,
            ALL,
            AMD,
            ANG,
            AOA,
            ARS,
            AUD,
            AWG,
            AZN,
            BAM,
            BBD,
            BDT,
            BGN,
            BHD,
            BIF,
            BMD,
            BND,
            BOB,
            BRL,
            BSD,
            BWP,
            BYN,
            BZD,
            CAD,
            CHF,
            CLP,
            CNY,
            COP,
            CRC,
            CUP,
            CVE,
            CZK,
            DJF,
            DKK,
            DOP,
            DZD,
            EGP,
            ETB,
            EUR,
            FJD,
            FKP,
            GBP,
            GEL,
            GHS,
            GIP,
            GMD,
            GNF,
            GTQ,
            GYD,
            HKD,
            HNL,
            HRK,
            HTG,
            HUF,
            IDR,
            ILS,
            INR,
            IQD,
            JMD,
            JOD,
            JPY,
            KES,
            KGS,
            KHR,
            KMF,
            KRW,
            KWD,
            KYD,
            KZT,
            LAK,
            LBP,
            LKR,
            LRD,
            LSL,
            LYD,
            MAD,
            MDL,
            MGA,
            MKD,
            MMK,
            MNT,
            MOP,
            MRU,
            MUR,
            MVR,
            MWK,
            MXN,
            MYR,
            MZN,
            NAD,
            NGN,
            NIO,
            NOK,
            NPR,
            NZD,
            OMR,
            PAB,
            PEN,
            PGK,
            PHP,
            PKR,
            PLN,
            PYG,
            QAR,
            RON,
            RSD,
            RUB,
            RWF,
            SAR,
            SBD,
            SCR,
            SEK,
            SGD,
            SHP,
            SLE,
            SLL,
            SOS,
            SRD,
            SSP,
            STN,
            SVC,
            SZL,
            THB,
            TND,
            TOP,
            TRY,
            TTD,
            TWD,
            TZS,
            UAH,
            UGX,
            USD,
            UYU,
            UZS,
            VES,
            VND,
            VUV,
            WST,
            XAF,
            XCD,
            XOF,
            XPF,
            YER,
            ZAR,
            ZMW,
            /** An enum member indicating that [Currency] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                AED -> Value.AED
                ALL -> Value.ALL
                AMD -> Value.AMD
                ANG -> Value.ANG
                AOA -> Value.AOA
                ARS -> Value.ARS
                AUD -> Value.AUD
                AWG -> Value.AWG
                AZN -> Value.AZN
                BAM -> Value.BAM
                BBD -> Value.BBD
                BDT -> Value.BDT
                BGN -> Value.BGN
                BHD -> Value.BHD
                BIF -> Value.BIF
                BMD -> Value.BMD
                BND -> Value.BND
                BOB -> Value.BOB
                BRL -> Value.BRL
                BSD -> Value.BSD
                BWP -> Value.BWP
                BYN -> Value.BYN
                BZD -> Value.BZD
                CAD -> Value.CAD
                CHF -> Value.CHF
                CLP -> Value.CLP
                CNY -> Value.CNY
                COP -> Value.COP
                CRC -> Value.CRC
                CUP -> Value.CUP
                CVE -> Value.CVE
                CZK -> Value.CZK
                DJF -> Value.DJF
                DKK -> Value.DKK
                DOP -> Value.DOP
                DZD -> Value.DZD
                EGP -> Value.EGP
                ETB -> Value.ETB
                EUR -> Value.EUR
                FJD -> Value.FJD
                FKP -> Value.FKP
                GBP -> Value.GBP
                GEL -> Value.GEL
                GHS -> Value.GHS
                GIP -> Value.GIP
                GMD -> Value.GMD
                GNF -> Value.GNF
                GTQ -> Value.GTQ
                GYD -> Value.GYD
                HKD -> Value.HKD
                HNL -> Value.HNL
                HRK -> Value.HRK
                HTG -> Value.HTG
                HUF -> Value.HUF
                IDR -> Value.IDR
                ILS -> Value.ILS
                INR -> Value.INR
                IQD -> Value.IQD
                JMD -> Value.JMD
                JOD -> Value.JOD
                JPY -> Value.JPY
                KES -> Value.KES
                KGS -> Value.KGS
                KHR -> Value.KHR
                KMF -> Value.KMF
                KRW -> Value.KRW
                KWD -> Value.KWD
                KYD -> Value.KYD
                KZT -> Value.KZT
                LAK -> Value.LAK
                LBP -> Value.LBP
                LKR -> Value.LKR
                LRD -> Value.LRD
                LSL -> Value.LSL
                LYD -> Value.LYD
                MAD -> Value.MAD
                MDL -> Value.MDL
                MGA -> Value.MGA
                MKD -> Value.MKD
                MMK -> Value.MMK
                MNT -> Value.MNT
                MOP -> Value.MOP
                MRU -> Value.MRU
                MUR -> Value.MUR
                MVR -> Value.MVR
                MWK -> Value.MWK
                MXN -> Value.MXN
                MYR -> Value.MYR
                MZN -> Value.MZN
                NAD -> Value.NAD
                NGN -> Value.NGN
                NIO -> Value.NIO
                NOK -> Value.NOK
                NPR -> Value.NPR
                NZD -> Value.NZD
                OMR -> Value.OMR
                PAB -> Value.PAB
                PEN -> Value.PEN
                PGK -> Value.PGK
                PHP -> Value.PHP
                PKR -> Value.PKR
                PLN -> Value.PLN
                PYG -> Value.PYG
                QAR -> Value.QAR
                RON -> Value.RON
                RSD -> Value.RSD
                RUB -> Value.RUB
                RWF -> Value.RWF
                SAR -> Value.SAR
                SBD -> Value.SBD
                SCR -> Value.SCR
                SEK -> Value.SEK
                SGD -> Value.SGD
                SHP -> Value.SHP
                SLE -> Value.SLE
                SLL -> Value.SLL
                SOS -> Value.SOS
                SRD -> Value.SRD
                SSP -> Value.SSP
                STN -> Value.STN
                SVC -> Value.SVC
                SZL -> Value.SZL
                THB -> Value.THB
                TND -> Value.TND
                TOP -> Value.TOP
                TRY -> Value.TRY
                TTD -> Value.TTD
                TWD -> Value.TWD
                TZS -> Value.TZS
                UAH -> Value.UAH
                UGX -> Value.UGX
                USD -> Value.USD
                UYU -> Value.UYU
                UZS -> Value.UZS
                VES -> Value.VES
                VND -> Value.VND
                VUV -> Value.VUV
                WST -> Value.WST
                XAF -> Value.XAF
                XCD -> Value.XCD
                XOF -> Value.XOF
                XPF -> Value.XPF
                YER -> Value.YER
                ZAR -> Value.ZAR
                ZMW -> Value.ZMW
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                AED -> Known.AED
                ALL -> Known.ALL
                AMD -> Known.AMD
                ANG -> Known.ANG
                AOA -> Known.AOA
                ARS -> Known.ARS
                AUD -> Known.AUD
                AWG -> Known.AWG
                AZN -> Known.AZN
                BAM -> Known.BAM
                BBD -> Known.BBD
                BDT -> Known.BDT
                BGN -> Known.BGN
                BHD -> Known.BHD
                BIF -> Known.BIF
                BMD -> Known.BMD
                BND -> Known.BND
                BOB -> Known.BOB
                BRL -> Known.BRL
                BSD -> Known.BSD
                BWP -> Known.BWP
                BYN -> Known.BYN
                BZD -> Known.BZD
                CAD -> Known.CAD
                CHF -> Known.CHF
                CLP -> Known.CLP
                CNY -> Known.CNY
                COP -> Known.COP
                CRC -> Known.CRC
                CUP -> Known.CUP
                CVE -> Known.CVE
                CZK -> Known.CZK
                DJF -> Known.DJF
                DKK -> Known.DKK
                DOP -> Known.DOP
                DZD -> Known.DZD
                EGP -> Known.EGP
                ETB -> Known.ETB
                EUR -> Known.EUR
                FJD -> Known.FJD
                FKP -> Known.FKP
                GBP -> Known.GBP
                GEL -> Known.GEL
                GHS -> Known.GHS
                GIP -> Known.GIP
                GMD -> Known.GMD
                GNF -> Known.GNF
                GTQ -> Known.GTQ
                GYD -> Known.GYD
                HKD -> Known.HKD
                HNL -> Known.HNL
                HRK -> Known.HRK
                HTG -> Known.HTG
                HUF -> Known.HUF
                IDR -> Known.IDR
                ILS -> Known.ILS
                INR -> Known.INR
                IQD -> Known.IQD
                JMD -> Known.JMD
                JOD -> Known.JOD
                JPY -> Known.JPY
                KES -> Known.KES
                KGS -> Known.KGS
                KHR -> Known.KHR
                KMF -> Known.KMF
                KRW -> Known.KRW
                KWD -> Known.KWD
                KYD -> Known.KYD
                KZT -> Known.KZT
                LAK -> Known.LAK
                LBP -> Known.LBP
                LKR -> Known.LKR
                LRD -> Known.LRD
                LSL -> Known.LSL
                LYD -> Known.LYD
                MAD -> Known.MAD
                MDL -> Known.MDL
                MGA -> Known.MGA
                MKD -> Known.MKD
                MMK -> Known.MMK
                MNT -> Known.MNT
                MOP -> Known.MOP
                MRU -> Known.MRU
                MUR -> Known.MUR
                MVR -> Known.MVR
                MWK -> Known.MWK
                MXN -> Known.MXN
                MYR -> Known.MYR
                MZN -> Known.MZN
                NAD -> Known.NAD
                NGN -> Known.NGN
                NIO -> Known.NIO
                NOK -> Known.NOK
                NPR -> Known.NPR
                NZD -> Known.NZD
                OMR -> Known.OMR
                PAB -> Known.PAB
                PEN -> Known.PEN
                PGK -> Known.PGK
                PHP -> Known.PHP
                PKR -> Known.PKR
                PLN -> Known.PLN
                PYG -> Known.PYG
                QAR -> Known.QAR
                RON -> Known.RON
                RSD -> Known.RSD
                RUB -> Known.RUB
                RWF -> Known.RWF
                SAR -> Known.SAR
                SBD -> Known.SBD
                SCR -> Known.SCR
                SEK -> Known.SEK
                SGD -> Known.SGD
                SHP -> Known.SHP
                SLE -> Known.SLE
                SLL -> Known.SLL
                SOS -> Known.SOS
                SRD -> Known.SRD
                SSP -> Known.SSP
                STN -> Known.STN
                SVC -> Known.SVC
                SZL -> Known.SZL
                THB -> Known.THB
                TND -> Known.TND
                TOP -> Known.TOP
                TRY -> Known.TRY
                TTD -> Known.TTD
                TWD -> Known.TWD
                TZS -> Known.TZS
                UAH -> Known.UAH
                UGX -> Known.UGX
                USD -> Known.USD
                UYU -> Known.UYU
                UZS -> Known.UZS
                VES -> Known.VES
                VND -> Known.VND
                VUV -> Known.VUV
                WST -> Known.WST
                XAF -> Known.XAF
                XCD -> Known.XCD
                XOF -> Known.XOF
                XPF -> Known.XPF
                YER -> Known.YER
                ZAR -> Known.ZAR
                ZMW -> Known.ZMW
                else -> throw DodoPaymentsInvalidDataException("Unknown Currency: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                DodoPaymentsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Currency = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Currency && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Unit of a duration count (e.g. license-key validity period). */
    class PaymentFrequencyInterval
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val DAY = of("Day")

            @JvmField val WEEK = of("Week")

            @JvmField val MONTH = of("Month")

            @JvmField val YEAR = of("Year")

            @JvmStatic fun of(value: String) = PaymentFrequencyInterval(JsonField.of(value))
        }

        /** An enum containing [PaymentFrequencyInterval]'s known values. */
        enum class Known {
            DAY,
            WEEK,
            MONTH,
            YEAR,
        }

        /**
         * An enum containing [PaymentFrequencyInterval]'s known values, as well as an [_UNKNOWN]
         * member.
         *
         * An instance of [PaymentFrequencyInterval] can contain an unknown value in a couple of
         * cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DAY,
            WEEK,
            MONTH,
            YEAR,
            /**
             * An enum member indicating that [PaymentFrequencyInterval] was instantiated with an
             * unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                DAY -> Value.DAY
                WEEK -> Value.WEEK
                MONTH -> Value.MONTH
                YEAR -> Value.YEAR
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                DAY -> Known.DAY
                WEEK -> Known.WEEK
                MONTH -> Known.MONTH
                YEAR -> Known.YEAR
                else ->
                    throw DodoPaymentsInvalidDataException(
                        "Unknown PaymentFrequencyInterval: $value"
                    )
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                DodoPaymentsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): PaymentFrequencyInterval = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is PaymentFrequencyInterval && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * The field that sets the order of the list. The default is `created_at`. `amount` compares
     * `recurring_pre_tax_amount`, and it needs a `currency` filter. Subscriptions with the same
     * value are in `created_at` order, then in `subscription_id` order. These orders also follow
     * `sort_order`.
     */
    class SortBy @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val CREATED_AT = of("created_at")

            @JvmField val NEXT_BILLING_DATE = of("next_billing_date")

            @JvmField val AMOUNT = of("amount")

            @JvmStatic fun of(value: String) = SortBy(JsonField.of(value))
        }

        /** An enum containing [SortBy]'s known values. */
        enum class Known {
            CREATED_AT,
            NEXT_BILLING_DATE,
            AMOUNT,
        }

        /**
         * An enum containing [SortBy]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SortBy] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CREATED_AT,
            NEXT_BILLING_DATE,
            AMOUNT,
            /** An enum member indicating that [SortBy] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                CREATED_AT -> Value.CREATED_AT
                NEXT_BILLING_DATE -> Value.NEXT_BILLING_DATE
                AMOUNT -> Value.AMOUNT
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                CREATED_AT -> Known.CREATED_AT
                NEXT_BILLING_DATE -> Known.NEXT_BILLING_DATE
                AMOUNT -> Known.AMOUNT
                else -> throw DodoPaymentsInvalidDataException("Unknown SortBy: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                DodoPaymentsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): SortBy = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SortBy && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The direction of the sort. The default is `desc`. */
    class SortOrder @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val ASC = of("asc")

            @JvmField val DESC = of("desc")

            @JvmStatic fun of(value: String) = SortOrder(JsonField.of(value))
        }

        /** An enum containing [SortOrder]'s known values. */
        enum class Known {
            ASC,
            DESC,
        }

        /**
         * An enum containing [SortOrder]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SortOrder] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ASC,
            DESC,
            /**
             * An enum member indicating that [SortOrder] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                ASC -> Value.ASC
                DESC -> Value.DESC
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                ASC -> Known.ASC
                DESC -> Known.DESC
                else -> throw DodoPaymentsInvalidDataException("Unknown SortOrder: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                DodoPaymentsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): SortOrder = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SortOrder && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Filter by status */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val PENDING = of("pending")

            @JvmField val ACTIVE = of("active")

            @JvmField val ON_HOLD = of("on_hold")

            @JvmField val PAUSED = of("paused")

            @JvmField val CANCELLED = of("cancelled")

            @JvmField val FAILED = of("failed")

            @JvmField val EXPIRED = of("expired")

            @JvmField val PAST_DUE = of("past_due")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PENDING,
            ACTIVE,
            ON_HOLD,
            PAUSED,
            CANCELLED,
            FAILED,
            EXPIRED,
            PAST_DUE,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            ACTIVE,
            ON_HOLD,
            PAUSED,
            CANCELLED,
            FAILED,
            EXPIRED,
            PAST_DUE,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                PENDING -> Value.PENDING
                ACTIVE -> Value.ACTIVE
                ON_HOLD -> Value.ON_HOLD
                PAUSED -> Value.PAUSED
                CANCELLED -> Value.CANCELLED
                FAILED -> Value.FAILED
                EXPIRED -> Value.EXPIRED
                PAST_DUE -> Value.PAST_DUE
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                PENDING -> Known.PENDING
                ACTIVE -> Known.ACTIVE
                ON_HOLD -> Known.ON_HOLD
                PAUSED -> Known.PAUSED
                CANCELLED -> Known.CANCELLED
                FAILED -> Known.FAILED
                EXPIRED -> Known.EXPIRED
                PAST_DUE -> Known.PAST_DUE
                else -> throw DodoPaymentsInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                DodoPaymentsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Status = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val PENDING = of("pending")

            @JvmField val ACTIVE = of("active")

            @JvmField val ON_HOLD = of("on_hold")

            @JvmField val PAUSED = of("paused")

            @JvmField val CANCELLED = of("cancelled")

            @JvmField val FAILED = of("failed")

            @JvmField val EXPIRED = of("expired")

            @JvmField val PAST_DUE = of("past_due")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PENDING,
            ACTIVE,
            ON_HOLD,
            PAUSED,
            CANCELLED,
            FAILED,
            EXPIRED,
            PAST_DUE,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            ACTIVE,
            ON_HOLD,
            PAUSED,
            CANCELLED,
            FAILED,
            EXPIRED,
            PAST_DUE,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                PENDING -> Value.PENDING
                ACTIVE -> Value.ACTIVE
                ON_HOLD -> Value.ON_HOLD
                PAUSED -> Value.PAUSED
                CANCELLED -> Value.CANCELLED
                FAILED -> Value.FAILED
                EXPIRED -> Value.EXPIRED
                PAST_DUE -> Value.PAST_DUE
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                PENDING -> Known.PENDING
                ACTIVE -> Known.ACTIVE
                ON_HOLD -> Known.ON_HOLD
                PAUSED -> Known.PAUSED
                CANCELLED -> Known.CANCELLED
                FAILED -> Known.FAILED
                EXPIRED -> Known.EXPIRED
                PAST_DUE -> Known.PAST_DUE
                else -> throw DodoPaymentsInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws DodoPaymentsInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                DodoPaymentsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws DodoPaymentsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Status = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: DodoPaymentsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SubscriptionListParams &&
            billingCountry == other.billingCountry &&
            brandId == other.brandId &&
            cancelAtNextBillingDate == other.cancelAtNextBillingDate &&
            createdAtGte == other.createdAtGte &&
            createdAtLte == other.createdAtLte &&
            currency == other.currency &&
            customerId == other.customerId &&
            locale == other.locale &&
            nextBillingDateGte == other.nextBillingDateGte &&
            nextBillingDateLte == other.nextBillingDateLte &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            paymentFrequencyInterval == other.paymentFrequencyInterval &&
            productId == other.productId &&
            q == other.q &&
            recurringPreTaxAmountGte == other.recurringPreTaxAmountGte &&
            recurringPreTaxAmountLte == other.recurringPreTaxAmountLte &&
            sortBy == other.sortBy &&
            sortOrder == other.sortOrder &&
            status == other.status &&
            statuses == other.statuses &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            billingCountry,
            brandId,
            cancelAtNextBillingDate,
            createdAtGte,
            createdAtLte,
            currency,
            customerId,
            locale,
            nextBillingDateGte,
            nextBillingDateLte,
            pageNumber,
            pageSize,
            paymentFrequencyInterval,
            productId,
            q,
            recurringPreTaxAmountGte,
            recurringPreTaxAmountLte,
            sortBy,
            sortOrder,
            status,
            statuses,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "SubscriptionListParams{billingCountry=$billingCountry, brandId=$brandId, cancelAtNextBillingDate=$cancelAtNextBillingDate, createdAtGte=$createdAtGte, createdAtLte=$createdAtLte, currency=$currency, customerId=$customerId, locale=$locale, nextBillingDateGte=$nextBillingDateGte, nextBillingDateLte=$nextBillingDateLte, pageNumber=$pageNumber, pageSize=$pageSize, paymentFrequencyInterval=$paymentFrequencyInterval, productId=$productId, q=$q, recurringPreTaxAmountGte=$recurringPreTaxAmountGte, recurringPreTaxAmountLte=$recurringPreTaxAmountLte, sortBy=$sortBy, sortOrder=$sortOrder, status=$status, statuses=$statuses, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
