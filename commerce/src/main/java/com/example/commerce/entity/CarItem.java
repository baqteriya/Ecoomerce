@GetMapping("/cart/add/{id}")
public String addToCart(@PathVariable Long id,
                        @ModelAttribute("cart") List<Product> cart) {
    Product product = productRepository.findById(id).orElseThrow();
    if (product.getStock() > 0) {
        cart.add(product);
        product.setStock(product.getStock() - 1); // Reduce stock
        productRepository.save(product);
    }
    return "redirect:/user/cart";
}