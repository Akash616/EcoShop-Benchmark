import 'package:flutter/material.dart';

import 'product_list_screen.dart';

class LoginScreen extends StatelessWidget {
  const LoginScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("EcoShop Login")),

      body: Padding(
        padding: const EdgeInsets.all(16),

        child: Column(
          children: [
            Semantics(
              label: "Email input field",
              textField: true,
              child: TextField(decoration: InputDecoration(labelText: "Email")),
            ),

            //TextField(decoration: InputDecoration(labelText: "Email")),
            SizedBox(height: 16),
            Semantics(
              label: "Password input field",
              textField: true,
              child: TextField(
                decoration: InputDecoration(labelText: "Password"),
                obscureText: true,
              ),
            ),

            // TextField(
            //   decoration: InputDecoration(labelText: "Password"),
            //   obscureText: true,
            // ),
            SizedBox(height: 24),

            Semantics(
              button: true,
              label: "Login button",
              child: ElevatedButton(
                onPressed: () {
                  Navigator.push(
                    context,
                    MaterialPageRoute(builder: (_) => ProductListScreen()),
                  );
                },

                child: Text("LOGIN"),
              ),
            ),

            // ElevatedButton(
            //   onPressed: () {
            //     Navigator.push(
            //       context,
            //       MaterialPageRoute(builder: (_) => ProductListScreen()),
            //     );
            //   },

            //   child: Text("LOGIN"),
            // ),
          ],
        ),
      ),
    );
  }
}
