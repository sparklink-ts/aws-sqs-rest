package org.sparklink.awssqsrest.controller;

import io.awspring.cloud.sqs.annotation.SqsListener;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/rest-api-aws-sqs")
public class AwsSQSRestController {


    Logger logger = LoggerFactory.getLogger(AwsSQSRestController.class);

    @Autowired
    private SqsTemplate sqsTemplate;

    @Value("${cloud.aws.end-point.uri}")
    private String endPoint;

    @Value("${cloud.aws.sqs.queue-name}")
    private String queueName;

    @GetMapping("/send/{message}")
    public String sendMessageToFIFOQueue(@PathVariable String message){
        sqsTemplate.send(sqsSendOptions -> sqsSendOptions.queue(queueName).payload(message));

        logger.info("Queue Name : " + queueName);
        logger.info(message + " -- message sent successfully to the FIFO Queue");
        return "Queue Name : " + queueName + " :::: " + message + " -- message sent successfully to the FIFO Queue";
    }


    /*@SqsListener(queueName)
    public void loadMessageFromSQS(String messages){
        logger.info("Message from FIFO SQS Queue {} : " + messages);
    }*/




}
