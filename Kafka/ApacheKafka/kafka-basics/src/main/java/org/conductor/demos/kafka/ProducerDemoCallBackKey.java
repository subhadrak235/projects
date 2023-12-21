package org.conductor.demos.kafka;

import org.apache.kafka.clients.producer.Callback;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.serialization.StringSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;

public class ProducerDemoCallBackKey {
    private static final Logger log = LoggerFactory.getLogger(ProducerDemoCallBackKey.class.getSimpleName());
    public static void main(String[] args) {
        log.info("Producer Key Callback");


        //Create Producer Properties
        Properties properties = new Properties();

        // Connect to Localhost
        properties.setProperty("bootstrap.servers","127.0.0.1:9092");


        // set Producer Properties
        properties.setProperty("key.serializer", StringSerializer.class.getName());
        properties.setProperty("value.serializer", StringSerializer.class.getName());
        properties.setProperty("batch.size", "400");
        //  properties.setProperty("partitioner.class", RoundRobinPartitioner.class.getName());

        // Create the Producer
        KafkaProducer<String,String> producer = new KafkaProducer<>(properties);

        // Create a Producer Record
        for (int j=0;j<2;j++)
        {
            System.out.println("Partition Change");
            for (int i = 0; i < 10; i++) {

                String topic = "demo_java";
                String key = "id_" + i;
                String value = "Hello World" + i;
                ProducerRecord<String, String> producerRecord = new ProducerRecord<>(topic,key,value);
                // Send data
                producer.send(producerRecord, new Callback() {
                    @Override
                    public void onCompletion(RecordMetadata metadata, Exception e) {
                        if (e == null) {
                            log.info("Topic: " + metadata.topic() + "|" +
                                    "Key: " + key + "|" +
                                    "Partitions: " + metadata.partition());
                        } else
                            log.error("Exception occured", e);
                    }
                });
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        // Tell the producer to send all data and block until done --> Synchronous
        producer.flush();

        //Flush and close the Producer
        producer.close();

    }
}
