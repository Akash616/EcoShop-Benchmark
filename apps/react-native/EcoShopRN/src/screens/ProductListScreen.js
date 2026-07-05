import React, {useEffect, useState} from 'react';
import {
  View,
  Text,
  FlatList,
  Image,
  TouchableOpacity,
  StyleSheet,
} from 'react-native';

import {
  SafeAreaView,
} from 'react-native-safe-area-context';

import {getProducts} from '../services/api';

export default function ProductListScreen({
  onProductClick,
}) {

  const [products, setProducts] = useState([]);

  useEffect(() => {

    getProducts()
      .then(data => {
        setProducts(data);
      })
      .catch(console.error);

  }, []);

  const renderItem = ({item}) => (

    <TouchableOpacity
      accessibilityLabel="Product Card"
      style={styles.card}
      onPress={onProductClick}
    >

      <Image
        source={{uri: item.image}}
        style={styles.image}
      />

      <View style={{flex: 1}}>

        <Text numberOfLines={2}>
          {item.title}
        </Text>

        <Text>
          ${item.price}
        </Text>

      </View>

    </TouchableOpacity>
  );

  return (
  <SafeAreaView
    style={{flex:1, backgroundColor:'#FFFFFF'}}
    edges={['top']}
  >
    <FlatList
      accessibilityLabel="Product list"
      data={products}
      keyExtractor={item => item.id.toString()}
      renderItem={renderItem}
    />
  </SafeAreaView>
  );
}

const styles = StyleSheet.create({

  card: {
    flexDirection: 'row',
    padding: 10,
    margin: 8,
    backgroundColor: '#FFFFFF',
    borderWidth: 1,
    borderColor: '#DDDDDD',
    borderRadius: 8,
  },

  image: {
    width: 80,
    height: 80,
    marginRight: 12,
    resizeMode: 'contain',
  },
});