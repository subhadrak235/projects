package org.conductor.demos.kafka;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;

public class ProducerDemo {
    private static final Logger log = LoggerFactory.getLogger(ProducerDemo.class.getSimpleName());
    public static void main(String[] args) {
        log.info("Hello World");

        //Create Producer Properties
        Properties properties = new Properties();

        // Connect to Localhost
        properties.setProperty("bootstrap.servers","127.0.0.1:9092");


        // set Producer Properties
        properties.setProperty("key.serializer", StringSerializer.class.getName());
        properties.setProperty("value.serializer", StringSerializer.class.getName());


        // Create the Producer
        KafkaProducer<String,String> producer = new KafkaProducer<>(properties);

        // Create a Producer Record
        ProducerRecord<String,String> producerRecord = new ProducerRecord<>("demo_java"," Hello World");

        // Send data
        producer.send(producerRecord);

        // Tell the producer to send all data and block until done --> Synchronous
        producer.flush();

        //Flush and close the Producer
        producer.close();

    }
}
