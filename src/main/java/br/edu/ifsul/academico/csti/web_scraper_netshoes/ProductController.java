package br.edu.ifsul.academico.csti.web_scraper_netshoes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/scrape")
    public ProductModel getProduct(@RequestParam String url) {
        try {
            System.out.println(productService.getProductDetails(url));
            return productService.getProductDetails(url);
        } catch (Exception e) {
            System.err.println("Erro ao extrair dados da URL: " + e);
            return null;
        }
    }
}