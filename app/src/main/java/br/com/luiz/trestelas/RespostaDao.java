package br.com.luiz.trestelas;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;

public class RespostaDao {

    private final DbHelper helper;

    public RespostaDao(Context context) {
        helper = new DbHelper(context);
    }

    public void adicionar(Resposta r) {
        ContentValues v = new ContentValues();
        v.put("nome", r.getNome());
        v.put("cidade", r.getCidade());
        v.put("cor", r.getCor());
        SQLiteDatabase db = helper.getWritableDatabase();
        db.insert("resposta", null, v);
        db.close();
    }

    public List<Resposta> listar() {
        List<Resposta> lista = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT nome, cidade, cor FROM resposta ORDER BY nome", null);
        while (c.moveToNext()) {
            lista.add(new Resposta(c.getString(0), c.getString(1), c.getString(2)));
        }
        c.close();
        db.close();
        return lista;
    }
}
