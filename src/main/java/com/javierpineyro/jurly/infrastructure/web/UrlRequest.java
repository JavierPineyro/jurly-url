package com.javierpineyro.jurly.infrastructure.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UrlRequest {

    @NotBlank(message = "La URL no puede estar vacía")
    @Pattern(regexp = "^(http|https)://.*$", message = "La URL debe comenzar con http o https")
    private String original;

    @NotBlank(message = "El slug no puede estar vacío")
    private String slug;

    public UrlRequest(String original, String slug){
        this.slug = slug;
        this.original = original;
    }

    public String getOriginal(){
        return this.original;
    }
    public void setOriginal(String originalUrl){
        this.original = originalUrl;
    }

    public String getSlug() {
        return this.slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }
}
