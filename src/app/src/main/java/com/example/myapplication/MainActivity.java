package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ArrayList<String> your_array = new ArrayList<>();

        your_array.add("https://www.anu.edu.au/");
        your_array.add("https://www.google.com/");
        ArrayAdapter adapter = new ArrayAdapter(this,android.R.layout.simple_list_item_1,your_array);
        ListView your_ListView = findViewById(R.id.listView);
        your_ListView.setAdapter(adapter);

        EditText urlEditText = findViewById(R.id.EditText);
        Button addButton = findViewById(R.id.button);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 获取 EditText 中的文本
                String url = urlEditText.getText().toString();

                // 检查 URL 是否为空
                if (!url.isEmpty()) {
                    // 添加 URL 到 ArrayList
                    your_array.add(url);

                    // 通知适配器数据已更改
                    adapter.notifyDataSetChanged();

                    // 清空 EditText
                    urlEditText.setText("");
                }
            }
        });
        your_ListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedUrl = your_array.get(position); // 获取点击的URL
                Intent intent = new Intent(getApplicationContext(), ActivityWeb.class);
                intent.putExtra("URL", selectedUrl); // 传递URL到WebView Activity
                startActivity(intent);
            }
        });
    }
}