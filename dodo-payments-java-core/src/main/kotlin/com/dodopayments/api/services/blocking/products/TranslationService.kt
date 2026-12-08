// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.blocking.products

import com.dodopayments.api.core.ClientOptions
import com.dodopayments.api.core.RequestOptions
import com.dodopayments.api.core.http.HttpResponse
import com.dodopayments.api.core.http.HttpResponseFor
import com.dodopayments.api.models.misc.Locale
import com.dodopayments.api.models.products.translations.ProductTranslation
import com.dodopayments.api.models.products.translations.ProductTranslationsListResponse
import com.dodopayments.api.models.products.translations.TranslationDeleteParams
import com.dodopayments.api.models.products.translations.TranslationListParams
import com.dodopayments.api.models.products.translations.TranslationUpdateParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface TranslationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TranslationService

    /**
     * Creates or replaces the translation of one locale. The response is 201 for a new locale and
     * 200 for a replaced locale.
     */
    fun update(locale: Locale, params: TranslationUpdateParams): ProductTranslation =
        update(locale, params, RequestOptions.none())

    /** @see update */
    fun update(
        locale: Locale,
        params: TranslationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ProductTranslation = update(params.toBuilder().locale(locale).build(), requestOptions)

    /** @see update */
    fun update(params: TranslationUpdateParams): ProductTranslation =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TranslationUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ProductTranslation

    /** Lists the translations, for all the locales or for the locales of the filter. */
    fun list(id: String): ProductTranslationsListResponse = list(id, TranslationListParams.none())

    /** @see list */
    fun list(
        id: String,
        params: TranslationListParams = TranslationListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ProductTranslationsListResponse = list(params.toBuilder().id(id).build(), requestOptions)

    /** @see list */
    fun list(
        id: String,
        params: TranslationListParams = TranslationListParams.none(),
    ): ProductTranslationsListResponse = list(id, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: TranslationListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ProductTranslationsListResponse

    /** @see list */
    fun list(params: TranslationListParams): ProductTranslationsListResponse =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(id: String, requestOptions: RequestOptions): ProductTranslationsListResponse =
        list(id, TranslationListParams.none(), requestOptions)

    /** Deletes the translation of one locale. */
    fun delete(locale: Locale, params: TranslationDeleteParams) =
        delete(locale, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        locale: Locale,
        params: TranslationDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().locale(locale).build(), requestOptions)

    /** @see delete */
    fun delete(params: TranslationDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: TranslationDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /**
     * A view of [TranslationService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TranslationService.WithRawResponse

        /**
         * Returns a raw HTTP response for `put /products/{id}/translations/{locale}`, but is
         * otherwise the same as [TranslationService.update].
         */
        @MustBeClosed
        fun update(
            locale: Locale,
            params: TranslationUpdateParams,
        ): HttpResponseFor<ProductTranslation> = update(locale, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            locale: Locale,
            params: TranslationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ProductTranslation> =
            update(params.toBuilder().locale(locale).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: TranslationUpdateParams): HttpResponseFor<ProductTranslation> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: TranslationUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ProductTranslation>

        /**
         * Returns a raw HTTP response for `get /products/{id}/translations`, but is otherwise the
         * same as [TranslationService.list].
         */
        @MustBeClosed
        fun list(id: String): HttpResponseFor<ProductTranslationsListResponse> =
            list(id, TranslationListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            id: String,
            params: TranslationListParams = TranslationListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ProductTranslationsListResponse> =
            list(params.toBuilder().id(id).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            id: String,
            params: TranslationListParams = TranslationListParams.none(),
        ): HttpResponseFor<ProductTranslationsListResponse> =
            list(id, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: TranslationListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ProductTranslationsListResponse>

        /** @see list */
        @MustBeClosed
        fun list(params: TranslationListParams): HttpResponseFor<ProductTranslationsListResponse> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProductTranslationsListResponse> =
            list(id, TranslationListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /products/{id}/translations/{locale}`, but is
         * otherwise the same as [TranslationService.delete].
         */
        @MustBeClosed
        fun delete(locale: Locale, params: TranslationDeleteParams): HttpResponse =
            delete(locale, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            locale: Locale,
            params: TranslationDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().locale(locale).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: TranslationDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: TranslationDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
