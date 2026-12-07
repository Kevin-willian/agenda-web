package br.edu.pucgoias.cmp1552_aula12.service;

import java.util.List;

import br.edu.pucgoias.cmp1552_aula12.model.Contato;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface SupabaseApiService {

    @GET("agenda")
    Call<List<Contato>> listarContatos(@Query("select") String select, @Query("order") String order);

    @GET("agenda")
    Call<List<Contato>> buscarPorId(@Query("id") String id, @Query("select") String select);

    @POST("agenda")
    Call<List<Contato>> inserirContato(@Body Contato contato, @Header("Prefer") String prefer);

    @DELETE("agenda")
    Call<List<Contato>> removerContato(@Query("id") String id, @Header("Prefer") String prefer);

    @PATCH("agenda")
    Call<List<Contato>> atualizarContato(@Query("id") String id, @Body Contato contato,
                                         @Header("Prefer") String prefer);
}
