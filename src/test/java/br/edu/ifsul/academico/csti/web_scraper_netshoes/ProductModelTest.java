package br.edu.ifsul.academico.csti.web_scraper_netshoes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductModelTest {

    @Test
    public void testProductModelData() {
        ProductModel product = new ProductModel(
                "Tênis Teste",
                "R$ 100,00",
                "Descrição Teste",
                "http://image.com"
        );

        assertEquals("Tênis Teste", product.getTitle());
        assertEquals("R$ 100,00", product.getPrice());
        assertNotNull(product.toString());
        assertTrue(product.toString().contains("Tênis Teste"));
    }
}