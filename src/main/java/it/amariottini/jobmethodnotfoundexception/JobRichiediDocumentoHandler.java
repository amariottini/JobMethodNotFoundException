package it.amariottini.jobmethodnotfoundexception;

import org.jobrunr.jobs.lambdas.JobRequestHandler;

public class JobRichiediDocumentoHandler implements JobRequestHandler<RichiediDocumento> {

    @Override
    public void run(RichiediDocumento req) {

        System.out.printf("Filed value: "+req.getField());
    }
}
