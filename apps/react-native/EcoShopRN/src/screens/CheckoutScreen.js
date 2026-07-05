import React, {useState} from 'react';
import {
  View,
  Text,
  TextInput,
  Button,
  StyleSheet,
} from 'react-native';

import {
  SafeAreaView,
} from 'react-native-safe-area-context';

import {submitOrder} from '../services/api';

export default function CheckoutScreen({
  onSubmitSuccess,
}) {

  const [name, setName] = useState('');
  const [address, setAddress] = useState('');
  const [phone, setPhone] = useState('');

  const [message, setMessage] = useState('');
  const [loading, setLoading] = useState(false);

  const submit = async () => {

    // if (
    //   !name ||
    //   !address ||
    //   !phone
    // ) {
    //   setMessage('All fields are required');
    //   return;
    // }

    try {

      setLoading(true);

      const success =
        await submitOrder(
          name,
          address,
          phone
        );

      if (success) {

        setMessage('Order Submitted');

        setTimeout(() => {
          onSubmitSuccess();
        }, 1000);

      } else {

        setMessage('Submission Failed');
      }

    } catch (e) {

      setMessage('Submission Failed');

    } finally {

      setLoading(false);
    }
  };

  return (
    <SafeAreaView style={styles.container} edges={['top']}>

      <Text style={styles.title}>
        Checkout
      </Text>

      <TextInput
        placeholder="Full Name"
        accessibilityLabel="Full Name input field"
        value={name}
        onChangeText={setName}
        style={styles.input}
      />

      <TextInput
        placeholder="Address"
        accessibilityLabel="Address input field"
        value={address}
        onChangeText={setAddress}
        style={styles.input}
      />

      <TextInput
        placeholder="Phone"
        accessibilityLabel="Phone input field"
        value={phone}
        onChangeText={setPhone}
        style={styles.input}
      />

      <Button
        title={
          loading
            ? 'Submitting...'
            : 'SUBMIT'
        }
        accessibilityLabel="Submit button"
        onPress={submit}
      />

      <Text style={{marginTop:10}}>
        {message}
      </Text>

    </SafeAreaView>
  );
}

const styles = StyleSheet.create({

  container: {
    flex: 1,
    padding: 20,
    backgroundColor: '#FFFFFF',
  },

  title: {
    fontSize: 24,
    fontWeight: 'bold',
    marginBottom: 20,
  },

  input: {
    borderWidth: 1,
    borderRadius: 8,
    padding: 10,
    marginBottom: 12,
  },
});