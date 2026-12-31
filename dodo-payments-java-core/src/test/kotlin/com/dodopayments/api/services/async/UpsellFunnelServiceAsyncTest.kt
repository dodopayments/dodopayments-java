// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.models.upsellfunnels.UpsellDraftOffer
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelCreateParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelDraft
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveProductOptionsParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelRetrieveReportParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelTrigger
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUpdateDraftParams
import com.dodopayments.api.models.upsellfunnels.UpsellFunnelUpdateParams
import com.dodopayments.api.models.upsellfunnels.UpsellOfferAddon
import com.dodopayments.api.models.upsellfunnels.UpsellOfferKind
import com.dodopayments.api.models.upsellfunnels.UpsellTriggerScope
import java.time.OffsetDateTime
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class UpsellFunnelServiceAsyncTest {

    @Test
    fun create() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnelFuture =
            upsellFunnelServiceAsync.create(UpsellFunnelCreateParams.builder().name("name").build())

        val upsellFunnel = upsellFunnelFuture.get()
        upsellFunnel.validate()
    }

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnelFuture = upsellFunnelServiceAsync.retrieve("id")

        val upsellFunnel = upsellFunnelFuture.get()
        upsellFunnel.validate()
    }

    @Test
    fun update() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnelFuture =
            upsellFunnelServiceAsync.update(
                UpsellFunnelUpdateParams.builder().id("id").name("name").build()
            )

        val upsellFunnel = upsellFunnelFuture.get()
        upsellFunnel.validate()
    }

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val pageFuture = upsellFunnelServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun archive() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnelFuture = upsellFunnelServiceAsync.archive("id")

        val upsellFunnel = upsellFunnelFuture.get()
        upsellFunnel.validate()
    }

    @Test
    fun publish() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnelFuture = upsellFunnelServiceAsync.publish("id")

        val upsellFunnel = upsellFunnelFuture.get()
        upsellFunnel.validate()
    }

    @Test
    fun restore() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnelFuture = upsellFunnelServiceAsync.restore("id")

        val upsellFunnel = upsellFunnelFuture.get()
        upsellFunnel.validate()
    }

    @Test
    fun retrieveProductOptions() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellProductOptionsFuture =
            upsellFunnelServiceAsync.retrieveProductOptions(
                UpsellFunnelRetrieveProductOptionsParams.builder()
                    .upgradeFrom("upgrade_from")
                    .build()
            )

        val upsellProductOptions = upsellProductOptionsFuture.get()
        upsellProductOptions.validate()
    }

    @Test
    fun retrieveReport() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellReportFuture =
            upsellFunnelServiceAsync.retrieveReport(
                UpsellFunnelRetrieveReportParams.builder()
                    .id("id")
                    .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .version(0)
                    .build()
            )

        val upsellReport = upsellReportFuture.get()
        upsellReport.validate()
    }

    @Test
    fun unpublish() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnelFuture = upsellFunnelServiceAsync.unpublish("id")

        val upsellFunnel = upsellFunnelFuture.get()
        upsellFunnel.validate()
    }

    @Test
    fun updateDraft() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val upsellFunnelServiceAsync = client.upsellFunnels()

        val upsellFunnelFuture =
            upsellFunnelServiceAsync.updateDraft(
                UpsellFunnelUpdateDraftParams.builder()
                    .id("id")
                    .upsellFunnelDraft(
                        UpsellFunnelDraft.builder()
                            .addOffer(
                                UpsellDraftOffer.builder()
                                    .key("key")
                                    .kind(UpsellOfferKind.PURCHASE)
                                    .productId("product_id")
                                    .accepted("accepted")
                                    .addAddon(
                                        UpsellOfferAddon.builder()
                                            .addonId("addon_id")
                                            .defaultQuantity(0)
                                            .maxQuantity(0)
                                            .build()
                                    )
                                    .oneClickAvailableCondition(
                                        JsonValue.from(mapOf<String, Any>())
                                    )
                                    .declined("declined")
                                    .discountId("discount_id")
                                    .headline("headline")
                                    .timerSeconds(0)
                                    .build()
                            )
                            .addTrigger(
                                UpsellFunnelTrigger.builder()
                                    .refId("ref_id")
                                    .scope(UpsellTriggerScope.PRODUCT)
                                    .build()
                            )
                            .firstOffer("first_offer")
                            .build()
                    )
                    .build()
            )

        val upsellFunnel = upsellFunnelFuture.get()
        upsellFunnel.validate()
    }
}
