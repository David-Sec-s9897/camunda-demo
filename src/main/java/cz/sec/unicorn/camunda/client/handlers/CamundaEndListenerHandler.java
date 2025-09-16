package cz.sec.unicorn.camunda.client.handlers;

import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.api.worker.JobClient;
import io.camunda.client.api.worker.JobHandler;


import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;


public class CamundaEndListenerHandler implements JobHandler {
    Logger log = Logger.getLogger(CamundaEndListenerHandler.class.getName());

    @Override
    public void handle(JobClient client, ActivatedJob job) {
        log.log(Level.FINE, "CamundaEndListenerHandler.handle {}", job);
        client.newCompleteCommand(job.getKey()).variable("end", LocalDateTime.now()).send().join();
    }
}
