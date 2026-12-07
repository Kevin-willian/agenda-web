package br.edu.pucgoias.cmp1552_aula12;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.lifecycle.ViewModelProvider;

import br.edu.pucgoias.cmp1552_aula12.databinding.ActivityMainBinding;
import br.edu.pucgoias.cmp1552_aula12.viewmodel.ContatoViewModel;

public class MainActivity extends BaseActivity {

    private ActivityMainBinding binding;
    private ContatoViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ajustarBarrasDoSistema(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        viewModel.getContatoEncontrado().observe(this, contato -> {
            binding.txtNome.setText("Nome: " + contato.getNome());
            binding.txtTelefone.setText("Telefone: " + contato.getTelefone());
        });

        viewModel.getMensagem().observe(this, msg ->
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());

        binding.btnBuscar.setOnClickListener(v ->
                viewModel.buscarPorId(binding.editId.getText().toString()));

        binding.btnListar.setOnClickListener(v -> abrirTela(TelaListar.class));
        binding.btnInserir.setOnClickListener(v -> abrirTela(TelaInserir.class));
        binding.btnRemover.setOnClickListener(v -> abrirTela(TelaRemover.class));
        binding.btnAtualizar.setOnClickListener(v -> abrirTela(TelaAtualizar.class));
    }

    private void abrirTela(Class<?> tela) {
        startActivity(new Intent(this, tela));
    }
}
