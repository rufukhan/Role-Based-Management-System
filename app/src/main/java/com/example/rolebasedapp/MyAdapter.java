package com.example.rolebasedapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.VH> {

    ArrayList<String> data;

    public MyAdapter(ArrayList<String> d) {
        data = d;
    }

    class VH extends RecyclerView.ViewHolder {
        TextView tv;
        VH(View v) {
            super(v);
            tv = v.findViewById(R.id.text);
        }
    }

    public VH onCreateViewHolder(ViewGroup p, int v) {
        View view = LayoutInflater.from(p.getContext())
                .inflate(R.layout.row, p, false);
        return new VH(view);
    }

    public void onBindViewHolder(VH h, int p) {
        h.tv.setText(data.get(p));
    }

    public int getItemCount() {
        return data.size();
    }
}

