package com.example.pde4_154489_150739.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.pde4_154489_150739.databinding.FragmentCartBinding;
import com.example.pde4_154489_150739.ui.adapter.CartAdapter;
import com.example.pde4_154489_150739.viewmodel.MarketplaceViewModel;

public class CartFragment extends Fragment {

    private FragmentCartBinding binding;
    private MarketplaceViewModel viewModel;
    private CartAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCartBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(MarketplaceViewModel.class);

        setupRecyclerView();

        viewModel.getMyCart().observe(getViewLifecycleOwner(), cartItems -> {
            adapter.setCartItems(cartItems);
            // Calcular total (opcional para visualización rápida)
            double total = 0;
            for (com.example.pde4_154489_150739.data.model.CartItem item : cartItems) {
                total += item.getProductPrice();
            }
            binding.btnCheckout.setText("Pagar " + String.format("%.2f €", total));
        });

        binding.btnCheckout.setOnClickListener(v -> {
            viewModel.checkout();
            Toast.makeText(getContext(), "¡Pedido realizado con éxito!", Toast.LENGTH_LONG).show();
            // Volver atrás
            getParentFragmentManager().popBackStack();
        });
    }

    private void setupRecyclerView() {
        adapter = new CartAdapter(item -> {
            viewModel.removeFromCart(item);
        });
        binding.rvCart.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvCart.setAdapter(adapter);
    }
}