package com.pmnato.fortus.shared.controller;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.pmnato.fortus.shared.commons.constants.EntityRoutes.HOME_ROUTE;

@RestController
public class HomeController {

	@GetMapping({"/", HOME_ROUTE})
    public ResponseEntity<Void> home() {
        return ResponseEntity.status(HttpStatus.FOUND)
				.location(URI.create("/swagger-ui/index.html"))
                .build();
    }
}
