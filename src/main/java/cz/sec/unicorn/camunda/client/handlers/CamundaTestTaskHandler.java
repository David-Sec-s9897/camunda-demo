package cz.sec.unicorn.camunda.client.handlers;

import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.api.worker.JobClient;
import io.camunda.client.api.worker.JobHandler;

import java.util.logging.Level;
import java.util.logging.Logger;

public class CamundaTestTaskHandler implements JobHandler {

    Logger log = Logger.getLogger(CamundaTestTaskHandler.class.getName());

    @Override
    public void handle(JobClient client, ActivatedJob job) {
        log.log(Level.FINE, "CamundaTestTaskHandler.handle {}", job);
        log.log(Level.INFO,"(" + job.getKey() + ") Handling job: " + job.getType() + " - start: " + job.getVariable("start"));
        client.newCompleteCommand(job.getKey()).send().join();
    }
}
