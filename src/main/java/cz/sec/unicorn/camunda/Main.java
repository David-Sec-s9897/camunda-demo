package cz.sec.unicorn.camunda;

import cz.sec.unicorn.camunda.client.handlers.CheckActivationHandler;
import cz.sec.unicorn.camunda.client.handlers.ValidationHandler;
import io.camunda.client.CamundaClient;
import io.camunda.client.api.response.Topology;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello world!");
        CamundaClient client = CamundaClientProvider.createCamundaClient(CamundaClientProvider.AuthMethod.OIDC);

     client.newWorker()
                .jobType("tp-sta-checkActivationHandler")
                .handler(new CheckActivationHandler())
                .open();

     client.newWorker()
                .jobType("tp-sta-validationHandler")
                .handler(new ValidationHandler())
                .open();

        Topology topology = client.newTopologyRequest().send().join();
        System.out.println(topology);

        //ProcessInstanceEvent instanceEvent = client.newCreateInstanceCommand().bpmnProcessId("Process_18wyvlc").latestVersion().variable("start", LocalDateTime.now()).send().join();
        //Long processInstanceKey = instanceEvent.getProcessInstanceKey();
        //System.out.println(instanceEvent);
    }
}
