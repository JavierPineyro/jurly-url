package com.javierpineyro.jurly.application;

import com.javierpineyro.jurly.domain.IUrlRepository;
import com.javierpineyro.jurly.domain.Url;

import java.util.UUID;

public class UrlService {
    private final IUrlRepository urlRepository;

    public UrlService(IUrlRepository urlRepository){
        this.urlRepository = urlRepository;
    }

    public String shorten (String originalUrl){
        String shortedUrl = UUID.randomUUID().toString().substring(0,6);
        urlRepository.save(new Url(originalUrl, shortedUrl));
        return shortedUrl;
    }

    public String getOriginalUrl(String shortUrl){
        return urlRepository.findShortUrl(shortUrl)
                .map(Url::original)
                .orElseThrow(()-> new IllegalArgumentException("Short URL not found"));
    }


}
