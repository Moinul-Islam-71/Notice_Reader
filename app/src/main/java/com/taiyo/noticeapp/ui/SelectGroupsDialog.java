package com.taiyo.noticeapp.ui;


import android.app.Dialog;
import android.content.Context; // Added import
import android.os.Bundle;
import android.view.LayoutInflater; // Added import
import android.view.View; // Added import
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.appcompat.app.AlertDialog; // Keep this import for AlertDialog.Builder
import androidx.recyclerview.widget.LinearLayoutManager; // Added import
import androidx.recyclerview.widget.RecyclerView; // Added import


import com.taiyo.noticeapp.R;
import com.taiyo.noticeapp.api.ApiService;
import com.taiyo.noticeapp.api.RetrofitClient;
import com.taiyo.noticeapp.data.AppDatabase;
import com.taiyo.noticeapp.data.GroupEntity;
import com.taiyo.noticeapp.model.Group;
import com.taiyo.noticeapp.ui.adapters.GroupPickAdapter;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class SelectGroupsDialog extends DialogFragment {


    private GroupPickAdapter pickAdapter;


    @NonNull
    @Override public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View root = LayoutInflater.from(requireContext()).inflate(R.layout.activity_select_groups_dialog, null);
        RecyclerView rv = root.findViewById(R.id.rvAllGroups);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        pickAdapter = new GroupPickAdapter();
        rv.setAdapter(pickAdapter);


        Button btnCancel = root.findViewById(R.id.btnCancel);
        Button btnSave = root.findViewById(R.id.btnSave);


        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setView(root)
                .create();


        btnCancel.setOnClickListener(v -> dismiss());
        btnSave.setOnClickListener(v -> saveSelected());


        fetchGroups();
        return dialog;
    }


    private void fetchGroups() {
        String token = requireContext().getSharedPreferences("auth", Context.MODE_PRIVATE).getString("token", "");
        ApiService api = RetrofitClient.get("https://your-backend.example/").create(ApiService.class);
        api.groups("Bearer " + token).enqueue(new Callback<List<Group>>() {
            @Override public void onResponse(@NonNull Call<List<Group>> call, @NonNull Response<List<Group>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    pickAdapter.submit(response.body());
                }
            }
            @Override public void onFailure(@NonNull Call<List<Group>> call, @NonNull Throwable t) {}
        });
    }


    private void saveSelected() {
        List<Group> selected = new ArrayList<>(pickAdapter.getSelected());
        Executors.newSingleThreadExecutor().execute(() -> {
            for (Group g : selected) {
                AppDatabase.get(requireContext()).groupDao().upsert(new GroupEntity(g.id, g.name));
            }
            dismiss();
        });
    }
}