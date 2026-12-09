package com.supptic.spamguard.ui;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.supptic.spamguard.R;
import com.supptic.spamguard.model.Analyse;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
public class AnalyseAdapter extends ListAdapter<Analyse, AnalyseAdapter.AnalyseViewHolder> {
    public AnalyseAdapter() { super(DIFF); }
    private static final DiffUtil.ItemCallback<Analyse> DIFF =
            new DiffUtil.ItemCallback<Analyse>() {
                @Override
                public boolean areItemsTheSame(@NonNull Analyse a, @NonNull Analyse b) {
                    return a.getHorodatage() == b.getHorodatage();
                }
                @Override
                public boolean areContentsTheSame(@NonNull Analyse a, @NonNull Analyse b) {
                    return a.getTexte().equals(b.getTexte());
                }
            };
    @NonNull
    @Override
    public AnalyseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_analyse, parent, false);
        return new AnalyseViewHolder(v);
    }
    @Override
    public void onBindViewHolder(@NonNull AnalyseViewHolder holder, int position) {
        holder.bind(getItem(position));
    }
    static class AnalyseViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivIcone;
        private final TextView tvTexte, tvVerdict, tvHeure, tvPourcentage;
        private final SimpleDateFormat fmt = new SimpleDateFormat("HH:mm", Locale.getDefault());
        AnalyseViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcone = itemView.findViewById(R.id.ivIcone);
            tvTexte = itemView.findViewById(R.id.tvTexte);
            tvVerdict = itemView.findViewById(R.id.tvVerdict);
            tvHeure = itemView.findViewById(R.id.tvHeure);
            tvPourcentage = itemView.findViewById(R.id.tvPourcentage);
        }
        void bind(Analyse a) {
            boolean spam = a.getReponse().isSpam();
            int couleur = ContextCompat.getColor(itemView.getContext(),
                    spam ? R.color.danger : R.color.safe);
            ivIcone.setImageResource(spam ? R.drawable.ic_warning : R.drawable.ic_check_circle);
            ((GradientDrawable) ivIcone.getBackground()).setColor(couleur);
            tvTexte.setText(a.getTexte());
            tvVerdict.setText(spam ? R.string.verdict_spam : R.string.verdict_ham);
            tvVerdict.setTextColor(couleur);
            tvHeure.setText(itemView.getContext().getString(
                    R.string.heure_format, fmt.format(new Date(a.getHorodatage()))));
            int pct = (int) Math.round(a.getReponse().getProbabiliteSpam() * 100);
            tvPourcentage.setText(itemView.getContext().getString(R.string.pourcentage_format, pct));
            tvPourcentage.setTextColor(couleur);
        }
    }
}