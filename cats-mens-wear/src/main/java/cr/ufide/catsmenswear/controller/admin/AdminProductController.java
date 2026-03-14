package cr.ufide.catsmenswear.controller.admin;

import cr.ufide.catsmenswear.entity.Product;
import cr.ufide.catsmenswear.exception.NotFoundException;
import cr.ufide.catsmenswear.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/products")
@PreAuthorize("hasRole('ADMIN')")
public class AdminProductController {

    private final ProductService productService;

    public AdminProductController(ProductService ps) {
        this.productService = ps;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productService.listAll());
        return "admin/product-list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("product", new Product());
        return "admin/product-form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("product") Product product, BindingResult br) {
        if (br.hasErrors()) return "admin/product-form";
        productService.createOrUpdate(product);
        return "redirect:/admin/products";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable String id, Model model) {
        Product p = productService.get(id).orElseThrow(() -> new NotFoundException("No existe"));
        model.addAttribute("product", p);
        return "admin/product-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable String id,
                         @Valid @ModelAttribute("product") Product product,
                         BindingResult br) {
        if (br.hasErrors()) return "admin/product-form";
        product.setId(id);
        productService.createOrUpdate(product);
        return "redirect:/admin/products";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id) {
        productService.delete(id);
        return "redirect:/admin/products";
    }
}