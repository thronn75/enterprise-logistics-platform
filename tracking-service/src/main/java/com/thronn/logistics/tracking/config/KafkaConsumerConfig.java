package com.thronn.logistics.tracking.config;

import com.thronn.logistics.tracking.event.ShipmentCreatedEvent;
import com.thronn.logistics.tracking.event.ShipmentStatusChangedEvent;
import java.util.HashMap;
import java.util.Map;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

@Configuration
public class KafkaConsumerConfig
{
    @Bean
    public ConsumerFactory<String, ShipmentCreatedEvent> shipmentCreatedConsumerFactory(
        KafkaProperties kafkaProperties
    )
    {
        Map<String, Object> props = new HashMap<>(kafkaProperties.buildConsumerProperties(null));
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        JsonDeserializer<ShipmentCreatedEvent> deserializer =
            new JsonDeserializer<>(ShipmentCreatedEvent.class);
        deserializer.addTrustedPackages("com.thronn.logistics.tracking.event");
        deserializer.ignoreTypeHeaders();
        return new DefaultKafkaConsumerFactory<>(
            props,
            new StringDeserializer(),
            deserializer
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ShipmentCreatedEvent> shipmentCreatedKafkaListenerContainerFactory(
        ConsumerFactory<String, ShipmentCreatedEvent> shipmentCreatedConsumerFactory
    )
    {
        ConcurrentKafkaListenerContainerFactory<String, ShipmentCreatedEvent> factory =
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(shipmentCreatedConsumerFactory);
        return factory;
    }

    @Bean
    public ConsumerFactory<String, ShipmentStatusChangedEvent> shipmentStatusChangedConsumerFactory(
        KafkaProperties kafkaProperties
    )
    {
        Map<String, Object> props = new HashMap<>(kafkaProperties.buildConsumerProperties(null));
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        JsonDeserializer<ShipmentStatusChangedEvent> deserializer =
            new JsonDeserializer<>(ShipmentStatusChangedEvent.class);
        deserializer.addTrustedPackages("com.thronn.logistics.tracking.event");
        deserializer.ignoreTypeHeaders();
        return new DefaultKafkaConsumerFactory<>(
            props,
            new StringDeserializer(),
            deserializer
        );
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ShipmentStatusChangedEvent> shipmentStatusChangedKafkaListenerContainerFactory(
        ConsumerFactory<String, ShipmentStatusChangedEvent> shipmentStatusChangedConsumerFactory
    )
    {
        ConcurrentKafkaListenerContainerFactory<String, ShipmentStatusChangedEvent> factory =
            new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(shipmentStatusChangedConsumerFactory);
        return factory;
    }
}
