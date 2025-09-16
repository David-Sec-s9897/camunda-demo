package cz.sec.unicorn.camunda.client.handlers;

import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.api.worker.JobClient;
import io.camunda.client.api.worker.JobHandler;


public class ValidationHandler implements JobHandler {

    @Override
    public void handle(JobClient client, ActivatedJob job) {
        System.out.println("ValidationHandler started");
        client.newCompleteCommand(job.getKey()).variable("valid", true).send().join();
        System.out.println("ValidationHandler finished");

    }
}
