package com.valentino.SpringSecurityJWT.repository;

import com.valentino.SpringSecurityJWT.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo  extends JpaRepository<Product,Integer> {

}
