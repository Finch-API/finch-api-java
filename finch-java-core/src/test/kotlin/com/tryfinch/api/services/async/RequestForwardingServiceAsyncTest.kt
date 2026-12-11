// File generated from our OpenAPI spec by Stainless.

package com.tryfinch.api.services.async

import com.tryfinch.api.TestServerExtension
import com.tryfinch.api.client.okhttp.FinchOkHttpClientAsync
import com.tryfinch.api.core.JsonValue
import com.tryfinch.api.models.RequestForwardingForwardParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class RequestForwardingServiceAsyncTest {

    @Test
    fun forward() {
        val client =
            FinchOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .accessToken("My Access Token")
                .build()
        val requestForwardingServiceAsync = client.requestForwarding()

        val responseFuture =
            requestForwardingServiceAsync.forward(
                RequestForwardingForwardParams.builder()
                    .addEntityId("550e8400-e29b-41d4-a716-446655440000")
                    .method("method")
                    .route("route")
                    .data("data")
                    .params(
                        RequestForwardingForwardParams.Params.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .requestHeaders(
                        RequestForwardingForwardParams.RequestHeaders.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
