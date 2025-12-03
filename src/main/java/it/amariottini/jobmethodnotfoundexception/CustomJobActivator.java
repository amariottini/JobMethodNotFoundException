package it.amariottini.jobmethodnotfoundexception;

import org.jobrunr.server.JobActivator;
import org.jobrunr.server.JobActivatorShutdownException;

import java.util.HashMap;
import java.util.Map;

public class CustomJobActivator implements JobActivator {
    private final Map<Class<?>, Class<?>> jobToHandlerMap = new HashMap<>();

    public CustomJobActivator() {
        jobToHandlerMap.put(RichiediDocumentoHandler.class, JobRichiediDocumentoHandler.class);
    }

    @Override
    public <T> T activateJob(Class<T> type) throws JobActivatorShutdownException {
        for (Class<?> jobHandlerClass : jobToHandlerMap.values()) {
            if (type.isAssignableFrom(jobHandlerClass)) {
                try {
                    return type.cast(jobHandlerClass.getDeclaredConstructor().newInstance());
                } catch (Exception e) {
                    throw new JobActivatorShutdownException("Job handler class " + jobHandlerClass.getName() + " does not have a constructor with a single Configuration parameter", e);
                }
            }
        }
        throw new JobActivatorShutdownException("Unknown job type: " + type.getName(), null);
    }
}
