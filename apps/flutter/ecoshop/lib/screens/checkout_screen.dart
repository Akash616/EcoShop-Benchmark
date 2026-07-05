import 'package:flutter/material.dart';

import '../services/api_service.dart';
import 'login_screen.dart';

class CheckoutScreen extends StatefulWidget {
  const CheckoutScreen({super.key});

  @override
  State<CheckoutScreen> createState() => _CheckoutScreenState();
}

class _CheckoutScreenState extends State<CheckoutScreen> {
  final nameController = TextEditingController();
  final addressController = TextEditingController();
  final phoneController = TextEditingController();

  bool loading = false;

  // Future<void> submitOrder() async {
  //   setState(() {
  //     loading = true;
  //   });

  //   bool success = await ApiService.submitOrder(
  //     name: nameController.text,
  //     address: addressController.text,
  //     phone: phoneController.text,
  //   );

  //   setState(() {
  //     loading = false;
  //   });

  //   ScaffoldMessenger.of(context).showSnackBar(
  //     SnackBar(
  //       content: Text(success ? "Order Submitted" : "Submission Failed"),
  //     ),
  //   );
  // }
  Future<void> submitOrder() async {
    setState(() {
      loading = true;
    });

    bool success = await ApiService.submitOrder(
      name: nameController.text,
      address: addressController.text,
      phone: phoneController.text,
    );

    setState(() {
      loading = false;
    });

    if (success) {
      ScaffoldMessenger.of(context).showSnackBar(
        const SnackBar(
          content: Text("Order Submitted"),
          duration: Duration(seconds: 1),
        ),
      );

      await Future.delayed(const Duration(seconds: 1));

      Navigator.of(context).pushAndRemoveUntil(
        MaterialPageRoute(builder: (_) => const LoginScreen()),
        (route) => false,
      );
    } else {
      ScaffoldMessenger.of(
        context,
      ).showSnackBar(const SnackBar(content: Text("Submission Failed")));
    }
  }

  @override
  dispose() {
    nameController.dispose();
    addressController.dispose();
    phoneController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text("Checkout")),

      body: Padding(
        padding: const EdgeInsets.all(16),

        child: Column(
          children: [
            Semantics(
              label: "Full Name input field",
              child: TextField(
                controller: nameController,
                decoration: const InputDecoration(labelText: "Full Name"),
              ),
            ),

            // TextField(
            //   controller: nameController,
            //   decoration: const InputDecoration(labelText: "Full Name"),
            // ),
            const SizedBox(height: 16),

            Semantics(
              label: "Address input field",
              child: TextField(
                controller: addressController,
                decoration: const InputDecoration(labelText: "Address"),
              ),
            ),

            // TextField(
            //   controller: addressController,
            //   decoration: const InputDecoration(labelText: "Address"),
            // ),
            const SizedBox(height: 16),

            Semantics(
              label: "Phone input field",
              child: TextField(
                controller: phoneController,
                decoration: const InputDecoration(labelText: "Phone"),
              ),
            ),

            // TextField(
            //   controller: phoneController,
            //   decoration: const InputDecoration(labelText: "Phone"),
            // ),
            const SizedBox(height: 24),

            Semantics(
              button: true,
              label: "Submit order button",
              child: ElevatedButton(
                onPressed: loading ? null : submitOrder,
                child: loading
                    ? const CircularProgressIndicator()
                    : const Text("SUBMIT"),
              ),
            ),
            // ElevatedButton(
            //   onPressed: loading ? null : submitOrder,
            //   child: loading
            //       ? const CircularProgressIndicator()
            //       : const Text("SUBMIT"),
            // ),
          ],
        ),
      ),
    );
  }
}
