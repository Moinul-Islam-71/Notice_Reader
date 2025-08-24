package com.taiyo.noticeapp.ui.adapters;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.taiyo.noticeapp.R;
import com.taiyo.noticeapp.model.Group;


import java.util.ArrayList;
import java.util.List;


public class GroupPickAdapter extends RecyclerView.Adapter<GroupPickAdapter.VH> {
    private final List<Group> data = new ArrayList<>();
    private final SparseBooleanArray checked = new SparseBooleanArray();


    public void submit(List<Group> groups) {
        data.clear();
        if (groups != null) data.addAll(groups);
        checked.clear();
        notifyDataSetChanged();
    }


    public List<Group> getSelected() {
        List<Group> out = new ArrayList<>();
        for (int i = 0; i < data.size(); i++) if (checked.get(i, false)) out.add(data.get(i));
        return out;
    }


    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_group, parent, false);
        return new VH(v);
    }


    @Override public void onBindViewHolder(@NonNull VH h, int i) {
        Group g = data.get(i);
        TextView name = h.itemView.findViewById(R.id.tvGroupName);
        name.setText(g.name);
        CheckBox cb = h.itemView.findViewById(R.id.cbSelect);
        cb.setVisibility(View.VISIBLE);
        cb.setChecked(checked.get(i, false));
        cb.setOnCheckedChangeListener((buttonView, isChecked) -> checked.put(h.getBindingAdapterPosition(), isChecked));
        h.itemView.setOnClickListener(v -> cb.toggle());
    }


    @Override public int getItemCount() { return data.size(); }


    static class VH extends RecyclerView.ViewHolder { VH(@NonNull View itemView) { super(itemView); } }
}