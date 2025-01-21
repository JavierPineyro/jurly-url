package com.javierpineyro.jurly.infrastructure.persistence;

import jakarta.persistence.*;

@Entity(name = "url")
public class UrlEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String original;

    @Column(nullable = false, unique = true)
    private String shorted;

    public UrlEntity(){}
    public UrlEntity(String originalUrl, String shortedUrl){
        this.original = originalUrl;
        this.shorted = shortedUrl;
    }

    public String getOriginal(){
        return original;
    }

    public String getShorted(){
        return shorted;
    }
}