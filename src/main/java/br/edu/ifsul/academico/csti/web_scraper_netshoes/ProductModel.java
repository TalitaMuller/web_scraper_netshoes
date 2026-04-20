package br.edu.ifsul.academico.csti.web_scraper_netshoes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductModel {

    private String title;
    private String price;
    private String description;
    private String imageUrl;

    @Override
    public String toString() {
        return String.format(
                "\n=== PRODUCT DATA ===\n" +
                        "Title: %s\n" +
                        "Price: %s\n" +
                        "Image: %s\n" +
                        "Description: %s\n" +
                        "====================",
                title, price, imageUrl, description
        );
    }

}