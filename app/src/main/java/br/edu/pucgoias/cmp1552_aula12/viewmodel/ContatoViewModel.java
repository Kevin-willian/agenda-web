package br.edu.pucgoias.cmp1552_aula12.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

import br.edu.pucgoias.cmp1552_aula12.model.Contato;
import br.edu.pucgoias.cmp1552_aula12.repository.ContatoCallback;
import br.edu.pucgoias.cmp1552_aula12.repository.ContatoRepository;

public class ContatoViewModel extends ViewModel {

    private final ContatoRepository repository = new ContatoRepository();

    private final MutableLiveData<List<Contato>> contatos = new MutableLiveData<>();
    private final MutableLiveData<Contato> contatoEncontrado = new MutableLiveData<>();
    private final MutableLiveData<String> mensagem = new MutableLiveData<>();

    public LiveData<List<Contato>> getContatos() {
        return contatos;
    }

    public LiveData<Contato> getContatoEncontrado() {
        return contatoEncontrado;
    }

    public LiveData<String> getMensagem() {
        return mensagem;
    }

    public void listarContatos() {
        repository.listar(new ContatoCallback<List<Contato>>() {
            @Override
            public void onSucesso(List<Contato> resultado) {
                contatos.setValue(resultado);
            }

            @Override
            public void onErro(String msg) {
                mensagem.setValue(msg);
            }
        });
    }

    public void buscarPorId(String id) {
        String idLimpo = limpar(id);
        if (idLimpo.isEmpty()) {
            mensagem.setValue("Informe o ID");
            return;
        }
        repository.buscarPorId(idLimpo, new ContatoCallback<List<Contato>>() {
            @Override
            public void onSucesso(List<Contato> resultado) {
                if (resultado.isEmpty()) {
                    mensagem.setValue("Contato nao encontrado");
                } else {
                    contatoEncontrado.setValue(resultado.get(0));
                }
            }

            @Override
            public void onErro(String msg) {
                mensagem.setValue(msg);
            }
        });
    }

    public void inserirContato(String nome, String telefone) {
        if (limpar(nome).isEmpty() || limpar(telefone).isEmpty()) {
            mensagem.setValue("Preencha nome e telefone");
            return;
        }
        repository.inserir(limpar(nome), limpar(telefone), new ContatoCallback<List<Contato>>() {
            @Override
            public void onSucesso(List<Contato> resultado) {
                mensagem.setValue(resultado.isEmpty() ? "Nada foi inserido" : "Contato inserido");
            }

            @Override
            public void onErro(String msg) {
                mensagem.setValue(msg);
            }
        });
    }

    public void removerContato(String id) {
        String idLimpo = limpar(id);
        if (idLimpo.isEmpty()) {
            mensagem.setValue("Informe o ID");
            return;
        }
        repository.remover(idLimpo, new ContatoCallback<List<Contato>>() {
            @Override
            public void onSucesso(List<Contato> resultado) {
                // lista vazia = nenhuma linha afetada: ID inexistente ou falta policy de DELETE
                mensagem.setValue(resultado.isEmpty() ? "Nenhum contato removido" : "Contato removido");
            }

            @Override
            public void onErro(String msg) {
                mensagem.setValue(msg);
            }
        });
    }

    public void atualizarContato(String id, String nome, String telefone) {
        String idLimpo = limpar(id);
        if (idLimpo.isEmpty() || limpar(nome).isEmpty() || limpar(telefone).isEmpty()) {
            mensagem.setValue("Preencha ID, nome e telefone");
            return;
        }
        repository.atualizar(idLimpo, limpar(nome), limpar(telefone),
                new ContatoCallback<List<Contato>>() {
                    @Override
                    public void onSucesso(List<Contato> resultado) {
                        // lista vazia = nenhuma linha afetada: ID inexistente ou falta policy de UPDATE
                        mensagem.setValue(resultado.isEmpty()
                                ? "Nenhum contato atualizado" : "Contato atualizado");
                    }

                    @Override
                    public void onErro(String msg) {
                        mensagem.setValue(msg);
                    }
                });
    }

    private String limpar(String texto) {
        return texto == null ? "" : texto.trim();
    }
}
