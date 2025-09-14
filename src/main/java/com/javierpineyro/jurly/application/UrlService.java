package com.javierpineyro.jurly.application;

import com.javierpineyro.jurly.domain.IUrlRepository;
import com.javierpineyro.jurly.domain.Url;

import java.util.Optional;
import java.util.UUID;

public class UrlService {
    private final IUrlRepository urlRepository;

    public UrlService(IUrlRepository urlRepository){
        this.urlRepository = urlRepository;
    }

    public String shorten (String originalUrl, String slugUrl){
        Optional<String> slugAlreadyExist = urlRepository.checkIfAlreadyExist(slugUrl);

        if(!slugAlreadyExist.isEmpty()){
            String message = String.format("El SLUG: %s ya existe, debe de ser un slug único", slugUrl);
            throw new RuntimeException(message);
        }

        urlRepository.save(new Url(originalUrl, slugUrl));
        return slugUrl;
    }

    public String getOriginalUrl(String shortUrl){
        return urlRepository.findShortUrl(shortUrl)
                .map(Url::original)
                .orElseThrow(()-> new IllegalArgumentException("Short URL not found"));
    }
}
