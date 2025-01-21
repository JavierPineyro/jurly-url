package com.javierpineyro.jurly;

import com.javierpineyro.jurly.application.UrlService;
import com.javierpineyro.jurly.infrastructure.persistence.SqliteDatabase;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JurlyApplication {

	public static void main(String[] args) {
		SpringApplication.run(JurlyApplication.class, args);
	}

	@Bean
	public UrlService urlShortenerService(SqliteDatabase sqliteDatabaseRepository){
		return new UrlService(sqliteDatabaseRepository);
	}

}
