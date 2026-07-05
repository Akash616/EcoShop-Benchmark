import axios from 'axios';

export const getProducts = async () => {
  const response = await axios.get(
    'https://fakestoreapi.com/products'
  );

  return response.data;
};

export const submitOrder = async (
  name,
  address,
  phone
) => {
  const response = await axios.post(
    'https://jsonplaceholder.typicode.com/posts',
    {
      name,
      address,
      phone,
    },
  );

  return response.status === 201;
};