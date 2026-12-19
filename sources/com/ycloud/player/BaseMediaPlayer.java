package com.ycloud.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.Surface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseMediaPlayer implements IMediaPlayer {
    private boolean mIsLogEnabled;

    public BaseMediaPlayer() {
    }

    @Override // com.ycloud.player.IMediaPlayer
    public int getVideoSarDen() {
        return 1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public int getVideoSarNum() {
        return 1;
    }

    public boolean isLogEnabled() {
        return this.mIsLogEnabled;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public boolean isPlayable() {
        return true;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setAudioStreamType(int r1) {
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setKeepInBackground(boolean r1) {
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setLogEnabled(boolean r1) {
        this.mIsLogEnabled = r1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    @TargetApi(14)
    public void setSurface(Surface r1) {
    }

    @Override // com.ycloud.player.IMediaPlayer
    @Deprecated
    public void setWakeMode(Context r1, int r2) {
    }
}
