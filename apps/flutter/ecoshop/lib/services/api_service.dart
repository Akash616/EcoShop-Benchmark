import 'dart:convert';

import 'package:http/http.dart' as http;

import '../models/product.dart';

class ApiService {
  static Future<List<Product>> fetchProducts() async {
    final response = await http.get(
      Uri.parse("https://fakestoreapi.com/products"),
    );

    if (response.statusCode == 200) {
      List data = jsonDecode(response.body);

      return data.map((e) => Product.fromJson(e)).toList();
    }

    throw Exception("Failed");
  }

  static Future<bool> submitOrder({
    required String name,
    required String address,
    required String phone,
  }) async {
    final response = await http.post(
      Uri.parse("https://jsonplaceholder.typicode.com/posts"),
      headers: {"Content-Type": "application/json"},
      body: jsonEncode({"name": name, "address": address, "phone": phone}),
    );

    print(response.statusCode);
    print(response.body);

    return response.statusCode == 201;
  }
}
// GET  -> https://fakestoreapi.com/products
// POST -> https://jsonplaceholder.typicode.com/posts