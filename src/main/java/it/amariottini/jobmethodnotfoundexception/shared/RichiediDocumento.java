package it.amariottini.jobmethodnotfoundexception.shared;

import org.jobrunr.jobs.lambdas.JobRequest;

public class RichiediDocumento implements JobRequest {

    private String field;

    public RichiediDocumento(String value) {
        this.field = value;
    }

    @Override
    public Class<RichiediDocumentoHandler> getJobRequestHandler() {
        return RichiediDocumentoHandler.class;
    }

    public String getField() {
        return field;
    }

}
