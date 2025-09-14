package com.javierpineyro.jurly.infrastructure.web;

import com.javierpineyro.jurly.application.UrlService;
import com.javierpineyro.jurly.domain.Url;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
//@RequestMapping("/api")
public class UrlController {

    private final UrlService urlService;

    public UrlController (UrlService urlService){
        this.urlService = urlService;
    }

    @PostMapping("/api/short")
    public ResponseEntity<?> shortenUrl(@Valid @RequestBody UrlRequest urlReq, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
        }

        try{
            String shortedUrl = urlService.shorten(urlReq.getOriginal(), urlReq.getSlug());
            return ResponseEntity.ok(shortedUrl);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }

    @GetMapping("/{shorted}")
    public ResponseEntity<Url> getUrl(@PathVariable String shorted){
        String originalUrl = urlService.getOriginalUrl(shorted);
        return ResponseEntity.ok(new Url(originalUrl, shorted));
    }

}
