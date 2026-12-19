package com.ycloud.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface IMediaPlayer {

    public interface OnBufferingUpdateListener {
        void onBufferingUpdate(IMediaPlayer r1, int r2);
    }

    public interface OnCompletionListener {
        void onCompletion(IMediaPlayer r1);
    }

    public interface OnErrorListener {
        boolean onError(IMediaPlayer r1, int r2, int r3);
    }

    public interface OnInfoListener {
        boolean onInfo(IMediaPlayer r1, int r2, int r3);
    }

    public interface OnPreparedListener {
        void onPrepared(IMediaPlayer r1);
    }

    public interface OnSeekCompleteListener {
        void onSeekComplete(IMediaPlayer r1);
    }

    public interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(IMediaPlayer r1, int r2, int r3, int r4, int r5);
    }

    long getCurrentPosition();

    String getDataSource();

    long getDuration();

    MediaInfo getMediaInfo();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    boolean isPlayable();

    boolean isPlaying();

    void pause() throws IllegalStateException;

    void prepareAsync() throws IllegalStateException;

    void release();

    void reset();

    void seekTo(long r1) throws IllegalStateException;

    void setAudioStreamType(int r1);

    void setDataSource(String r1) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException;

    void setDisplay(SurfaceHolder r1);

    void setKeepInBackground(boolean r1);

    void setLogEnabled(boolean r1);

    void setOnBufferingUpdateListener(OnBufferingUpdateListener r1);

    void setOnCompletionListener(OnCompletionListener r1);

    void setOnErrorListener(OnErrorListener r1);

    void setOnInfoListener(OnInfoListener r1);

    void setOnPreparedListener(OnPreparedListener r1);

    void setOnSeekCompleteListener(OnSeekCompleteListener r1);

    void setOnVideoSizeChangedListener(OnVideoSizeChangedListener r1);

    void setScreenOnWhilePlaying(boolean r1);

    @TargetApi(14)
    void setSurface(Surface r1);

    void setVolume(float r1, float r2);

    @Deprecated
    void setWakeMode(Context r1, int r2);

    void start() throws IllegalStateException;

    void stop() throws IllegalStateException;
}
