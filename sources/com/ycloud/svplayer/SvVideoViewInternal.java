package com.ycloud.svplayer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.MediaController;
import com.ycloud.api.common.BaseVideoView;
import com.ycloud.api.common.b;
import com.ycloud.api.common.c;
import com.ycloud.api.common.e;
import com.ycloud.api.config.h;
import com.ycloud.api.process.a;
import com.ycloud.audio.AudioPlayEditor;
import com.ycloud.audio.f;
import com.ycloud.common.d;
import com.ycloud.gpuimagefilter.filter.j0;
import com.ycloud.gpuimagefilter.param.x;
import com.ycloud.mediaprocess.k;
import com.ycloud.player.widget.MediaPlayerListener;
import com.ycloud.svplayer.surface.ImgProCallBack;
import com.ycloud.svplayer.surface.ImgProGLManager;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class SvVideoViewInternal implements e, MediaController.MediaPlayerControl {
    private AudioPlayEditor mAudioPlayEditor;
    android.media.MediaPlayer mAudioPlayer;
    private int mAudioPlayerState;
    private Bitmap mBackgoundBitmap;
    private int mBackgroundColor;
    private android.media.MediaPlayer.OnCompletionListener mBackgroundMusicCompletionListener;
    private int mBackgroundMusicID;
    private android.media.MediaPlayer.OnErrorListener mBackgroundMusicOnErrorListener;
    private android.media.MediaPlayer.OnPreparedListener mBackgroundMusicOnPreparedListener;
    private String mBackgroundMusicRhythmPath;
    private int mBackgroundMusicStart;
    private float mBackgroundMusicVolume;
    private c mBaseVideoView;
    private MediaPlayer.OnBufferingUpdateListener mBufferingUpdateListener;
    private String mCacheDir;
    private boolean mClockWise;
    private MediaPlayer.OnCompletionListener mCompletionListener;
    private int mCurrentState;
    private boolean mEnableAudioFrequencyCalculate;
    private boolean mEnableRotate;
    private MediaPlayer.OnErrorListener mErrorListener;
    private a mFaceMeshAvatarListener;
    private ImgProGLManager mImgProGLManager;
    private MediaPlayer.OnInfoListener mInfoListener;
    private int mInitHeight;
    private int mInitWidth;
    private boolean mIsVideoReversed;
    private int mLastRotateAngle;
    private int mLastSeekPosition;
    private int mLayout;
    private MediaPlayerListener mMediaPlayerListener;
    private float mNormalVideoSpeed;
    private String mOFModelPath;
    private MediaPlayer.OnBufferingUpdateListener mOnBufferingUpdateListener;
    private MediaPlayer.OnCompletionListener mOnCompletionListener;
    private MediaPlayer.OnErrorListener mOnErrorListener;
    private MediaPlayer.OnInfoListener mOnInfoListener;
    private MediaPlayer.OnPreparedListener mOnPreparedListener;
    private MediaPlayer.OnProgressListener mOnProgresslistener;
    private MediaPlayer.OnRenderStartListener mOnRenderStartListener;
    private MediaPlayer.OnSeekCompleteListener mOnSeekCompleteListener;
    private MediaPlayer.OnSeekListener mOnSeekListener;
    private float mPlaybackSpeedWhenPrepared;
    private MediaPlayer mPlayer;
    private j0 mPlayerFilterSessionWrapper;
    private long mPlayerId;
    private MediaPlayer.OnPreparedListener mPreparedListener;
    private MediaPlayer.OnRenderStartListener mRenderStartListener;
    private MediaPlayer.OnSeekCompleteListener mSeekCompleteListener;
    private MediaPlayer.OnSeekListener mSeekListener;
    private int mSeekWhenPrepared;
    private MediaPlayer.OnVideoSizeChangedListener mSizeChangedListener;
    private MediaSource mSource;
    private boolean mSourceChanged;
    private Surface mSurface;
    private int mSurfaceHeight;
    private SurfaceHolder mSurfaceHolder;
    private int mSurfaceWidth;
    private String mTAG;
    private int mTargetState;
    private boolean mUseMagicAudioCache;
    private k mVideoFilter;
    private int mVideoHeight;
    private int mVideoLayout;
    private String mVideoPath;
    private float mVideoVolume;
    private int mVideoWidth;
    private int mWindowHeight;
    private int mWindowWidth;

    public SvVideoViewInternal(c r4, long r5) {
        this.mBackgroundMusicVolume = 1.0f;
        this.mVideoVolume = -1.0f;
        this.mVideoLayout = 1;
        this.mBackgroundColor = -1;
        this.mBackgroundMusicID = -1;
        this.mNormalVideoSpeed = 1.0f;
        this.mUseMagicAudioCache = true;
        this.mPreparedListener = new AnonymousClass2(this);
        this.mSizeChangedListener = new AnonymousClass3(this);
        this.mSeekListener = new AnonymousClass4(this);
        this.mSeekCompleteListener = new AnonymousClass5(this);
        this.mCompletionListener = new AnonymousClass6(this);
        this.mErrorListener = new AnonymousClass7(this);
        this.mInfoListener = new AnonymousClass8(this);
        this.mBufferingUpdateListener = new AnonymousClass9(this);
        this.mRenderStartListener = new AnonymousClass10(this);
        this.mBackgroundMusicCompletionListener = new AnonymousClass11(this);
        this.mBackgroundMusicOnPreparedListener = new AnonymousClass12(this);
        this.mBackgroundMusicOnErrorListener = new AnonymousClass13(this);
        this.mOnProgresslistener = new AnonymousClass14(this);
        this.mBaseVideoView = r4;
        this.mTAG = "SvVideoViewInternal(playerid=" + r5 + ")";
        this.mPlayerId = r5;
        this.mPlayerFilterSessionWrapper = new j0();
    }

    static /* synthetic */ MediaPlayer.OnErrorListener access$000(SvVideoViewInternal r0) {
        return r0.mErrorListener;
    }

    static /* synthetic */ int access$1000(SvVideoViewInternal r0) {
        return r0.mVideoHeight;
    }

    static /* synthetic */ int access$1002(SvVideoViewInternal r0, int r1) {
        r0.mVideoHeight = r1;
        return r1;
    }

    static /* synthetic */ int access$102(SvVideoViewInternal r0, int r1) {
        r0.mCurrentState = r1;
        return r1;
    }

    static /* synthetic */ String access$1100(SvVideoViewInternal r0) {
        return r0.mTAG;
    }

    static /* synthetic */ int access$1200(SvVideoViewInternal r0) {
        return r0.mLastRotateAngle;
    }

    static /* synthetic */ boolean access$1300(SvVideoViewInternal r0) {
        return r0.mEnableRotate;
    }

    static /* synthetic */ int access$1400(SvVideoViewInternal r0) {
        return r0.mVideoLayout;
    }

    static /* synthetic */ MediaPlayer.OnSeekListener access$1500(SvVideoViewInternal r0) {
        return r0.mOnSeekListener;
    }

    static /* synthetic */ MediaPlayer.OnSeekCompleteListener access$1600(SvVideoViewInternal r0) {
        return r0.mOnSeekCompleteListener;
    }

    static /* synthetic */ int access$1700(SvVideoViewInternal r0) {
        return r0.mAudioPlayerState;
    }

    static /* synthetic */ int access$1702(SvVideoViewInternal r0, int r1) {
        r0.mAudioPlayerState = r1;
        return r1;
    }

    static /* synthetic */ AudioPlayEditor access$1800(SvVideoViewInternal r0) {
        return r0.mAudioPlayEditor;
    }

    static /* synthetic */ MediaPlayer.OnCompletionListener access$1900(SvVideoViewInternal r0) {
        return r0.mOnCompletionListener;
    }

    static /* synthetic */ int access$200(SvVideoViewInternal r0) {
        return r0.mTargetState;
    }

    static /* synthetic */ MediaPlayer.OnErrorListener access$2000(SvVideoViewInternal r0) {
        return r0.mOnErrorListener;
    }

    static /* synthetic */ int access$202(SvVideoViewInternal r0, int r1) {
        r0.mTargetState = r1;
        return r1;
    }

    static /* synthetic */ c access$2100(SvVideoViewInternal r0) {
        return r0.mBaseVideoView;
    }

    static /* synthetic */ MediaPlayer.OnInfoListener access$2200(SvVideoViewInternal r0) {
        return r0.mOnInfoListener;
    }

    static /* synthetic */ MediaPlayer.OnBufferingUpdateListener access$2300(SvVideoViewInternal r0) {
        return r0.mOnBufferingUpdateListener;
    }

    static /* synthetic */ MediaPlayer.OnRenderStartListener access$2400(SvVideoViewInternal r0) {
        return r0.mOnRenderStartListener;
    }

    static /* synthetic */ k access$2500(SvVideoViewInternal r0) {
        return r0.mVideoFilter;
    }

    static /* synthetic */ float access$2600(SvVideoViewInternal r0) {
        return r0.mNormalVideoSpeed;
    }

    static /* synthetic */ MediaPlayer access$300(SvVideoViewInternal r0) {
        return r0.mPlayer;
    }

    static /* synthetic */ float access$400(SvVideoViewInternal r0) {
        return r0.mVideoVolume;
    }

    static /* synthetic */ float access$500(SvVideoViewInternal r0) {
        return r0.mPlaybackSpeedWhenPrepared;
    }

    static /* synthetic */ MediaPlayer.OnPreparedListener access$600(SvVideoViewInternal r0) {
        return r0.mOnPreparedListener;
    }

    static /* synthetic */ MediaPlayerListener access$700(SvVideoViewInternal r0) {
        return r0.mMediaPlayerListener;
    }

    static /* synthetic */ int access$800(SvVideoViewInternal r0) {
        return r0.mSeekWhenPrepared;
    }

    static /* synthetic */ int access$900(SvVideoViewInternal r0) {
        return r0.mVideoWidth;
    }

    static /* synthetic */ int access$902(SvVideoViewInternal r0, int r1) {
        r0.mVideoWidth = r1;
        return r1;
    }

    private void destroyUriSourceCompositorIfNeed() {
        d.d().e();
        if (h.L == false) goto L10;
        MediaSource r0 = this.mSource;
        if (r0 != null) goto L7;
        return;
    L7:
        if ((r0 instanceof UriSourceCompositor) == false) goto L12;
        ((UriSourceCompositor) r0).destroy();
        return;
    L12:
        return;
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
        if (d.d().w() == true) goto L7;
        if (this.mSource != null) goto L7;
    L10:
        String r0 = this.mTAG;
        StringBuilder r1 = new StringBuilder();
        r1.append("openVideo fail: StoreDataInMemory=");
        r1.append(d.d().w());
        r1.append(" mSource = null ? ");
        String r3 = "y";
        if (this.mSource != null) goto L13;
        String r2 = "y";
    L14:
        r1.append(r2);
        r1.append(" mSurceHolder = null ? ");
        if (this.mSurfaceHolder != null) goto L17;
        String r4 = "y";
    L18:
        r1.append(r4);
        r1.append(" mSurface = null ? ");
        if (this.mSurface == null) goto L22;
        r3 = "n";
    L22:
        r1.append(r3);
        com.ycloud.toolbox.log.c.e(r0, r1.toString());
        return;
    L17:
        r4 = "n";
        goto L18
    L13:
        r2 = "n";
    L7:
        if (this.mSurfaceHolder != null) goto L25;
        if (this.mSurface == null) goto L10;
    L25:
        if (d.d().w() == true) goto L27;
    L29:
        MediaPlayer r5 = this.mPlayer;
        if (r5 == null) goto L33;
        r5.setDisplay(null);
        this.mPlayer.setOnPreparedListener(null);
        this.mPlayer.setOnSeekListener(null);
        this.mPlayer.setOnSeekCompleteListener(null);
        this.mPlayer.setOnCompletionListener(null);
        this.mPlayer.setOnVideoSizeChangedListener(null);
        this.mPlayer.setOnErrorListener(null);
        this.mPlayer.setOnInfoListener(null);
        this.mPlayer.setOnBufferingUpdateListener(null);
        this.mPlayer.stopSync();
        this.mPlayer = null;
    L33:
        if (this.mBaseVideoView != null) goto L35;
        return;
    L35:
        MediaPlayer r6 = new MediaPlayer(this.mBaseVideoView.getContext(), this.mPlayerId);
        this.mPlayer = r6;
        r6.setBackgroundMusicRhythmInfo(this.mBackgroundMusicRhythmPath, this.mBackgroundMusicStart);
        SurfaceHolder r7 = this.mSurfaceHolder;
        if (r7 == null) goto L38;
        this.mPlayer.setDisplay(r7);
    L42:
        if (this.mEnableRotate == false) goto L56;
        this.mPlayer.setVideoPath(this.mVideoPath);
        this.mPlayer.setEnableRotate(this.mEnableRotate);
        this.mPlayer.setRotateDirection(this.mClockWise);
        this.mPlayer.setVideoViewSize(this.mBaseVideoView.getWidth(), this.mBaseVideoView.getHeight());
        int r8 = this.mBackgroundColor;
        if (r8 == (-1)) goto L46;
        this.mPlayer.setBackgroundColor(r8);
    L46:
        Bitmap r9 = this.mBackgoundBitmap;
        if (r9 == null) goto L49;
        this.mPlayer.setBackgroundBitmap(r9);
    L49:
        int r10 = this.mWindowWidth;
        if (r10 <= 0) goto L54;
        int r11 = this.mWindowHeight;
        if (r11 <= 0) goto L54;
        this.mPlayer.setViewPortSize(r10, r11);
    L55:
        this.mPlayer.setLayoutMode(this.mLayout);
    L54:
        this.mPlayer.setViewPortSize(this.mBaseVideoView.getWidth(), this.mBaseVideoView.getHeight());
    L56:
        this.mPlayer.setOFModelPath(this.mOFModelPath);
        this.mPlayer.setFaceMeshAvatarCallBack(this.mFaceMeshAvatarListener);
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
        Handler r12 = new Handler(new AnonymousClass1(this));
        this.mCurrentState = 1;     // Catch: NullPointerException -> L62 IOException -> L64
        this.mPlayer.setDataSource(this.mSource);     // Catch: NullPointerException -> L62 IOException -> L64
        this.mPlayer.setFilterNGSid(this.mPlayerFilterSessionWrapper.d());     // Catch: NullPointerException -> L62 IOException -> L64
        this.mPlayer.prepareAsync();     // Catch: NullPointerException -> L62 IOException -> L64
        k r13 = this.mVideoFilter;     // Catch: NullPointerException -> L62 IOException -> L64
        if (r13 == null) goto L60;
        this.mPlayer.setVideoFilter(r13);     // Catch: NullPointerException -> L62 IOException -> L64
    L60:
        com.ycloud.toolbox.log.c.l(this.mTAG, "video opened");     // Catch: NullPointerException -> L62 IOException -> L64
    L66:
        ImgProGLManager r14 = this.mImgProGLManager;
        if (r14 == null) goto L69;
        r14.unInit();
        this.mImgProGLManager.init(this.mPlayer.getVideoWidth(), this.mPlayer.getVideoHeight(), this.mBaseVideoView.getContext());
    L69:
        this.mSourceChanged = false;
        return;
    L64:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this.mTAG, "video open failed! " + e.toString());
        r12.sendEmptyMessage(0);
    L62:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this.mTAG, "player released while preparing" + e.toString());
        goto L66
    L38:
        Surface r15 = this.mSurface;
        if (r15 == null) goto L42;
        this.mPlayer.setSurface(r15);
        goto L42
    L27:
        if (this.mVideoPath != null) goto L29;
        setVideoSourceMemory();
        goto L29
    }

    private void setBackgroundMusicPath(String r13, double r14) {
        this.mAudioPlayerState = 0;
        android.media.MediaPlayer r0 = this.mAudioPlayer;
        if (r0 != null) goto L5;
    L10:
        AudioPlayEditor r1 = this.mAudioPlayEditor;
        if (r1 == null) goto L16;
        int r2 = this.mBackgroundMusicID;
        if (r2 == (-1)) goto L16;
        r1.u(r2);
        this.mBackgroundMusicID = -1;
    L16:
        if (TextUtils.isEmpty(r13) == false) goto L19;
        return;
    L19:
        if (r13.lastIndexOf(".") >= 0) goto L52;
        com.ycloud.toolbox.log.c.e(this.mTAG, "setBackgroundMusicPath name:" + r13);
        return;
    L52:
        com.ycloud.toolbox.log.c.l(this.mTAG, "init AudioPlayer");     // Catch: IOException -> L26 IllegalStateException -> L28 Throwable -> L30 IllegalArgumentException -> L32
        android.media.MediaPlayer r3 = this.mAudioPlayer;     // Catch: IOException -> L26 IllegalStateException -> L28 Throwable -> L30 IllegalArgumentException -> L32
        if (r3 == null) goto L35;
        r3.reset();     // Catch: IOException -> L26 IllegalStateException -> L28 Throwable -> L30 IllegalArgumentException -> L32
        this.mAudioPlayer.setDataSource(r13);     // Catch: IOException -> L26 IllegalStateException -> L28 Throwable -> L30 IllegalArgumentException -> L32
        this.mAudioPlayer.setOnCompletionListener(this.mBackgroundMusicCompletionListener);     // Catch: IOException -> L26 IllegalStateException -> L28 Throwable -> L30 IllegalArgumentException -> L32
        this.mAudioPlayer.setOnPreparedListener(this.mBackgroundMusicOnPreparedListener);     // Catch: IOException -> L26 IllegalStateException -> L28 Throwable -> L30 IllegalArgumentException -> L32
        this.mAudioPlayer.setOnErrorListener(this.mBackgroundMusicOnErrorListener);     // Catch: IOException -> L26 IllegalStateException -> L28 Throwable -> L30 IllegalArgumentException -> L32
        this.mAudioPlayer.prepareAsync();     // Catch: IOException -> L26 IllegalStateException -> L28 Throwable -> L30 IllegalArgumentException -> L32
        this.mAudioPlayerState = 1;     // Catch: IOException -> L26 IllegalStateException -> L28 Throwable -> L30 IllegalArgumentException -> L32
    L35:
        if (this.mAudioPlayEditor != null) goto L37;
        this.mAudioPlayEditor = new AudioPlayEditor();
    L37:
        AudioPlayEditor r4 = this.mAudioPlayEditor;
        if (r4 == null) goto L54;
        int r5 = this.mBackgroundMusicID;
        if (r5 == (-1)) goto L42;
        r4.u(r5);
        this.mBackgroundMusicID = -1;
    L42:
        this.mBackgroundMusicID = this.mAudioPlayEditor.e(r13, (long) r14, -1, true, 0);
        MediaPlayer r15 = this.mPlayer;
        if (r15 != null) goto L45;
        return;
    L45:
        if (r15.isPlaying() == false) goto L56;
        this.mAudioPlayEditor.g(this.mEnableAudioFrequencyCalculate);
        this.mAudioPlayEditor.A();
        f r16 = this.mAudioPlayEditor.j(this.mBackgroundMusicID);
        if (r16 == null) goto L57;
        r16.h(getCurrentPosition());
        return;
    L57:
        return;
    L56:
        return;
    L54:
        return;
    L30:
        e = move-exception;
        e.printStackTrace();
        goto L35
    L5:
        if (r0.isPlaying() == false) goto L10;
        this.mAudioPlayer.stop();     // Catch: IllegalStateException -> L8
    L8:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this.mTAG, "setBackgroundMusicPath error:" + e.getMessage());
        goto L10
    }

    public int addAudioFileToPlay(String r12, long r13, long r15, boolean r17, long r18) {
        if (this.mAudioPlayEditor != null) goto L9;
        AudioPlayEditor r1 = new AudioPlayEditor();
        this.mAudioPlayEditor = r1;
        r1.g(this.mEnableAudioFrequencyCalculate);
        MediaPlayer r2 = this.mPlayer;
        if (r2 == null) goto L9;
        if (r2.isPlaying() == false) goto L9;
        this.mAudioPlayEditor.A();
    L9:
        AudioPlayEditor r3 = this.mAudioPlayEditor;
        if (r3 == null) goto L14;
        if (r12 != null) goto L13;
        return -1;
    L13:
        return r3.e(r12, r13, r15, r17, r18);
    L14:
        return -1;
    }

    public int addEffectAudioToPlay(int r4, String[] r5) {
        if (r5 != null) goto L5;
    L15:
        com.ycloud.toolbox.log.c.l(this.mTAG, " addEffectAudioToPlay audioPaths is null");
        return -1;
    L5:
        if (r5.length < 3) goto L15;
        if (this.mAudioPlayEditor != null) goto L10;
        AudioPlayEditor r1 = new AudioPlayEditor();
        this.mAudioPlayEditor = r1;
        r1.A();
        this.mAudioPlayEditor.g(this.mEnableAudioFrequencyCalculate);
    L10:
        AudioPlayEditor r2 = this.mAudioPlayEditor;
        if (r2 != null) goto L13;
        return -1;
    L13:
        return r2.b(r4, r5);
    }

    public int addErasureAudioToPlay(int r3) {
        if (this.mAudioPlayEditor != null) goto L5;
        AudioPlayEditor r0 = new AudioPlayEditor();
        this.mAudioPlayEditor = r0;
        r0.A();
        this.mAudioPlayEditor.g(this.mEnableAudioFrequencyCalculate);
    L5:
        AudioPlayEditor r1 = this.mAudioPlayEditor;
        if (r1 != null) goto L8;
        return -1;
    L8:
        return r1.c(r3);
    }

    public int addMagicAudioToPlay(int r4, String[] r5) {
        if (r5 != null) goto L5;
    L15:
        com.ycloud.toolbox.log.c.l(this.mTAG, " addMagicAudioToPlay audioPaths is null");
        return -1;
    L5:
        if (r5.length < 3) goto L15;
        if (this.mAudioPlayEditor != null) goto L10;
        AudioPlayEditor r1 = new AudioPlayEditor();
        this.mAudioPlayEditor = r1;
        r1.A();
        this.mAudioPlayEditor.g(this.mEnableAudioFrequencyCalculate);
    L10:
        AudioPlayEditor r2 = this.mAudioPlayEditor;
        if (r2 != null) goto L13;
        return -1;
    L13:
        return r2.d(r4, r5, this.mUseMagicAudioCache);
    }

    public int audioFrequencyData(float[] r2, int r3) {
        AudioPlayEditor r0 = this.mAudioPlayEditor;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.i(r2, r3);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return true;
    }

    public void disableMagicAudioCache() {
        this.mUseMagicAudioCache = false;
    }

    public void enableAudioFrequencyCalculate(boolean r2) {
        this.mEnableAudioFrequencyCalculate = r2;
        AudioPlayEditor r0 = this.mAudioPlayEditor;
        if (r0 == null) goto L6;
        r0.g(r2);
        return;
    }

    public void enableRotate(boolean r1) {
        this.mEnableRotate = r1;
    }

    @Override // com.ycloud.api.common.c
    public String getAudioFilePath() {
        if (this.mAudioPlayEditor == null) goto L5;
        String r0 = this.mAudioPlayEditor.r(this.mCacheDir + "magic_audio.wav", getDuration());
        this.mAudioPlayEditor.w(getCurrentPosition());
        return r0;
    L5:
        return null;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getAudioSessionId();
    }

    @Override // com.ycloud.api.common.c
    public float getBackgroundMusicVolume() {
        return this.mBackgroundMusicVolume;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getBufferPercentage();
    }

    @Override // com.ycloud.api.common.c
    public Context getContext() {
        return null;
    }

    @Override // com.ycloud.api.common.c
    public int getCurrentAudioPosition() {
        if (isInPlaybackState() == false) goto L10;
        int r0 = this.mPlayer.getCurrentAudioPostion();
        if (r0 >= 0) goto L12;
        AudioPlayEditor r1 = this.mAudioPlayEditor;
        if (r1 != null) goto L9;
        return r0;
    L9:
        return (int) r1.k();
    L12:
        return r0;
    L10:
        return 0;
    }

    @Override // com.ycloud.api.common.c
    public int getCurrentPosition() {
        if (isInPlaybackState() == true) goto L5;
        return 0;
    L5:
        return this.mPlayer.getCurrentPosition();
    }

    @Override // com.ycloud.api.common.c
    public float getCurrentRotateAngle() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        return r0.getCurrentRotateAngle();
    }

    @Override // com.ycloud.api.common.c
    public int getCurrentVideoPostion() {
        if (isInPlaybackState() == true) goto L5;
        return 0;
    L5:
        return this.mPlayer.getCurrentVideoPostion();
    }

    @Override // com.ycloud.api.common.c
    public RectF getCurrentVideoRect() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getCurrentVideoRect();
    }

    @Override // com.ycloud.api.common.c
    public int getDuration() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getDuration();
    }

    public boolean getEnableRotate() {
        return this.mEnableRotate;
    }

    @Override // com.ycloud.api.common.c
    public int getHeight() {
        return 0;
    }

    public float getPlaybackSpeed() {
        if (isInPlaybackState() == false) goto L7;
        return this.mPlayer.getPlaybackSpeed();
    L7:
        return this.mPlaybackSpeedWhenPrepared;
    }

    @Override // com.ycloud.api.common.c
    public j0 getPlayerFilterSessionWrapper() {
        return this.mPlayerFilterSessionWrapper;
    }

    public MediaPlayer.SeekMode getSeekMode() {
        return this.mPlayer.getSeekMode();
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
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L17;
        MediaExtractor r1 = r0.getAudioExtractor();
        if (r1 == null) goto L17;
        int r2 = r1.getTrackCount();     // Catch: Exception -> L15
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L17;
        MediaFormat r4 = r1.getTrackFormat(r3);     // Catch: Exception -> L15
        if (r4 == null) goto L14;
        if (r4.getString("mime").startsWith("audio/") == false) goto L14;
        return true;
    L14:
        r3 = r3 + 1;
    L15:
        e = move-exception;
        com.ycloud.toolbox.log.c.d(this.mTAG, " haveMicAudio exception " + e.toString());
    L17:
        return false;
    }

    @Override // com.ycloud.api.common.e
    public void initVideoView(Context r3) {
        c r0 = this.mBaseVideoView;
        if ((r0 instanceof BaseVideoView) == false) goto L5;
        ((BaseVideoView) r0).getHolder().addCallback(this);
    L5:
        this.mCacheDir = com.ycloud.toolbox.file.a.k(r3) + File.separator;
        com.ycloud.audio.c.d().e(this.mCacheDir);
    }

    protected boolean isInAudioPlaybackState() {
        if (this.mAudioPlayer != null) goto L5;
    L7:
        return false;
    L5:
        if (this.mAudioPlayerState < 2) goto L7;
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isPlaying() == false) goto L7;
        return true;
    }

    public void onMeasure(int r6, int r7) {
        c r0 = this.mBaseVideoView;
        if ((r0 instanceof BaseVideoView) == false) goto L42;
        BaseVideoView r1 = (BaseVideoView) r0;
        int r2 = View.getDefaultSize(this.mVideoWidth, r6);
        BaseVideoView r3 = (BaseVideoView) this.mBaseVideoView;
        int r4 = View.getDefaultSize(this.mVideoHeight, r7);
        if (this.mVideoWidth > 0) goto L7;
    L40:
        com.ycloud.toolbox.log.c.l(this.mTAG, "SvVideoViewInternal.onMeasure:width=" + r2 + ",height=" + r4);
        ((BaseVideoView) this.mBaseVideoView).a(r2, r4);
        return;
    L7:
        if (this.mVideoHeight <= 0) goto L40;
        int r5 = View.MeasureSpec.getMode(r6);
        int r8 = View.MeasureSpec.getSize(r6);
        int r9 = View.MeasureSpec.getMode(r7);
        int r10 = View.MeasureSpec.getSize(r7);
        if (r5 != 1073741824) goto L18;
        if (r9 != 1073741824) goto L18;
        int r11 = this.mVideoWidth;
        int r12 = r11 * r10;
        int r13 = this.mVideoHeight;
        if (r12 >= (r8 * r13)) goto L15;
        r2 = (r11 * r10) / r13;
    L31:
        r4 = r10;
        goto L40
    L15:
        if ((r11 * r10) <= (r8 * r13)) goto L29;
        r4 = (r13 * r8) / r11;
    L24:
        r2 = r8;
    L29:
        r2 = r8;
    L18:
        if (r5 != 1073741824) goto L25;
        int r14 = (this.mVideoHeight * r8) / this.mVideoWidth;
        if (r9 != Integer.MIN_VALUE) goto L23;
        if (r14 > r10) goto L29;
    L23:
        r4 = r14;
        goto L24
    L25:
        if (r9 != 1073741824) goto L32;
        int r15 = (this.mVideoWidth * r10) / this.mVideoHeight;
        if (r5 != Integer.MIN_VALUE) goto L30;
        if (r15 > r8) goto L29;
    L30:
        r2 = r15;
        goto L31
    L32:
        int r16 = this.mVideoWidth;
        int r17 = this.mVideoHeight;
        if (r9 != Integer.MIN_VALUE) goto L36;
        if (r17 <= r10) goto L36;
        r15 = (r10 * r16) / r17;
    L37:
        if (r5 != Integer.MIN_VALUE) goto L30;
        if (r15 <= r8) goto L30;
        r4 = (r17 * r8) / r16;
    L36:
        r15 = r16;
        r10 = r17;
        goto L37
    }

    @Override // com.ycloud.api.common.c
    public void pause() {
        com.ycloud.toolbox.log.c.l(this.mTAG, "pause");
        if (isInPlaybackState() == false) goto L5;
        this.mPlayer.pause();
    L5:
        android.media.MediaPlayer r0 = this.mAudioPlayer;
        if (r0 != null) goto L8;
    L10:
        AudioPlayEditor r1 = this.mAudioPlayEditor;
        if (r1 == null) goto L13;
        r1.n();
    L13:
        j0 r2 = this.mPlayerFilterSessionWrapper;
        if (r2 == null) goto L16;
        r2.b();
    L16:
        this.mTargetState = 4;
        return;
    L8:
        if (this.mAudioPlayerState <= 2) goto L10;
        r0.pause();
        goto L10
    }

    public void processImages(String r5, int r6, ImgProCallBack r7) {
        if (this.mImgProGLManager != null) goto L5;
        ImgProGLManager r0 = new ImgProGLManager();
        this.mImgProGLManager = r0;
        r0.init(this.mPlayer.getVideoWidth(), this.mPlayer.getVideoHeight(), this.mBaseVideoView.getContext());
    L5:
        String r1 = this.mPlayerFilterSessionWrapper.c();
        if (r1 != null) goto L8;
    L10:
        this.mImgProGLManager.processImages(r5, r6, r7);
        return;
    L8:
        if (r1.isEmpty() == true) goto L10;
        this.mImgProGLManager.getFilterSession().k();
        this.mImgProGLManager.getFilterSession().c(r1, true);
        goto L10
    }

    public void removeAudio(int r2) {
        removeAudio(r2, false);
    }

    public void removeAudio(int r2, boolean r3) {
        AudioPlayEditor r0 = this.mAudioPlayEditor;
        if (r0 == null) goto L6;
        r0.v(r2, r3);
        return;
    }

    public void removeTimeEffect() {
        x.d().g();
    }

    public void renderLastFrame() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.renderLastFrame();
        return;
    }

    public void resetSurface() {
        this.mSource = null;
        this.mSurfaceHolder = null;
        this.mSurface = null;
    }

    @Override // com.ycloud.api.common.c
    public void seekTo(int r4) {
        com.ycloud.toolbox.log.c.l(this.mTAG, "seekTo:" + r4);
        if (isInPlaybackState() == false) goto L16;
        this.mPlayer.seekTo(r4);
        AudioPlayEditor r0 = this.mAudioPlayEditor;
        if (r0 == null) goto L8;
        r0.w(r4);
    L8:
        if (isInAudioPlaybackState() == false) goto L14;
        this.mAudioPlayer.seekTo(r4);
        if (this.mPlayer.isPlaying() == true) goto L12;
    L15:
        r4 = 0;
        goto L16
    L12:
        if (this.mAudioPlayer.isPlaying() == true) goto L15;
        this.mAudioPlayer.start();
        goto L15
    L14:
        com.ycloud.toolbox.log.c.e(this.mTAG, "AudioPlayer no in playback state");
    L16:
        this.mSeekWhenPrepared = r4;
    }

    @Override // com.ycloud.api.common.c
    public void setAVSyncBehavior(int r2) {
        if (r2 != 0) goto L4;
    L6:
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L10;
        r0.setAVSyncBehavior(r2);
        return;
    L10:
        return;
    L4:
        if (r2 == 1) goto L6;
    }

    public void setAudioVolume(int r2, float r3) {
        AudioPlayEditor r0 = this.mAudioPlayEditor;
        if (r0 == null) goto L6;
        r0.z(r2, r3);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void setBackGroundBitmap(Bitmap r1) {
        this.mBackgoundBitmap = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setBackGroundColor(int r1) {
        this.mBackgroundColor = r1;
    }

    public void setBackgroundMusicRhythmInfo(String r2, int r3) {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L5;
        r0.setBackgroundMusicRhythmInfo(r2, r3);
    L5:
        this.mBackgroundMusicRhythmPath = r2;
        this.mBackgroundMusicStart = r3;
    }

    @Override // com.ycloud.api.common.c
    public void setBackgroundMusicVolume(float r4) {
        AudioPlayEditor r0 = this.mAudioPlayEditor;
        if (r0 == null) goto L7;
        int r1 = this.mBackgroundMusicID;
        if (r1 == (-1)) goto L7;
        r0.z(r1, r4);
    L7:
        android.media.MediaPlayer r2 = this.mAudioPlayer;
        if (r2 == null) goto L10;
        this.mBackgroundMusicVolume = r4;
        r2.setVolume(r4, r4);
    L10:
        k r3 = this.mVideoFilter;
        if (r3 == null) goto L14;
        r3.k(r4);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void setFaceMeshAvatarCallBack(a r1) {
        this.mFaceMeshAvatarListener = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setLastRotateAngle(int r4) {
        this.mLastRotateAngle = r4;
        com.ycloud.toolbox.log.c.l(this.mTAG, "setLastRotateAngle " + r4);
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.setLastVideoRotate(r4);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void setLayoutMode(int r1) {
        this.mVideoLayout = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setMediaInfoRequireListener(com.ycloud.api.videorecord.d r2) {
        this.mPlayer.setMediaInfoRequireListener(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setMediaPlayerListener(MediaPlayerListener r1) {
        this.mMediaPlayerListener = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setOFModelPath(String r1) {
        this.mOFModelPath = r1;
    }

    public void setOnBufferingUpdateListener(MediaPlayer.OnBufferingUpdateListener r1) {
        this.mOnBufferingUpdateListener = r1;
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener r1) {
        this.mOnCompletionListener = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setOnErrorListener(MediaPlayer.OnErrorListener r1) {
        this.mOnErrorListener = r1;
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener r1) {
        this.mOnInfoListener = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setOnPreparedListener(MediaPlayer.OnPreparedListener r1) {
        this.mOnPreparedListener = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setOnRenderStartListener(MediaPlayer.OnRenderStartListener r1) {
        this.mOnRenderStartListener = r1;
    }

    public void setOnSeekCompleteListener(MediaPlayer.OnSeekCompleteListener r1) {
        this.mOnSeekCompleteListener = r1;
    }

    public void setOnSeekListener(MediaPlayer.OnSeekListener r1) {
        this.mOnSeekListener = r1;
    }

    @Override // com.ycloud.api.common.c
    public void setPlaybackSpeed(float r4) {
        if (r4 < 0.0f) goto L16;
        com.ycloud.toolbox.log.c.l(this.mTAG, " setPlaybackSpeed " + r4);
        if (isInPlaybackState() == true) goto L7;
    L10:
        AudioPlayEditor r0 = this.mAudioPlayEditor;
        if (r0 == null) goto L13;
        r0.y(r4);
    L13:
        this.mPlaybackSpeedWhenPrepared = r4;
        return;
    L7:
        if (x.d().e() == false) goto L9;
        com.ycloud.toolbox.log.c.l(this.mTAG, " setPlaybackSpeed mNormalVideoSpeed : " + this.mNormalVideoSpeed);
        this.mNormalVideoSpeed = r4;
        goto L10
    L9:
        this.mPlayer.setPlaybackSpeed(r4);
        goto L10
    L16:
        throw new IllegalArgumentException("speed cannot be negative");
    }

    public void setRotateDirection(boolean r1) {
        this.mClockWise = r1;
    }

    public void setSeekMode(MediaPlayer.SeekMode r2) {
        this.mPlayer.setSeekMode(r2);
    }

    @Override // com.ycloud.api.common.c
    public void setTimeEffectConfig(String r2) {
        x.d().h(r2);
        MediaPlayer r3 = this.mPlayer;
        if (r3 == null) goto L6;
        r3.setOnProgresslistener(this.mOnProgresslistener);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void setVFilters(k r4) {
        this.mVideoFilter = r4;
        if (r4 != null) goto L5;
        return;
    L5:
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L8;
        r0.setVideoFilter(r4);
    L8:
        k r5 = this.mVideoFilter;
        setBackgroundMusicPath(r5.a, r5.c);
        setVideoVolume(this.mVideoFilter.e());
        setBackgroundMusicVolume(this.mVideoFilter.c());
        k r6 = this.mVideoFilter;
        setBackgroundMusicRhythmInfo(r6.b, r6.c);
    }

    public void setVideoLayout(int r15) {
        c r0 = this.mBaseVideoView;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof BaseVideoView) == false) goto L74;
        com.ycloud.toolbox.log.c.l(this.mTAG, "setVideoLayout mEnableRotate " + this.mEnableRotate + " layout " + r15);
        ViewGroup.LayoutParams r1 = ((BaseVideoView) this.mBaseVideoView).getLayoutParams();
        if (this.mInitWidth != 0) goto L10;
    L11:
        this.mInitWidth = this.mBaseVideoView.getWidth();
        this.mInitHeight = this.mBaseVideoView.getHeight();
    L12:
        int r2 = this.mInitWidth;
        int r3 = this.mInitHeight;
        float r4 = r2;
        float r5 = r3;
        float r6 = r4 / r5;
        int r7 = this.mVideoHeight;
        if (r7 <= 0) goto L72;
        int r8 = this.mVideoWidth;
        if (r8 <= 0) goto L72;
        float r9 = r8 / r7;
        this.mSurfaceHeight = r7;
        this.mSurfaceWidth = r8;
        if (r15 != 0) goto L22;
        if (r8 >= r2) goto L22;
        if (r7 >= r3) goto L22;
        r1.width = (int) (r7 * r9);
    L21:
        r1.height = r7;
    L69:
        if (this.mEnableRotate == false) goto L71;
        r1.width = r2;
        r1.height = r3;
        this.mSurfaceWidth = r2;
        this.mSurfaceHeight = r3;
    L71:
        ((BaseVideoView) this.mBaseVideoView).setLayoutParams(r1);
        ((BaseVideoView) this.mBaseVideoView).getHolder().setFixedSize(this.mSurfaceWidth, this.mSurfaceHeight);
        ((BaseVideoView) this.mBaseVideoView).invalidate();
        com.ycloud.toolbox.log.c.l(this.mTAG, String.format("setVideoLayout VIDEO: %dx%dx%f, Surface: %dx%d, LP: %dx%d, Window: %dx%dx%f", new Object[]{Integer.valueOf(this.mVideoWidth), Integer.valueOf(this.mVideoHeight), Float.valueOf(r9), Integer.valueOf(this.mSurfaceWidth), Integer.valueOf(this.mSurfaceHeight), Integer.valueOf(r1.width), Integer.valueOf(r1.height), Integer.valueOf(r2), Integer.valueOf(r3), Float.valueOf(r6)}));
    L22:
        if (r15 == 2) goto L24;
        if (r15 != 3) goto L34;
        r1.width = r2;
        r1.height = r3;
        goto L69
    L34:
        if (r15 == 1) goto L36;
        if (r15 != 4) goto L58;
        if (r8 >= r7) goto L52;
        if (r6 <= r9) goto L47;
        int r10 = r2;
    L48:
        r1.width = r10;
        if (r6 < r9) goto L29;
    L30:
        int r11 = (int) (r4 / r9);
    L31:
        r1.height = r11;
    L29:
        r11 = r3;
        goto L31
    L47:
        r10 = (int) (r5 * r9);
        goto L48
    L52:
        if (r6 >= r9) goto L54;
        int r12 = r2;
    L55:
        r1.width = r12;
        if (r6 <= r9) goto L30;
    L54:
        r12 = (int) (r5 * r9);
        goto L55
    L58:
        if (r15 != 5) goto L69;
        if (r8 < r7) goto L61;
        r1.width = r8;
        goto L21
    L61:
        if (r6 >= r9) goto L63;
        int r13 = r2;
    L64:
        r1.width = r13;
        if (r6 <= r9) goto L30;
    L63:
        r13 = (int) (r5 * r9);
        goto L64
    L36:
        if (r6 >= r9) goto L38;
        int r14 = r2;
    L39:
        r1.width = r14;
        if (r6 <= r9) goto L30;
    L38:
        r14 = (int) (r5 * r9);
        goto L39
    L24:
        if (r6 <= r9) goto L26;
        int r16 = r2;
    L27:
        r1.width = r16;
        if (r6 >= r9) goto L30;
    L26:
        r16 = (int) (r5 * r9);
    L72:
        this.mVideoLayout = r15;
        return;
    L10:
        if (this.mInitHeight != 0) goto L12;
    }

    @Override // com.ycloud.api.common.c
    public void setVideoPath(String r4) {
        com.ycloud.toolbox.log.c.l(this.mTAG, "setVideoPath:" + r4);
        this.mVideoPath = r4;
        if (this.mBaseVideoView == null) goto L10;
        d.d().e();
        if (h.L == false) goto L7;
        destroyUriSourceCompositorIfNeed();
        MediaSource r0 = new UriSourceCompositor(this.mBaseVideoView.getContext(), Uri.parse(r4), this.mPlayerFilterSessionWrapper.d());
    L8:
        setVideoSource(r0);
        return;
    L7:
        r0 = new UriSource(this.mBaseVideoView.getContext(), Uri.parse(r4));
        goto L8
    }

    public void setVideoSource(MediaSource r2) {
        this.mCurrentState = 0;
        this.mTargetState = 0;
        this.mSource = r2;
        this.mSourceChanged = true;
        this.mLastSeekPosition = 0;
        this.mSeekWhenPrepared = 0;
        this.mPlaybackSpeedWhenPrepared = 1.0f;
        openVideo();
        c r3 = this.mBaseVideoView;
        if ((r3 instanceof BaseVideoView) == false) goto L6;
        ((BaseVideoView) r3).requestLayout();
        ((BaseVideoView) this.mBaseVideoView).invalidate();
        return;
    }

    public void setVideoSourceMemory() {
        this.mCurrentState = 0;
        this.mSourceChanged = true;
        this.mLastSeekPosition = 0;
        this.mSeekWhenPrepared = 0;
        this.mPlaybackSpeedWhenPrepared = 1.0f;
        c r0 = this.mBaseVideoView;
        if ((r0 instanceof BaseVideoView) == false) goto L6;
        ((BaseVideoView) r0).requestLayout();
        ((BaseVideoView) this.mBaseVideoView).invalidate();
        return;
    }

    @Override // com.ycloud.api.common.c
    public void setVideoVolume(float r2) {
        if (r2 < 0.0f) goto L5;
        this.mVideoVolume = r2;
    L5:
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L8;
        r0.setVolume(r2, r2);
    L8:
        k r1 = this.mVideoFilter;
        if (r1 == null) goto L12;
        r1.l(r2);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void start() {
        com.ycloud.toolbox.log.c.l(this.mTAG, "start");
        if (isInPlaybackState() == true) goto L5;
    L14:
        this.mTargetState = 3;
        return;
    L5:
        if (this.mSurfaceHolder == null) goto L7;
    L8:
        this.mPlayer.start();
        AudioPlayEditor r0 = this.mAudioPlayEditor;
        if (r0 == null) goto L11;
        r0.A();
    L11:
        com.ycloud.toolbox.log.c.l(this.mTAG, "VideoPlayer start:");
        if (isInAudioPlaybackState() == false) goto L14;
        com.ycloud.toolbox.log.c.l(this.mTAG, "AudioPalyer start mAudioPlayerState:" + this.mAudioPlayerState);
        this.mAudioPlayer.start();
        this.mAudioPlayerState = 3;
        goto L14
    L7:
        if (this.mSurface == null) goto L14;
        goto L8
    }

    public void startRepeatRender() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.startRepeatRender();
        return;
    }

    public void startRotate() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.startRotate();
        return;
    }

    public void stopPlayAudio(int r4, int r5) {
        AudioPlayEditor r0 = this.mAudioPlayEditor;
        if (r0 == null) goto L6;
        r0.D(r4, r5);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void stopPlayback() {
        com.ycloud.toolbox.log.c.l(this.mTAG, "stopPlayback");
        destroyUriSourceCompositorIfNeed();
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L5;
        r0.stop();
        this.mPlayer = null;
    L5:
        android.media.MediaPlayer r1 = this.mAudioPlayer;
        if (r1 == null) goto L8;
        r1.stop();
        this.mAudioPlayer.release();
        this.mAudioPlayer = null;
    L8:
        ImgProGLManager r2 = this.mImgProGLManager;
        if (r2 == null) goto L11;
        r2.unInit();
        this.mImgProGLManager = null;
    L11:
        j0 r3 = this.mPlayerFilterSessionWrapper;
        if (r3 == null) goto L15;
        r3.f(null);
        this.mPlayerFilterSessionWrapper = null;
    L15:
        if (this.mSource == null) goto L18;
        this.mSource = null;
    L18:
        if (this.mSurfaceHolder == null) goto L21;
        this.mSurfaceHolder = null;
    L21:
        if (this.mSurface == null) goto L24;
        this.mSurface = null;
    L24:
        if (this.mBaseVideoView == null) goto L26;
        this.mBaseVideoView = null;
    L26:
        this.mMediaPlayerListener = null;
        this.mOnRenderStartListener = null;
        this.mCurrentState = 0;
        this.mTargetState = 0;
        AudioPlayEditor r4 = this.mAudioPlayEditor;
        if (r4 == null) goto L29;
        r4.B();
        this.mAudioPlayEditor.t();
        this.mAudioPlayEditor = null;
    L29:
        this.mOnPreparedListener = null;
        this.mOnSeekListener = null;
        this.mOnSeekCompleteListener = null;
        this.mOnCompletionListener = null;
        this.mOnErrorListener = null;
        this.mOnInfoListener = null;
        this.mOnBufferingUpdateListener = null;
        this.mBackgroundMusicCompletionListener = null;
        this.mBackgroundMusicOnPreparedListener = null;
        this.mBackgroundMusicOnErrorListener = null;
        this.mFaceMeshAvatarListener = null;
        this.mPreparedListener = null;
        this.mSeekListener = null;
        this.mSeekCompleteListener = null;
        this.mCompletionListener = null;
        this.mSizeChangedListener = null;
        this.mErrorListener = null;
        this.mInfoListener = null;
        this.mBufferingUpdateListener = null;
        this.mRenderStartListener = null;
        this.mOnProgresslistener = null;
        this.mVideoFilter = null;
    }

    public void stopRepeatRender() {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.stopRepeatRender();
        return;
    }

    public boolean supportAdaptivePlayback(String r1) {
        return false;
    }

    public void surfaceChanged(Surface r1, int r2, int r3, int r4) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r1, int r2, int r3, int r4) {
    }

    public void surfaceCreated(Surface r3) {
        com.ycloud.toolbox.log.c.l(this.mTAG, "surfaceCreated called with surface!");
        this.mSurface = r3;
        if (this.mPlayer != null) goto L5;
    L12:
        openVideo();
    L13:
        int r4 = this.mTargetState;
        if (r4 != 3) goto L17;
        start();
        return;
    L17:
        if (r4 != 4) goto L21;
        com.ycloud.toolbox.log.c.l(this.mTAG, "surfaceCreated startRepeatRender when in pause state");
        startRepeatRender();
        return;
    L21:
        return;
    L5:
        if (this.mSourceChanged == true) goto L12;
        if (d.d().w() == false) goto L10;
    L11:
        this.mPlayer.setSurface(r3);
        goto L13
    L10:
        if (this.mSource == null) goto L13;
        goto L11
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r3) {
        com.ycloud.toolbox.log.c.l(this.mTAG, "surfaceCreated called!");
        this.mSurfaceHolder = r3;
        if (this.mPlayer != null) goto L5;
    L12:
        openVideo();
    L13:
        int r4 = this.mTargetState;
        if (r4 != 3) goto L17;
        start();
        return;
    L17:
        if (r4 != 4) goto L21;
        com.ycloud.toolbox.log.c.l(this.mTAG, "surfaceCreated startRepeatRender when in pause state");
        startRepeatRender();
        return;
    L21:
        return;
    L5:
        if (this.mSourceChanged == true) goto L12;
        if (d.d().w() == false) goto L10;
    L11:
        this.mPlayer.setDisplay(this.mSurfaceHolder);
        goto L13
    L10:
        if (this.mSource == null) goto L13;
        goto L11
    }

    public void surfaceDestroyed() {
        com.ycloud.toolbox.log.c.l(this.mTAG, "surfaceDestroyed called!");
        MediaPlayer r0 = this.mPlayer;     // Catch: Exception -> L11
        if (r0 == null) goto L6;
        r0.setDisplay(null);     // Catch: Exception -> L11
        com.ycloud.toolbox.log.c.l(this.mTAG, "set svPlayer display to null for surfaceDestroyed");     // Catch: Exception -> L11
        this.mLastSeekPosition = this.mPlayer.getCurrentPosition();     // Catch: Exception -> L11
    L6:
        com.ycloud.toolbox.log.c.l(this.mTAG, "mTargetState:" + this.mTargetState + ", mCurrentState:" + this.mCurrentState + ", mLastSeekPosition:" + this.mLastSeekPosition);     // Catch: Exception -> L11
        android.media.MediaPlayer r1 = this.mAudioPlayer;     // Catch: Exception -> L11
        if (r1 == null) goto L9;
        r1.pause();     // Catch: Exception -> L11
    L9:
        this.mTargetState = 4;     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        e.getMessage();
        com.ycloud.toolbox.log.c.d(this.mTAG, "surfaceDestroyed :" + e.getMessage());
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r5) {
        com.ycloud.toolbox.log.c.l(this.mTAG, "surfaceDestroyed called!");
        MediaPlayer r0 = this.mPlayer;     // Catch: Exception -> L11
        if (r0 == null) goto L6;
        r0.setSurface(null);     // Catch: Exception -> L11
        com.ycloud.toolbox.log.c.l(this.mTAG, "set svPlayer display to null for surfaceDestroyed");     // Catch: Exception -> L11
        this.mLastSeekPosition = this.mPlayer.getCurrentPosition();     // Catch: Exception -> L11
    L6:
        com.ycloud.toolbox.log.c.l(this.mTAG, "mTargetState:" + this.mTargetState + ", mCurrentState:" + this.mCurrentState + ", mLastSeekPosition:" + this.mLastSeekPosition);     // Catch: Exception -> L11
        android.media.MediaPlayer r1 = this.mAudioPlayer;     // Catch: Exception -> L11
        if (r1 == null) goto L9;
        r1.pause();     // Catch: Exception -> L11
    L9:
        this.mTargetState = 4;     // Catch: Exception -> L11
    L13:
        this.mSurfaceHolder = null;
        return;
    L11:
        e = move-exception;
        e.getMessage();
        com.ycloud.toolbox.log.c.d(this.mTAG, "surfaceDestroyed :" + e.getMessage());
        goto L13
    }

    public void takeScreenShot(b r2) {
        takeScreenShot(r2, 1.0f);
    }

    public void takeScreenShot(b r2, float r3) {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.takeScreenShot(r2, r3);
        return;
    }

    public void takeScreenShotAtTime(int r2, b r3) {
        takeScreenShotAtTime(r2, r3, 1.0f);
    }

    public void takeScreenShotAtTime(int r2, b r3, float r4) {
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L6;
        r0.takeScreenShotAtTime(r2, r3, r4);
        return;
    }

    @Override // com.ycloud.api.common.c
    public void updateVideoLayout(int r4) {
        if ((this.mBaseVideoView instanceof BaseVideoView) == false) goto L11;
        com.ycloud.toolbox.log.c.l(this.mTAG, "updateVideoLayout:fitMode=" + r4);
        if (this.mBaseVideoView != null) goto L7;
        return;
    L7:
        this.mLayout = r4;
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L12;
        r0.setLayoutMode(r4);
        return;
    L12:
        return;
    }

    public void updateVideoLayout(int r8, int r9, int r10) {
        if ((this.mBaseVideoView instanceof BaseVideoView) == false) goto L34;
        com.ycloud.toolbox.log.c.l(this.mTAG, "updateVideoLayout:fitMode=" + r8 + ",width=" + r9 + ",height=" + r10);
        if (this.mBaseVideoView != null) goto L8;
        return;
    L8:
        if (this.mEnableRotate == false) goto L13;
        com.ycloud.toolbox.log.c.l(this.mTAG, " current surface w " + this.mBaseVideoView.getWidth());
        com.ycloud.toolbox.log.c.l(this.mTAG, " current surface H " + this.mBaseVideoView.getHeight());
        this.mWindowWidth = r9;
        this.mWindowHeight = r10;
        this.mLayout = r8;
        MediaPlayer r0 = this.mPlayer;
        if (r0 == null) goto L12;
        r0.setLayoutMode(r8);
    L12:
        this.mSurfaceWidth = r9;
        this.mSurfaceHeight = r10;
    L13:
        ViewGroup.LayoutParams r1 = ((BaseVideoView) this.mBaseVideoView).getLayoutParams();
        float r2 = r9;
        float r3 = r10;
        float r4 = r2 / r3;
        float r5 = this.mVideoWidth / this.mVideoHeight;
        if (r8 == 1) goto L22;
        if (r8 != 2) goto L27;
        if (r5 <= r4) goto L20;
        r1.height = r10;
        float r6 = r3 * r5;
    L25:
        r1.width = (int) r6;
        goto L27
    L20:
        r1.height = (int) (r2 / r5);
        r1.width = r9;
    L27:
        if (this.mEnableRotate == false) goto L29;
        r1.width = r9;
        r1.height = r10;
    L29:
        ((BaseVideoView) this.mBaseVideoView).setLayoutParams(r1);
        ((BaseVideoView) this.mBaseVideoView).getHolder().setFixedSize(this.mSurfaceWidth, this.mSurfaceHeight);
        ((BaseVideoView) this.mBaseVideoView).invalidate();
        this.mInitWidth = r9;
        this.mInitHeight = r10;
        MediaPlayer r11 = this.mPlayer;
        if (r11 == null) goto L32;
        r11.setViewPortSize(r9, r10);
    L32:
        com.ycloud.toolbox.log.c.l(this.mTAG, String.format("VIDEO: %dx%dx%f, Surface: %dx%d, LP: %dx%d, Window: %dx%dx", new Object[]{Integer.valueOf(this.mVideoWidth), Integer.valueOf(this.mVideoHeight), Float.valueOf(r5), Integer.valueOf(this.mSurfaceWidth), Integer.valueOf(this.mSurfaceHeight), Integer.valueOf(r1.width), Integer.valueOf(r1.height), Integer.valueOf(r9), Integer.valueOf(r10)}));
        return;
    L22:
        if (r5 <= r4) goto L24;
        r1.width = r9;
        r1.height = (int) (r2 / r5);
        goto L27
    L24:
        r1.height = r10;
        r6 = r3 * r5;
        goto L25
    }
}
