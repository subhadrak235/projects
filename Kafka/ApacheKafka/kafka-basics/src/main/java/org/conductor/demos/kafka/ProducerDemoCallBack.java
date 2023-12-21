package org.conductor.demos.kafka;

import org.apache.kafka.clients.producer.*;
import org.apache.kafka.common.serialization.StringSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;

public class ProducerDemoCallBack {
    private static final Logger log = LoggerFactory.getLogger(ProducerDemoCallBack.class.getSimpleName());
    public static void main(String[] args) {
        log.info("Producer Callback");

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
        for (int j=0;j<10;j++)
        {
            System.out.println("Partition Change");
            for (int i = 0; i < 30; i++) {
                ProducerRecord<String, String> producerRecord = new ProducerRecord<>("demo_java", "Hello world" + i);
                // Send data
                producer.send(producerRecord, new Callback() {
                    @Override
                    public void onCompletion(RecordMetadata metadata, Exception e) {
                        if (e == null) {
                            log.info("Recieved new data" + "\n" +
                                    "Topic: " + metadata.topic() + "\n" +
                                    "Partitions: " + metadata.partition() + "\n" +
                                    "Offsets: " + metadata.offset() + "\n" +
                                    "TimeStamp: " + metadata.timestamp());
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
