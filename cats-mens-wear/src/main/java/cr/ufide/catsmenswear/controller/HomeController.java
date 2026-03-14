package cr.ufide.catsmenswear.controller;

import cr.ufide.catsmenswear.entity.Product;
import cr.ufide.catsmenswear.exception.NotFoundException;
import cr.ufide.catsmenswear.service.DesignService;
import cr.ufide.catsmenswear.service.ProductService;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class HomeController {

    private final ProductService productService;
    private final DesignService designService;

    public HomeController(ProductService ps, DesignService ds) {
        this.productService = ps;
        this.designService  = ds;
    }

    @GetMapping
    public String home(@RequestParam(required=false) String q,
                       @RequestParam(required=false) String talla,
                       @RequestParam(required=false) String color,
                       Model model) {

        List<Product> products = (q != null && !q.isBlank())
                ? productService.search(q)
                : productService.listAll();

        if ((talla != null && !talla.isBlank()) || (color != null && !color.isBlank())) {
            products = productService.filter(talla, color);
        }

        model.addAttribute("products", products);
        model.addAttribute("designs", designService.listAll());
        return "product/list";
    }

    @GetMapping("/product/{id}")
    public String detail(@PathVariable String id, Model model) {
        Product p = productService.get(id)
            .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        model.addAttribute("product", p);
        model.addAttribute("designs", designService.listAll());
        return "product/detail";
    }
}