package ch.supsi.web.cardgames.exception;


import ch.supsi.web.cardgames.model.User;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalControllerExceptionHandler {
    @ExceptionHandler(BadRequestException.class)
    public String handleBadRequest(BadRequestException e, Model model) {
        System.out.println("BadRequestException: "+ e.toString());

        model.addAttribute("errorMessage", e.getMessage());
        model.addAttribute("user", new User());
        return "register";
    }
}
