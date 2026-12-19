package com.ycloud.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ycloud.player.pragma.DebugLog;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidMediaPlayer extends SimpleMediaPlayer {
    private static MediaInfo sMediaInfo;
    private String mDataSource;
    private Object mInitLock;
    private AndroidMediaPlayerListenerHolder mInternalListenerAdapter;
    private MediaPlayer mInternalMediaPlayer;
    private boolean mIsReleased;
    private boolean mKeepInBackground;
    private SurfaceHolder.Callback mSurfaceCallback;

    private class AndroidMediaPlayerListenerHolder implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener {
        public WeakReference<AndroidMediaPlayer> mWeakMediaPlayer;
        final /* synthetic */ AndroidMediaPlayer this$0;

        AndroidMediaPlayerListenerHolder(AndroidMediaPlayer r1, AndroidMediaPlayer r2) {
            this.this$0 = r1;
            this.mWeakMediaPlayer = new WeakReference(r2);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer r1, int r2) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnBufferingUpdate(r2);
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer r1) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnCompletion();
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer r1, int r2, int r3) {
            if (this.mWeakMediaPlayer.get() != null) goto L7;
            return false;
        L7:
            return this.this$0.notifyOnError(r2, r3);
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer r1, int r2, int r3) {
            if (this.mWeakMediaPlayer.get() != null) goto L7;
            return false;
        L7:
            return this.this$0.notifyOnInfo(r2, r3);
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer r1) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnPrepared();
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer r1) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnSeekComplete();
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer r2, int r3, int r4) {
            if (this.mWeakMediaPlayer.get() != null) goto L5;
            return;
        L5:
            this.this$0.notifyOnVideoSizeChanged(r3, r4, 1, 1);
        }
    }

    public AndroidMediaPlayer() {
        this.mInitLock = new Object();
        this.mSurfaceCallback = new AnonymousClass1(this);
        Object r0 = this.mInitLock;
        monitor-enter(r0);
        MediaPlayer r1 = new MediaPlayer();     // Catch: Throwable -> L8
        this.mInternalMediaPlayer = r1;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        r1.setAudioStreamType(3);
        this.mInternalListenerAdapter = new AndroidMediaPlayerListenerHolder(this, this);
        attachInternalListeners();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ MediaPlayer access$000(AndroidMediaPlayer r0) {
        return r0.mInternalMediaPlayer;
    }

    static /* synthetic */ boolean access$100(AndroidMediaPlayer r0) {
        return r0.mKeepInBackground;
    }

    private void attachInternalListeners() {
        this.mInternalMediaPlayer.setOnPreparedListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnBufferingUpdateListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnCompletionListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnSeekCompleteListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnVideoSizeChangedListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnErrorListener(this.mInternalListenerAdapter);
        this.mInternalMediaPlayer.setOnInfoListener(this.mInternalListenerAdapter);
    }

    @Override // com.ycloud.player.IMediaPlayer
    public long getCurrentPosition() {
        return this.mInternalMediaPlayer.getCurrentPosition();
    L5:
        e = move-exception;
        DebugLog.printStackTrace(e);
        return 0;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public long getDuration() {
        return this.mInternalMediaPlayer.getDuration();
    L5:
        e = move-exception;
        DebugLog.printStackTrace(e);
        return 0;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        if (sMediaInfo != null) goto L6;
        MediaInfo r0 = new MediaInfo();
        r0.mVideoDecoder = "android";
        r0.mVideoDecoderImpl = "HW";
        r0.mAudioDecoder = "android";
        r0.mAudioDecoderImpl = "HW";
        sMediaInfo = r0;
    L6:
        return sMediaInfo;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public int getVideoHeight() {
        return this.mInternalMediaPlayer.getVideoHeight();
    }

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    public int getVideoSarDen() {
        return 1;
    }

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    public int getVideoSarNum() {
        return 1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public int getVideoWidth() {
        return this.mInternalMediaPlayer.getVideoWidth();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public boolean isPlaying() {
        return this.mInternalMediaPlayer.isPlaying();
    L4:
        e = move-exception;
        DebugLog.printStackTrace(e);
        return false;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        this.mInternalMediaPlayer.pause();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void prepareAsync() throws IllegalStateException {
        this.mInternalMediaPlayer.prepareAsync();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void release() {
        this.mIsReleased = true;
        this.mInternalMediaPlayer.release();
        resetListeners();
        attachInternalListeners();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void reset() {
        this.mInternalMediaPlayer.reset();
        resetListeners();
        attachInternalListeners();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void seekTo(long r2) throws IllegalStateException {
        this.mInternalMediaPlayer.seekTo((int) r2);
    }

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    public void setAudioStreamType(int r2) {
        this.mInternalMediaPlayer.setAudioStreamType(r2);
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setDataSource(String r4) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        this.mDataSource = r4;
        Uri r0 = Uri.parse(r4);
        String r1 = r0.getScheme();
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L7:
        this.mInternalMediaPlayer.setDataSource(r4);
        return;
    L5:
        if (r1.equalsIgnoreCase("file") == false) goto L7;
        this.mInternalMediaPlayer.setDataSource(r0.getPath());
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setDisplay(SurfaceHolder r3) {
        Object r0 = this.mInitLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.mIsReleased == true) goto L9;
        this.mInternalMediaPlayer.setDisplay(r3);     // Catch: Throwable -> L11
        if (r3 == null) goto L9;
        r3.addCallback(this.mSurfaceCallback);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    public void setKeepInBackground(boolean r1) {
        this.mKeepInBackground = r1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean r2) {
        this.mInternalMediaPlayer.setScreenOnWhilePlaying(r2);
    }

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    @TargetApi(14)
    public void setSurface(Surface r2) {
        this.mInternalMediaPlayer.setSurface(r2);
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void setVolume(float r2, float r3) {
        this.mInternalMediaPlayer.setVolume(r2, r3);
    }

    @Override // com.ycloud.player.BaseMediaPlayer, com.ycloud.player.IMediaPlayer
    public void setWakeMode(Context r2, int r3) {
        this.mInternalMediaPlayer.setWakeMode(r2, r3);
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void start() throws IllegalStateException {
        this.mInternalMediaPlayer.start();
    }

    @Override // com.ycloud.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        this.mInternalMediaPlayer.stop();
    }
}
