package com.dhaya.Ecom_project.Controller;

import com.dhaya.Ecom_project.Model.Product;
import com.dhaya.Ecom_project.Service.ProductService;
import lombok.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.ResourceBundle;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService service;


    @GetMapping("/products")  //get status code for every action by using ('RESPONSE ENTITY")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }
    @PostMapping("/products")
    public Product addOneProduct(@RequestBody Product product) {
        return service.addOneProduct(product);
    }

    @GetMapping("product/{id}") // here as per front end code(localhost:8080/product/{id})
    public ResponseEntity<Product> getProductById(@PathVariable int id){

        Product product= service.getProductById(id);

        if(product!=null){
            return new ResponseEntity<>(product,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @SneakyThrows
    @PostMapping("/product")
    public ResponseEntity<?> addProductCart(@RequestPart Product product,
                                  @RequestPart MultipartFile imageFile){


        try{

            Product product1= service.addProductCart(product,imageFile);
            return new ResponseEntity<>(product1,HttpStatus.CREATED);
        }
        catch (Exception e){

            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }



    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductI(@PathVariable int productId){

        Product product=service.getProductById(productId);

        byte[] imagefile= product.getImageData();

        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(imagefile);//
    }


    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart Product product,
                                                @RequestPart MultipartFile imageFile ){

        Product product2=null;
        try{
            product2= service.updateProduct(id,product,imageFile);
        }
        catch (Exception e){
            return new ResponseEntity<>("Failed to update",HttpStatus.BAD_REQUEST);
        }

        if(product2!=null){
            return new ResponseEntity<>("Updated",HttpStatus.OK);

        }else{
            return new ResponseEntity<>("Failed to Update",HttpStatus.BAD_REQUEST);
        }

    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){


        Product product1= service.getProductById(id);

        if(product1!=null){
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);

        }
        else {
            return new ResponseEntity<>("Product Not Found", HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
        List<Product> products=service.searchProduct(keyword);

        return new ResponseEntity<>(products,HttpStatus.OK);
    }



}
