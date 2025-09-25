package com.example.todolists;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    private Context context;
    private List<Note> notesList;
    private OnItemClickListener listener;

    // Click listener interface
    public interface OnItemClickListener {
        void onItemClick(Note note);     // edit
        void onItemLongClick(Note note); // delete
    }

    public NoteAdapter(Context context, List<Note> notesList, OnItemClickListener listener) {
        this.context = context;
        this.notesList = notesList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note note = notesList.get(position);

        holder.textTitle.setText(note.getTitle());
        holder.textDescription.setText(note.getDescription());
        holder.textTimestamp.setText(note.getTimestamp());

        // Handle click for editing
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(note);
            }
        });

        // Handle long click for deleting
        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onItemLongClick(note);
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return notesList.size();
    }

    public void setNotes(List<Note> notes) {
        this.notesList = notes;
        notifyDataSetChanged();
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView textTitle, textDescription, textTimestamp;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.textTitle);
            textDescription = itemView.findViewById(R.id.textDescription);
            textTimestamp = itemView.findViewById(R.id.textTimestamp);
        }
    }
}
