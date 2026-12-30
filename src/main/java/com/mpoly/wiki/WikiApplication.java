// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Starting point of the BIT235 wiki application (Assessment 2, Part B).
 * Running main() starts the embedded Tomcat server on port 8081 and creates
 * every controller, service and repository bean in this package.
 */
@SpringBootApplication
public class WikiApplication {

    public static void main(String[] args) {
        // Hand control to Spring Boot; this does not return until the app stops.
        SpringApplication.run(WikiApplication.class, args);
    }
}
