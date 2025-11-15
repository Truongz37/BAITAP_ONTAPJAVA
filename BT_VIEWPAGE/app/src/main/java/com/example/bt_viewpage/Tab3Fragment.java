package com.example.bt_viewpage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;

public class Tab3Fragment extends Fragment {

    RecyclerView recyclerView;

    public Tab3Fragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tab3, container, false);

        recyclerView = view.findViewById(R.id.rcvTab3);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2); // 2 cột
        recyclerView.setLayoutManager(gridLayoutManager);

        ArrayList<Item> list = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            list.add(new Item("Sinh viên " + i, R.drawable.ic_launcher_foreground));
        }

        recyclerView.setAdapter(new MyRecyclerAdapter(list));

        return view;
    }
}
