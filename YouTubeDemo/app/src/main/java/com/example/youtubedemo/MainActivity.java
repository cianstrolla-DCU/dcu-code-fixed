package com.example.youtubedemo;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

// The retired YouTube Android Player API (YouTubeBaseActivity + API key) is replaced by the
// android-youtube-player library: https://github.com/PierfrancescoSoffritti/android-youtube-player
public class MainActivity extends AppCompatActivity {

    YouTubePlayerView myPlayer;
    Button playButton;

    // the player can only be initialised once
    private boolean mPlayerInitialised = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //initialise the variables
        playButton = findViewById(R.id.youtube_bn);
        myPlayer = findViewById(R.id.videoView);

        //the player follows the activity lifecycle (pauses when it stops, is released when it is destroyed)
        getLifecycle().addObserver(myPlayer);

        //listens for the player to be ready to play the video content
        final AbstractYouTubePlayerListener onInitializedListener = new AbstractYouTubePlayerListener() {
            @Override
            public void onReady(@NonNull YouTubePlayer youTubePlayer) {

                //watch it is lowercase y.
                youTubePlayer.loadVideo("3LiubyYpEUk", 0);
            }
        };

        //plays the video
        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!mPlayerInitialised) {
                    mPlayerInitialised = true;
                    myPlayer.initialize(onInitializedListener);
                } else {
                    //already initialised: play the video again from the start
                    myPlayer.getYouTubePlayerWhenReady(youTubePlayer -> youTubePlayer.loadVideo("3LiubyYpEUk", 0));
                }
            }
        });
    }

    @Override
    protected void onStart() {

        super.onStart();
    }
}
