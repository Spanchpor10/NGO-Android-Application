/*package com.example.ngo_app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ngo_app.R;

public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostViewHolder> {

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.post_layout, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        // Bind data or perform any necessary operations here
    }

    @Override
    public int getItemCount() {
        return 10; // Change this number according to the number of copies you want
    }

    static class PostViewHolder extends RecyclerView.ViewHolder {
        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            // Initialize views here if needed
        }
    }
}
/*


 */
package com.example.ngo_app;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.Image;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import java.util.ArrayList;
import java.util.List;

public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostViewHolder> {

    private boolean[] likedArray; // Array to keep track of liked state for each post
    private FirebaseStorage storage;
    private List<Bitmap> bitmaps;

    public PostAdapter(int itemCount) {
        likedArray = new boolean[itemCount];
        storage = FirebaseStorage.getInstance();

    }


    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.post_layout, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return likedArray.length;
    }

    public class PostViewHolder extends RecyclerView.ViewHolder {
        ImageView likeButton;
        ImageView postImage;

        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
           

        }
    }
}
