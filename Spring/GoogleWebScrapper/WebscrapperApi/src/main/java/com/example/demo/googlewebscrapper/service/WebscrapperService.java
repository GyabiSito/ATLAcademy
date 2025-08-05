package com.example.demo.googlewebscrapper.service;


import com.example.demo.googlewebscrapper.models.Webpage;
import com.example.demo.googlewebscrapper.repository.WebpageRepository;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@Service
public class WebscrapperService {

    @Autowired
    private WebpageRepository webpageRepository;

    public void scrapAndSave(String url) throws IOException {
        Document document = Jsoup.connect(url).get();
        String title = document.title();
        String description = document.select("meta[name=description]").attr("content");
        String image = document.select("meta[property=og:image]").attr("content");

        Webpage webpage = new Webpage();
        webpage.setTitle(title);
        webpage.setDescription(description);
        webpage.setPicture(image);
        webpage.setDomain(getDomainFromUrl(url));
        webpage.setUrl(url);

        webpageRepository.save(webpage);
    }

    private String getDomainFromUrl(String url) {
        String domain = url.replaceFirst("^(https?://)?(www.\\.)?", "");
        int index = domain.indexOf("/");
        return (index != -1) ? domain.substring(0, index) : domain;
    }

    public List<String> getAllLinks(String url, String baseDomain) throws IOException {
        List<String> res = new ArrayList<>();
        Document document = Jsoup.connect(url).get();
        Elements links = document.select("a[href]");


        for (Element link : links) {
            String absoluteUrl = link.absUrl("href");

            if (absoluteUrl == null || absoluteUrl.isEmpty()) continue;

            try {
                URI uri = new URI(absoluteUrl);
                String scheme = uri.getScheme();
                String host = uri.getHost();

                if (scheme == null || (!scheme.equals("http") && !scheme.equals("https"))) continue;
                if (host == null || !host.endsWith(baseDomain)) continue;

                if (!res.contains(absoluteUrl)) {
                    res.add(absoluteUrl);
                }
            } catch (Exception e) {

                continue;
            }
        }

        return res;
    }
}
