// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.securityhistory

import com.dodopayments.api.core.AutoPagerAsync
import com.dodopayments.api.core.PageAsync
import com.dodopayments.api.core.checkRequired
import com.dodopayments.api.models.auditlogs.AuditEntry
import com.dodopayments.api.services.async.SecurityHistoryServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrNull

/** @see SecurityHistoryServiceAsync.list */
class SecurityHistoryListPageAsync
private constructor(
    private val service: SecurityHistoryServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: SecurityHistoryListParams,
    private val response: SecurityHistoryListPageResponse,
) : PageAsync<AuditEntry> {

    /**
     * Delegates to [SecurityHistoryListPageResponse], but gracefully handles missing data.
     *
     * @see SecurityHistoryListPageResponse.items
     */
    override fun items(): List<AuditEntry> =
        response._items().getOptional("items").getOrNull() ?: emptyList()

    /**
     * Delegates to [SecurityHistoryListPageResponse], but gracefully handles missing data.
     *
     * @see SecurityHistoryListPageResponse.nextCursor
     */
    fun nextCursor(): Optional<String> = response._nextCursor().getOptional("next_cursor")

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor().isPresent

    fun nextPageParams(): SecurityHistoryListParams {
        val nextCursor =
            nextCursor().getOrNull()
                ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): CompletableFuture<SecurityHistoryListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<AuditEntry> = AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): SecurityHistoryListParams = params

    /** The response that this page was parsed from. */
    fun response(): SecurityHistoryListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SecurityHistoryListPageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SecurityHistoryListPageAsync]. */
    class Builder internal constructor() {

        private var service: SecurityHistoryServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: SecurityHistoryListParams? = null
        private var response: SecurityHistoryListPageResponse? = null

        @JvmSynthetic
        internal fun from(securityHistoryListPageAsync: SecurityHistoryListPageAsync) = apply {
            service = securityHistoryListPageAsync.service
            streamHandlerExecutor = securityHistoryListPageAsync.streamHandlerExecutor
            params = securityHistoryListPageAsync.params
            response = securityHistoryListPageAsync.response
        }

        fun service(service: SecurityHistoryServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: SecurityHistoryListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: SecurityHistoryListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [SecurityHistoryListPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SecurityHistoryListPageAsync =
            SecurityHistoryListPageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SecurityHistoryListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "SecurityHistoryListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
