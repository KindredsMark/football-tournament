package it.uniroma3.footballtournament.exception;


import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;



@ControllerAdvice
public class GlobalExceptionHandler {



    /*
     * Gestione risorse non trovate
     *
     * Esempio:
     * /tournaments/999
     */


    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleResourceNotFound(
            ResourceNotFoundException exception,
            Model model) {


        model.addAttribute(
                "message",
                exception.getMessage()
        );


        return "error";

    }



    /*
     * Gestione errori generici
     */


    @ExceptionHandler(Exception.class)
    public String handleGenericError(
            Exception exception,
            Model model) {


        model.addAttribute(
                "message",
                "Si è verificato un errore inatteso"
        );


        return "error";

    }


}