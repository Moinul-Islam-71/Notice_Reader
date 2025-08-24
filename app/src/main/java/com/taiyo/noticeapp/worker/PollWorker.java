package com.taiyo.noticeapp.worker;


import android.content.Context;


import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;


import com.taiyo.noticeapp.api.ApiService;
import com.taiyo.noticeapp.api.RetrofitClient;
import com.taiyo.noticeapp.data.AppDatabase;
import com.taiyo.noticeapp.data.GroupEntity;
import com.taiyo.noticeapp.model.Message;
import com.taiyo.noticeapp.notif.NotificationHelper;


import java.util.List;


import retrofit2.Response;


public class PollWorker extends Worker {
    public PollWorker(@NonNull Context context, @NonNull WorkerParameters params) { super(context, params); }


    @NonNull @Override public Result doWork() {
        String token = getApplicationContext().getSharedPreferences("auth", Context.MODE_PRIVATE).getString("token", "");
        ApiService api = RetrofitClient.get("https://your-backend.example/").create(ApiService.class);
        try {
            List<GroupEntity> groups = AppDatabase.get(getApplicationContext()).groupDao().getAll();
            int nid = 1000;
            for (GroupEntity g : groups) {
                Response<List<Message>> resp = api.messages("Bearer " + token, g.id).execute();
                if (resp.isSuccessful() && resp.body() != null && !resp.body().isEmpty()) {
                    Message last = resp.body().get(0); // assuming sorted desc by backend
                    NotificationHelper.notify(getApplicationContext(), g.name, last.text, nid++);
                }
            }
            return Result.success();
        } catch (Exception e) {
            return Result.retry();
        }
    }
}