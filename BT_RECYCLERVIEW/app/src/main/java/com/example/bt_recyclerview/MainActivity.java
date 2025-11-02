package com.example.bt_recyclerview;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;
import java.util.List;

// 1. Thêm "implements HealthAdapter.OnItemClickListener"
public class MainActivity extends AppCompatActivity implements HealthAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private HealthAdapter adapter;
    private List<HealthItem> items;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.rvHealthItems);

        StaggeredGridLayoutManager layoutManager =
                new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);

        items = new ArrayList<>();
        items.add(new HealthItem("Uống đủ nước", "Uống 2 lít nước mỗi ngày giúp thanh lọc cơ thể.", R.drawable.nuoc));
        items.add(new HealthItem("Tập thể dục", "Chỉ cần 30 phút vận động nhẹ mỗi ngày.", R.drawable.vandong));
        items.add(new HealthItem("Ngủ đủ giấc", "Giúp phục hồi năng lượng, cải thiện trí nhớ.", R.drawable.ngudugiac));
        items.add(new HealthItem("Ăn rau xanh", "Bổ sung vitamin và chất xơ.", R.drawable.anrauxanh));
        items.add(new HealthItem("Thiền mỗi ngày", "Giảm stress, ổn định cảm xúc.", R.drawable.thien));
        items.add(new HealthItem("Hạn chế đường", "Giúp phòng tránh tiểu đường, béo phì.", R.drawable.anitduong));
        items.add(new HealthItem("Ăn trái cây", "Nguồn cung cấp vitamin tự nhiên tuyệt vời.", R.drawable.traicay));
        items.add(new HealthItem("Đọc sách", "Mở rộng kiến thức, thư giãn tinh thần.", R.drawable.docsach));
        items.add(new HealthItem("Suy nghĩ tích cực", "Tinh thần lạc quan giúp cải thiện sức khỏe.", R.drawable.tichcuc));
        items.add(new HealthItem("Giữ vệ sinh", "Rửa tay thường xuyên để phòng ngừa vi khuẩn.", R.drawable.ruatay));
        adapter = new HealthAdapter(items, this);

        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onItemClick(HealthItem item) {
        Toast.makeText(this,  item.getTitle(), Toast.LENGTH_SHORT).show();
    }
}