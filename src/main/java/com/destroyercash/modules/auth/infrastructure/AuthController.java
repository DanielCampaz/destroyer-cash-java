package com.destroyercash.modules.auth.infrastructure;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("auth")
class AuthController {

    @GetMapping
    public String get() {
        return "Auth";
    }
}