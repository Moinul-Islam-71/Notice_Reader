package com.taiyo.noticeapp.ui.adapters;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.taiyo.noticeapp.R;
import com.taiyo.noticeapp.data.GroupEntity;


import java.util.ArrayList;
import java.util.List;


public class GroupAdapter extends RecyclerView.Adapter<GroupAdapter.VH> {
    public interface OnGroupClick { void onOpen(GroupEntity entity); }


    private final List<GroupEntity> data = new ArrayList<>();
    private OnGroupClick listener;


    public void setOnGroupClick(OnGroupClick l) { this.listener = l; }


    public void submit(List<GroupEntity> list) {
        data.clear();
        if (list != null) data.addAll(list);
        notifyDataSetChanged();
    }


    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_group, parent, false);
        return new VH(v);
    }


    @Override public void onBindViewHolder(@NonNull VH h, int i) {
        GroupEntity e = data.get(i);
        ((TextView) h.itemView.findViewById(R.id.tvGroupName)).setText(e.name);
        h.itemView.findViewById(R.id.cbSelect).setVisibility(View.GONE);
        h.itemView.setOnClickListener(v -> { if (listener != null) listener.onOpen(e); });
    }


    @Override public int getItemCount() { return data.size(); }


    static class VH extends RecyclerView.ViewHolder { VH(@NonNull View itemView) { super(itemView); } }
}