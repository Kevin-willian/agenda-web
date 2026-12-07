package br.edu.pucgoias.cmp1552_aula12.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import br.edu.pucgoias.cmp1552_aula12.databinding.ListaContatoBinding;
import br.edu.pucgoias.cmp1552_aula12.model.Contato;

public class ContatoAdapter extends RecyclerView.Adapter<ContatoAdapter.VH> {

    private final List<Contato> listaContatos = new ArrayList<>();

    public void setContatos(List<Contato> contatos) {
        listaContatos.clear();
        if (contatos != null) {
            listaContatos.addAll(contatos);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ListaContatoBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Contato contato = listaContatos.get(position);
        holder.b.txtItemId.setText(contato.getId());
        holder.b.txtItemNome.setText(contato.getNome());
        holder.b.txtItemTelefone.setText(contato.getTelefone());
    }

    @Override
    public int getItemCount() {
        return listaContatos.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final ListaContatoBinding b;

        VH(@NonNull ListaContatoBinding b) {
            super(b.getRoot());
            this.b = b;
        }
    }
}
