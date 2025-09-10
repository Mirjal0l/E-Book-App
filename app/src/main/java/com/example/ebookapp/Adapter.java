//package com.example.ebookapp;
//
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import java.util.ArrayList;
//
//public class Adapter extends RecyclerView.Adapter<Adapter.ViewHolder> {
//    private ArrayList<String> data;
//    private OnCardItemClickListener onCardItemClickListener;
//
//    public Adapter(ArrayList<String> data) {
//        this.data = data;
//    }
//
//    public Adapter(ArrayList<String> data, OnCardItemClickListener onCardItemClickListener) {
//        this.data = data;
//        this.onCardItemClickListener = onCardItemClickListener;
//    }
//
//    @NonNull
//    @Override
//    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_list, parent, false);
//        return new ViewHolder(view, onCardItemClickListener);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
//        holder.bindData(data.get(position), position + 1);
//    }
//
//    @Override
//    public int getItemCount() {
//        return data.size();
//    }
//
//    class ViewHolder extends RecyclerView.ViewHolder{
//        public ViewHolder(@NonNull View itemView, OnCardItemClickListener onCardItemClickListener) {
//            super(itemView);
//            itemView.setOnClickListener(view -> {
//                if (onCardItemClickListener != null) {
//                    int p = getAdapterPosition();
//                    if (p != RecyclerView.NO_POSITION) {
//                        onCardItemClickListener.onCardItemClick(p);
//                    }
//                }
//            });
//        }
//
//        public void bindData(String rejasi, int nomeri){
//            TextView number_text = itemView.findViewById(R.id.number_text);
//            TextView title_text = itemView.findViewById(R.id.title_text);
//
//            number_text.setText(nomeri);
//            title_text.setText(rejasi);
//        }
//    }
//}


package com.example.ebookapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Adapter extends RecyclerView.Adapter<Adapter.ViewHolder>{
    private ArrayList<String> data;
    private OnCardItemClickListener listener;

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_list, parent, false);
        return new ViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bindData(data.get(position), position + 1);
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    public interface OnCardItemClickListener{
        void onCardItemClick(int position);
    }

    public Adapter(ArrayList<String> data, OnCardItemClickListener listener) {
        this.data = data;
        this.listener = listener;
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        public ViewHolder(@NonNull View itemView, OnCardItemClickListener listener) {
            super(itemView);
            itemView.setOnClickListener(view -> {
                if (listener != null) {
                    int p = getAdapterPosition();
                    if (p != RecyclerView.NO_POSITION){
                        listener.onCardItemClick(p);
                    }
                }
            });
        }

        public void bindData(String item, int num) {
            TextView number_Text = itemView.findViewById(R.id.number_text);
            TextView title_Text = itemView.findViewById(R.id.title_text);
            number_Text.setText(String.valueOf(num));
            title_Text.setText(item);
        }
    }
}
