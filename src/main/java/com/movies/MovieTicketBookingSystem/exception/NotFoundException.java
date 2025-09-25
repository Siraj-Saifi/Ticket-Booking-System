//package com.movies.MovieTicketBookingSystem.exception;
//
//public class NotFoundException extends RuntimeException{
//
//    private final String message;
//
//    public NotFoundException(String message) {
//        super(message);
//        this.message = message;
//    }
//}


package com.movies.MovieTicketBookingSystem.exception;

public class NotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L; // recommended

    public NotFoundException(String message) {
        super(message); // RuntimeException already stores the message
    }
}
