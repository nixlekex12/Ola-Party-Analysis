package com.ycloud.player;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SimpleMediaPlayer extends BaseMediaPlayer {
    private IMediaPlayer.OnBufferingUpdateListener mOnBufferingUpdateListener;
    private IMediaPlayer.OnCompletionListener mOnCompletionListener;
    private IMediaPlayer.OnErrorListener mOnErrorListener;
    private IMediaPlayer.OnInfoListener mOnInfoListener;
    private IMediaPlayer.OnPreparedListener mOnPreparedListener;
    private IMediaPlayer.OnSeekCompleteListener mOnSeekCompleteListener;
    private IMediaPlayer.OnVideoSizeChangedListener mOnVideoSizeChangedListener;

    public SimpleMediaPlayer() {
    }

    public void attachListeners(IMediaPlayer r2) {
        r2.setOnPreparedListener(this.mOnPreparedListener);
        r2.setOnBufferingUpdateListener(this.mOnBufferingUpdateListener);
        r2.setOnCompletionListener(this.mOnCompletionListener);
        r2.setOnSeekCompleteListener(this.mOnSeekCompleteListener);
        r2.setOnVideoSizeChangedListener(this.mOnVideoSizeChangedListener);
        r2.setOnErrorListener(this.mOnErrorListener);
        r2.setOnInfoListener(this.mOnInfoListener);
    }

    protected final void notifyOnBufferingUpdate(int r2) {
        IMediaPlayer.OnBufferingUpdateListener r0 = this.mOnBufferingUpdateListener;
        if (r0 == null) goto L6;
        r0.onBufferingUpdate(this, r2);
        return;
    }

    protected final void notifyOnCompletion() {
        IMediaPlayer.OnCompletionListener r0 = this.mOnCompletionListener;
        if (r0 == null) goto L6;
        r0.onCompletion(this);
        return;
    }

    protected final boolean notifyOnError(int r2, int r3) {
        IMediaPlayer.OnErrorListener r0 = this.mOnErrorListener;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.onError(this, r2, r3);
    }

    protected final boolean notifyOnInfo(int r2, int r3) {
        IMediaPlayer.OnInfoListener r0 = this.mOnInfoListener;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.onInfo(this, r2, r3);
    }

    protected final void notifyOnPrepared() {
        IMediaPlayer.OnPreparedListener r0 = this.mOnPreparedListener;
        if (r0 == null) goto L6;
        r0.onPrepared(this);
        return;
    }

    protected final void notifyOnSeekComplete() {
        IMediaPlayer.OnSeekCompleteListener r0 = this.mOnSeekCompleteListener;
        if (r0 == null) goto L6;
        r0.onSeekComplete(this);
        return;
    }

    protected final void notifyOnVideoSizeChanged(int r7, int r8, int r9, int r10) {
        IMediaPlayer.OnVideoSizeChangedListener r0 = this.mOnVideoSizeChangedListener;
        if (r0 == null) goto L6;
        r0.onVideoSizeChanged(this, r7, r8, r9, r10);
        return;
    }

    public void resetListeners() {
        this.mOnPreparedListener = null;
        this.mOnBufferingUpdateListener = null;
        this.mOnCompletionListener = null;
        this.mOnSeekCompleteListener = null;
        this.mOnVideoSizeChangedListener = null;
        this.mOnErrorListener = null;
        this.mOnInfoListener = null;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public final void setOnBufferingUpdateListener(IMediaPlayer.OnBufferingUpdateListener r1) {
        this.mOnBufferingUpdateListener = r1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public final void setOnCompletionListener(IMediaPlayer.OnCompletionListener r1) {
        this.mOnCompletionListener = r1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public final void setOnErrorListener(IMediaPlayer.OnErrorListener r1) {
        this.mOnErrorListener = r1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public final void setOnInfoListener(IMediaPlayer.OnInfoListener r1) {
        this.mOnInfoListener = r1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public final void setOnPreparedListener(IMediaPlayer.OnPreparedListener r1) {
        this.mOnPreparedListener = r1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public final void setOnSeekCompleteListener(IMediaPlayer.OnSeekCompleteListener r1) {
        this.mOnSeekCompleteListener = r1;
    }

    @Override // com.ycloud.player.IMediaPlayer
    public final void setOnVideoSizeChangedListener(IMediaPlayer.OnVideoSizeChangedListener r1) {
        this.mOnVideoSizeChangedListener = r1;
    }
}
