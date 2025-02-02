package pdp.uz.debt_market.common;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pdp.uz.debt_market.exception.RecordNotFoundException;

import java.util.List;

@RestControllerAdvice
public class CommonExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse methodArgumentNotValidException(MethodArgumentNotValidException exception) {
        List<ErrorResponseField> errorResponseFields = exception.getBindingResult().getFieldErrors().stream().map(error -> ErrorResponseField.builder()
                .field(error.getField())
                .message(error.getDefaultMessage())
                .build()).toList();

        return ErrorResponse.builder()
                .message(exception.getMessage())
                .fields(errorResponseFields)
                .build();
    }

    @ExceptionHandler(RecordNotFoundException.class)
    public ErrorResponse recordNotFoundException(RecordNotFoundException exception) {
        return ErrorResponse.builder()
                .message(exception.getMessage())
                .build();
    }
}
