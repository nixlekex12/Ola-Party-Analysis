package com.ycloud.svplayer;

import android.view.Surface;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes5.dex */
public interface ISvPlayer {

    public interface EventListener {
        void onBufferingUpdate(ISvPlayer r1, int r2);

        void onCompletion(ISvPlayer r1);

        boolean onError(ISvPlayer r1, int r2, int r3);

        void onPrepared(ISvPlayer r1);

        void onVideoSizeChanged(ISvPlayer r1, int r2, int r3, int r4, int r5);
    }

    public interface OnBufferingUpdateListener {
        void onBufferingUpdate(ISvPlayer r1, int r2);
    }

    public interface OnCompletionListener {
        void onCompletion(ISvPlayer r1);
    }

    public interface OnErrorListener {
        boolean onError(ISvPlayer r1, int r2, int r3);
    }

    public interface OnInfoListener {
        boolean onInfo(ISvPlayer r1, int r2, int r3);
    }

    public interface OnPreparedListener {
        void onPrepared(ISvPlayer r1);
    }

    public interface OnSeekCompleteListener {
        void onSeekComplete(ISvPlayer r1);
    }

    public interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(ISvPlayer r1, int r2, int r3);
    }

    void addListener(EventListener r1);

    int getBufferedPercentage();

    long getBufferedPosition();

    long getCurrentPosition();

    long getDuration();

    int getPlaybackState();

    int getVideoHeight();

    int getVideoWidth();

    float getVolume();

    boolean isPlaying();

    void pause();

    void prepare();

    void prepareAsync();

    void release();

    void removeListener(EventListener r1);

    void seekTo(long r1);

    void setDataSource(String r1);

    void setDisplay(SurfaceHolder r1);

    void setOnBufferingUpdateListener(OnBufferingUpdateListener r1);

    void setOnCompletionListener(OnCompletionListener r1);

    void setOnErrorListener(OnErrorListener r1);

    void setOnInfoListener(OnInfoListener r1);

    void setOnPreparedListener(OnPreparedListener r1);

    void setOnSeekCompleteListener(OnSeekCompleteListener r1);

    void setOnVideoSizeChangedListener(OnVideoSizeChangedListener r1);

    void setScreenOnWhilePlaying(boolean r1);

    void setSurface(Surface r1);

    boolean setVFilters(String r1);

    void setVolume(float r1);

    void setVolume(float r1, float r2);

    void start();

    void stop();

    void surfaceChanged(Surface r1, int r2, int r3);

    void surfaceDestroy(Surface r1);
}
