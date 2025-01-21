package com.javierpineyro.jurly.infrastructure.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UrlRequest {

    @NotBlank(message = "La URL no puede estar vacía")
    @Pattern(regexp = "^(http|https)://.*$", message = "La URL debe comenzar con http o https")
    private String original;

    public UrlRequest(String original){
        this.original = original;
    }

    public String getOriginal(){
        return this.original;
    }
    public void setOriginal(String originalUrl){
        this.original = originalUrl;
    }

}
