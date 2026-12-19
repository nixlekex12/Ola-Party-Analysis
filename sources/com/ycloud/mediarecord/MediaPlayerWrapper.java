package com.ycloud.mediarecord;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import com.ycloud.api.videorecord.d;
import com.ycloud.mediafilters.MediaFilterContext;
import com.ycloud.mediaprocess.k;
import com.ycloud.player.widget.MediaPlayerListener;
import com.ycloud.svplayer.DecoderFactory;
import com.ycloud.svplayer.FrameInfo;
import com.ycloud.svplayer.MediaPlayer;
import com.ycloud.svplayer.MediaSource;
import com.ycloud.svplayer.UriSource;
import com.ycloud.svplayer.surface.IPlayerGLManager;
import com.ycloud.svplayer.surface.PlayerGLManager;
import com.ycloud.toolbox.log.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class MediaPlayerWrapper implements IPlayerGLManager {
    private static final String TAG = "MediaPlayerWrapper";
    private boolean mAutoLoop;
    private MediaPlayer.OnBufferingUpdateListener mBufferingUpdateListener;
    private MediaPlayer.OnCompletionListener mCompletionListener;
    private Context mContext;
    private int mCurrentState;
    private MediaPlayer.OnErrorListener mErrorListener;
    private MediaPlayer.OnInfoListener mInfoListener;
    private boolean mIsReleased;
    private MediaPlayerListener mMediaPlayerListener;
    private MediaPlayer.OnBufferingUpdateListener mOnBufferingUpdateListener;
    private MediaPlayer.OnCompletionListener mOnCompletionListener;
    private MediaPlayer.OnErrorListener mOnErrorListener;
    private MediaPlayer.OnInfoListener mOnInfoListener;
    private MediaPlayer.OnPreparedListener mOnPreparedListener;
    private MediaPlayer.OnRenderStartListener mOnRenderStartListener;
    private MediaPlayer.OnSeekCompleteListener mOnSeekCompleteListener;
    private MediaPlayer.OnSeekListener mOnSeekListener;
    private float mPlaybackSpeedWhenPrepared;
    private MediaPlayer mPlayer;
    private MediaPlayer.OnPreparedListener mPreparedListener;
    private Handler mRenderMsgHandle;
    private MediaPlayer.OnRenderStartListener mRenderStartListener;
    private MediaPlayer.OnSeekCompleteListener mSeekCompleteListener;
    private MediaPlayer.OnSeekListener mSeekListener;
    private int mSeekWhenPrepared;
    private MediaPlayer.OnVideoSizeChangedListener mSizeChangedListener;
    private MediaSource mSource;
    private PlayerGLManager.SurfaceWrapper mSurfaceWrapper;
    private int mTargetState;
    private MediaFilterContext mVideoFilterContext;
    private int mVideoHeight;
    private int mVideoWidth;

    static {
    }

    public MediaPlayerWrapper(Context r2) {
        this.mPreparedListener = new AnonymousClass2(this);
        this.mSizeChangedListener = new AnonymousClass3(this);
        this.mSeekListener = new AnonymousClass4(this);
        this.mSeekCompleteListener = new AnonymousClass5(this);
        this.mCompletionListener = new AnonymousClass6(this);
        this.mErrorListener = new AnonymousClass7(this);
        this.mInfoListener = new AnonymousClass8(this);
        this.mBufferingUpdateListener = new AnonymousClass9(this);
        this.mRenderStartListener = new AnonymousClass10(this);
        this.mContext = r2;
        DecoderFactory.setDecodeMode(true);
    }

    static /* synthetic */ int access$002(MediaPlayerWrapper r0, int r1) {
        r0.mCurrentState = r1;
        return r1;
    }

    static /* synthetic */ int access$100(MediaPlayerWrapper r0) {
        return r0.mTargetState;
    }

    static /* synthetic */ String access$1000() {
        return TAG;
    }

    static /* synthetic */ int access$102(MediaPlayerWrapper r0, int r1) {
        r0.mTargetState = r1;
        return r1;
    }

    static /* synthetic */ MediaPlayer.OnSeekListener access$1100(MediaPlayerWrapper r0) {
        return r0.mOnSeekListener;
    }

    static /* synthetic */ MediaPlayer.OnSeekCompleteListener access$1200(MediaPlayerWrapper r0) {
        return r0.mOnSeekCompleteListener;
    }

    static /* synthetic */ MediaPlayer.OnCompletionListener access$1300(MediaPlayerWrapper r0) {
        return r0.mOnCompletionListener;
    }

    static /* synthetic */ boolean access$1400(MediaPlayerWrapper r0) {
        return r0.mAutoLoop;
    }

    static /* synthetic */ MediaPlayer.OnErrorListener access$1500(MediaPlayerWrapper r0) {
        return r0.mOnErrorListener;
    }

    static /* synthetic */ MediaPlayer.OnInfoListener access$1600(MediaPlayerWrapper r0) {
        return r0.mOnInfoListener;
    }

    static /* synthetic */ MediaPlayer.OnBufferingUpdateListener access$1700(MediaPlayerWrapper r0) {
        return r0.mOnBufferingUpdateListener;
    }

    static /* synthetic */ MediaPlayer.OnRenderStartListener access$1800(MediaPlayerWrapper r0) {
        return r0.mOnRenderStartListener;
    }

    static /* synthetic */ MediaPlayer access$200(MediaPlayerWrapper r0) {
        return r0.mPlayer;
    }

    static /* synthetic */ MediaPlayer.OnErrorListener access$300(MediaPlayerWrapper r0) {
        return r0.mErrorListener;
    }

    static /* synthetic */ float access$400(MediaPlayerWrapper r0) {
        return r0.mPlaybackSpeedWhenPrepared;
    }

    static /* synthetic */ MediaPlayer.OnPreparedListener access$500(MediaPlayerWrapper r0) {
        return r0.mOnPreparedListener;
    }

    static /* synthetic */ MediaPlayerListener access$600(MediaPlayerWrapper r0) {
        return r0.mMediaPlayerListener;
    }

    static /* synthetic */ int access$700(MediaPlayerWrapper r0) {
        return r0.mSeekWhenPrepared;
    }

    static /* synthetic */ int access$800(MediaPlayerWrapper r0) {
        return r0.mVideoWidth;
    }

    static /* synthetic */ int access$802(MediaPlayerWrapper r0, int r1) {
        r0.mVideoWidth = r1;
        return r1;
    }

    static /* synthetic */ int access$900(MediaPlayerWrapper r0) {
        return r0.mVideoHeight;
    }

    static /* synthetic */ int access$902(MediaPlayerWrapper r0, int r1) {
        r0.mVideoHeight = r1;
        return r1;
    }

    private boolean isInPlaybackState() {
        if (this.mPlayer != null) goto L5;
    L7:
        return false;
    L5:
        if (this.mCurrentState < 2) goto L7;
        return true;
    }

    private void openVideo() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L5;
        r0.setDisplay(null);
        this.mPlayer.setOnPreparedListener(null);
        this.mPlayer.setOnSeekListener(null);
        this.mPlayer.setOnSeekCompleteListener(null);
        this.mPlayer.setOnCompletionListener(null);
        this.mPlayer.setOnVideoSizeChangedListener(null);
        this.mPlayer.setOnErrorListener(null);
        this.mPlayer.setOnInfoListener(null);
        this.mPlayer.setOnBufferingUpdateListener(null);
        this.mPlayer.stop();
        this.mPlayer = null;
    L5:
        MediaPlayer r1 = new MediaPlayer(this.mContext, 100000);
        this.mPlayer = r1;
        r1.setUsedForRecord(true);
        this.mPlayer.setPlayerGLManager(this);
        this.mPlayer.setScreenOnWhilePlaying(true);
        this.mPlayer.setOnPreparedListener(this.mPreparedListener);
        this.mPlayer.setOnSeekListener(this.mSeekListener);
        this.mPlayer.setOnSeekCompleteListener(this.mSeekCompleteListener);
        this.mPlayer.setOnCompletionListener(this.mCompletionListener);
        this.mPlayer.setOnVideoSizeChangedListener(this.mSizeChangedListener);
        this.mPlayer.setOnErrorListener(this.mErrorListener);
        this.mPlayer.setOnInfoListener(this.mInfoListener);
        this.mPlayer.setOnBufferingUpdateListener(this.mBufferingUpdateListener);
        this.mPlayer.setOnRenderStartListener(this.mRenderStartListener);
        Handler r2 = new Handler(new AnonymousClass1(this));
        this.mCurrentState = 1;     // Catch: NullPointerException -> L8 IOException -> L10
        this.mPlayer.setDataSource(this.mSource);     // Catch: NullPointerException -> L8 IOException -> L10
        this.mPlayer.prepareAsync();     // Catch: NullPointerException -> L8 IOException -> L10
        c.l(TAG, "video opened");     // Catch: NullPointerException -> L8 IOException -> L10
    L16:
        return;
    L10:
        e = move-exception;
        c.e(TAG, "video open failed! " + e.toString());
        r2.sendEmptyMessage(0);
        return;
    L8:
        e = move-exception;
        c.e(TAG, "player released while preparing" + e.toString());
    }

    private void setVideoSource(MediaSource r2) {
        this.mCurrentState = 0;
        this.mTargetState = 0;
        this.mSource = r2;
        this.mSeekWhenPrepared = 0;
        this.mPlaybackSpeedWhenPrepared = 1.0f;
        openVideo();
    }

    public int getCurrentPosition() {
        if (isInPlaybackState() == true) goto L5;
        return 0;
    L5:
        return this.mPlayer.getCurrentPosition();
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public int getCurrentVideoPostion() {
        if (isInPlaybackState() == true) goto L5;
        return 0;
    L5:
        return this.mPlayer.getCurrentVideoPostion();
    }

    public int getDuration() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getDuration();
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public PlayerGLManager.SurfaceWrapper getInputSurface() {
        return this.mSurfaceWrapper;
    }

    public float getPlaybackSpeed() {
        if (isInPlaybackState() == false) goto L7;
        return this.mPlayer.getPlaybackSpeed();
    L7:
        return this.mPlaybackSpeedWhenPrepared;
    }

    public MediaPlayer.SeekMode getSeekMode() {
        return this.mPlayer.getSeekMode();
    }

    public boolean isMediaPlayerReleased() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.getCurrentState() == MediaPlayer.State.RELEASED) goto L8;
        return false;
    }

    public boolean isPlaying() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isPlaying() == false) goto L7;
        return true;
    }

    public void pause() {
        c.l(TAG, "pause");
        if (isInPlaybackState() == false) goto L5;
        this.mPlayer.pause();
    L5:
        this.mTargetState = 4;
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public void processImages(String r1, int r2) {
    }

    public void release() {
        c.l("MediaPlayerListenerManager", "release begin" + this.mPlayer);
        if (this.mPlayer == null) goto L9;
        this.mIsReleased = true;
        Handler r0 = this.mRenderMsgHandle;
        if (r0 == null) goto L7;
        r0.removeMessages(7);
    L7:
        this.mPlayer.release();
        this.mPlayer = null;
        return;
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public void renderFrame(FrameInfo r2, int r3, boolean r4) {
        Handler r5 = this.mRenderMsgHandle;
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.mPlayer != null) goto L7;
        return;
    L7:
        if (this.mIsReleased == false) goto L10;
        c.l(TAG, " renderFrame is released!");
        return;
    L10:
        r5.removeMessages(7);
        Handler r6 = this.mRenderMsgHandle;
        r6.sendMessageAtFrontOfQueue(r6.obtainMessage(7, this.mVideoWidth, this.mVideoHeight));
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public void returnSurface(int r1) {
    }

    public void seekTo(int r4) {
        c.l(TAG, "seekTo:" + r4);
        if (isInPlaybackState() == false) goto L5;
        this.mPlayer.seekTo(r4);
        r4 = 0;
    L5:
        this.mSeekWhenPrepared = r4;
    }

    public void setAutoLoop(boolean r4) {
        c.l(TAG, "setAutoLoop " + r4);
        this.mAutoLoop = r4;
    }

    public void setInputSurface(PlayerGLManager.SurfaceWrapper r1) {
        this.mSurfaceWrapper = r1;
    }

    public void setMediaFilterContext(MediaFilterContext r1) {
        this.mVideoFilterContext = r1;
    }

    public void setMediaInfoRequireListener(d r2) {
        this.mPlayer.setMediaInfoRequireListener(r2);
    }

    public void setMediaPlayerListener(MediaPlayerListener r1) {
        this.mMediaPlayerListener = r1;
    }

    public void setOnBufferingUpdateListener(MediaPlayer.OnBufferingUpdateListener r1) {
        this.mOnBufferingUpdateListener = r1;
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener r1) {
        this.mOnCompletionListener = r1;
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener r1) {
        this.mOnErrorListener = r1;
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener r1) {
        this.mOnInfoListener = r1;
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener r1) {
        this.mOnPreparedListener = r1;
    }

    public void setOnRenderStartListener(MediaPlayer.OnRenderStartListener r1) {
        this.mOnRenderStartListener = r1;
    }

    public void setOnSeekCompleteListener(MediaPlayer.OnSeekCompleteListener r1) {
        this.mOnSeekCompleteListener = r1;
    }

    public void setOnSeekListener(MediaPlayer.OnSeekListener r1) {
        this.mOnSeekListener = r1;
    }

    public void setPlaybackSpeed(float r2) {
        if (r2 < 0.0f) goto L10;
        if (isInPlaybackState() == false) goto L7;
        this.mPlayer.setPlaybackSpeed(r2);
    L7:
        this.mPlaybackSpeedWhenPrepared = r2;
        return;
    L10:
        throw new IllegalArgumentException("speed cannot be negative");
    }

    public void setRenderMSGHandle(Handler r1) {
        this.mRenderMsgHandle = r1;
    }

    public void setSeekMode(MediaPlayer.SeekMode r2) {
        this.mPlayer.setSeekMode(r2);
    }

    @Override // com.ycloud.svplayer.surface.IPlayerGLManager
    public void setVideoFilter(k r1) {
    }

    public void setVideoPath(String r4) {
        c.l(TAG, "setVideoPath:" + r4);
        setVideoSource(new UriSource(this.mContext, Uri.parse(r4)));
    }

    public void start() {
        c.l(TAG, "start");
        if (isInPlaybackState() == false) goto L5;
        this.mPlayer.start();
    L5:
        this.mTargetState = 3;
    }

    public void startRepeatRender() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.startRepeatRender();
        return;
    }

    public void stopPlayback() {
        c.l(TAG, "stopPlayback");
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.stop();
        this.mPlayer = null;
    L6:
        if (this.mSource == null) goto L8;
        this.mSource = null;
    L8:
        this.mMediaPlayerListener = null;
        this.mOnRenderStartListener = null;
        this.mCurrentState = 0;
        this.mTargetState = 0;
    }

    public void stopRepeatRender() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.stopRepeatRender();
        return;
    }
}
