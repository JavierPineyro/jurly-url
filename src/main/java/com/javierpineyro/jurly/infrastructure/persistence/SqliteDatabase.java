package com.javierpineyro.jurly.infrastructure.persistence;

import com.javierpineyro.jurly.domain.IUrlRepository;
import com.javierpineyro.jurly.domain.Url;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Primary
public class SqliteDatabase implements IUrlRepository {
    private final SpringUrlRepository springUrlRepository;

    public SqliteDatabase(SpringUrlRepository springUrlRepository){
        this.springUrlRepository = springUrlRepository;
    }

    @Override
    public void save(Url url) {
        UrlEntity urlEntity = new UrlEntity(url.original(), url.shorted());
        springUrlRepository.save(urlEntity);
    }

    @Override
    public Optional<Url> findShortUrl(String shortUrl) {
        return springUrlRepository.findByShorted(shortUrl)
                .map((entity)-> new Url(entity.getOriginal(), entity.getShorted()));
    }

    @Override
    public Optional<String> checkIfAlreadyExist(String shorted) {
        return springUrlRepository.checkIfAlreadyExist(shorted);
    }
}
