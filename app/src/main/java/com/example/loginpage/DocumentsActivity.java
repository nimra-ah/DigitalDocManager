package com.example.loginpage; // change to your package name

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

import java.util.Collections;
import java.util.List;

public class DocumentsActivity extends AppCompatActivity implements DocumentAdapter.Listener {

    RecyclerView recyclerView;
    TextView tvEmpty;
    FloatingActionButton fabAdd;
    TabLayout tabLayout;
    DatabaseHelper db;
    DocumentAdapter adapter;
    boolean sortByName = false;
    int currentFilter = DatabaseHelper.FILTER_ALL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_documents);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        db = new DatabaseHelper(this);

        recyclerView = findViewById(R.id.recyclerDocuments);
        tvEmpty = findViewById(R.id.tvEmpty);
        fabAdd = findViewById(R.id.fabAdd);
        tabLayout = findViewById(R.id.tabLayout);

        adapter = new DocumentAdapter(this, db.getDocuments(DatabaseHelper.FILTER_ALL), this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Tabs: positions match DatabaseHelper.FILTER_ALL / FAVORITES / TRASH (0, 1, 2)
        tabLayout.addTab(tabLayout.newTab().setText(R.string.tab_all));
        tabLayout.addTab(tabLayout.newTab().setText(R.string.tab_favorites));
        tabLayout.addTab(tabLayout.newTab().setText(R.string.tab_trash));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentFilter = tab.getPosition();
                fabAdd.setVisibility(currentFilter == DatabaseHelper.FILTER_TRASH
                        ? View.GONE : View.VISIBLE);
                loadDocuments();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) { }

            @Override
            public void onTabReselected(TabLayout.Tab tab) { }
        });

        int startTab = getIntent().getIntExtra("tab", 0);
        if (startTab > 0 && startTab < tabLayout.getTabCount()) {
            TabLayout.Tab tab = tabLayout.getTabAt(startTab);
            if (tab != null) tab.select();
        }

        fabAdd.setOnClickListener(v -> showAddDialog());

        loadDocuments();
    }

    private void loadDocuments() {
        List<Document> list = db.getDocuments(currentFilter);
        if (sortByName) {
            Collections.sort(list, (a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        }
        adapter.setTrashMode(currentFilter == DatabaseHelper.FILTER_TRASH);
        adapter.setDocuments(list);

        if (currentFilter == DatabaseHelper.FILTER_FAVORITES) {
            tvEmpty.setText(R.string.empty_favorites);
        } else if (currentFilter == DatabaseHelper.FILTER_TRASH) {
            tvEmpty.setText(R.string.empty_trash);
        } else {
            tvEmpty.setText(R.string.no_documents);
        }
        tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
    }

    // ---------- Options menu ----------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_documents, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_sort_name) {
            sortByName = true;
            loadDocuments();
            return true;
        } else if (id == R.id.action_sort_newest) {
            sortByName = false;
            loadDocuments();
            return true;
        } else if (id == R.id.action_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ---------- Context menu (long press) ----------
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Document doc = adapter.getSelectedDocument();
        if (doc == null) return super.onContextItemSelected(item);

        int id = item.getItemId();
        if (id == R.id.ctx_rename) {
            showRenameDialog(doc);
            return true;
        } else if (id == R.id.ctx_restore) {
            db.setTrashed(doc.getId(), false);
            loadDocuments();
            Toast.makeText(this, doc.getName() + " restored", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_delete) {
            if (currentFilter == DatabaseHelper.FILTER_TRASH) {
                confirmDeleteForever(doc);
            } else {
                db.setTrashed(doc.getId(), true);
                loadDocuments();
                Toast.makeText(this, doc.getName() + " moved to Trash", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
        return super.onContextItemSelected(item);
    }

    private void confirmDeleteForever(Document doc) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_forever)
                .setMessage(R.string.confirm_delete)
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    db.deleteDocument(doc.getId());
                    loadDocuments();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    // ---------- Popup menu actions (from the adapter) ----------
    @Override
    public void onFavoriteToggle(Document document) {
        db.setFavorite(document.getId(), !document.isFavorite());
        loadDocuments();
    }

    @Override
    public void onShare(Document document) {
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, "Sharing document: " + document.getName());
        startActivity(Intent.createChooser(send, "Share via"));
    }

    @Override
    public void onDetails(Document document) {
        String message = "Name: " + document.getName()
                + "\nType: " + document.getType()
                + "\nAdded: " + document.getDate()
                + "\nFavorite: " + (document.isFavorite() ? "Yes" : "No");
        new AlertDialog.Builder(this)
                .setTitle(R.string.details)
                .setMessage(message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    // ---------- Dialogs ----------
    private FrameLayout wrapInput(EditText input) {
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        FrameLayout container = new FrameLayout(this);
        container.setPadding(pad, pad / 2, pad, 0);
        container.addView(input, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return container;
    }

    private void showAddDialog() {
        EditText input = new EditText(this);
        input.setHint(R.string.hint_file_name);
        input.setSingleLine(true);

        new AlertDialog.Builder(this)
                .setTitle(R.string.add_document)
                .setView(wrapInput(input))
                .setPositiveButton(R.string.add, (dialog, which) -> {
                    String name = input.getText().toString().trim();
                    if (name.isEmpty()) {
                        Toast.makeText(this, "Enter a file name", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    int dot = name.lastIndexOf('.');
                    String type = (dot > 0 && dot < name.length() - 1)
                            ? name.substring(dot + 1).toUpperCase() : "FILE";
                    db.addDocument(name, type);
                    loadDocuments();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void showRenameDialog(Document doc) {
        EditText input = new EditText(this);
        input.setText(doc.getName());
        input.setSelection(input.getText().length());
        input.setSingleLine(true);

        new AlertDialog.Builder(this)
                .setTitle(R.string.rename)
                .setView(wrapInput(input))
                .setPositiveButton(R.string.save, (dialog, which) -> {
                    String newName = input.getText().toString().trim();
                    if (newName.isEmpty()) {
                        Toast.makeText(this, "Name cannot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    db.renameDocument(doc.getId(), newName);
                    loadDocuments();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}