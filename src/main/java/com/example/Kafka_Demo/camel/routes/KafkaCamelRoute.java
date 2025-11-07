package com.example.Kafka_Demo.camel.routes;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component  //  Required to let Spring Boot detect this as a Camel route
public class KafkaCamelRoute extends RouteBuilder {  //  Must extend RouteBuilder

    @Value("${spring.kafka.bootstrap-servers}")
    private String kafkaBrokers;

    @Value("${kafka.input-topic}")
    private String inputTopic;

    @Value("${kafka.output-topic}")
    private String outputTopic;

    @Override
    public void configure() {

        //  Global error handler
        onException(Exception.class)
                .maximumRedeliveries(3)
                .redeliveryDelay(2000)
                .log(" Error processing message: ${exception.message}");

        //  Camel route
   //     from("kafka:" + inputTopic + "?brokers=" + kafkaBrokers)
      from("kafka:input-topic?brokers=localhost:9092")
                .routeId("camel-kafka-route")
                .log(" [Camel] Received from Kafka topic '" + inputTopic + "': ${body}")
                .process(exchange -> {
                    String body = exchange.getIn().getBody(String.class);
                    String transformed = "Processed by Camel: " + body.toUpperCase();
                    exchange.getMessage().setBody(transformed);
                })
                .log(" [Camel] Transformed message: ${body}")
                .to("kafka:" + outputTopic + "?brokers=" + kafkaBrokers)
                .log(" [Camel] Sent to Kafka topic '" + outputTopic + "'");
    }
}
