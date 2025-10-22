package com.ecommerce.Controller;
// --- ADD THESE IMPORTS ---
import com.ecommerce.dto.Cart;
import com.ecommerce.dto.CartItem;
// --- END OF ADDED IMPORTS ---

import com.ecommerce.entity.Order;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.EmailService;
import com.ecommerce.service.OrderService; // Also import OrderService
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/user")
@SessionAttributes("shoppingCart")
public class UserController {

    @Autowired private ProductRepository productRepository;
    @Autowired private EmailService emailService;
    @Autowired private OrderService orderService; // Use the OrderService

    // Initialize our new Cart object in the session
    @ModelAttribute("shoppingCart")
    public Cart shoppingCart() {
        return new Cart();
    }

    @GetMapping("/dashboard")
    public String userDashboard(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "user-dashboard";
    }

    // The rest of your controller methods are correct...
    // I have updated the checkout method to use the OrderService

    @PostMapping("/checkout")
    public String checkout(@ModelAttribute("shoppingCart") Cart cart,
                           Authentication authentication,
                           RedirectAttributes redirectAttributes,
                           SessionStatus sessionStatus) {

        if (cart.getItems().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Cannot checkout with an empty cart.");
            return "redirect:/user/cart";
        }

        try {
            Order order = orderService.placeOrder(cart, authentication.getName());

            // Send confirmation email
            emailService.sendOrderEmail(authentication.getName(), "Order #" + order.getId() + " Confirmed", "Thank you for your purchase!");

            sessionStatus.setComplete(); // Clear cart on success
            redirectAttributes.addFlashAttribute("success", "Order placed successfully! Order ID: " + order.getId());
            return "redirect:/user/orders";

        } catch (RuntimeException e) { // Catch potential errors like insufficient stock
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/user/cart";
        }
    }

    // ... other methods ...
}