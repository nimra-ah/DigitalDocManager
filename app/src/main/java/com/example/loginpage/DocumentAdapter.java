package com.example.loginpage; // change to your package name

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DocumentAdapter extends RecyclerView.Adapter<DocumentAdapter.ViewHolder> {

    public interface Listener {
        void onFavoriteToggle(Document document);
        void onShare(Document document);
        void onDetails(Document document);
    }

    private final Context context;
    private final Listener listener;
    private List<Document> documents;
    private Document selectedDocument; // the item that was long pressed
    private boolean trashMode = false;

    public DocumentAdapter(Context context, List<Document> documents, Listener listener) {
        this.context = context;
        this.documents = documents;
        this.listener = listener;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
        notifyDataSetChanged();
    }

    public void setTrashMode(boolean trashMode) {
        this.trashMode = trashMode;
    }

    public Document getSelectedDocument() {
        return selectedDocument;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_document, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Document doc = documents.get(position);

        holder.tvIcon.setText(iconFor(doc.getType()));
        holder.tvName.setText(doc.getName());
        holder.tvMeta.setText(doc.getType() + "  •  " + doc.getDate());
        holder.tvFavorite.setVisibility(doc.isFavorite() ? View.VISIBLE : View.GONE);

        holder.itemView.setOnClickListener(v ->
                Toast.makeText(context, "Opened " + doc.getName(), Toast.LENGTH_SHORT).show());

        // Context menu: long press remembers the item, then shows the menu
        holder.itemView.setOnLongClickListener(v -> {
            selectedDocument = doc;
            return false; // false lets Android show the context menu
        });
        holder.itemView.setOnCreateContextMenuListener((menu, v, info) -> {
            menu.setHeaderTitle(doc.getName());
            new MenuInflater(context).inflate(R.menu.menu_context_document, menu);
            if (trashMode) {
                menu.findItem(R.id.ctx_rename).setVisible(false);
                menu.findItem(R.id.ctx_delete).setTitle(R.string.delete_forever);
            } else {
                menu.findItem(R.id.ctx_restore).setVisible(false);
            }
        });

        // Popup menu: the ⋮ button
        holder.tvMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(context, v);
            popup.getMenuInflater().inflate(R.menu.menu_popup_document, popup.getMenu());
            popup.getMenu().findItem(R.id.popup_favorite).setTitle(
                    doc.isFavorite() ? R.string.remove_favorite : R.string.add_favorite);

            if (trashMode) {
                popup.getMenu().findItem(R.id.popup_favorite).setVisible(false);
                popup.getMenu().findItem(R.id.popup_share).setVisible(false);
            }

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.popup_favorite) {
                    listener.onFavoriteToggle(doc);
                } else if (id == R.id.popup_share) {
                    listener.onShare(doc);
                } else if (id == R.id.popup_details) {
                    listener.onDetails(doc);
                }
                return true;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return documents.size();
    }

    private String iconFor(String type) {
        if (type == null) return "📄";
        switch (type.toUpperCase()) {
            case "PDF":
                return "📕";
            case "DOC":
            case "DOCX":
                return "📘";
            case "JPG":
            case "JPEG":
            case "PNG":
                return "🖼️";
            default:
                return "📄";
        }
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvIcon, tvName, tvMeta, tvFavorite, tvMore;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIcon = itemView.findViewById(R.id.tvDocIcon);
            tvName = itemView.findViewById(R.id.tvDocName);
            tvMeta = itemView.findViewById(R.id.tvDocMeta);
            tvFavorite = itemView.findViewById(R.id.tvDocFavorite);
            tvMore = itemView.findViewById(R.id.tvDocMore);
        }
    }
}