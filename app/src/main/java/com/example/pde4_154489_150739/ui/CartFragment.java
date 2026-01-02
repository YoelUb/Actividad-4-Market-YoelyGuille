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
import androidx.navigation.Navigation;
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
        viewModel = new ViewModelProvider(requireActivity()).get(MarketplaceViewModel.class);

        adapter = new CartAdapter(item -> {
            viewModel.removeFromCart(item);
            Toast.makeText(getContext(), "Producto eliminado", Toast.LENGTH_SHORT).show();
        });

        binding.rvCartItems.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvCartItems.setAdapter(adapter);

        binding.btnBack.setOnClickListener(v -> {
            Navigation.findNavController(view).popBackStack();
        });

        viewModel.getMyCart().observe(getViewLifecycleOwner(), cartItems -> {
            adapter.setCartItems(cartItems);

            double total = 0;
            if (cartItems != null) {
                for (com.example.pde4_154489_150739.data.model.CartItem item : cartItems) {
                    total += item.getProductPrice() * item.getQuantity();
                }
            }
            binding.tvTotalPrice.setText(String.format("%.2f €", total));
        });

        binding.btnCheckout.setOnClickListener(v -> {
            viewModel.checkout();
            Toast.makeText(getContext(), "¡Compra realizada con éxito!", Toast.LENGTH_LONG).show();
            Navigation.findNavController(view).popBackStack();
        });
    }
}