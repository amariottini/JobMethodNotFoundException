package it.amariottini.jobmethodnotfoundexception.shared;

import org.jobrunr.jobs.lambdas.JobRequestHandler;

public interface RichiediDocumentoHandler extends JobRequestHandler<RichiediDocumento> {

    @Override
    default void run(RichiediDocumento jobRequest) {
        throw new UnsupportedOperationException("Not implemented here, implement in consumer");
    }
}
