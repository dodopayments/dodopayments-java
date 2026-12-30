// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.models.disputes.DisputeChallengeParams
import com.dodopayments.api.models.disputes.evidences.EvidenceFileInput
import com.dodopayments.api.models.disputes.evidences.EvidenceFileType
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class DisputeServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val disputeServiceAsync = client.disputes()

        val getDisputeFuture = disputeServiceAsync.retrieve("dispute_id")

        val getDispute = getDisputeFuture.get()
        getDispute.validate()
    }

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val disputeServiceAsync = client.disputes()

        val pageFuture = disputeServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun accept() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val disputeServiceAsync = client.disputes()

        val getDisputeFuture = disputeServiceAsync.accept("dispute_id")

        val getDispute = getDisputeFuture.get()
        getDispute.validate()
    }

    @Test
    fun challenge() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val disputeServiceAsync = client.disputes()

        val getDisputeFuture =
            disputeServiceAsync.challenge(
                DisputeChallengeParams.builder()
                    .disputeId("dispute_id")
                    .addFile(
                        EvidenceFileInput.builder()
                            .fileId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .fileName("file_name")
                            .evidenceType(EvidenceFileType.RECEIPT)
                            .build()
                    )
                    .productServiceDetails("product_service_details")
                    .productType("product_type")
                    .reasonToWin("reason_to_win")
                    .remarks("remarks")
                    .build()
            )

        val getDispute = getDisputeFuture.get()
        getDispute.validate()
    }
}
