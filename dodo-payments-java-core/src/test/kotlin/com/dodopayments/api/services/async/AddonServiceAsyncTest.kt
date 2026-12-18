// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.models.addons.AddonCreateParams
import com.dodopayments.api.models.addons.AddonPriceTier
import com.dodopayments.api.models.addons.AddonPricingModel
import com.dodopayments.api.models.addons.AddonRetrieveParams
import com.dodopayments.api.models.addons.AddonTrialBilling
import com.dodopayments.api.models.addons.AddonUpdateParams
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.TaxCategory
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class AddonServiceAsyncTest {

    @Test
    fun create() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonServiceAsync = client.addons()

        val addonResponseFuture =
            addonServiceAsync.create(
                AddonCreateParams.builder()
                    .currency(Currency.AED)
                    .name("name")
                    .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                    .description("description")
                    .maxQuantity(0)
                    .minQuantity(0)
                    .price(0)
                    .addPriceTier(AddonPriceTier.builder().min(0).unitPrice(0).max(0).build())
                    .pricingModel(AddonPricingModel.FLAT)
                    .trialBilling(AddonTrialBilling.AT_TRIAL_END)
                    .build()
            )

        val addonResponse = addonResponseFuture.get()
        addonResponse.validate()
    }

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonServiceAsync = client.addons()

        val addonResponseFuture =
            addonServiceAsync.retrieve(
                AddonRetrieveParams.builder()
                    .id("adn_NX1zdqW4Hbivsqz8vI9dc")
                    .locale("locale")
                    .build()
            )

        val addonResponse = addonResponseFuture.get()
        addonResponse.validate()
    }

    @Test
    fun update() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonServiceAsync = client.addons()

        val addonResponseFuture =
            addonServiceAsync.update(
                AddonUpdateParams.builder()
                    .id("adn_NX1zdqW4Hbivsqz8vI9dc")
                    .currency(Currency.AED)
                    .description("description")
                    .imageId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .maxQuantity(0)
                    .minQuantity(0)
                    .name("name")
                    .price(0)
                    .addPriceTier(AddonPriceTier.builder().min(0).unitPrice(0).max(0).build())
                    .pricingModel(AddonPricingModel.FLAT)
                    .taxCategory(TaxCategory.DIGITAL_PRODUCTS)
                    .trialBilling(AddonTrialBilling.AT_TRIAL_END)
                    .build()
            )

        val addonResponse = addonResponseFuture.get()
        addonResponse.validate()
    }

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonServiceAsync = client.addons()

        val pageFuture = addonServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonServiceAsync = client.addons()

        val future = addonServiceAsync.delete("adn_NX1zdqW4Hbivsqz8vI9dc")

        val response = future.get()
    }

    @Test
    fun unarchive() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonServiceAsync = client.addons()

        val future = addonServiceAsync.unarchive("adn_NX1zdqW4Hbivsqz8vI9dc")

        val response = future.get()
    }

    @Test
    fun updateImages() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val addonServiceAsync = client.addons()

        val responseFuture = addonServiceAsync.updateImages("adn_NX1zdqW4Hbivsqz8vI9dc")

        val response = responseFuture.get()
        response.validate()
    }
}
