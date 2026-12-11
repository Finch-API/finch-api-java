// File generated from our OpenAPI spec by Stainless.

package com.tryfinch.api.models

import com.tryfinch.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxConnectionAccountUpdateParamsTest {

    @Test
    fun create() {
        SandboxConnectionAccountUpdateParams.builder()
            .addEntityId("550e8400-e29b-41d4-a716-446655440000")
            .connectionStatus(ConnectionStatusType.REAUTH)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SandboxConnectionAccountUpdateParams.builder()
                .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                .connectionStatus(ConnectionStatusType.REAUTH)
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
        val params = SandboxConnectionAccountUpdateParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }

    @Test
    fun body() {
        val params =
            SandboxConnectionAccountUpdateParams.builder()
                .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                .connectionStatus(ConnectionStatusType.REAUTH)
                .build()

        val body = params._body()

        assertThat(body.connectionStatus()).contains(ConnectionStatusType.REAUTH)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = SandboxConnectionAccountUpdateParams.builder().build()

        val body = params._body()
    }
}
