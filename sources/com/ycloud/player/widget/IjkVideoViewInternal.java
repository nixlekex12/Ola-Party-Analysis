package com.ycloud.player.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ycloud.api.common.BaseVideoView;
import com.ycloud.api.common.b;
import com.ycloud.api.common.e;
import com.ycloud.api.videorecord.d;
import com.ycloud.gpuimagefilter.filter.j0;
import com.ycloud.mediaprocess.k;
import com.ycloud.player.IMediaPlayer;
import com.ycloud.player.IjkMediaPlayer;
import com.ycloud.svplayer.surface.ImgProCallBack;
import com.ycloud.toolbox.file.a;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ClickableViewAccessibility"})
public class IjkVideoViewInternal implements MediaPlayerControl, e {
    private static final String TAG = null;
    private String mAudioPath;
    MediaPlayer mAudioPlayer;
    private int mAudioPlayerState;
    private long mAudioStartPlaytime;
    private MediaPlayer.OnCompletionListener mBackgroundMusicCompletionListener;
    private MediaPlayer.OnErrorListener mBackgroundMusicOnErrorListener;
    private MediaPlayer.OnPreparedListener mBackgroundMusicOnPreparedListener;
    private float mBackgroundMusicVolume;
    private BaseVideoView mBaseVideoView;
    private IMediaPlayer.OnBufferingUpdateListener mBufferingUpdateListener;
    private String mCacheDir;
    private IMediaPlayer.OnCompletionListener mCompletionListener;
    private Context mContext;
    private int mCurrentBufferPercentage;
    private int mCurrentState;
    private int mDuration;
    private IMediaPlayer.OnErrorListener mErrorListener;
    private IMediaPlayer.OnInfoListener mInfoListener;
    private int mInitHeight;
    private int mInitWidth;
    private boolean mIsSeeking;
    private boolean mIsVideoReversed;
    private int mLastSeekPoint;
    private IMediaPlayer mMediaPlayer;
    IMediaPlayer.OnPreparedListener mPreparedListener;
    private IMediaPlayer.OnSeekCompleteListener mSeekCompleteListener;
    private int mSeekWhenPrepared;
    IMediaPlayer.OnVideoSizeChangedListener mSizeChangedListener;
    private int mSurfaceHeight;
    private SurfaceHolder mSurfaceHolder;
    private int mSurfaceWidth;
    private int mTargetState;
    private Uri mUri;
    private String mUserAgent;
    private String mVFilters;
    private k mVideoFilter;
    private int mVideoHeight;
    private int mVideoLayout;
    private String mVideoPath;
    private int mVideoSarDen;
    private int mVideoSarNum;
    private float mVideoVolume;
    private int mVideoWidth;
    private MediaPlayerListener mpListener;

    static {
        TAG = IjkVideoViewInternal.class.getName();
    }

    public IjkVideoViewInternal(BaseVideoView r2) {
        this.mVideoLayout = 1;
        this.mVideoVolume = -1.0f;
        this.mBackgroundMusicVolume = 1.0f;
        this.mSizeChangedListener = new AnonymousClass1(this);
        this.mPreparedListener = new AnonymousClass2(this);
        this.mCompletionListener = new AnonymousClass3(this);
        this.mErrorListener = new AnonymousClass4(this);
        this.mBufferingUpdateListener = new AnonymousClass5(this);
        this.mInfoListener = new AnonymousClass6(this);
        this.mSeekCompleteListener = new AnonymousClass7(this);
        this.mBackgroundMusicCompletionListener = new AnonymousClass8(this);
        this.mBackgroundMusicOnPreparedListener = new AnonymousClass9(this);
        this.mBackgroundMusicOnErrorListener = new AnonymousClass10(this);
        this.mBaseVideoView = r2;
    }

    static /* synthetic */ String access$000() {
        return TAG;
    }

    static /* synthetic */ int access$100(IjkVideoViewInternal r0) {
        return r0.mVideoWidth;
    }

    static /* synthetic */ float access$1000(IjkVideoViewInternal r0) {
        return r0.mVideoVolume;
    }

    static /* synthetic */ int access$102(IjkVideoViewInternal r0, int r1) {
        r0.mVideoWidth = r1;
        return r1;
    }

    static /* synthetic */ IMediaPlayer access$1100(IjkVideoViewInternal r0) {
        return r0.mMediaPlayer;
    }

    static /* synthetic */ int access$1200(IjkVideoViewInternal r0) {
        return r0.mSurfaceWidth;
    }

    static /* synthetic */ int access$1300(IjkVideoViewInternal r0) {
        return r0.mSurfaceHeight;
    }

    static /* synthetic */ int access$1400(IjkVideoViewInternal r0) {
        return r0.mAudioPlayerState;
    }

    static /* synthetic */ int access$1402(IjkVideoViewInternal r0, int r1) {
        r0.mAudioPlayerState = r1;
        return r1;
    }

    static /* synthetic */ k access$1500(IjkVideoViewInternal r0) {
        return r0.mVideoFilter;
    }

    static /* synthetic */ String access$1600(IjkVideoViewInternal r0) {
        return r0.mAudioPath;
    }

    static /* synthetic */ String access$1602(IjkVideoViewInternal r0, String r1) {
        r0.mAudioPath = r1;
        return r1;
    }

    static /* synthetic */ void access$1700(IjkVideoViewInternal r0, String r1) {
        r0.setBackgroundMusicPath(r1);
    }

    static /* synthetic */ int access$1802(IjkVideoViewInternal r0, int r1) {
        r0.mCurrentBufferPercentage = r1;
        return r1;
    }

    static /* synthetic */ boolean access$1902(IjkVideoViewInternal r0, boolean r1) {
        r0.mIsSeeking = r1;
        return r1;
    }

    static /* synthetic */ int access$200(IjkVideoViewInternal r0) {
        return r0.mVideoHeight;
    }

    static /* synthetic */ int access$2000(IjkVideoViewInternal r0) {
        return r0.mLastSeekPoint;
    }

    static /* synthetic */ int access$2002(IjkVideoViewInternal r0, int r1) {
        r0.mLastSeekPoint = r1;
        return r1;
    }

    static /* synthetic */ int access$202(IjkVideoViewInternal r0, int r1) {
        r0.mVideoHeight = r1;
        return r1;
    }

    static /* synthetic */ int access$302(IjkVideoViewInternal r0, int r1) {
        r0.mVideoSarNum = r1;
        return r1;
    }

    static /* synthetic */ int access$402(IjkVideoViewInternal r0, int r1) {
        r0.mVideoSarDen = r1;
        return r1;
    }

    static /* synthetic */ int access$500(IjkVideoViewInternal r0) {
        return r0.mVideoLayout;
    }

    static /* synthetic */ int access$600(IjkVideoViewInternal r0) {
        return r0.mCurrentState;
    }

    static /* synthetic */ int access$602(IjkVideoViewInternal r0, int r1) {
        r0.mCurrentState = r1;
        return r1;
    }

    static /* synthetic */ int access$700(IjkVideoViewInternal r0) {
        return r0.mTargetState;
    }

    static /* synthetic */ int access$702(IjkVideoViewInternal r0, int r1) {
        r0.mTargetState = r1;
        return r1;
    }

    static /* synthetic */ MediaPlayerListener access$800(IjkVideoViewInternal r0) {
        return r0.mpListener;
    }

    static /* synthetic */ int access$900(IjkVideoViewInternal r0) {
        return r0.mSeekWhenPrepared;
    }

    private void openVideo() {
        if (this.mUri != null) goto L5;
        return;
    L5:
        if (this.mSurfaceHolder == null) goto L22;
        Intent r1 = new Intent("com.android.music.musicservicecommand");
        r1.putExtra("command", "pause");
        this.mContext.sendBroadcast(r1);
        release(false);
        this.mDuration = -1;     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mCurrentBufferPercentage = 0;     // Catch: IllegalArgumentException -> L13 IOException -> L17
        IjkMediaPlayer r4 = new IjkMediaPlayer();     // Catch: IllegalArgumentException -> L13 IOException -> L17
        r4.setOption(1, "http-detect-range-support", "0");     // Catch: IllegalArgumentException -> L13 IOException -> L17
        r4.setOption(4, "overlay-format", 842225234);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        r4.setOption(2, "skip_loop_filter", "-16");     // Catch: IllegalArgumentException -> L13 IOException -> L17
        r4.setOption(4, "framedrop", 12);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        String r5 = this.mUserAgent;     // Catch: IllegalArgumentException -> L13 IOException -> L17
        if (r5 == null) goto L11;
        r4.setOption(1, "user_agent", r5);     // Catch: IllegalArgumentException -> L13 IOException -> L17
    L11:
        r4.setVFilters(this.mVFilters);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer = r4;     // Catch: IllegalArgumentException -> L13 IOException -> L17
        r4.setOnPreparedListener(this.mPreparedListener);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.setOnVideoSizeChangedListener(this.mSizeChangedListener);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.setOnCompletionListener(this.mCompletionListener);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.setOnErrorListener(this.mErrorListener);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.setOnBufferingUpdateListener(this.mBufferingUpdateListener);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.setOnInfoListener(this.mInfoListener);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.setOnSeekCompleteListener(this.mSeekCompleteListener);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.setDataSource(this.mUri.toString());     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.setDisplay(this.mSurfaceHolder);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.setScreenOnWhilePlaying(true);     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mMediaPlayer.prepareAsync();     // Catch: IllegalArgumentException -> L13 IOException -> L17
        this.mCurrentState = 1;     // Catch: IllegalArgumentException -> L13 IOException -> L17
        return;
    L17:
        e = e;
        String r6 = TAG;
        StringBuilder r7 = new StringBuilder();
    L15:
        r7.append("Unable to open content: ");
        r7.append(this.mUri);
        Log.e(r6, r7.toString(), e);
        this.mCurrentState = -1;
        this.mTargetState = -1;
        this.mErrorListener.onError(this.mMediaPlayer, 1, 0);
        return;
    L13:
        e = e;
        r6 = TAG;
        r7 = new StringBuilder();
        goto L15
    }

    private void setBackgroundMusicPath(String r3) {
        if (this.mAudioPath != r3) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L20;
        if (this.mAudioPlayer != null) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(this.mAudioPath) == true) goto L51;
        this.mAudioPath = "";     // Catch: IllegalStateException -> L16
        this.mAudioPlayerState = 0;     // Catch: IllegalStateException -> L16
        if (this.mAudioPlayer.isPlaying() == false) goto L14;
        this.mAudioPlayer.stop();     // Catch: IllegalStateException -> L16
    L14:
        this.mAudioPlayer.reset();     // Catch: IllegalStateException -> L16
        return;
    L16:
        e = move-exception;
        e.printStackTrace();
        return;
    L51:
        return;
    L20:
        if (this.mAudioPlayer != null) goto L23;
        this.mAudioPlayer = new MediaPlayer();
    L31:
        this.mAudioPath = r3;
        MediaPlayer r4 = this.mAudioPlayer;
        if (r4 == null) goto L53;
        r4.reset();     // Catch: IOException -> L35 IllegalStateException -> L37 Throwable -> L39 IllegalArgumentException -> L41
        this.mAudioPlayer.setDataSource(this.mAudioPath);     // Catch: IOException -> L35 IllegalStateException -> L37 Throwable -> L39 IllegalArgumentException -> L41
        this.mAudioPlayer.setOnCompletionListener(this.mBackgroundMusicCompletionListener);     // Catch: IOException -> L35 IllegalStateException -> L37 Throwable -> L39 IllegalArgumentException -> L41
        this.mAudioPlayer.setOnPreparedListener(this.mBackgroundMusicOnPreparedListener);     // Catch: IOException -> L35 IllegalStateException -> L37 Throwable -> L39 IllegalArgumentException -> L41
        this.mAudioPlayer.setOnErrorListener(this.mBackgroundMusicOnErrorListener);     // Catch: IOException -> L35 IllegalStateException -> L37 Throwable -> L39 IllegalArgumentException -> L41
        this.mAudioPlayer.prepareAsync();     // Catch: IOException -> L35 IllegalStateException -> L37 Throwable -> L39 IllegalArgumentException -> L41
        this.mAudioPlayerState = 1;     // Catch: IOException -> L35 IllegalStateException -> L37 Throwable -> L39 IllegalArgumentException -> L41
        return;
    L39:
        e = move-exception;
        e.printStackTrace();
        return;
    L53:
        return;
    L23:
        if (TextUtils.isEmpty(this.mAudioPath) == true) goto L31;
        this.mAudioPlayerState = 0;     // Catch: IllegalStateException -> L29
        if (this.mAudioPlayer.isPlaying() == false) goto L27;
        this.mAudioPlayer.stop();     // Catch: IllegalStateException -> L29
    L27:
        this.mAudioPlayer.reset();     // Catch: IllegalStateException -> L29
    L29:
        e = move-exception;
        e.printStackTrace();
        goto L31
    }

    public int addAudioFileToPlay(String r1, long r2, long r4, boolean r6, long r7) {
        return 0;
    }

    public int addEffectAudioToPlay(int r1, String[] r2) {
        return -1;
    }

    public int addErasureAudioToPlay(int r1) {
        return -1;
    }

    public int addMagicAudioToPlay(int r1, String[] r2) {
        return 0;
    }

    public int audioFrequencyData(float[] r1, int r2) {
        return 0;
    }

    public void disableMagicAudioCache() {
    }

    public void enableAudioFrequencyCalculate(boolean r1) {
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.mCacheDir == null) goto L6;
        a.i(new File(this.mCacheDir + "reverse.mp4"));
        return;
    }

    @Override // com.ycloud.api.common.c
    public String getAudioFilePath() {
        return null;
    }

    @Override // com.ycloud.api.common.c
    public float getBackgroundMusicVolume() {
        return this.mBackgroundMusicVolume;
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.mMediaPlayer != null) goto L5;
        return 0;
    L5:
        return this.mCurrentBufferPercentage;
    }

    @Override // com.ycloud.api.common.c
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.ycloud.api.common.c
    public int getCurrentAudioPosition() {
        return 0;
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl, com.ycloud.api.common.c
    public int getCurrentPosition() {
        if (isInPlaybackState() == true) goto L5;
        return 0;
    L5:
        return (int) this.mMediaPlayer.getCurrentPosition();
    }

    @Override // com.ycloud.api.common.c
    public float getCurrentRotateAngle() {
        return 0.0f;
    }

    @Override // com.ycloud.api.common.c
    public int getCurrentVideoPostion() {
        return 0;
    }

    @Override // com.ycloud.api.common.c
    public RectF getCurrentVideoRect() {
        return null;
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl, com.ycloud.api.common.c
    public int getDuration() {
        if (isInPlaybackState() == false) goto L9;
        int r0 = this.mDuration;
        if (r0 <= 0) goto L7;
        return r0;
    L7:
        int r1 = (int) this.mMediaPlayer.getDuration();
        this.mDuration = r1;
        return r1;
    L9:
        this.mDuration = -1;
        return -1;
    }

    @Override // com.ycloud.api.common.c
    public int getHeight() {
        return 0;
    }

    @Override // com.ycloud.api.common.c
    public j0 getPlayerFilterSessionWrapper() {
        return null;
    }

    @Override // com.ycloud.api.common.c
    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public float getVideoVolume(float r2) {
        float r3 = this.mVideoVolume;
        if ((-1.0f) != r3) goto L6;
        return 1.0f;
    L6:
        return r3;
    }

    @Override // com.ycloud.api.common.c
    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    @Override // com.ycloud.api.common.c
    public int getWidth() {
        return 0;
    }

    public boolean haveMicAudio() {
        return true;
    }

    @Override // com.ycloud.api.common.e
    public void initVideoView(Context r4) {
        this.mCacheDir = a.k(r4) + File.separator;
        this.mContext = r4;
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
        this.mVideoSarNum = 0;
        this.mVideoSarDen = 0;
        this.mLastSeekPoint = 0;
        this.mBaseVideoView.getHolder().addCallback(this);
        this.mBaseVideoView.setFocusable(true);
        this.mBaseVideoView.setFocusableInTouchMode(true);
        this.mBaseVideoView.requestFocus();
        this.mCurrentState = 0;
        this.mTargetState = 0;
        if ((r4 instanceof Activity) == false) goto L6;
        ((Activity) r4).setVolumeControlStream(3);
        return;
    }

    protected boolean isInAudioPlaybackState() {
        if (this.mAudioPlayer == null) goto L9;
        int r0 = this.mAudioPlayerState;
        if (r0 == (-1)) goto L9;
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L9;
        return true;
    L9:
        return false;
    }

    protected boolean isInPlaybackState() {
        if (this.mMediaPlayer == null) goto L9;
        int r0 = this.mCurrentState;
        if (r0 == (-1)) goto L9;
        if (r0 == 0) goto L9;
        if (r0 == 1) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl
    public boolean isPlaying() {
        if (isInPlaybackState() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.mMediaPlayer.isPlaying() == false) goto L7;
        return true;
    }

    public boolean isValid() {
        SurfaceHolder r0 = this.mSurfaceHolder;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getSurface().isValid() == false) goto L7;
        return true;
    }

    public void onMeasure(int r1, int r2) {
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl, com.ycloud.api.common.c
    public void pause() {
        if (isInPlaybackState() == false) goto L8;
        if (this.mMediaPlayer.isPlaying() == false) goto L8;
        this.mMediaPlayer.pause();
        this.mCurrentState = 4;
    L8:
        if (isInAudioPlaybackState() == true) goto L10;
    L16:
        this.mTargetState = 4;
        return;
    L10:
        if (this.mAudioPlayer.isPlaying() == false) goto L16;
        this.mAudioPlayerState = 4;
        this.mAudioPlayer.pause();     // Catch: IllegalStateException -> L14
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L16
    }

    public void processImages(String r1, int r2, ImgProCallBack r3) {
    }

    public void release(boolean r3) {
        IMediaPlayer r0 = this.mMediaPlayer;
        if (r0 == null) goto L7;
        r0.reset();
        this.mMediaPlayer.release();
        this.mMediaPlayer = null;
        this.mCurrentState = 0;
        if (r3 == false) goto L7;
        this.mTargetState = 0;
    L7:
        MediaPlayer r4 = this.mAudioPlayer;
        if (r4 == null) goto L16;
        r4.stop();     // Catch: IllegalStateException -> L11
        this.mAudioPlayer.release();     // Catch: IllegalStateException -> L11
        this.mAudioPlayer = null;     // Catch: IllegalStateException -> L11
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public void removeAudio(int r1) {
    }

    public void removeAudio(int r1, boolean r2) {
    }

    public void removeTimeEffect() {
    }

    public void renderLastFrame() {
    }

    public void resetSurface() {
        this.mSurfaceHolder = null;
    }

    public void resetVideoViewSize() {
        this.mInitWidth = 0;
        this.mInitHeight = 0;
    }

    public void resume() {
        if (this.mSurfaceHolder != null) goto L8;
        if (this.mCurrentState != 6) goto L8;
        this.mTargetState = 7;
        return;
    L8:
        if (this.mCurrentState != 8) goto L12;
        openVideo();
        return;
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl, com.ycloud.api.common.c
    public void seekTo(int r6) {
        if (this.mIsSeeking == false) goto L7;
        this.mLastSeekPoint = r6;
        return;
    L7:
        if (Math.abs(r6 - this.mDuration) >= 200) goto L10;
        r6 = this.mDuration - CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L10:
        if (isInPlaybackState() == false) goto L32;
        this.mIsSeeking = true;
        this.mMediaPlayer.seekTo(r6);
        this.mSeekWhenPrepared = 0;
        if (this.mAudioPlayer != null) goto L14;
        return;
    L14:
        if (isInAudioPlaybackState() == true) goto L16;
        return;
    L16:
        double r0 = this.mAudioPlayer.getDuration();
        if (this.mVideoFilter != null) goto L19;
    L34:
        this.mAudioPlayer.seekTo(r6);     // Catch: IllegalStateException -> L30
        return;
    L30:
        e = move-exception;
        e.printStackTrace();
        return;
    L19:
        if (r6 > r0) goto L21;
    L36:
        this.mAudioPlayer.seekTo(r6);     // Catch: IllegalStateException -> L25
    L27:
        this.mAudioStartPlaytime = System.currentTimeMillis();
    L25:
        e = move-exception;
        e.printStackTrace();
        goto L27
    L21:
        if (r0 == 0.0d) goto L36;
        this.mAudioPlayer.pause();
        goto L34
    L32:
        this.mSeekWhenPrepared = r6;
    }

    @Override // com.ycloud.api.common.c
    public void setAVSyncBehavior(int r1) {
    }

    public void setAudioVolume(int r1, float r2) {
    }

    @Override // com.ycloud.api.common.c
    public void setBackGroundBitmap(Bitmap r1) {
    }

    @Override // com.ycloud.api.common.c
    public void setBackGroundColor(int r1) {
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl, com.ycloud.api.common.c
    public void setBackgroundMusicVolume(float r2) {
        MediaPlayer r0 = this.mAudioPlayer;
        if (r0 == null) goto L5;
        this.mBackgroundMusicVolume = r2;
        r0.setVolume(r2, r2);
    L5:
        k r1 = this.mVideoFilter;
        if (r1 == null) goto L9;
        r1.k(r2);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void setFaceMeshAvatarCallBack(com.ycloud.api.process.a r1) {
    }

    @Override // com.ycloud.api.common.c
    public void setLastRotateAngle(int r1) {
    }

    @Override // com.ycloud.api.common.c
    public void setLayoutMode(int r1) {
        this.mVideoLayout = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setMediaInfoRequireListener(d r1) {
    }

    @Override // com.ycloud.api.common.c
    public void setMediaPlayerListener(MediaPlayerListener r1) {
        this.mpListener = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setOFModelPath(String r1) {
    }

    @Override // com.ycloud.api.common.c
    public void setOnErrorListener(com.ycloud.svplayer.MediaPlayer.OnErrorListener r1) {
    }

    @Override // com.ycloud.api.common.c
    public void setOnPreparedListener(com.ycloud.svplayer.MediaPlayer.OnPreparedListener r1) {
    }

    @Override // com.ycloud.api.common.c
    public void setOnRenderStartListener(com.ycloud.svplayer.MediaPlayer.OnRenderStartListener r1) {
    }

    @Override // com.ycloud.api.common.c
    public void setPlaybackSpeed(float r1) {
    }

    @Override // com.ycloud.api.common.c
    public void setTimeEffectConfig(String r1) {
    }

    public void setUserAgent(String r1) {
        this.mUserAgent = r1;
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl, com.ycloud.api.common.c
    public void setVFilters(k r1) {
    }

    public void setVideoLayout(int r13) {
        ViewGroup.LayoutParams r0 = this.mBaseVideoView.getLayoutParams();
        if (this.mInitWidth != 0) goto L5;
    L6:
        this.mInitWidth = this.mBaseVideoView.getWidth();
        this.mInitHeight = this.mBaseVideoView.getHeight();
    L7:
        int r1 = this.mInitWidth;
        int r2 = this.mInitHeight;
        float r3 = r1;
        float r4 = r2;
        float r5 = r3 / r4;
        int r6 = this.mVideoSarNum;
        int r7 = this.mVideoSarDen;
        int r8 = this.mVideoHeight;
        if (r8 <= 0) goto L46;
        int r9 = this.mVideoWidth;
        if (r9 <= 0) goto L46;
        float r10 = r9 / r8;
        if (r6 <= 0) goto L15;
        if (r7 <= 0) goto L15;
        r10 = (r10 * r6) / r7;
    L15:
        this.mSurfaceHeight = r8;
        this.mSurfaceWidth = r9;
        if (r13 != 0) goto L21;
        if (r9 >= r1) goto L21;
        if (r8 >= r2) goto L21;
        r0.width = (int) (r8 * r10);
        r0.height = r8;
    L45:
        this.mBaseVideoView.setLayoutParams(r0);
        this.mBaseVideoView.getHolder().setFixedSize(this.mSurfaceWidth, this.mSurfaceHeight);
    L21:
        if (r13 != 3) goto L32;
        if (r5 > r10) goto L26;
        r1 = (int) (r4 * r10);
    L26:
        r0.width = r1;
        if (r5 < r10) goto L30;
    L29:
        r2 = (int) (r3 / r10);
    L30:
        r0.height = r2;
        goto L45
    L32:
        if (r13 != 2) goto L34;
        boolean r11 = true;
    L35:
        if (r11 == false) goto L37;
    L40:
        r0.width = r1;
        if (r11 == true) goto L30;
        if (r5 <= r10) goto L29;
    L37:
        if (r5 < r10) goto L40;
        r1 = (int) (r4 * r10);
        goto L40
    L34:
        r11 = false;
    L46:
        this.mVideoLayout = r13;
        return;
    L5:
        if (this.mInitHeight != 0) goto L7;
        goto L6
    }

    @Override // com.ycloud.api.common.c
    public void setVideoPath(String r1) {
        this.mVideoPath = r1;
        setVideoURI(Uri.parse(r1));
    }

    public void setVideoURI(Uri r1) {
        this.mUri = r1;
        this.mSeekWhenPrepared = 0;
        openVideo();
        this.mBaseVideoView.requestLayout();
        this.mBaseVideoView.invalidate();
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl, com.ycloud.api.common.c
    public void setVideoVolume(float r2) {
        if (r2 < 0.0f) goto L5;
        this.mVideoVolume = r2;
    L5:
        IMediaPlayer r0 = this.mMediaPlayer;
        if (r0 == null) goto L8;
        r0.setVolume(r2, r2);
    L8:
        k r1 = this.mVideoFilter;
        if (r1 == null) goto L12;
        r1.l(r2);
        return;
    }

    @Override // com.ycloud.player.widget.MediaPlayerControl, com.ycloud.api.common.c
    public void start() {
        Log.e(TAG, "start isInPlaybackState:" + isInPlaybackState());
        if (isInPlaybackState() == false) goto L13;
        this.mMediaPlayer.start();
        this.mCurrentState = 3;
        if (isInAudioPlaybackState() == false) goto L13;
        if (this.mAudioPlayer.isPlaying() == true) goto L13;
        this.mAudioPlayer.start();     // Catch: IllegalStateException -> L10
    L12:
        this.mAudioPlayerState = 3;
        this.mAudioStartPlaytime = System.currentTimeMillis();
    L10:
        e = move-exception;
        e.printStackTrace();
    L13:
        this.mTargetState = 3;
    }

    public void startRepeatRender() {
    }

    public void startRotate() {
    }

    public void stopPlayAudio(int r1, int r2) {
    }

    @Override // com.ycloud.api.common.c
    public void stopPlayback() {
        IMediaPlayer r0 = this.mMediaPlayer;
        if (r0 == null) goto L16;
        r0.stop();
        this.mMediaPlayer.release();
        this.mMediaPlayer = null;
        this.mCurrentState = 0;
        this.mTargetState = 0;
        if (isInAudioPlaybackState() == false) goto L17;
    L11:
        e = move-exception;
        e.printStackTrace();
        return;
    L7:
        if (this.mAudioPlayer.isPlaying() == false) goto L9;
        this.mAudioPlayer.stop();     // Catch: IllegalStateException -> L11
    L9:
        this.mAudioPlayer.release();     // Catch: IllegalStateException -> L11
        this.mAudioPlayerState = 0;     // Catch: IllegalStateException -> L11
        return;
    L17:
        return;
    }

    public void stopRepeatRender() {
    }

    public boolean supportAdaptivePlayback(String r1) {
        return false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r3, int r4, int r5, int r6) {
        this.mSurfaceHolder = r3;
        IMediaPlayer r7 = this.mMediaPlayer;
        if (r7 == null) goto L5;
        r7.setDisplay(r3);
    L5:
        this.mSurfaceWidth = r5;
        this.mSurfaceHeight = r6;
        boolean r0 = true;
        if (this.mTargetState != 3) goto L8;
        boolean r8 = true;
    L10:
        if (this.mVideoWidth == r5) goto L12;
    L14:
        r0 = false;
    L16:
        if (this.mMediaPlayer == null) goto L20;
        if (r8 == false) goto L20;
        if (r0 == false) goto L20;
        String r9 = TAG;
        String r10 = "xlb test do seek while surfaceChanged";
    L21:
        Log.e(r9, r10);
        seekTo(this.mSeekWhenPrepared);
        return;
    L20:
        r9 = TAG;
        r10 = "xlb test do seek while surfaceChanged do nothing";
        goto L21
    L12:
        if (this.mVideoHeight != r6) goto L14;
    L8:
        r8 = false;
        goto L10
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r4) {
        this.mSurfaceHolder = r4;
        IMediaPlayer r0 = this.mMediaPlayer;
        if (r0 != null) goto L5;
    L9:
        openVideo();
        return;
    L5:
        if (this.mCurrentState != 6) goto L9;
        if (this.mTargetState != 7) goto L9;
        r0.setDisplay(r4);
        resume();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        this.mSurfaceHolder = null;
        this.mSeekWhenPrepared = getCurrentPosition();
        if (this.mCurrentState == 6) goto L6;
        release(true);
        return;
    }

    public void takeScreenShot(b r1) {
    }

    public void takeScreenShot(b r1, float r2) {
    }

    public void takeScreenShotAtTime(int r1, b r2) {
    }

    public void takeScreenShotAtTime(int r1, b r2, float r3) {
    }

    @Override // com.ycloud.api.common.c
    public void updateVideoLayout(int r3) {
        updateVideoLayout(r3, getWidth(), getHeight());
    }

    public void updateVideoLayout(int r9, int r10, int r11) {
        ViewGroup.LayoutParams r0 = this.mBaseVideoView.getLayoutParams();
        float r1 = r10;
        float r2 = r11;
        float r3 = r1 / r2;
        int r4 = this.mVideoSarNum;
        int r5 = this.mVideoSarDen;
        float r6 = this.mVideoWidth / this.mVideoHeight;
        if (r4 <= 0) goto L7;
        if (r5 <= 0) goto L7;
        r6 = (r6 * r4) / r5;
    L7:
        if (r9 == 1) goto L10;
    L13:
        this.mBaseVideoView.setLayoutParams(r0);
        this.mBaseVideoView.getHolder().setFixedSize(this.mSurfaceWidth, this.mSurfaceHeight);
        this.mBaseVideoView.invalidate();
        this.mInitWidth = r10;
        this.mInitHeight = r11;
        return;
    L10:
        if (r6 <= r3) goto L12;
        r0.width = r10;
        r0.height = (int) (r1 / r6);
        goto L13
    L12:
        r0.height = r11;
        r0.width = (int) (r2 * r6);
        goto L13
    }
}
