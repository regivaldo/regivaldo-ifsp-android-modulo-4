package br.com.regivaldo.contatos.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import br.com.regivaldo.contatos.model.Contato;
import br.com.regivaldo.contatos.sqlite.DbConstants;
import br.com.regivaldo.contatos.sqlite.DbHelper;

public class ContatoDao {
    private final SQLiteDatabase db;

    public ContatoDao(Context context) {
        DbHelper dbHelper = new DbHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public void inserirContato(String nome) {
        ContentValues values = new ContentValues();
        values.put(DbConstants.COLUMN_NOME, nome);

        db.insert(DbConstants.TABLE_CONTATOS, null, values);
    }

    public List<Contato> listarContatos() {
        List<Contato> contatos = new ArrayList<>();
        Cursor cursor = db.query(
                DbConstants.TABLE_CONTATOS,
                new String[]{ DbConstants.COLUMN_ID, DbConstants.COLUMN_NOME },
                null, null, null, null, null
        );

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String nome = cursor.getString(1);

                Contato contato = new Contato(id, nome);
                contatos.add(contato);
            } while (cursor.moveToNext());
        }

        cursor.close();
        return contatos;
    }
}
