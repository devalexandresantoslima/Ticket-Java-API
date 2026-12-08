package com.devalexandrelima.ticket_api.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/orden")
public class OrdenController {

    @PostMapping
    public String createOrden() {
        return "";
    }
}
