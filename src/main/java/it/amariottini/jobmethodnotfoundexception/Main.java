package it.amariottini.jobmethodnotfoundexception;

public class Main {
    static void main(String[] args) throws Exception {

        RichiediDocumento req = new RichiediDocumento("test");

        JobExecutor.executeJob(req);
    }
}
