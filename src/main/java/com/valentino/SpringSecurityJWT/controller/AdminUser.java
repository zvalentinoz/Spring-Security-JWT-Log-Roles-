package com.valentino.SpringSecurityJWT.controller;

import com.valentino.SpringSecurityJWT.dto.ReqRes;
import com.valentino.SpringSecurityJWT.entity.Product;
import com.valentino.SpringSecurityJWT.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AdminUser {

    @Autowired
    private ProductRepo productRepo;

    @GetMapping("/public/product")
    public ResponseEntity<Object> getAllProducts() {
        return ResponseEntity.ok(productRepo.findAll());
    }

    @PostMapping("/admin/saveproduct")
    public ResponseEntity<Object> signUp(@RequestBody ReqRes productRequest){
        Product productToSave = new Product();
        productToSave.setName(productRequest.getName());
        return ResponseEntity.ok(productRepo.save(productToSave));
    }

    @GetMapping("/users/alone")
    public ResponseEntity<Object> userAlone() {
        return ResponseEntity.ok("Users alone can acces this ApI only");
    }

    @GetMapping("/adminuser/both")
    public ResponseEntity<Object> bothAdminaAndUsersApi() {
        return ResponseEntity.ok("Both Admin and Users can access this API Only");
    }

}
