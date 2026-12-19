package com.ycloud.player.widget;

import com.ycloud.mediaprocess.k;

/* JADX INFO: loaded from: classes4.dex */
public interface MediaPlayerControl {
    int getBufferPercentage();

    int getCurrentPosition();

    int getDuration();

    boolean isPlaying();

    void pause();

    void seekTo(int r1);

    void setBackgroundMusicVolume(float r1);

    void setVFilters(k r1);

    void setVideoVolume(float r1);

    void start();
}
