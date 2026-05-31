
package com.metroride.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MetroController {

    @GetMapping("/metro")
    public String getMetroInfo() {
        return "Metro timings are available";
    }
}
