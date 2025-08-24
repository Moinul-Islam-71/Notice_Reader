package com.taiyo.noticeapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;


import com.taiyo.noticeapp.R;
import com.taiyo.noticeapp.data.AppDatabase;
import com.taiyo.noticeapp.data.GroupEntity;
import com.taiyo.noticeapp.ui.adapters.GroupAdapter;
import com.taiyo.noticeapp.worker.PollWorker;


import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


public class MainActivity extends AppCompatActivity implements GroupAdapter.OnGroupClick {


    private RecyclerView rv;
    private GroupAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        PeriodicWorkRequest req = new PeriodicWorkRequest.Builder(PollWorker.class, 15, TimeUnit.MINUTES).build();
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
                "poll_worker",
                ExistingPeriodicWorkPolicy.KEEP,
                req
        );
        getSupportActionBar().setTitle("Selected Groups");


        rv = findViewById(R.id.rvGroups);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new GroupAdapter();
        adapter.setOnGroupClick(this);
        rv.setAdapter(adapter);
    }


    @Override protected void onResume() {
        super.onResume();
        loadGroups();
    }


    private void loadGroups() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<GroupEntity> list = AppDatabase.get(this).groupDao().getAll();
            runOnUiThread(() -> adapter.submit(list));
        });
    }


    @Override public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }


    @Override public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            new SelectGroupsDialog().show(getSupportFragmentManager(), "select");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


    @Override public void onOpen(GroupEntity entity) {
        Intent i = new Intent(this, ChatActivity.class);
        i.putExtra("groupId", entity.id);
        i.putExtra("groupName", entity.name);
        startActivity(i);
    }
}