package br.com.regivaldo.contatos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

import br.com.regivaldo.contatos.adapter.ContatoAdapter;
import br.com.regivaldo.contatos.dao.ContatoDao;
import br.com.regivaldo.contatos.model.Contato;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loadContatos();
    }

    private void loadContatos() {
        ContatoDao contatoDao = new ContatoDao(this);

        List<Contato> contatos = contatoDao.listarContatos();
        ContatoAdapter contatoAdapter = new ContatoAdapter(contatos, this);

        ListView lvContatos = findViewById(R.id.lvContatos);
        lvContatos.setAdapter(contatoAdapter);

        Button btNovoContato = findViewById(R.id.btNovoContato);
        btNovoContato.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        Intent telaNovoContato = new Intent(MainActivity.this, NovoContato.class);
        startActivity(telaNovoContato);
    }
}