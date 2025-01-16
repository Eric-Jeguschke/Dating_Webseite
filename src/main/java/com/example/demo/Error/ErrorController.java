package com.example.demo.Error;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;


// von Philip Neugebauer
@ControllerAdvice
public class ErrorController {

    // Fehlerbehandlung für 404
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFoundException(Model model) {
        model.addAttribute("errorMessage", "Oh nein! Diese Seite konnte nicht gefunden werden.");
        return "404";  // Dies lädt die "404.html" Seite
    }

    // Fehlerbehandlung für 500
    @ExceptionHandler(Throwable.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleServerError(Model model) {
        model.addAttribute("errorMessage", "Ups! Ein unerwarteter Fehler ist aufgetreten.");
        return "500";  // Dies lädt die "500.html" Seite (diese müsstest du erstellen)
    }
}
