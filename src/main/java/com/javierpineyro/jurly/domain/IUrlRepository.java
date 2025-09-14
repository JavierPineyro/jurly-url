package com.javierpineyro.jurly.domain;

import java.util.Optional;

public interface IUrlRepository {
    public void save(Url url);
    public Optional<Url> findShortUrl(String shortUrl);
    public Optional<String> checkIfAlreadyExist(String shorted);
}
