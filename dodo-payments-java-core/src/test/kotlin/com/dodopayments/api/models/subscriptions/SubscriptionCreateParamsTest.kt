// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.models.subscriptions

import com.dodopayments.api.core.JsonValue
import com.dodopayments.api.models.misc.CountryCode
import com.dodopayments.api.models.misc.Currency
import com.dodopayments.api.models.misc.Metadata
import com.dodopayments.api.models.payments.AttachExistingCustomer
import com.dodopayments.api.models.payments.BillingAddress
import com.dodopayments.api.models.payments.CustomerRequest
import com.dodopayments.api.models.payments.OneTimeProductCartItem
import com.dodopayments.api.models.payments.PaymentMethodTypes
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SubscriptionCreateParamsTest {

    @Test
    fun create() {
        SubscriptionCreateParams.builder()
            .billing(
                BillingAddress.builder()
                    .country(CountryCode.AF)
                    .city("city")
                    .state("state")
                    .street("street")
                    .zipcode("zipcode")
                    .build()
            )
            .customer(AttachExistingCustomer.builder().customerId("customer_id").build())
            .productId("product_id")
            .quantity(0)
            .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
            .allowUpsell(true)
            .addAllowedPaymentMethodType(PaymentMethodTypes.ACH)
            .billingCurrency(Currency.AED)
            .customerBusinessName("customer_business_name")
            .discountCode("discount_code")
            .addDiscountCode("string")
            .force3ds(true)
            .mandateMinAmountInrPaise(0)
            .metadata(
                Metadata.builder().putAdditionalProperty("foo", JsonValue.from("string")).build()
            )
            .onDemand(
                OnDemandSubscription.builder()
                    .mandateOnly(true)
                    .adaptiveCurrencyFeesInclusive(true)
                    .productCurrency(Currency.AED)
                    .productDescription("product_description")
                    .productPrice(0)
                    .build()
            )
            .addOneTimeProductCart(
                OneTimeProductCartItem.builder()
                    .productId("product_id")
                    .quantity(0)
                    .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                    .amount(0)
                    .build()
            )
            .paymentLink(true)
            .paymentMethodId("payment_method_id")
            .redirectImmediately(true)
            .requirePhoneNumber(true)
            .returnUrl("return_url")
            .shortLink(true)
            .showSavedPaymentMethods(true)
            .taxId("tax_id")
            .trialPeriodDays(0)
            .build()
    }

    @Test
    fun body() {
        val params =
            SubscriptionCreateParams.builder()
                .billing(
                    BillingAddress.builder()
                        .country(CountryCode.AF)
                        .city("city")
                        .state("state")
                        .street("street")
                        .zipcode("zipcode")
                        .build()
                )
                .customer(AttachExistingCustomer.builder().customerId("customer_id").build())
                .productId("product_id")
                .quantity(0)
                .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                .allowUpsell(true)
                .addAllowedPaymentMethodType(PaymentMethodTypes.ACH)
                .billingCurrency(Currency.AED)
                .customerBusinessName("customer_business_name")
                .discountCode("discount_code")
                .addDiscountCode("string")
                .force3ds(true)
                .mandateMinAmountInrPaise(0)
                .metadata(
                    Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .onDemand(
                    OnDemandSubscription.builder()
                        .mandateOnly(true)
                        .adaptiveCurrencyFeesInclusive(true)
                        .productCurrency(Currency.AED)
                        .productDescription("product_description")
                        .productPrice(0)
                        .build()
                )
                .addOneTimeProductCart(
                    OneTimeProductCartItem.builder()
                        .productId("product_id")
                        .quantity(0)
                        .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                        .amount(0)
                        .build()
                )
                .paymentLink(true)
                .paymentMethodId("payment_method_id")
                .redirectImmediately(true)
                .requirePhoneNumber(true)
                .returnUrl("return_url")
                .shortLink(true)
                .showSavedPaymentMethods(true)
                .taxId("tax_id")
                .trialPeriodDays(0)
                .build()

        val body = params._body()

        assertThat(body.billing())
            .isEqualTo(
                BillingAddress.builder()
                    .country(CountryCode.AF)
                    .city("city")
                    .state("state")
                    .street("street")
                    .zipcode("zipcode")
                    .build()
            )
        assertThat(body.customer())
            .isEqualTo(
                CustomerRequest.ofAttachExistingCustomer(
                    AttachExistingCustomer.builder().customerId("customer_id").build()
                )
            )
        assertThat(body.productId()).isEqualTo("product_id")
        assertThat(body.quantity()).isEqualTo(0)
        assertThat(body.addons().getOrNull())
            .containsExactly(AttachAddon.builder().addonId("addon_id").quantity(0).build())
        assertThat(body.allowUpsell()).contains(true)
        assertThat(body.allowedPaymentMethodTypes().getOrNull())
            .containsExactly(PaymentMethodTypes.ACH)
        assertThat(body.billingCurrency()).contains(Currency.AED)
        assertThat(body.customerBusinessName()).contains("customer_business_name")
        assertThat(body.discountCode()).contains("discount_code")
        assertThat(body.discountCodes().getOrNull()).containsExactly("string")
        assertThat(body.force3ds()).contains(true)
        assertThat(body.mandateMinAmountInrPaise()).contains(0)
        assertThat(body.metadata())
            .contains(
                Metadata.builder().putAdditionalProperty("foo", JsonValue.from("string")).build()
            )
        assertThat(body.onDemand())
            .contains(
                OnDemandSubscription.builder()
                    .mandateOnly(true)
                    .adaptiveCurrencyFeesInclusive(true)
                    .productCurrency(Currency.AED)
                    .productDescription("product_description")
                    .productPrice(0)
                    .build()
            )
        assertThat(body.oneTimeProductCart().getOrNull())
            .containsExactly(
                OneTimeProductCartItem.builder()
                    .productId("product_id")
                    .quantity(0)
                    .addAddon(AttachAddon.builder().addonId("addon_id").quantity(0).build())
                    .amount(0)
                    .build()
            )
        assertThat(body.paymentLink()).contains(true)
        assertThat(body.paymentMethodId()).contains("payment_method_id")
        assertThat(body.redirectImmediately()).contains(true)
        assertThat(body.requirePhoneNumber()).contains(true)
        assertThat(body.returnUrl()).contains("return_url")
        assertThat(body.shortLink()).contains(true)
        assertThat(body.showSavedPaymentMethods()).contains(true)
        assertThat(body.taxId()).contains("tax_id")
        assertThat(body.trialPeriodDays()).contains(0)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SubscriptionCreateParams.builder()
                .billing(BillingAddress.builder().country(CountryCode.AF).build())
                .customer(AttachExistingCustomer.builder().customerId("customer_id").build())
                .productId("product_id")
                .quantity(0)
                .build()

        val body = params._body()

        assertThat(body.billing())
            .isEqualTo(BillingAddress.builder().country(CountryCode.AF).build())
        assertThat(body.customer())
            .isEqualTo(
                CustomerRequest.ofAttachExistingCustomer(
                    AttachExistingCustomer.builder().customerId("customer_id").build()
                )
            )
        assertThat(body.productId()).isEqualTo("product_id")
        assertThat(body.quantity()).isEqualTo(0)
    }
}
