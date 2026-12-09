// File generated from our OpenAPI spec by Stainless.

package com.tryfinch.api.models

import com.tryfinch.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxJobConfigurationUpdateParamsTest {

    @Test
    fun create() {
        SandboxJobConfigurationUpdateParams.builder()
            .addEntityId("550e8400-e29b-41d4-a716-446655440000")
            .sandboxJobConfiguration(
                SandboxJobConfiguration.builder()
                    .completionStatus(SandboxJobConfiguration.CompletionStatus.COMPLETE)
                    .type(SandboxJobConfiguration.Type.DATA_SYNC_ALL)
                    .build()
            )
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SandboxJobConfigurationUpdateParams.builder()
                .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                .sandboxJobConfiguration(
                    SandboxJobConfiguration.builder()
                        .completionStatus(SandboxJobConfiguration.CompletionStatus.COMPLETE)
                        .type(SandboxJobConfiguration.Type.DATA_SYNC_ALL)
                        .build()
                )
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
        val params =
            SandboxJobConfigurationUpdateParams.builder()
                .sandboxJobConfiguration(
                    SandboxJobConfiguration.builder()
                        .completionStatus(SandboxJobConfiguration.CompletionStatus.COMPLETE)
                        .type(SandboxJobConfiguration.Type.DATA_SYNC_ALL)
                        .build()
                )
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }

    @Test
    fun body() {
        val params =
            SandboxJobConfigurationUpdateParams.builder()
                .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                .sandboxJobConfiguration(
                    SandboxJobConfiguration.builder()
                        .completionStatus(SandboxJobConfiguration.CompletionStatus.COMPLETE)
                        .type(SandboxJobConfiguration.Type.DATA_SYNC_ALL)
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                SandboxJobConfiguration.builder()
                    .completionStatus(SandboxJobConfiguration.CompletionStatus.COMPLETE)
                    .type(SandboxJobConfiguration.Type.DATA_SYNC_ALL)
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SandboxJobConfigurationUpdateParams.builder()
                .sandboxJobConfiguration(
                    SandboxJobConfiguration.builder()
                        .completionStatus(SandboxJobConfiguration.CompletionStatus.COMPLETE)
                        .type(SandboxJobConfiguration.Type.DATA_SYNC_ALL)
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                SandboxJobConfiguration.builder()
                    .completionStatus(SandboxJobConfiguration.CompletionStatus.COMPLETE)
                    .type(SandboxJobConfiguration.Type.DATA_SYNC_ALL)
                    .build()
            )
    }
}
