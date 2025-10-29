package com.valentino.SpringSecurityJWT.controller;

import com.valentino.SpringSecurityJWT.dto.ReqRes;
import com.valentino.SpringSecurityJWT.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;


    @PostMapping("/signup")
    public ResponseEntity<ReqRes> signUp(@RequestBody ReqRes singUpRequest){
        return ResponseEntity.ok(authService.signUp(singUpRequest));
    }

    @PostMapping("/signin")
    public ResponseEntity<ReqRes> signIn(@RequestBody ReqRes singInRequest){
        return ResponseEntity.ok(authService.signUp(singInRequest));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ReqRes> refreshToken(@RequestBody ReqRes refreshTokenRequest) {
            return ResponseEntity.ok(authService.refreshToken(refreshTokenRequest));
    }

}
