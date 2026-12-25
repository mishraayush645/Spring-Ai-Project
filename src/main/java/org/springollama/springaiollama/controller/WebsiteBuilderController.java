package org.springollama.springaiollama.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springollama.springaiollama.service.WebsiteBuilderService;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/website")
public class WebsiteBuilderController {

    private WebsiteBuilderService websiteBuilderService;

    public WebsiteBuilderController(WebsiteBuilderService websiteBuilderService){
        this .websiteBuilderService = websiteBuilderService;

    }

    @PostMapping
    public Flux<String> generateWebsite(@RequestBody String message){
        return websiteBuilderService.generateWebsite(message);
    }




}
