package com.example.bt_viewpage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

public class Tab2Fragment extends Fragment {

    RecyclerView recyclerView;

    public Tab2Fragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tab2, container, false);

        recyclerView = view.findViewById(R.id.rcvTab2);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        layoutManager.setOrientation(LinearLayoutManager.HORIZONTAL); // lộn xộn ngang
        recyclerView.setLayoutManager(layoutManager);

        ArrayList<Item> list = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            list.add(new Item("Xe thể thao " + i, R.drawable.ic_launcher_foreground));
        }

        recyclerView.setAdapter(new MyRecyclerAdapter(list));

        return view;
    }
}
