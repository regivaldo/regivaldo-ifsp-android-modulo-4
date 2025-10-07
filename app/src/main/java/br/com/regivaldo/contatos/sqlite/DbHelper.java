package br.com.regivaldo.contatos.sqlite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {

    private static final String CREATE_TABLE_CONTATOS =
            "CREATE TABLE " + DbConstants.TABLE_CONTATOS + "(" +
                DbConstants.COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                DbConstants.COLUMN_NOME + " TEXT" +
            ")";

    public DbHelper(Context context) {
        super(context, DbConstants.DATABASE_NAME, null, DbConstants.DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_CONTATOS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
