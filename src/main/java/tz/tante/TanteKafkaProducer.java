package tz.tante;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;

import java.util.Properties;

public class TanteKafkaProducer
{
  private final Producer<String, String> producer;
  public TanteKafkaProducer(Properties props)
  {
    producer = new KafkaProducer<>(props);
  }

  public void produceMessage(String topic, String message)
  {
    ProducerRecord<String, String> recordMessage = new ProducerRecord<>(topic, message);
    producer.send(recordMessage);
  }
}
