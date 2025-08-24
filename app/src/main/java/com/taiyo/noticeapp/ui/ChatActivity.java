package com.taiyo.noticeapp.ui;


import android.os.Bundle;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.taiyo.noticeapp.R;
import com.taiyo.noticeapp.api.ApiService;
import com.taiyo.noticeapp.api.RetrofitClient;
import com.taiyo.noticeapp.model.Message;
import com.taiyo.noticeapp.ui.adapters.MessageAdapter;


import java.text.DateFormat;
import java.util.List;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ChatActivity extends AppCompatActivity {


    private MessageAdapter adapter;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);


        String groupId = getIntent().getStringExtra("groupId");
        String groupName = getIntent().getStringExtra("groupName");


        Toolbar tb = findViewById(R.id.toolbarChat);
        setSupportActionBar(tb);
        getSupportActionBar().setTitle(groupName);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        tb.setNavigationOnClickListener(v -> onBackPressed());


        RecyclerView rv = findViewById(R.id.rvMessages);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MessageAdapter(DateFormat.getDateTimeInstance());
        rv.setAdapter(adapter);


        String token = getSharedPreferences("auth", MODE_PRIVATE).getString("token", "");
        ApiService api = RetrofitClient.get("https://your-backend.example/").create(ApiService.class);
        api.messages("Bearer " + token, groupId).enqueue(new Callback<List<Message>>() {
            @Override public void onResponse(Call<List<Message>> call, Response<List<Message>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.submit(response.body());
                }
            }
            @Override public void onFailure(Call<List<Message>> call, Throwable t) { }
        });
    }
}