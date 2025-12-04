package it.amariottini.jobmethodnotfoundexception.app;

import it.amariottini.jobmethodnotfoundexception.JobExecutor;
import it.amariottini.jobmethodnotfoundexception.shared.RichiediDocumento;

public class Main {
    static void main(String[] args) throws Exception {

        RichiediDocumento req = new RichiediDocumento("test");

        JobExecutor.executeJob(req);
    }
}
