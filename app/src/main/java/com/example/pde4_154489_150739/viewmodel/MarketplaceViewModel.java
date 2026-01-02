package com.example.pde4_154489_150739.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.example.pde4_154489_150739.data.model.CartItem;
import com.example.pde4_154489_150739.data.model.Product;
import com.example.pde4_154489_150739.repository.MarketplaceRepository;
import java.util.List;

public class MarketplaceViewModel extends AndroidViewModel {

    private MarketplaceRepository mRepository;
    private LiveData<List<Product>> mAllProducts;
    private FirebaseAuth mAuth;

    public MarketplaceViewModel(@NonNull Application application) {
        super(application);
        mRepository = new MarketplaceRepository(application);
        mAllProducts = mRepository.getAllProducts();
        mAuth = FirebaseAuth.getInstance();
    }

    public FirebaseUser getCurrentUser() {
        return mAuth.getCurrentUser();
    }

    public String getUserEmail() {
        if (mAuth.getCurrentUser() != null) {
            return mAuth.getCurrentUser().getEmail();
        }
        return null;
    }

    public void logout() {
        mAuth.signOut();
    }

    public LiveData<List<Product>> getAllProducts() {
        return mAllProducts;
    }

    public LiveData<List<Product>> searchProducts(String query) {
        return mRepository.searchProducts(query);
    }

    public void seedData() {
        mRepository.insertProduct(new Product("Smartphone X", "Último modelo 5G con cámara pro", 999.99, "https://images.unsplash.com/photo-1598327105666-5b89351aff23?auto=format&fit=crop&w=500&q=60", "Electrónica"));
        mRepository.insertProduct(new Product("Zapatillas Run", "Zapatillas ligeras para maratón", 49.99, "https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=500&q=60", "Deportes"));
        mRepository.insertProduct(new Product("Libro Java", "Guía completa de desarrollo", 29.99, "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&w=500&q=60", "Libros"));
    }

    public LiveData<List<CartItem>> getMyCart() {
        String email = getUserEmail();
        if (email != null) {
            return mRepository.getCartItems(email);
        }
        return null;
    }

    public void addToCart(Product product) {
        String email = getUserEmail();
        if (email != null) {
            CartItem item = new CartItem(product.getId(), product.getName(), product.getPrice(), 1, email);
            mRepository.addToCart(item);
        }
    }

    public void removeFromCart(CartItem item) {
        mRepository.removeFromCart(item);
    }

    public void checkout() {
        String email = getUserEmail();
        if (email != null) {
            mRepository.clearCart(email);
        }
    }
}