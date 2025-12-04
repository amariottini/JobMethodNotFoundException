package it.amariottini.jobmethodnotfoundexception;

import it.amariottini.jobmethodnotfoundexception.worker.CustomJobActivator;
import org.jobrunr.configuration.JobRunr;
import org.jobrunr.jobs.JobId;
import org.jobrunr.jobs.lambdas.JobRequest;
import org.jobrunr.scheduling.BackgroundJobRequest;
import org.jobrunr.scheduling.JobBuilder;
import org.jobrunr.storage.InMemoryStorageProvider;

public class JobExecutor {

    public static void executeJob(JobRequest request) throws InterruptedException {
        start();

        JobId jobId = BackgroundJobRequest.create(JobBuilder.aJob().withJobRequest(request).withAmountOfRetries(0));

        waitForJobCompletion(jobId);

        JobRunr.destroy();
    }

    private static void start() {
        JobRunr.configure()
                .useJobActivator(new CustomJobActivator())
                .useStorageProvider(new InMemoryStorageProvider())
                .useBackgroundJobServer()
                .initialize();

    }

    private static void waitForJobCompletion(JobId jobId) throws InterruptedException {
        var storageProvider = JobRunr.getBackgroundJobServer().getStorageProvider();

        while (true) {
            var job = storageProvider.getJobById(jobId);
            if (job.getJobState().getName().name().equals("SUCCEEDED") ||
                job.getJobState().getName().name().equals("FAILED")) {
                break;
            }
            Thread.sleep(1000);
        }
    }

}
