package com.example.studentapp;

import android.app.AlertDialog;
import android.content.Context;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.studentapp.model.Etudiant;
import java.util.List;

public class EtudiantAdapter
        extends RecyclerView.Adapter<EtudiantAdapter.ViewHolder> {

    public interface ActionListener {
        void onSupprimer(Etudiant e);
    }

    private final List<Etudiant> data;
    private final ActionListener listener;

    public EtudiantAdapter(List<Etudiant> data, ActionListener listener) {
        this.data     = data;
        this.listener = listener;
    }

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_etudiant, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Etudiant e = data.get(pos);
        h.tvNom.setText(e.getFirstName() + " " + e.getLastName());
        h.tvDetails.setText(e.getResidence() + " · " + e.getGenre());

        h.itemView.setOnClickListener(v -> {
            Context ctx = v.getContext();
            new AlertDialog.Builder(ctx)
                    .setTitle("Action sur l'étudiant")
                    .setMessage(e.getFirstName() + " " + e.getLastName())
                    .setPositiveButton("Supprimer", (d, w) -> {
                        new AlertDialog.Builder(ctx)
                                .setTitle("Confirmation")
                                .setMessage("Voulez-vous supprimer cet étudiant ?")
                                .setPositiveButton("Oui", (d2, w2) -> listener.onSupprimer(e))
                                .setNegativeButton("Annuler", null)
                                .show();
                    })
                    .setNegativeButton("Fermer", null)
                    .show();
        });
    }

    @Override public int getItemCount() { return data.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNom, tvDetails;
        ViewHolder(View v) {
            super(v);
            tvNom     = v.findViewById(R.id.tvNomComplet);
            tvDetails = v.findViewById(R.id.tvDetails);
        }
    }
}