// File generated from our OpenAPI spec by Stainless.

package com.dodopayments.api.services.async.disputes

import com.dodopayments.api.TestServerExtension
import com.dodopayments.api.client.okhttp.DodoPaymentsOkHttpClientAsync
import com.dodopayments.api.models.disputes.evidences.EvidenceRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class EvidenceServiceAsyncTest {

    @Test
    fun retrieve() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val evidenceServiceAsync = client.disputes().evidences()

        val disputeEvidenceFuture =
            evidenceServiceAsync.retrieve(
                EvidenceRetrieveParams.builder()
                    .disputeId("dispute_id")
                    .evidenceId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val disputeEvidence = disputeEvidenceFuture.get()
        disputeEvidence.validate()
    }

    @Test
    fun list() {
        val client =
            DodoPaymentsOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .bearerToken("My Bearer Token")
                .build()
        val evidenceServiceAsync = client.disputes().evidences()

        val pageFuture = evidenceServiceAsync.list("dispute_id")

        val page = pageFuture.get()
        page.response().validate()
    }
}
