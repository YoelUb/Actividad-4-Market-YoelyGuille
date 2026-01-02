package com.example.pde4_154489_150739.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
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

import com.example.pde4_154489_150739.R;
import com.example.pde4_154489_150739.databinding.FragmentProductListBinding;
import com.example.pde4_154489_150739.ui.adapter.ProductAdapter;
import com.example.pde4_154489_150739.viewmodel.MarketplaceViewModel;

public class ProductListFragment extends Fragment {

    private FragmentProductListBinding binding;
    private MarketplaceViewModel viewModel;
    private ProductAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProductListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(MarketplaceViewModel.class);
        viewModel.seedData();

        setupRecyclerView();

        viewModel.getAllProducts().observe(getViewLifecycleOwner(), products -> {
            adapter.setProducts(products);
        });

        binding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(s.length() > 0){
                    viewModel.searchProducts(s.toString()).observe(getViewLifecycleOwner(), products -> adapter.setProducts(products));
                } else {
                    viewModel.getAllProducts().observe(getViewLifecycleOwner(), products -> adapter.setProducts(products));
                }
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        binding.fabCart.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.action_productListFragment_to_cartFragment)
        );

        binding.fabProfile.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.action_productListFragment_to_profileFragment)
        );
    }

    private void setupRecyclerView() {
        adapter = new ProductAdapter(product -> {
            viewModel.addToCart(product);
            Toast.makeText(getContext(), "Añadido al carrito: " + product.getName(), Toast.LENGTH_SHORT).show();
        });
        binding.rvProducts.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvProducts.setAdapter(adapter);
    }
}