package org.example.session09.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    private static final String CART_ATTRIBUTE = "cart";

    // Thêm sản phẩm vào giỏ hàng
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam String productName, HttpSession session) {

        // Lấy giỏ hàng từ session, nếu chưa có thì tạo mới
        List<String> cart = (List<String>) session.getAttribute(CART_ATTRIBUTE);

        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute(CART_ATTRIBUTE, cart);
        }

        cart.add(productName);

        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {

        List<String> cart = (List<String>) session.getAttribute(CART_ATTRIBUTE);

        if (cart == null) {
            cart = new ArrayList<>();
        }

        model.addAttribute("cartItems", cart);
        model.addAttribute("cartSize", cart.size());

        return "checkout";   // trả về view checkout.html (Thymeleaf)
    }
}