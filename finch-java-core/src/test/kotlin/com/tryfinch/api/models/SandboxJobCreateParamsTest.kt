// File generated from our OpenAPI spec by Stainless.

package com.tryfinch.api.models

import com.tryfinch.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxJobCreateParamsTest {

    @Test
    fun create() {
        SandboxJobCreateParams.builder()
            .addEntityId("550e8400-e29b-41d4-a716-446655440000")
            .type(SandboxJobCreateParams.Type.DATA_SYNC_ALL)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SandboxJobCreateParams.builder()
                .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                .type(SandboxJobCreateParams.Type.DATA_SYNC_ALL)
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
            SandboxJobCreateParams.builder().type(SandboxJobCreateParams.Type.DATA_SYNC_ALL).build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }

    @Test
    fun body() {
        val params =
            SandboxJobCreateParams.builder()
                .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                .type(SandboxJobCreateParams.Type.DATA_SYNC_ALL)
                .build()

        val body = params._body()

        assertThat(body.type()).isEqualTo(SandboxJobCreateParams.Type.DATA_SYNC_ALL)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SandboxJobCreateParams.builder().type(SandboxJobCreateParams.Type.DATA_SYNC_ALL).build()

        val body = params._body()

        assertThat(body.type()).isEqualTo(SandboxJobCreateParams.Type.DATA_SYNC_ALL)
    }
}
