// File generated from our OpenAPI spec by Stainless.

package com.tryfinch.api.models

import com.tryfinch.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class JobAutomatedCreateParamsTest {

    @Test
    fun create() {
        JobAutomatedCreateParams.builder()
            .addEntityId("550e8400-e29b-41d4-a716-446655440000")
            .bodyDataSyncAll()
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            JobAutomatedCreateParams.builder()
                .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                .bodyDataSyncAll()
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("entity_ids[]", "550e8400-e29b-41d4-a716-446655440000")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = JobAutomatedCreateParams.builder().bodyDataSyncAll().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }

    @Test
    fun body() {
        val params =
            JobAutomatedCreateParams.builder()
                .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                .bodyDataSyncAll()
                .build()

        val body = params._body()

        assertThat(body).isEqualTo(JobAutomatedCreateParams.Body.ofDataSyncAll())
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = JobAutomatedCreateParams.builder().bodyDataSyncAll().build()

        val body = params._body()

        assertThat(body).isEqualTo(JobAutomatedCreateParams.Body.ofDataSyncAll())
    }
}
