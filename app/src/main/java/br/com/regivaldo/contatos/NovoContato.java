package br.com.regivaldo.contatos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import br.com.regivaldo.contatos.dao.ContatoDao;
import br.com.regivaldo.contatos.model.Contato;

public class NovoContato extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_novo_contato);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btSave = findViewById(R.id.btSave);
        btSave.setOnClickListener(this);

        Button btCancel = findViewById(R.id.btCancel);
        btCancel.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btSave) {
            EditText tiNome = findViewById(R.id.tiNome);

            ContatoDao dao = new ContatoDao(this);
            dao.inserirContato(tiNome.getText().toString());

            Toast.makeText(
                    NovoContato.this,
                    R.string.contato_inserido_com_sucesso,
                    Toast.LENGTH_LONG).show();
        }

        Intent telaMain = new Intent(NovoContato.this, MainActivity.class);
        startActivity(telaMain);
    }
}