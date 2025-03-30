package com.tcf.orderservice.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Arrays;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/orders")
public class OrderController {

    @GetMapping
    public List<String> getOrders() {
        return Arrays.asList(
                "Order 1: Laptop - $1200", "Order 2: Phone - $800", "Order 3: Headphones - $150",
                "Order 4: Tablet - $500",
                "Order 5: Smartwatch - $250", "Order 6: Monitor - $300", "Order 7: Keyboard - $50",
                "Order 8: Mouse - $40",
                "Order 9: Printer - $200", "Order 10: Router - $100", "Order 11: Hard Drive - $120",
                "Order 12: SSD - $180",
                "Order 13: RAM - $90", "Order 14: Graphics Card - $500", "Order 15: CPU - $350",
                "Order 16: Motherboard - $220",
                "Order 17: Power Bank - $60", "Order 18: USB Drive - $20", "Order 19: Speakers - $130",
                "Order 20: Projector - $400",
                "Order 21: Webcam - $80", "Order 22: Microphone - $70", "Order 23: Gaming Console - $500",
                "Order 24: VR Headset - $450",
                "Order 25: Drone - $700", "Order 26: Smart TV - $900", "Order 27: Electric Kettle - $50",
                "Order 28: Air Fryer - $100",
                "Order 29: Coffee Maker - $120", "Order 30: Toaster - $40", "Order 31: Blender - $90",
                "Order 32: Vacuum Cleaner - $200",
                "Order 33: Washing Machine - $600", "Order 34: Refrigerator - $1000",
                "Order 35: Air Conditioner - $1200",
                "Order 36: Heater - $150", "Order 37: Ceiling Fan - $80", "Order 38: Hair Dryer - $50",
                "Order 39: Electric Shaver - $90",
                "Order 40: Iron - $60", "Order 41: Water Purifier - $300", "Order 42: Home Theater - $800",
                "Order 43: Smart Doorbell - $150",
                "Order 44: Smart Lights - $90", "Order 45: Security Camera - $200", "Order 46: Fitness Band - $100",
                "Order 47: Wireless Charger - $60", "Order 48: Bluetooth Headset - $120",
                "Order 49: Gaming Mouse - $80",
                "Order 50: Gaming Chair - $250");
    }
}
