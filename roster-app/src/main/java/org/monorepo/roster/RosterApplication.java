package org.monorepo.roster;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class RosterApplication {

    static void main(String[] args) {

        SpringApplication.run(RosterApplication.class, args);
        log.info("========> RosterApplication startup <========");
    }

}
