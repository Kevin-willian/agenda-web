package br.edu.pucgoias.cmp1552_aula12.repository;

import java.util.List;

import br.edu.pucgoias.cmp1552_aula12.model.Contato;
import br.edu.pucgoias.cmp1552_aula12.service.RetrofitClient;
import br.edu.pucgoias.cmp1552_aula12.service.SupabaseApiService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContatoRepository {

    // faz o Supabase devolver as linhas afetadas, em vez de resposta vazia
    private static final String RETORNA_LINHAS = "return=representation";

    private final SupabaseApiService api =
            RetrofitClient.getClient().create(SupabaseApiService.class);

    public void listar(ContatoCallback<List<Contato>> callback) {
        api.listarContatos("*", "id.asc").enqueue(tratarResposta(callback));
    }

    public void buscarPorId(String id, ContatoCallback<List<Contato>> callback) {
        api.buscarPorId("eq." + id, "*").enqueue(tratarResposta(callback));
    }

    // insere sem id: a coluna e gerada pelo banco
    public void inserir(String nome, String telefone, ContatoCallback<List<Contato>> callback) {
        Contato novo = new Contato(null, nome, telefone);
        api.inserirContato(novo, RETORNA_LINHAS).enqueue(tratarResposta(callback));
    }

    // no Supabase o id vai como filtro na URL (id=eq.5), nao no caminho
    public void remover(String id, ContatoCallback<List<Contato>> callback) {
        api.removerContato("eq." + id, RETORNA_LINHAS).enqueue(tratarResposta(callback));
    }

    // o corpo leva so nome e telefone; o id identifica a linha pelo filtro
    public void atualizar(String id, String nome, String telefone,
                          ContatoCallback<List<Contato>> callback) {
        Contato dados = new Contato(null, nome, telefone);
        api.atualizarContato("eq." + id, dados, RETORNA_LINHAS).enqueue(tratarResposta(callback));
    }

    private Callback<List<Contato>> tratarResposta(ContatoCallback<List<Contato>> callback) {
        return new Callback<List<Contato>>() {
            @Override
            public void onResponse(Call<List<Contato>> call, Response<List<Contato>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSucesso(response.body());
                } else {
                    callback.onErro("Erro na requisicao: HTTP " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Contato>> call, Throwable t) {
                callback.onErro("Falha de conexao: " + t.getMessage());
            }
        };
    }
}
