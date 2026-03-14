package cr.ufide.catsmenswear.controller;

import cr.ufide.catsmenswear.dto.Cart;
import cr.ufide.catsmenswear.dto.CartItem;
import cr.ufide.catsmenswear.entity.Design;
import cr.ufide.catsmenswear.service.DesignService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/cart")
@SessionAttributes("cart")
public class CartController {

    private final DesignService designService;

    public CartController(DesignService designService) {
        this.designService = designService;
    }

    @ModelAttribute("cart")
    public Cart cart() { return new Cart(); }

    @PostMapping("/add")
    public String addToCart(@Valid CartItem item, BindingResult br,
                            @ModelAttribute("cart") Cart cart,
                            RedirectAttributes ra) {
        if (br.hasErrors()) {
            ra.addFlashAttribute("error", "Datos inválidos del artículo");
            return "redirect:/";
        }
        cart.addItem(item);
        ra.addFlashAttribute("msg", "Producto agregado al carrito");
        return "redirect:/cart";
    }

    @GetMapping
    public String viewCart(@ModelAttribute("cart") Cart cart, Model model) {
        Map<String, String> designNames = designService.listAll().stream()
                .collect(Collectors.toMap(Design::getId, Design::getName));
        model.addAttribute("designNames", designNames);
        model.addAttribute("cart", cart);
        return "cart/cart";
    }

    @PostMapping("/update/{index}")
    public String update(@PathVariable int index, @RequestParam int quantity,
                         @ModelAttribute("cart") Cart cart) {
        cart.updateQuantity(index, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/remove/{index}")
    public String remove(@PathVariable int index,
                         @ModelAttribute("cart") Cart cart) {
        cart.remove(index);
        return "redirect:/cart";
    }

    @GetMapping("/checkout")
    public String checkout(@ModelAttribute("cart") Cart cart, Model model) {
        model.addAttribute("total", cart.getTotal());
        return "cart/checkout";
    }

    @PostMapping("/confirm")
    public String confirm(@ModelAttribute("cart") Cart cart, RedirectAttributes ra) {
        ra.addFlashAttribute("msg", "¡Pedido confirmado! Recibirás un comprobante.");
        cart.getItems().clear();
        return "redirect:/receipt";
    }
}