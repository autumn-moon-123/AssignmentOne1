package com.example.assignment1;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // 辅助方法：处理跳转逻辑
    private void openDetail(int index, String name) {

        Toast.makeText(this, name + " clicked", Toast.LENGTH_SHORT).show();


        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("CATEGORY_INDEX", index);
        startActivity(intent);
    }



    public void onFacilitiesClick(View view) {
        openDetail(0, "Facilities");
    }

    public void onEventsClick(View view) {
        openDetail(1, "Events");
    }

    public void onClubsClick(View view) {
        openDetail(2, "Clubs");
    }

    public void onSupportClick(View view) {
        openDetail(3, "Support");
    }
}