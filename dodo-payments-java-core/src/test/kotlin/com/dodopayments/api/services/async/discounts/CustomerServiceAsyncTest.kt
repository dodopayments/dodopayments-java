// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.discounts

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.models.discounts.customers.CustomerAttachParams
import com.dodopayments.api.models.discounts.customers.CustomerDetachParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CustomerServiceAsyncTest {

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val customerServiceAsync = client.discounts().customers()

        val pageFuture = customerServiceAsync.list("discount_id")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun attach() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val customerServiceAsync = client.discounts().customers()

        val responseFuture =
            customerServiceAsync.attach(
                CustomerAttachParams.builder()
                    .discountId("discount_id")
                    .addCustomerId("string")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Test
    fun detach() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val customerServiceAsync = client.discounts().customers()

        val future =
            customerServiceAsync.detach(
                CustomerDetachParams.builder()
                    .discountId("discount_id")
                    .customerId("customer_id")
                    .build()
            )

        val response = future.get()
    }
}
