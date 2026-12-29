// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Thrown when an article or category id does not exist. The annotation turns
 * it into a 404 response, which Spring Boot shows with the error page.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
