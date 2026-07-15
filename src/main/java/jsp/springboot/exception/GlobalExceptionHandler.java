package jsp.springboot.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;

// Global exception handler class
// This class handles all exceptions across the application
@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    // ===================== HANDLE ID NOT FOUND =====================

    // This method handles IdNotFoundException
    @ExceptionHandler(IdNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> handleINFE(IdNotFoundException exception) {

        ResponseStructure<String> res = new ResponseStructure<>();

        res.setStatusCode(HttpStatus.NOT_FOUND.value());
        res.setMessage(exception.getMessage());
        res.setData("Failure");

        // Return response with HTTP status
        return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
    }

    // ===================== HANDLE NO RECORD AVAILABLE =====================

    // This method handles NoRecordAvailableException
    @ExceptionHandler(NoRecordAvailableException.class)
    public ResponseEntity<ResponseStructure<List<Book>>> handleNRAE(NoRecordAvailableException exc) {

        ResponseStructure<List<Book>> res = new ResponseStructure<>();

        res.setStatusCode(HttpStatus.NOT_FOUND.value());
        res.setMessage(exc.getMessage());
        res.setData(null);

        return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
    }
}