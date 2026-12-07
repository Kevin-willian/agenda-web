package br.edu.pucgoias.cmp1552_aula12;

import android.os.Bundle;
import android.widget.Toast;

import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import br.edu.pucgoias.cmp1552_aula12.adapter.ContatoAdapter;
import br.edu.pucgoias.cmp1552_aula12.databinding.TelaListarBinding;
import br.edu.pucgoias.cmp1552_aula12.viewmodel.ContatoViewModel;

public class TelaListar extends BaseActivity {

    private TelaListarBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = TelaListarBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ajustarBarrasDoSistema(binding.getRoot());

        ContatoAdapter adapter = new ContatoAdapter();
        binding.recyclerContatos.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerContatos.setAdapter(adapter);

        ContatoViewModel viewModel = new ViewModelProvider(this).get(ContatoViewModel.class);

        viewModel.getContatos().observe(this, adapter::setContatos);
        viewModel.getMensagem().observe(this, msg ->
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());

        binding.btnVoltar.setOnClickListener(v -> finish());

        viewModel.listarContatos();
    }
}
