package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CatalogTest {
    private Catalog tesCatalog; 
    private Catalog testCatalog2;

    @BeforeEach
    void runBefore() {
        tesCatalog = new Catalog();
        testCatalog2 = new Catalog();
    }

    @Test
    void testContructor() {
        
    }
}   
