package it.amariottini.jobmethodnotfoundexception.worker;

import it.amariottini.jobmethodnotfoundexception.shared.RichiediDocumento;
import it.amariottini.jobmethodnotfoundexception.shared.RichiediDocumentoHandler;

public class JobRichiediDocumentoHandler implements RichiediDocumentoHandler {

    @Override
    public void run(RichiediDocumento req) {

        System.out.printf("----> Filed value: "+req.getField()+"\n");
    }
}
