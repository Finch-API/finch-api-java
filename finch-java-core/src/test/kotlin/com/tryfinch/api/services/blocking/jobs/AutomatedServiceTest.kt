// File generated from our OpenAPI spec by Stainless.

package com.tryfinch.api.services.blocking.jobs

import com.tryfinch.api.TestServerExtension
import com.tryfinch.api.client.okhttp.FinchOkHttpClient
import com.tryfinch.api.models.JobAutomatedCreateParams
import com.tryfinch.api.models.JobAutomatedListParams
import com.tryfinch.api.models.JobAutomatedRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class AutomatedServiceTest {

    @Test
    fun create() {
        val client =
            FinchOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .accessToken("My Access Token")
                .build()
        val automatedService = client.jobs().automated()

        val automated =
            automatedService.create(
                JobAutomatedCreateParams.builder()
                    .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                    .bodyDataSyncAll()
                    .build()
            )

        automated.validate()
    }

    @Test
    fun retrieve() {
        val client =
            FinchOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .accessToken("My Access Token")
                .build()
        val automatedService = client.jobs().automated()

        val automatedAsyncJob =
            automatedService.retrieve(
                JobAutomatedRetrieveParams.builder()
                    .jobId("job_id")
                    .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                    .build()
            )

        automatedAsyncJob.validate()
    }

    @Test
    fun list() {
        val client =
            FinchOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .accessToken("My Access Token")
                .build()
        val automatedService = client.jobs().automated()

        val automateds =
            automatedService.list(
                JobAutomatedListParams.builder()
                    .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                    .limit(0L)
                    .offset(0L)
                    .build()
            )

        automateds.validate()
    }
}
