package tz.tante;

import java.util.Properties;


public class Main
{
  public static void main(String[] args)
  {
    Properties props = new Properties();
    props.put("bootstrap.servers", "localhost:9092");
    props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
    props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");

    TanteKafkaProducer kafkaProducer = new TanteKafkaProducer(props);
    kafkaProducer.produceMessage("tante-topic", "hello");

  }
}