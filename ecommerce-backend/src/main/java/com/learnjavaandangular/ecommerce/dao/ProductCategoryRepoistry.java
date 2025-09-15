package com.learnjavaandangular.ecommerce.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.learnjavaandangular.ecommerce.entity.ProductCategory;

@CrossOrigin
@RepositoryRestResource(collectionResourceRel="productCategory",path="product-category")
public interface  ProductCategoryRepoistry  extends JpaRepository<
ProductCategory, Long>{

}
