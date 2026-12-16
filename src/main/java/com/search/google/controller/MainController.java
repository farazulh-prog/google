package com.search.google.controller;

import com.search.google.entity.Google;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

@Controller
public class MainController {

    private String prefix;
    private String text;
    private String urlString;
    private URI uri;
    private URL url;

    @GetMapping("/")
    public String home(Model model) {
        Google google = new Google();
        model.addAttribute("google", google);
        return "google";
    }

    @PostMapping("/search")
    public String search(@ModelAttribute("google") Google google) throws MalformedURLException {

        prefix = "https://www.google.com/search?q=";
        text = google.getSearch();
        urlString = prefix + text;
        uri = UriComponentsBuilder.fromUriString(urlString).build().toUri();
        url = uri.toURL();
        urlString = uri.toString();
        return "redirect:" + urlString;
    }
}
