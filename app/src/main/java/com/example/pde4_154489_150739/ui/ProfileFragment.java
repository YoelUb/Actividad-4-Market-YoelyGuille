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

import com.example.pde4_154489_150739.R;
import com.example.pde4_154489_150739.databinding.FragmentProfileBinding;
import com.example.pde4_154489_150739.viewmodel.MarketplaceViewModel;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private MarketplaceViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(MarketplaceViewModel.class);

        String email = viewModel.getUserEmail();
        binding.tvUserEmail.setText(email != null ? email : "Modo Invitado");

        binding.btnBack.setOnClickListener(v -> {
            Navigation.findNavController(view).popBackStack();
        });

        binding.btnLogout.setOnClickListener(v -> {
            viewModel.logout();
            Toast.makeText(getContext(), "Sesión cerrada", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(view).navigate(R.id.action_profileFragment_to_loginFragment);
        });

        binding.btnHistory.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Próximamente: Historial de Pedidos", Toast.LENGTH_SHORT).show();
        });
    }
}