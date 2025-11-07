Run Kafka lenses after that
/*
*** Run kafka ***
Run Docker image = "apache/Kafka " ID: 3f7b939115cd ->
Give conmtainer name -> port: 9092

* CMD CHECK CONTAINER Running : docker ps

* Run springboot application

* Postman send msg :url 
      post =>

      http://localhost:8080/kafka/publish?message=HelloKafkapostmen

* Check terminal msg received

1) Test Kafka Producer- Consumer {msg send , receive}
   postman:
       
       http://localhost:8080/kafka/publish?message=HelloKafkapostmen

2) Camel - kafka Integrate configuration ( application.yml)