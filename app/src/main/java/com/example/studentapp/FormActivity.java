package com.example.studentapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.*;
import com.android.volley.toolbox.*;
import com.example.studentapp.model.Etudiant;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.*;

public class FormActivity extends AppCompatActivity {

    private static final String TAG = "FormActivity";
    private static final String URL_CREATE =
            "http://10.0.2.2/api_v1/ws/createEt.php";

    private EditText inputNom, inputPrenom;
    private Spinner  spinnerVille;
    private RadioButton rbHomme, rbFemme;
    private Button  btnSoumettre, btnVoirListe;
    private RequestQueue queue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        inputNom      = findViewById(R.id.inputNom);
        inputPrenom   = findViewById(R.id.inputPrenom);
        spinnerVille  = findViewById(R.id.spinnerVille);
        rbHomme       = findViewById(R.id.rbHomme);
        rbFemme       = findViewById(R.id.rbFemme);
        btnSoumettre  = findViewById(R.id.btnSoumettre);
        btnVoirListe  = findViewById(R.id.btnVoirListe);

        queue = Volley.newRequestQueue(this);

        btnSoumettre.setOnClickListener(v -> envoyerDonnees());
        btnVoirListe.setOnClickListener(v -> {
            startActivity(new Intent(this, ListActivity.class));
        });
    }

    private void envoyerDonnees() {
        String nom    = inputNom.getText().toString().trim();
        String prenom = inputPrenom.getText().toString().trim();

        if (nom.isEmpty() || prenom.isEmpty()) {
            Toast.makeText(this, "Merci de remplir tous les champs",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest req = new StringRequest(
                Request.Method.POST, URL_CREATE,
                response -> {
                    Log.d(TAG, "Réponse: " + response);
                    Type listType = new TypeToken<List<Etudiant>>(){}.getType();
                    List<Etudiant> liste = new Gson().fromJson(response, listType);
                    Toast.makeText(this,
                            "Ajouté! Total: " + liste.size() + " étudiants",
                            Toast.LENGTH_LONG).show();
                    inputNom.setText("");
                    inputPrenom.setText("");
                },
                error -> {
                    Log.e(TAG, "Erreur réseau: " + error.getMessage());
                    Toast.makeText(this, "Erreur de connexion",
                            Toast.LENGTH_SHORT).show();
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                String genre = rbHomme.isChecked() ? "homme" : "femme";
                Map<String, String> params = new HashMap<>();
                params.put("txt_nom",    inputNom.getText().toString().trim());
                params.put("txt_prenom", inputPrenom.getText().toString().trim());
                params.put("txt_ville",  spinnerVille.getSelectedItem().toString());
                params.put("txt_sexe",   genre);
                return params;
            }
        };
        queue.add(req);
    }
}
