package com.leandro.convertormedidas.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "conversor.db";
    private static final int DB_VERSION = 1;
    public static final String TABLE_HISTORICO = "historico";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_HISTORICO + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "valorOriginal REAL," +
                "valorConvertido REAL," +
                "tipo TEXT" +
                ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HISTORICO);
        onCreate(db);
    }

    // Adicionar conversão no banco
    public void adicionarHistorico(double valorOriginal, double valorConvertido, String tipo) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("valorOriginal", valorOriginal);
        cv.put("valorConvertido", valorConvertido);
        cv.put("tipo", tipo);
        db.insert(TABLE_HISTORICO, null, cv);
    }

    // Listar histórico
    public Cursor getHistorico() {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_HISTORICO + " ORDER BY id DESC", null);
    }

    // Limpar histórico
    public void limparHistorico() {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_HISTORICO, null, null);
    }
}