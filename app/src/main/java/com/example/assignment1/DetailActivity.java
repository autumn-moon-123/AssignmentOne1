package com.example.assignment1;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail); // 这里绑定了刚才那个 XML

        // 1. 获取 Intent 传递过来的 Index
        int index = getIntent().getIntExtra("CATEGORY_INDEX", 0);

        // 2. 获取 UI 控件
        ImageView imgView = findViewById(R.id.detail_image);
        TextView titleView = findViewById(R.id.detail_title);
        TextView contentView = findViewById(R.id.detail_content);

        // 3. 从 arrays.xml 加载数据
        String[] titles = getResources().getStringArray(R.array.string_array_titles);
        String[] contents = getResources().getStringArray(R.array.string_array_content);
        String[] imgNames = getResources().getStringArray(R.array.string_array_images);

        // 4. 设置文本 (直接使用 index，不使用 if/switch)
        titleView.setText(titles[index]);
        contentView.setText(contents[index]);

        // 5. 动态设置图片
        String imgName = imgNames[index].trim();
        // 通过字符串名字找到资源ID
        int resID = getResources().getIdentifier(imgName, "drawable", getPackageName());
        imgView.setImageResource(resID);
    }
}