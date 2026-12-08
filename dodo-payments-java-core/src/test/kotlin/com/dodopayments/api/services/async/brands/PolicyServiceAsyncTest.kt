// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.brands

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.models.brands.policies.PolicyUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class PolicyServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val policyServiceAsync = client.brands().policies()

        val brandPoliciesFuture = policyServiceAsync.retrieve("brnd_8dFiAW42v28JzhlVSocjq")

        val brandPolicies = brandPoliciesFuture.get()
        brandPolicies.validate()
    }

    @Test
    fun update() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val policyServiceAsync = client.brands().policies()

        val brandPoliciesFuture =
            policyServiceAsync.update(
                PolicyUpdateParams.builder()
                    .id("brnd_8dFiAW42v28JzhlVSocjq")
                    .termsOfService("terms_of_service")
                    .privacyPolicy("privacy_policy")
                    .refundPolicy("refund_policy")
                    .build()
            )

        val brandPolicies = brandPoliciesFuture.get()
        brandPolicies.validate()
    }
}
