package it.amariottini.jobmethodnotfoundexception;

import org.jobrunr.jobs.lambdas.JobRequest;

public class RichiediDocumento implements JobRequest {

    private String field;

    public RichiediDocumento(String value) {
        this.field = value;
    }

    @Override
    public Class<JobRichiediDocumentoHandler> getJobRequestHandler() {
        return JobRichiediDocumentoHandler.class;
    }

    public String getField() {
        return field;
    }

}
