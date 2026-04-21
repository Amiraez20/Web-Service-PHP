package com.example.studentapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import com.android.volley.*;
import com.android.volley.toolbox.*;
import com.example.studentapp.model.Etudiant;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.*;

public class ListActivity extends AppCompatActivity {

    private static final String TAG      = "ListActivity";
    private static final String URL_LIST = "http://10.0.2.2/api_v1/ws/loadEt.php";

    private RecyclerView     recyclerView;
    private EtudiantAdapter adapter;
    private List<Etudiant>   liste = new ArrayList<>();
    private RequestQueue    queue;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new EtudiantAdapter(liste, etudiant ->
                supprimerEtudiant(etudiant.getId())
        );
        recyclerView.setAdapter(adapter);

        queue = Volley.newRequestQueue(this);
        chargerListe();
        btnRetour = findViewById(R.id.btnRetour);
        btnRetour.setOnClickListener(v -> finish());
    }

    private void chargerListe() {
        JsonArrayRequest req = new JsonArrayRequest(
                Request.Method.GET, URL_LIST, null,
                jsonArray -> {
                    liste.clear();
                    Type t = new TypeToken<List<Etudiant>>(){}.getType();
                    liste.addAll(new Gson().fromJson(jsonArray.toString(), t));
                    adapter.notifyDataSetChanged();
                },
                error -> {
                    Log.e(TAG, "Erreur chargement: " + error.getMessage());
                    Toast.makeText(this, "Impossible de charger la liste",
                            Toast.LENGTH_SHORT).show();
                }
        );
        queue.add(req);
    }

    private void supprimerEtudiant(int id) {
        String url = "http://10.0.2.2/api_v1/ws/deleteEt.php?id=" + id;
        StringRequest req = new StringRequest(url,
                response -> {
                    Toast.makeText(this, "Étudiant supprimé", Toast.LENGTH_SHORT).show();
                    chargerListe();
                },
                error -> Toast.makeText(this, "Erreur suppression",
                        Toast.LENGTH_SHORT).show()
        );
        queue.add(req);
    }
}
