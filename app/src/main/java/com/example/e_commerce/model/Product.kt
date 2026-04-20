package com.example.e_commerce.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    val imageUrl: String,
    val category: String
)

val mockProducts = listOf(
    Product(
        id = 1,
        name = "Wireless Headphones",
        price = 99.99,
        description = "High-quality wireless headphones with noise cancellation.",
        imageUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 2,
        name = "Smart Watch",
        price = 199.99,
        description = "Stay connected with this sleek and functional smart watch.",
        imageUrl = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 3,
        name = "Running Shoes",
        price = 79.99,
        description = "Comfortable and durable running shoes for your daily workouts.",
        imageUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 4,
        name = "Coffee Maker",
        price = 49.99,
        description = "Brew the perfect cup of coffee every morning.",
        imageUrl = "https://images.unsplash.com/photo-1517668808822-9ebb02f2a0e6?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 5,
        name = "Backpack",
        price = 39.99,
        description = "Stylish and spacious backpack for all your essentials.",
        imageUrl = "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 6,
        name = "Laptop Pro 14",
        price = 1299.99,
        description = "Powerful laptop for professionals and creators.",
        imageUrl = "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 7,
        name = "Cotton T-Shirt",
        price = 19.99,
        description = "Soft and breathable 100% cotton t-shirt.",
        imageUrl = "https://images.unsplash.com/photo-1521572267360-ee0c2909d518?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 8,
        name = "Kitchen Mixer",
        price = 249.99,
        description = "Versatile stand mixer for all your baking needs.",
        imageUrl = "https://images.unsplash.com/photo-1594385208974-2e75f9d8a847?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 9,
        name = "Bluetooth Speaker",
        price = 59.99,
        description = "Portable speaker with deep bass and long battery life.",
        imageUrl = "https://images.unsplash.com/photo-1608351489241-766723f5963b?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 10,
        name = "Leather Wallet",
        price = 29.99,
        description = "Genuine leather wallet with multiple card slots.",
        imageUrl = "https://images.unsplash.com/photo-1627123424574-724758594e93?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 11,
        name = "Tablet Air",
        price = 499.99,
        description = "Thin and light tablet with a stunning display.",
        imageUrl = "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 12,
        name = "Sunglasses",
        price = 89.99,
        description = "Polarized sunglasses for maximum eye protection.",
        imageUrl = "https://images.unsplash.com/photo-1572635196237-14b3f281503f?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 13,
        name = "Desk Lamp",
        price = 34.99,
        description = "Adjustable LED desk lamp with multiple brightness levels.",
        imageUrl = "https://images.unsplash.com/photo-1534073828943-f801091bb18c?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 14,
        name = "Gaming Mouse",
        price = 69.99,
        description = "High-precision gaming mouse with RGB lighting.",
        imageUrl = "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 15,
        name = "Yoga Mat",
        price = 24.99,
        description = "Non-slip yoga mat for a comfortable workout.",
        imageUrl = "https://images.unsplash.com/photo-1592432678894-01201196720f?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 16,
        name = "Digital Camera",
        price = 549.99,
        description = "Capture every moment with this high-resolution camera.",
        imageUrl = "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 17,
        name = "Winter Jacket",
        price = 129.99,
        description = "Warm and stylish jacket for the cold season.",
        imageUrl = "https://images.unsplash.com/photo-1591047139829-d91aecb6caea?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 18,
        name = "Air Purifier",
        price = 149.99,
        description = "Keep your home air clean and fresh.",
        imageUrl = "https://images.unsplash.com/photo-1585771724684-252702b64428?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 19,
        name = "Electric Toothbrush",
        price = 79.99,
        description = "Maintain your oral health with ease.",
        imageUrl = "https://images.unsplash.com/photo-1559591937-e1b69733c942?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 20,
        name = "Travel Mug",
        price = 14.99,
        description = "Insulated travel mug to keep your drinks hot.",
        imageUrl = "https://images.unsplash.com/photo-1517256011271-469b827e69f8?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 21,
        name = "Monitor Stand",
        price = 39.99,
        description = "Ergonomic monitor stand for a better workspace.",
        imageUrl = "https://images.unsplash.com/photo-1616422891361-b76b91178225?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 22,
        name = "Denim Jeans",
        price = 49.99,
        description = "Classic slim-fit denim jeans.",
        imageUrl = "https://images.unsplash.com/photo-1542272604-787c3835535d?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 23,
        name = "Electric Kettle",
        price = 29.99,
        description = "Fast-boiling electric kettle for tea and coffee.",
        imageUrl = "https://images.unsplash.com/photo-1594212699903-ec8a3eca50f5?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 24,
        name = "External Hard Drive",
        price = 89.99,
        description = "Securely store and backup your important files.",
        imageUrl = "https://images.unsplash.com/photo-1531492746076-1a1bd9b2523d?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 25,
        name = "Scented Candle",
        price = 12.99,
        description = "Relaxing lavender-scented candle for your home.",
        imageUrl = "https://images.unsplash.com/photo-1603006905003-be475563bc59?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 26,
        name = "Mechanical Keyboard",
        price = 129.99,
        description = "Tactile and responsive mechanical keyboard for typing and gaming.",
        imageUrl = "https://images.unsplash.com/photo-1511467687858-23d96c32e4ae?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 27,
        name = "Cotton Socks (5-pack)",
        price = 14.99,
        description = "Comfortable and breathable cotton socks for everyday wear.",
        imageUrl = "https://images.unsplash.com/photo-15829667726d0-e9117fe9333e?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 28,
        name = "Throw Blanket",
        price = 34.99,
        description = "Soft and cozy throw blanket for your sofa or bed.",
        imageUrl = "https://images.unsplash.com/photo-1580301762395-21ce84d00bc6?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 29,
        name = "Portable Power Bank",
        price = 45.99,
        description = "High-capacity power bank to keep your devices charged on the go.",
        imageUrl = "https://images.unsplash.com/photo-1609091839311-d5365f9ff1c5?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 30,
        name = "Ceramic Planter",
        price = 22.99,
        description = "Minimalist ceramic planter for your favorite indoor plants.",
        imageUrl = "https://images.unsplash.com/photo-1485955900006-10f4d324d411?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 31,
        name = "Smart Thermostat",
        price = 149.99,
        description = "Save energy and control your home temperature from anywhere.",
        imageUrl = "https://images.unsplash.com/photo-1567080597717-adc65842c8a7?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 32,
        name = "Noise Cancelling Earbuds",
        price = 129.99,
        description = "Compact earbuds with premium sound and active noise cancellation.",
        imageUrl = "https://images.unsplash.com/photo-1590658268037-6bf12165a8df?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 33,
        name = "Leather Belt",
        price = 34.99,
        description = "Classic leather belt with a polished silver buckle.",
        imageUrl = "https://images.unsplash.com/photo-1624222247344-550fb8ec5522?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 34,
        name = "Stainless Steel Water Bottle",
        price = 24.99,
        description = "Durable and eco-friendly insulated water bottle.",
        imageUrl = "https://images.unsplash.com/photo-1602143393494-721d0026210d?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 35,
        name = "Yoga Block",
        price = 12.99,
        description = "Supportive foam block to help you with your yoga poses.",
        imageUrl = "https://images.unsplash.com/photo-1510894347713-fc3ed6fdf539?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 36,
        name = "USB-C Hub",
        price = 39.99,
        description = "Multi-port adapter for your laptop with HDMI and USB ports.",
        imageUrl = "https://images.unsplash.com/photo-1586210579191-33b45e38fa2c?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 37,
        name = "Canvas Tote Bag",
        price = 19.99,
        description = "Sturdy canvas bag for shopping and everyday use.",
        imageUrl = "https://images.unsplash.com/photo-1544816153-12ad5d7133a2?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    ),
    Product(
        id = 38,
        name = "Table Lamp",
        price = 44.99,
        description = "Modern table lamp with a soft glow for your bedside table.",
        imageUrl = "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?q=80&w=1000&auto=format&fit=crop",
        category = "Home"
    ),
    Product(
        id = 39,
        name = "Wireless Mouse",
        price = 29.99,
        description = "Ergonomic wireless mouse with smooth tracking.",
        imageUrl = "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?q=80&w=1000&auto=format&fit=crop",
        category = "Electronics"
    ),
    Product(
        id = 40,
        name = "Wool Scarf",
        price = 24.99,
        description = "Warm and soft wool scarf for the winter months.",
        imageUrl = "https://images.unsplash.com/photo-1520903920243-00d872a2d1c9?q=80&w=1000&auto=format&fit=crop",
        category = "Fashion"
    )
)
