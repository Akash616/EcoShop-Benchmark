import 'package:flutter/material.dart';
import 'package:cached_network_image/cached_network_image.dart';

import '../services/api_service.dart';
import '../models/product.dart';
import 'checkout_screen.dart';

class ProductListScreen extends StatelessWidget {
  const ProductListScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Products")),

      body: FutureBuilder<List<Product>>(
        future: ApiService.fetchProducts(),

        builder: (context, snapshot) {
          // if (!snapshot.hasData) {
          //   return const Center(child: CircularProgressIndicator());
          // }
          if (snapshot.connectionState == ConnectionState.waiting) {
            return const Center(child: CircularProgressIndicator());
          }

          if (snapshot.hasError) {
            return Center(child: Text("Error: ${snapshot.error}"));
          }

          if (!snapshot.hasData) {
            return const Center(child: Text("No Products Found"));
          }
          // This improves reliability during repeated benchmark runs.

          final products = snapshot.data!;

          return Semantics(
            label: "Product list",
            child: ListView.builder(
              itemCount: products.length,

              itemBuilder: (context, index) {
                final product = products[index];

                return Semantics(
                  label: "Product Card",
                  hint: product.title,
                  child: ListTile(
                    // leading: CachedNetworkImage(
                    //   imageUrl: product.image,
                    //   width: 60,
                    //   height: 60,
                    // ),
                    leading: Semantics(
                      label: "Product image for ${product.title}",
                      image: true,
                      child: CachedNetworkImage(
                        imageUrl: product.image,
                        width: 60,
                        height: 60,
                        fit: BoxFit.contain,
                      ),
                    ),

                    // leading: CachedNetworkImage(
                    //   imageUrl: product.image,
                    //   imageBuilder: (context, provider) {
                    //     return Semantics(
                    //       label: "Product image for ${product.title}",
                    //       image: true,
                    //       child: SizedBox(
                    //         width: 60,
                    //         height: 60,
                    //         child: Image(
                    //           image: provider,
                    //           fit: BoxFit.contain,
                    //         ),
                    //       ),
                    //     );
                    //   },
                    // ),
                    title: Text(product.title),

                    subtitle: Text("\$${product.price}"),

                    onTap: () {
                      Navigator.push(
                        context,
                        MaterialPageRoute(builder: (_) => CheckoutScreen()),
                      );
                    },
                  ),
                );
                // return ListTile(
                //   leading: CachedNetworkImage(
                //     imageUrl: product.image,
                //     width: 60,
                //     height: 60,
                //   ),

                //   title: Text(product.title),

                //   subtitle: Text("\$${product.price}"),

                //   onTap: () {
                //     Navigator.push(
                //       context,
                //       MaterialPageRoute(builder: (_) => CheckoutScreen()),
                //     );
                //   },
                // );
              },
            ),
          );
        },
      ),
    );
  }
}
