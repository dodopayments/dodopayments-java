// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.payouts.breakup

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.api.parallel.ResourceLock

@ExtendWith(TestServerExtension::class)
@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class DetailServiceAsyncTest {

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val detailServiceAsync = client.payouts().breakup().details()

        val pageFuture = detailServiceAsync.list("pyt_zFTrrn4sk3x3y2vjDBW3T")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun downloadCsv() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val detailServiceAsync = client.payouts().breakup().details()

        val future = detailServiceAsync.downloadCsv("pyt_zFTrrn4sk3x3y2vjDBW3T")

        val response = future.get()
    }

    @Test
    fun downloadXlsx(wmRuntimeInfo: WireMockRuntimeInfo) {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .bearerToken("My Bearer Token")
                .build()
        val detailServiceAsync = client.payouts().breakup().details()
        stubFor(get(anyUrl()).willReturn(ok().withBody("abc")))

        val responseFuture = detailServiceAsync.downloadXlsx("pyt_zFTrrn4sk3x3y2vjDBW3T")

        val response = responseFuture.get()
        assertThat(response.body()).hasContent("abc")
    }
}
