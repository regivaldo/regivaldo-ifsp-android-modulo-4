package br.com.regivaldo.contatos.adapter;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

import br.com.regivaldo.contatos.R;
import br.com.regivaldo.contatos.model.Contato;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ContatoAdapter extends BaseAdapter {

    private final List<Contato> contatos;
    private final Activity activity;

    @Override
    public int getCount() {
        return contatos.size();
    }

    @Override
    public Object getItem(int position) {
        return contatos.get(position);
    }

    @Override
    public long getItemId(int position) {
        return contatos.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = activity.getLayoutInflater().inflate(R.layout.lista_contato, parent, false);
        Contato contato = contatos.get(position);

        TextView tvNomeContatoLista = view.findViewById(R.id.tvNomeContatoLista);
        tvNomeContatoLista.setText(contato.getNome());

        return view;
    }
}
