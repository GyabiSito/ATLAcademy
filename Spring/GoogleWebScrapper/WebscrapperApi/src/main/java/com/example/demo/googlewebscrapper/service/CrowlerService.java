package com.example.demo.googlewebscrapper.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CrowlerService {

    @Autowired
    private WebscrapperService webscrapperService;

    public void start() throws IOException {
        String initialLink = "https://www.elpais.com.uy/";
        String baseDomain = "elpais.com.uy";
        Set<String> visited = new HashSet<>();
        getScrapedLinks(initialLink, visited, baseDomain);
    }

    public void getScrapedLinks(String url, Set<String> visited, String baseDomain) throws IOException {
        if (visited.contains(url)) return;

        visited.add(url);
        webscrapperService.scrapAndSave(url);

        List<String> links = webscrapperService.getAllLinks(url, baseDomain);
        links.stream().parallel().forEach(link -> {
            try {
                getScrapedLinks(link,visited,baseDomain);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }
}