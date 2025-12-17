package com.example.pde4_154489_150739.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.pde4_154489_150739.data.model.CartItem;
import com.example.pde4_154489_150739.data.model.Product;

import java.util.List;

@Dao
public interface MarketplaceDao {

    // --- PRODUCTOS ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertProduct(Product product);

    @Query("SELECT * FROM products")
    LiveData<List<Product>> getAllProducts();

    @Query("SELECT * FROM products WHERE name LIKE '%' || :searchQuery || '%'")
    LiveData<List<Product>> searchProducts(String searchQuery);

    // --- CARRITO ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertCartItem(CartItem cartItem);

    @Query("SELECT * FROM cart_items WHERE userEmail = :email")
    LiveData<List<CartItem>> getCartItemsByUser(String email);

    @Delete
    void deleteCartItem(CartItem cartItem);

    @Query("DELETE FROM cart_items WHERE userEmail = :email")
    void clearCart(String email);
}