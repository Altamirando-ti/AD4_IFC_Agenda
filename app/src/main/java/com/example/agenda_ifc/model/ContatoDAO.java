package com.example.agenda_ifc.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {
    private SQLiteDatabase database;
    private DatabaseHelper databaseHelper;

    // construtor - instancia o helper
    public ContatoDAO(Context context) {
        databaseHelper = new DatabaseHelper(context);
    }

    //abre o data base para escrita
    public void open(){
        database = databaseHelper.getWritableDatabase();
    }

    //fecha o database
    public void close(){
        databaseHelper.close();
    }

    //metodo para inserir novo contato
    public long adicionarContato(Contato contato){
        //
        ContentValues values = new ContentValues();
        values.put("nome", contato.getNome());
        values.put("email", contato.getEmail());
        values.put("telefone", contato.getTelefone());
        values.put("foto", contato.getFoto());
        return database.insert("contato", null, values);
    }
    //metodo para SELECT - retornando uma lista de contatos
    public List<Contato> listarContatos(){
        List<Contato> contatos = new ArrayList<>();
        //cursor para percorrer os resultados - query na tabela "contato"
        Cursor cursor = database.query("contato", null, null, null, null, null, "nome ASC");
        //cursor no inicio
        if (cursor.moveToFirst()){
            do {//repete
                Contato contato = new Contato();//cria uma instacia de Contato com os valores
                contato.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
                contato.setNome(cursor.getString(cursor.getColumnIndexOrThrow("nome")));
                contato.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));
                contato.setTelefone(cursor.getString(cursor.getColumnIndexOrThrow("telefone")));
                contato.setFoto(cursor.getString(cursor.getColumnIndexOrThrow("foto")));
                contatos.add(contato);
            }while(cursor.moveToNext()); //cursor para o próximo
        }
        cursor.close();
        return contatos;
    }

    //metodo para fazer o update de um contato
    public int atualizarContato(Contato contato){
        ContentValues values = new ContentValues();
        values.put("nome", contato.getNome());
        values.put("email", contato.getEmail());
        values.put("telefone", contato.getTelefone());
        values.put("foto", contato.getFoto());
        //update na tabela "contato" com os valores

        return database.update("contato", values, "id=?", new String[]{String.valueOf(contato.getId())});
    }

    //metodo delete pelo id
    public void apagarContato(int id){
        //delete na tabela "contato"
        database.delete("contato", "id=?", new String[]{String.valueOf(id)});
    }
    //metodo para SELECT por um id - retorna um contato

    public Contato buscaContatoPorId(int id){
        Cursor cursor = database.query("contato", null, "id=?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()){
            Contato contato = new Contato();
            contato.setId(cursor.getInt(cursor.getColumnIndexOrThrow("id")));
            contato.setNome(cursor.getString(cursor.getColumnIndexOrThrow("nome")));
            contato.setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")));
            contato.setTelefone(cursor.getString(cursor.getColumnIndexOrThrow("telefone")));
            contato.setFoto(cursor.getString(cursor.getColumnIndexOrThrow("foto")));
            cursor.close();
            return contato;
        }
        return null;
    }





}
