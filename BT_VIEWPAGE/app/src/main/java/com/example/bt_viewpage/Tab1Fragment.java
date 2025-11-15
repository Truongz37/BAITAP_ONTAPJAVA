package com.example.bt_viewpage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

public class Tab1Fragment extends Fragment {

    RecyclerView recyclerView;

    public Tab1Fragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tab1, container, false);

        recyclerView = view.findViewById(R.id.rcvTab1);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        ArrayList<Item> list = new ArrayList<>();
        for (int i = 1; i <= 15; i++) {
            list.add(new Item("Sức khỏe " + i, R.drawable.ic_launcher_foreground));
        }

        recyclerView.setAdapter(new MyRecyclerAdapter(list));

        return view;
    }
}
