package br.edu.pucgoias.cmp1552_aula12;

import android.os.Bundle;
import android.widget.Toast;

import androidx.lifecycle.ViewModelProvider;

import br.edu.pucgoias.cmp1552_aula12.databinding.TelaAtualizarBinding;
import br.edu.pucgoias.cmp1552_aula12.viewmodel.ContatoViewModel;

public class TelaAtualizar extends BaseActivity {

    private TelaAtualizarBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = TelaAtualizarBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ajustarBarrasDoSistema(binding.getRoot());

        ContatoViewModel viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        // ao buscar pelo ID, preenche os campos com os dados atuais
        viewModel.getContatoEncontrado().observe(this, contato -> {
            binding.editNome.setText(contato.getNome());
            binding.editTelefone.setText(contato.getTelefone());
        });

        viewModel.getMensagem().observe(this, msg ->
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());

        binding.btnCarregar.setOnClickListener(v ->
                viewModel.buscarPorId(binding.editId.getText().toString()));

        binding.btnAtualizar.setOnClickListener(v ->
                viewModel.atualizarContato(
                        binding.editId.getText().toString(),
                        binding.editNome.getText().toString(),
                        binding.editTelefone.getText().toString()));

        binding.btnVoltar.setOnClickListener(v -> finish());
    }
}
