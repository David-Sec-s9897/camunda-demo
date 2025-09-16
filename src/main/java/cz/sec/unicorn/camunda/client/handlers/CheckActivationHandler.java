package cz.sec.unicorn.camunda.client.handlers;

import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.api.worker.JobClient;
import io.camunda.client.api.worker.JobHandler;

public class CheckActivationHandler implements JobHandler {
    @Override
    public void handle(JobClient client, ActivatedJob job) throws Exception {
        System.out.println("CheckActivationHandler started");
        client.newCompleteCommand(job.getKey()).variable("active", true).send().join();
        System.out.println("CheckActivationHandler finished");
    }
}
