package org.barros.nexoraconfigserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@EnableConfigServer
@SpringBootApplication
public class NexoraConfigServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(NexoraConfigServerApplication.class, args);
    }

}
