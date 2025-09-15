package com.learnjavaandangular.ecommerce.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.learnjavaandangular.ecommerce.entity.Product;

@CrossOrigin
public interface ProductRepoistry extends JpaRepository<
Product,Long >{


    Page<Product> findByCategoryId(@Param("id")int id,Pageable page);

    Page<Product> findByNameContaining(@Param("name")String name,Pageable pageable);

}
