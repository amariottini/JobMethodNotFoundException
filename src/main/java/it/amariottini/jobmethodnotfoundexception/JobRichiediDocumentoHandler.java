package it.amariottini.jobmethodnotfoundexception;

public class JobRichiediDocumentoHandler implements RichiediDocumentoHandler {

    @Override
    public void run(RichiediDocumento req) {

        System.out.printf("Filed value: "+req.getField());
    }
}
