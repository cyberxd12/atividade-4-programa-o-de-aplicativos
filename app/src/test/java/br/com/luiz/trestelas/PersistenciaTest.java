package br.com.luiz.trestelas;

import static org.junit.Assert.*;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowToast;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34)
public class PersistenciaTest {
    private static int itens(MainActivity home) {
        RecyclerView lista = home.findViewById(R.id.saved_list);
        return lista.getAdapter().getItemCount();
    }

    @Test public void daoGravaEListaOrdenadoPorNomeEmNovaInstancia() {
        Context context = RuntimeEnvironment.getApplication();
        new RespostaDao(context).adicionar(new Resposta("Maria", "Recife", "Verde"));
        new RespostaDao(context).adicionar(new Resposta("Ana", "Natal", "Azul"));
        List<Resposta> lista = new RespostaDao(context).listar();
        assertEquals(2, lista.size());
        assertEquals("Ana", lista.get(0).getNome());
        assertEquals("Natal", lista.get(0).getCidade());
        assertEquals("Azul", lista.get(0).getCor());
        assertEquals("Maria", lista.get(1).getNome());
    }

    @Test public void salvarRespostasAtualizaListaEContinuaAoReabrir() {
        Intent intent = new Intent().putExtra(NavigationData.NAME, "Luiz")
                .putExtra(NavigationData.CITY, "Salvador")
                .putExtra(NavigationData.COLOR, "Azul");
        try (ActivityController<MainActivity> controller =
                Robolectric.buildActivity(MainActivity.class, intent).setup()) {
            controller.get().findViewById(R.id.save_responses).performClick();
            assertEquals(1, itens(controller.get()));
            controller.recreate();
            assertEquals(1, itens(controller.get()));
        }
        // Nova Activity, como ao reabrir o app: os dados vêm do banco.
        try (ActivityController<MainActivity> reaberta = Robolectric.buildActivity(MainActivity.class).setup()) {
            assertEquals(1, itens(reaberta.get()));
        }
    }

    @Test public void dadosInvalidosMostramMensagemENaoSalvam() {
        try (ActivityController<MainActivity> controller = Robolectric.buildActivity(MainActivity.class).setup()) {
            MainActivity home = controller.get();
            home.findViewById(R.id.save_responses).performClick();
            assertEquals("Digite seu nome antes de salvar", ShadowToast.getTextOfLatestToast());
            assertEquals(0, itens(home));
            assertFalse(home.isFinishing());
        }
    }
}
