package org.springollama.springaiollama.controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springollama.springaiollama.service.WebsiteBuilderService;

@Controller
@RequestMapping("/weather")

public class WebsiteBuilderController {

    private WebsiteBuilderService websiteBuilderService;

    public WebsiteBuilderController(WebsiteBuilderService websiteBuilderService){
        this .websiteBuilderService = websiteBuilderService;

    }

    @PostMapping
    public String generateWebsite(@RequestBody String message){
        return websiteBuilderService.generateWebsite(message);
    }




}
