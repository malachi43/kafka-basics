## BASIC OF USING APACHE KAFKA

##### STEPS ON HOW TO GET STARTED
- Provide the required configuration for the ```PRODUCER``` AND ```CONSUMER``` in the ```application.properties``` file. In real scenario, the PRODUCER and CONSUMER should be separate services.

- Configure a kafka topic, check the ```com.malachi.kafka.config``` folder for the ```KafkaTopicConfig``` file.

- See the ```com.malachi.kafka.producer``` folder to see how a producer is configured for various type of values (the message to be sent to the consumser).