import React, {useState} from 'react';
import LoginScreen from './src/screens/LoginScreen';
import ProductListScreen
from './src/screens/ProductListScreen';
import CheckoutScreen
from './src/screens/CheckoutScreen';
import {SafeAreaProvider} from 'react-native-safe-area-context';

function App(): React.JSX.Element {

  const [screen, setScreen] =
    useState('login');

  return (
  <SafeAreaProvider>
    {screen === 'login' && (
      <LoginScreen
        onLogin={() =>
          setScreen('products')
        }
      />
    )}

    {screen === 'products' && (
      <ProductListScreen
        onProductClick={() =>
          setScreen('checkout')
        }
      />
    )}

    {screen === 'checkout' && (
      <CheckoutScreen
        onSubmitSuccess={() =>
          setScreen('login')
        }
      />
    )}
  </SafeAreaProvider>
  );

}

export default App;