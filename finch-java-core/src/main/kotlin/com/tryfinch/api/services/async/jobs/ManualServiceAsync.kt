// File generated from our OpenAPI spec by Stainless.

package com.tryfinch.api.services.async.jobs

import com.tryfinch.api.core.ClientOptions
import com.tryfinch.api.core.RequestOptions
import com.tryfinch.api.core.http.HttpResponseFor
import com.tryfinch.api.models.JobManualRetrieveParams
import com.tryfinch.api.models.ManualAsyncJob
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ManualServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ManualServiceAsync

    /**
     * Check the status and outcome of a job by `job_id`. This includes all deductions jobs
     * including those for both automated and assisted integrations. `finch_code` is not only for
     * errors. A successful individual result (`201` or `200`) may include `finch_code:
     * pending_employer_approval` when the payroll system may still require an admin to approve the
     * deduction change. The job `status` stays `complete`. Finch does not send a later
     * confirmation. To confirm the change took effect, read the enrollment back until it matches
     * the requested change.
     */
    fun retrieve(jobId: String): CompletableFuture<ManualAsyncJob> =
        retrieve(jobId, JobManualRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        jobId: String,
        params: JobManualRetrieveParams = JobManualRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ManualAsyncJob> =
        retrieve(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        jobId: String,
        params: JobManualRetrieveParams = JobManualRetrieveParams.none(),
    ): CompletableFuture<ManualAsyncJob> = retrieve(jobId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: JobManualRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ManualAsyncJob>

    /** @see retrieve */
    fun retrieve(params: JobManualRetrieveParams): CompletableFuture<ManualAsyncJob> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(jobId: String, requestOptions: RequestOptions): CompletableFuture<ManualAsyncJob> =
        retrieve(jobId, JobManualRetrieveParams.none(), requestOptions)

    /**
     * A view of [ManualServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ManualServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /jobs/manual/{job_id}`, but is otherwise the same as
         * [ManualServiceAsync.retrieve].
         */
        fun retrieve(jobId: String): CompletableFuture<HttpResponseFor<ManualAsyncJob>> =
            retrieve(jobId, JobManualRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            jobId: String,
            params: JobManualRetrieveParams = JobManualRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ManualAsyncJob>> =
            retrieve(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            jobId: String,
            params: JobManualRetrieveParams = JobManualRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<ManualAsyncJob>> =
            retrieve(jobId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: JobManualRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ManualAsyncJob>>

        /** @see retrieve */
        fun retrieve(
            params: JobManualRetrieveParams
        ): CompletableFuture<HttpResponseFor<ManualAsyncJob>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ManualAsyncJob>> =
            retrieve(jobId, JobManualRetrieveParams.none(), requestOptions)
    }
}
