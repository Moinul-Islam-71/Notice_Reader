package com.taiyo.noticeapp.ui.adapters;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.taiyo.noticeapp.R;
import com.taiyo.noticeapp.model.Message;


import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.VH> {
    private final List<Message> data = new ArrayList<>();
    private final DateFormat df;


    public MessageAdapter(DateFormat df) { this.df = df; }


    public void submit(List<Message> items) {
        data.clear();
        if (items != null) data.addAll(items);
        notifyDataSetChanged();
    }


    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_message, parent, false);
        return new VH(v);
    }


    @Override public void onBindViewHolder(@NonNull VH h, int i) {
        Message m = data.get(i);
        ((TextView) h.itemView.findViewById(R.id.tvSender)).setText(m.sender);
        ((TextView) h.itemView.findViewById(R.id.tvBody)).setText(m.text);
        ((TextView) h.itemView.findViewById(R.id.tvTime)).setText(df.format(new Date(m.timestamp)));
    }


    @Override public int getItemCount() { return data.size(); }


    static class VH extends RecyclerView.ViewHolder { VH(@NonNull View itemView) { super(itemView); } }
}