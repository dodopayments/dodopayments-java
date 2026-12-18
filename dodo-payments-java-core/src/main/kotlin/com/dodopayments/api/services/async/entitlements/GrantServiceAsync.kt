// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.entitlements

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.entitlements.grants.EntitlementGrant
import com.dodopayments.api.models.entitlements.grants.GrantCreateParams
import com.dodopayments.api.models.entitlements.grants.GrantFulfillLicenseKeyParams
import com.dodopayments.api.models.entitlements.grants.GrantListAllPageAsync
import com.dodopayments.api.models.entitlements.grants.GrantListAllParams
import com.dodopayments.api.models.entitlements.grants.GrantListPageAsync
import com.dodopayments.api.models.entitlements.grants.GrantListParams
import com.dodopayments.api.models.entitlements.grants.GrantRevokeParams
import com.dodopayments.api.models.entitlements.grants.GrantUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface GrantServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): GrantServiceAsync

    /**
     * POST /entitlements/{id}/grants (public API). Gives a digital files or feature flag
     * entitlement to a customer with no payment, for example to a customer that you imported.
     */
    fun create(id: String, params: GrantCreateParams): CompletableFuture<EntitlementGrant> =
        create(id, params, RequestOptions.none())

    /** @see create */
    fun create(
        id: String,
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EntitlementGrant> =
        create(params.toBuilder().id(id).build(), requestOptions)

    /** @see create */
    fun create(params: GrantCreateParams): CompletableFuture<EntitlementGrant> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EntitlementGrant>

    /**
     * PATCH /entitlements/{id}/grants/{grant_id} (public API). Only a license key grant that has a
     * key accepts it.
     */
    fun update(grantId: String, params: GrantUpdateParams): CompletableFuture<EntitlementGrant> =
        update(grantId, params, RequestOptions.none())

    /** @see update */
    fun update(
        grantId: String,
        params: GrantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EntitlementGrant> =
        update(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see update */
    fun update(params: GrantUpdateParams): CompletableFuture<EntitlementGrant> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: GrantUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EntitlementGrant>

    /** GET /entitlements/{id}/grants (public API) */
    fun list(id: String): CompletableFuture<GrantListPageAsync> = list(id, GrantListParams.none())

    /** @see list */
    fun list(
        id: String,
        params: GrantListParams = GrantListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GrantListPageAsync> =
        list(params.toBuilder().id(id).build(), requestOptions)

    /** @see list */
    fun list(
        id: String,
        params: GrantListParams = GrantListParams.none(),
    ): CompletableFuture<GrantListPageAsync> = list(id, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: GrantListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GrantListPageAsync>

    /** @see list */
    fun list(params: GrantListParams): CompletableFuture<GrantListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(id: String, requestOptions: RequestOptions): CompletableFuture<GrantListPageAsync> =
        list(id, GrantListParams.none(), requestOptions)

    /**
     * For entitlements whose license-key config uses `manual` fulfillment, grants are created in
     * the `pending` state without a key. Call this endpoint to deliver the key: the grant moves to
     * `delivered`, the customer is emailed the key, and the `license_key.created` and
     * `entitlement_grant.delivered` webhook events are sent.
     */
    fun fulfillLicenseKey(
        grantId: String,
        params: GrantFulfillLicenseKeyParams,
    ): CompletableFuture<EntitlementGrant> =
        fulfillLicenseKey(grantId, params, RequestOptions.none())

    /** @see fulfillLicenseKey */
    fun fulfillLicenseKey(
        grantId: String,
        params: GrantFulfillLicenseKeyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EntitlementGrant> =
        fulfillLicenseKey(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see fulfillLicenseKey */
    fun fulfillLicenseKey(
        params: GrantFulfillLicenseKeyParams
    ): CompletableFuture<EntitlementGrant> = fulfillLicenseKey(params, RequestOptions.none())

    /** @see fulfillLicenseKey */
    fun fulfillLicenseKey(
        params: GrantFulfillLicenseKeyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EntitlementGrant>

    /** GET /entitlements/grants (public API) */
    fun listAll(): CompletableFuture<GrantListAllPageAsync> = listAll(GrantListAllParams.none())

    /** @see listAll */
    fun listAll(
        params: GrantListAllParams = GrantListAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GrantListAllPageAsync>

    /** @see listAll */
    fun listAll(
        params: GrantListAllParams = GrantListAllParams.none()
    ): CompletableFuture<GrantListAllPageAsync> = listAll(params, RequestOptions.none())

    /** @see listAll */
    fun listAll(requestOptions: RequestOptions): CompletableFuture<GrantListAllPageAsync> =
        listAll(GrantListAllParams.none(), requestOptions)

    /**
     * Revoke a single grant. Idempotent: re-revoking an already-revoked grant returns the grant in
     * its current state.
     */
    fun revoke(grantId: String, params: GrantRevokeParams): CompletableFuture<EntitlementGrant> =
        revoke(grantId, params, RequestOptions.none())

    /** @see revoke */
    fun revoke(
        grantId: String,
        params: GrantRevokeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EntitlementGrant> =
        revoke(params.toBuilder().grantId(grantId).build(), requestOptions)

    /** @see revoke */
    fun revoke(params: GrantRevokeParams): CompletableFuture<EntitlementGrant> =
        revoke(params, RequestOptions.none())

    /** @see revoke */
    fun revoke(
        params: GrantRevokeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EntitlementGrant>

    /** A view of [GrantServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): GrantServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /entitlements/{id}/grants`, but is otherwise the
         * same as [GrantServiceAsync.create].
         */
        fun create(
            id: String,
            params: GrantCreateParams,
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            create(id, params, RequestOptions.none())

        /** @see create */
        fun create(
            id: String,
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            create(params.toBuilder().id(id).build(), requestOptions)

        /** @see create */
        fun create(
            params: GrantCreateParams
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>>

        /**
         * Returns a raw HTTP response for `patch /entitlements/{id}/grants/{grant_id}`, but is
         * otherwise the same as [GrantServiceAsync.update].
         */
        fun update(
            grantId: String,
            params: GrantUpdateParams,
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            update(grantId, params, RequestOptions.none())

        /** @see update */
        fun update(
            grantId: String,
            params: GrantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            update(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see update */
        fun update(
            params: GrantUpdateParams
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: GrantUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>>

        /**
         * Returns a raw HTTP response for `get /entitlements/{id}/grants`, but is otherwise the
         * same as [GrantServiceAsync.list].
         */
        fun list(id: String): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(id, GrantListParams.none())

        /** @see list */
        fun list(
            id: String,
            params: GrantListParams = GrantListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(params.toBuilder().id(id).build(), requestOptions)

        /** @see list */
        fun list(
            id: String,
            params: GrantListParams = GrantListParams.none(),
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(id, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: GrantListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>>

        /** @see list */
        fun list(params: GrantListParams): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(id, GrantListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /grants/{grant_id}/license-key`, but is otherwise
         * the same as [GrantServiceAsync.fulfillLicenseKey].
         */
        fun fulfillLicenseKey(
            grantId: String,
            params: GrantFulfillLicenseKeyParams,
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            fulfillLicenseKey(grantId, params, RequestOptions.none())

        /** @see fulfillLicenseKey */
        fun fulfillLicenseKey(
            grantId: String,
            params: GrantFulfillLicenseKeyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            fulfillLicenseKey(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see fulfillLicenseKey */
        fun fulfillLicenseKey(
            params: GrantFulfillLicenseKeyParams
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            fulfillLicenseKey(params, RequestOptions.none())

        /** @see fulfillLicenseKey */
        fun fulfillLicenseKey(
            params: GrantFulfillLicenseKeyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>>

        /**
         * Returns a raw HTTP response for `get /entitlements/grants`, but is otherwise the same as
         * [GrantServiceAsync.listAll].
         */
        fun listAll(): CompletableFuture<HttpResponseFor<GrantListAllPageAsync>> =
            listAll(GrantListAllParams.none())

        /** @see listAll */
        fun listAll(
            params: GrantListAllParams = GrantListAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GrantListAllPageAsync>>

        /** @see listAll */
        fun listAll(
            params: GrantListAllParams = GrantListAllParams.none()
        ): CompletableFuture<HttpResponseFor<GrantListAllPageAsync>> =
            listAll(params, RequestOptions.none())

        /** @see listAll */
        fun listAll(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<GrantListAllPageAsync>> =
            listAll(GrantListAllParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /entitlements/{id}/grants/{grant_id}`, but is
         * otherwise the same as [GrantServiceAsync.revoke].
         */
        fun revoke(
            grantId: String,
            params: GrantRevokeParams,
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            revoke(grantId, params, RequestOptions.none())

        /** @see revoke */
        fun revoke(
            grantId: String,
            params: GrantRevokeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            revoke(params.toBuilder().grantId(grantId).build(), requestOptions)

        /** @see revoke */
        fun revoke(
            params: GrantRevokeParams
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>> =
            revoke(params, RequestOptions.none())

        /** @see revoke */
        fun revoke(
            params: GrantRevokeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EntitlementGrant>>
    }
}
