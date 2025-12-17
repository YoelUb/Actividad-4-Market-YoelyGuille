package com.example.pde4_154489_150739.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.pde4_154489_150739.data.AppDatabase;
import com.example.pde4_154489_150739.data.dao.MarketplaceDao;
import com.example.pde4_154489_150739.data.model.CartItem;
import com.example.pde4_154489_150739.data.model.Product;

import java.util.List;

public class MarketplaceRepository {

    private MarketplaceDao mMarketplaceDao;
    private LiveData<List<Product>> mAllProducts;

    public MarketplaceRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        mMarketplaceDao = db.marketplaceDao();
        mAllProducts = mMarketplaceDao.getAllProducts();
    }

    // --- PRODUCTOS ---
    public LiveData<List<Product>> getAllProducts() {
        return mAllProducts;
    }

    public LiveData<List<Product>> searchProducts(String query) {
        return mMarketplaceDao.searchProducts(query);
    }

    // Método auxiliar para insertar datos de prueba (Seed)
    public void insertProduct(Product product) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            mMarketplaceDao.insertProduct(product);
        });
    }

    // --- CARRITO ---
    public LiveData<List<CartItem>> getCartItems(String email) {
        return mMarketplaceDao.getCartItemsByUser(email);
    }

    public void addToCart(CartItem item) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            mMarketplaceDao.insertCartItem(item);
        });
    }

    public void removeFromCart(CartItem item) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            mMarketplaceDao.deleteCartItem(item);
        });
    }

    public void clearCart(String email) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            mMarketplaceDao.clearCart(email);
        });
    }
}