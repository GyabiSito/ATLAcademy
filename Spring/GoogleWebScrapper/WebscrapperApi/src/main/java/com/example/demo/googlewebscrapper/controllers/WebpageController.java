package com.example.demo.googlewebscrapper.controllers;

import com.example.demo.googlewebscrapper.models.Webpage;
import com.example.demo.googlewebscrapper.repository.WebpageRepository;
import com.example.demo.googlewebscrapper.service.CrowlerService;
import com.example.demo.googlewebscrapper.service.WebscrapperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins="*")
@RequestMapping("/api")
public class WebpageController {

    @Autowired
    WebpageRepository repository;

    @Autowired
    WebscrapperService webscrapperService;

    @Autowired
    CrowlerService crowlerService;


    @GetMapping("/search")
    public Page<Webpage> search(@RequestParam String query, @RequestParam int page) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("ranking").descending());
        return repository.searchByText(query, pageable);
    }


    @GetMapping("/webscrapper")
    public void webscrapper(@RequestParam("url") String url) throws IOException {
        webscrapperService.scrapAndSave(url);
    }

    @GetMapping("/start")
    public void webscrapper() throws IOException {
        crowlerService.start();
    }
}
