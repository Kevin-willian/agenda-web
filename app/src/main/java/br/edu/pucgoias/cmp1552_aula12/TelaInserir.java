package br.edu.pucgoias.cmp1552_aula12;

import android.os.Bundle;
import android.widget.Toast;

import androidx.lifecycle.ViewModelProvider;

import br.edu.pucgoias.cmp1552_aula12.databinding.TelaInserirBinding;
import br.edu.pucgoias.cmp1552_aula12.viewmodel.ContatoViewModel;

public class TelaInserir extends BaseActivity {

    private TelaInserirBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = TelaInserirBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ajustarBarrasDoSistema(binding.getRoot());

        ContatoViewModel viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        viewModel.getMensagem().observe(this, msg ->
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());

        binding.btnInserir.setOnClickListener(v -> {
            viewModel.inserirContato(
                    binding.editNome.getText().toString(),
                    binding.editTelefone.getText().toString());
            binding.editNome.setText("");
            binding.editTelefone.setText("");
        });

        binding.btnVoltar.setOnClickListener(v -> finish());
    }
}
