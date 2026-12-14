package uz.pdp.controller;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Locale;
import java.util.Objects;

@Controller
public class HomeController {


    private final MessageSource messageSource;

    public HomeController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }



    @ResponseBody
    @GetMapping("/i18n")
    public String i18n(@CookieValue("language") String language, @RequestParam(value = "lang", required = false) String lang) {

        String s = Objects.requireNonNullElse(lang, language);

        String message = messageSource.getMessage("welcome", null, Locale.forLanguageTag(s));

        System.out.println(message);

        return "Hello";
    }







}
