package br.edu.pucgoias.cmp1552_aula12;

import android.os.Bundle;
import android.widget.Toast;

import androidx.lifecycle.ViewModelProvider;

import br.edu.pucgoias.cmp1552_aula12.databinding.TelaRemoverBinding;
import br.edu.pucgoias.cmp1552_aula12.viewmodel.ContatoViewModel;

public class TelaRemover extends BaseActivity {

    private TelaRemoverBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = TelaRemoverBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ajustarBarrasDoSistema(binding.getRoot());

        ContatoViewModel viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        viewModel.getMensagem().observe(this, msg ->
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());

        binding.btnRemover.setOnClickListener(v -> {
            viewModel.removerContato(binding.editId.getText().toString());
            binding.editId.setText("");
        });

        binding.btnVoltar.setOnClickListener(v -> finish());
    }
}
