package com.dhaya.Ecom_project.Service;


import com.dhaya.Ecom_project.Model.Product;
import com.dhaya.Ecom_project.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

    public List<Product> getAllProducts(){

        return repo.findAll();

    }

    public Product addOneProduct(Product product) {

        return repo.save(product);
    }

    public Product getProductById(int id) {

        return repo.findById(id).orElse(null);
    }

    public Product addProductCart(Product product1, MultipartFile imageFile){

        // Need to get imageName,imageType, and convert into byte format.

        product1.setImageName(imageFile.getOriginalFilename());
        product1.setImageType(imageFile.getContentType());
        try {
            product1.setImageData(imageFile.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return repo.save(product1);





    }

    public Product updateProduct(int id, Product product, MultipartFile imageFile) {


        try {
            product.setImageData(imageFile.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        product.setImageType(imageFile.getContentType());
        product.setImageName(imageFile.getOriginalFilename());

        return repo.save(product);

    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {

        return repo.searchProduct(keyword);
    }
}
