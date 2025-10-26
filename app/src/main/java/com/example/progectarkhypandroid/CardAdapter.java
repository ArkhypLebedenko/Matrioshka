package com.example.progectarkhypandroid;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CardAdapter extends RecyclerView.Adapter<CardAdapter.VH> {
    public interface OnSpeak { void onSpeak(String text); }

    private final List<Card> items;
    private final OnSpeak onSpeak;
    private final boolean isColorMode;

    public CardAdapter(List<Card> items, OnSpeak onSpeak, boolean isColorMode) {
        this.items = items;
        this.onSpeak = onSpeak;
        this.isColorMode = isColorMode;
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_card, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Card c = items.get(position);
        holder.tvRussian.setText(c.russian);
        holder.tvTrans.setText(c.transcription);
        holder.tvSpanish.setText(c.spanish);

        holder.btnSpeak.setOnClickListener(v -> onSpeak.onSpeak(c.russian));
        holder.itemView.setOnClickListener(v -> onSpeak.onSpeak(c.russian));

        if (isColorMode && c.bgColor != 0) {
            holder.cardView.setCardBackgroundColor(c.bgColor);
            int textColor = contrastColor(c.bgColor);
            holder.tvRussian.setTextColor(textColor);
            holder.tvTrans.setTextColor(textColor);
            holder.tvSpanish.setTextColor(textColor);
        }
    }

    @Override public int getItemCount() { return items.size(); }

    private int contrastColor(int color) {
        double brightness = (0.299 * Color.red(color) + 0.587 * Color.green(color) + 0.114 * Color.blue(color)) / 255;
        return brightness > 0.5 ? Color.BLACK : Color.WHITE;
    }

    static class VH extends RecyclerView.ViewHolder {
        final CardView cardView;
        final TextView tvRussian, tvTrans, tvSpanish;
        final ImageButton btnSpeak;

        VH(@NonNull View itemView) {
            super(itemView);
            cardView = (CardView)itemView;
            tvRussian = itemView.findViewById(R.id.tv_russian);
            tvTrans = itemView.findViewById(R.id.tv_trans);
            tvSpanish = itemView.findViewById(R.id.tv_spanish);
            btnSpeak = itemView.findViewById(R.id.btn_speak);
        }
    }
}