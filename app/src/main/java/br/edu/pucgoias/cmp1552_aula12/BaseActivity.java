package br.edu.pucgoias.cmp1552_aula12;

import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// A partir do targetSdk 35 o Android desenha a tela por baixo da barra de status e do
// teclado. Sem somar esse espaco no padding, o topo do layout fica escondido atras da barra.
public abstract class BaseActivity extends AppCompatActivity {

    protected void ajustarBarrasDoSistema(View raiz) {
        int esquerda = raiz.getPaddingLeft();
        int topo = raiz.getPaddingTop();
        int direita = raiz.getPaddingRight();
        int baixo = raiz.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(raiz, (v, insets) -> {
            Insets barras = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            v.setPadding(esquerda + barras.left, topo + barras.top,
                    direita + barras.right, baixo + barras.bottom);
            return insets;
        });
    }
}
