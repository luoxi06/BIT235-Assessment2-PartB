// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.exception;

/**
 * Thrown when the values typed into a form do not pass validation. The message
 * is written for the user and is shown on the form again.
 */
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}
