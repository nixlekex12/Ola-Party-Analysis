package com.ycloud.api.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.ycloud.gpuimagefilter.filter.j0;
import com.ycloud.mediaprocess.k;
import com.ycloud.player.widget.MediaPlayerListener;
import com.ycloud.svplayer.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public interface c {
    String getAudioFilePath();

    float getBackgroundMusicVolume();

    Context getContext();

    int getCurrentAudioPosition();

    int getCurrentPosition();

    float getCurrentRotateAngle();

    int getCurrentVideoPostion();

    RectF getCurrentVideoRect();

    int getDuration();

    int getHeight();

    j0 getPlayerFilterSessionWrapper();

    int getVideoHeight();

    int getVideoWidth();

    int getWidth();

    void pause();

    void seekTo(int r1);

    void setAVSyncBehavior(int r1);

    void setBackGroundBitmap(Bitmap r1);

    void setBackGroundColor(int r1);

    void setBackgroundMusicVolume(float r1);

    void setFaceMeshAvatarCallBack(com.ycloud.api.process.a r1);

    void setLastRotateAngle(int r1);

    void setLayoutMode(int r1);

    void setMediaInfoRequireListener(com.ycloud.api.videorecord.d r1);

    void setMediaPlayerListener(MediaPlayerListener r1);

    void setOFModelPath(String r1);

    void setOnErrorListener(MediaPlayer.OnErrorListener r1);

    void setOnPreparedListener(MediaPlayer.OnPreparedListener r1);

    void setOnRenderStartListener(MediaPlayer.OnRenderStartListener r1);

    void setPlaybackSpeed(float r1);

    void setTimeEffectConfig(String r1);

    void setVFilters(k r1);

    void setVideoPath(String r1);

    void setVideoVolume(float r1);

    void start();

    void stopPlayback();

    void updateVideoLayout(int r1);
}
