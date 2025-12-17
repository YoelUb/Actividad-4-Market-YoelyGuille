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

    // --- AUTENTICACIÓN (Helper) ---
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

    // --- PRODUCTOS ---
    public LiveData<List<Product>> getAllProducts() {
        return mAllProducts;
    }

    public LiveData<List<Product>> searchProducts(String query) {
        return mRepository.searchProducts(query);
    }

    // Método para rellenar datos falsos si la app está vacía
    public void seedData() {
        // Solo insertamos si quieres forzar datos iniciales.
        // En una app real esto no iría aquí, pero para la POC ayuda mucho.
        mRepository.insertProduct(new Product("Smartphone X", "Último modelo 5G", 999.99, "https://via.placeholder.com/150", "Electrónica"));
        mRepository.insertProduct(new Product("Zapatillas Run", "Correr rápido", 49.99, "https://via.placeholder.com/150", "Deportes"));
        mRepository.insertProduct(new Product("Libro Java", "Aprende Java fácil", 29.99, "https://via.placeholder.com/150", "Libros"));
    }

    // --- CARRITO ---
    public LiveData<List<CartItem>> getMyCart() {
        String email = getUserEmail();
        if (email != null) {
            return mRepository.getCartItems(email);
        }
        return null; // O manejar una lista vacía
    }

    public void addToCart(Product product) {
        String email = getUserEmail();
        if (email != null) {
            // Por defecto cantidad 1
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
            // Aquí simularíamos el pedido (guardar en tabla Orders)
            // Para la POC, simplemente vaciamos el carrito
            mRepository.clearCart(email);
        }
    }
}