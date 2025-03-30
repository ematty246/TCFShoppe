package com.tcf.userservice.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private List<Map<String, String>> users = new ArrayList<>(Arrays.asList(
            Map.of("id", "1", "name", "John Doe", "address", "123 Main St"),
            Map.of("id", "2", "name", "Matthew", "address", "456 Elm St"),
            Map.of("id", "3", "name", "Alice", "address", "789 Pine St"),
            Map.of("id", "4", "name", "Bob", "address", "321 Oak St")));

    @GetMapping
    public List<Map<String, String>> getUsers() {
        return users;
    }

    @PostMapping
    public Map<String, String> addUser(@RequestBody Map<String, String> user) {
        users.add(user);
        return Map.of("message", "User added successfully", "id", user.get("id"));
    }

    @PostMapping("/{userId}/order")
    public Map<String, String> placeOrder(@PathVariable String userId, @RequestBody Map<String, String> order) {
        Optional<Map<String, String>> user = users.stream()
                .filter(u -> u.get("id").equals(userId))
                .findFirst();

        if (user.isPresent()) {
            order.put("deliveryAddress", user.get().get("address"));
            return Map.of(
                    "message", "Order placed successfully",
                    "userId", userId,
                    "product", order.get("product"),
                    "quantity", order.get("quantity"),
                    "deliveryAddress", user.get().get("address"));
        } else {
            return Map.of("error", "User not found");
        }
    }

    // Explicitly handle OPTIONS requests to prevent CORS errors
    @RequestMapping(value = "{userId}/order", method = RequestMethod.OPTIONS)
    public void handleOptions() {
        // No implementation needed
    }
}
