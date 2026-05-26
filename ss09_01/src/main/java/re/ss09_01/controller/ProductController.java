package re.ss09_01.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private static final Logger logger =
            LoggerFactory.getLogger(ProductController.class);

    @GetMapping("/{id}")
    public String getProduct(
            @PathVariable Long id
    ){

        logger.info(
                "Lấy sản phẩm id: {}",
                id
        );

        return "Product " + id;
    }
}