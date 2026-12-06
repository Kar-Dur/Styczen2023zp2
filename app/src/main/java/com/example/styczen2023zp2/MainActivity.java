package com.example.styczen2023zp2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editTextNotatka;
    Button buttonDodaj;
    ListView listViewNotatki;

    ArrayList<String> notatki;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNotatka = findViewById(R.id.editTextNotatka);
        buttonDodaj = findViewById(R.id.buttonDodaj);
        listViewNotatki = findViewById(R.id.listViewNotatki);

        notatki = new ArrayList<>();

        notatki.add("Zakupy: chleb, masło, ser");
        notatki.add("Do zrobienia: obiad, umyć podłogi");
        notatki.add("weekend: kino, spacer z psem");

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                notatki
        );

        listViewNotatki.setAdapter(adapter);

        buttonDodaj.setOnClickListener(v -> {
            String tekst = editTextNotatka.getText().toString();

            notatki.add(tekst);
            adapter.notifyDataSetChanged();

            editTextNotatka.setText("");
        });
    }
}
