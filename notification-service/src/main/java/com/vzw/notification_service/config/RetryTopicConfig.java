package com.vzw.notification_service.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaRetryTopic;
import org.springframework.kafka.retrytopic.RetryTopicConfigurationBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.retrytopic.RetryTopicConfiguration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

@Configuration
@EnableKafkaRetryTopic
public class RetryTopicConfig {

    // ⭐ REQUIRED for Spring Kafka 4+
    @Bean
    public TaskScheduler taskScheduler() {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        scheduler.setPoolSize(2);
        scheduler.setThreadNamePrefix("retry-scheduler-");
        scheduler.initialize();
        return scheduler;
    }

    @Bean
    public RetryTopicConfiguration retryTopicConfiguration(
            KafkaTemplate<String, Object> kafkaTemplate) {

        return RetryTopicConfigurationBuilder
                .newInstance()
                .maxAttempts(3)      // total attempts = 1 + retries
                .fixedBackOff(3000)  // 3 seconds delay
                .create(kafkaTemplate);
    }
}