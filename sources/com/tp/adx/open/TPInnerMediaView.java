package com.tp.adx.open;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.iab.omid.library.tradplus.adsession.AdSession;
import com.iab.omid.library.tradplus.adsession.media.InteractionType;
import com.iab.omid.library.tradplus.adsession.media.MediaEvents;
import com.live.party.R;
import com.tp.ads.b;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.common.InnerImageLoader;
import com.tp.adx.sdk.common.InnerTaskManager;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.adx.sdk.util.ViewUtils;
import com.tp.vast.VastVideoConfig;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes4.dex */
public class TPInnerMediaView extends RelativeLayout implements TextureView.SurfaceTextureListener {
    private AdSession adSession;
    private String diskFileUrl;
    private boolean isSkipped;
    private boolean isStartCheckHardwareAccelerated;
    private boolean isVideoVast;
    private int mCurrentPosition;
    private int mDuration;
    private boolean mFlag;
    private boolean mIsMediaPlayerPrepared;
    private boolean mIsMute;
    private boolean mIsVideoPlayCompletion;
    private boolean mIsVideoStart;
    private OnPlayerListener mListener;
    private Handler mMainHandler;
    private MediaPlayer mMediaPlayer;
    private Button mMuteBtn;
    private Thread mProgressThread;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private TextureView mTextureView;
    private int mVideoHeight;
    private boolean mVideoPlay25;
    private boolean mVideoPlay50;
    private boolean mVideoPlay75;
    private int mVideoProgress25;
    private int mVideoProgress50;
    private int mVideoProgress75;
    private int mVideoWidth;
    private MediaEvents mediaEvents;

    public interface OnPlayerListener {
        void onVideoMute();

        void onVideoNoMute();

        void onVideoPlayCompletion();

        void onVideoPlayProgress(int r1);

        void onVideoPlayStart();

        void onVideoShowFailed();

        void onVideoUpdateProgress(int r1, int r2);
    }

    public TPInnerMediaView(Context r1) {
        super(r1);
        this.mCurrentPosition = -1;
        this.mFlag = false;
        this.mIsVideoStart = false;
        this.mIsVideoPlayCompletion = false;
        this.mIsMediaPlayerPrepared = false;
        init();
    }

    public TPInnerMediaView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mCurrentPosition = -1;
        this.mFlag = false;
        this.mIsVideoStart = false;
        this.mIsVideoPlayCompletion = false;
        this.mIsMediaPlayerPrepared = false;
        init();
    }

    public static /* synthetic */ int access$000(TPInnerMediaView r0) {
        return r0.mCurrentPosition;
    }

    public static /* synthetic */ int access$002(TPInnerMediaView r0, int r1) {
        r0.mCurrentPosition = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$100(TPInnerMediaView r0) {
        return r0.mIsVideoStart;
    }

    public static /* synthetic */ int access$1000(TPInnerMediaView r0) {
        return r0.mVideoProgress25;
    }

    public static /* synthetic */ int access$1002(TPInnerMediaView r0, int r1) {
        r0.mVideoProgress25 = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$102(TPInnerMediaView r0, boolean r1) {
        r0.mIsVideoStart = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$1100(TPInnerMediaView r0) {
        return r0.mVideoPlay50;
    }

    public static /* synthetic */ boolean access$1102(TPInnerMediaView r0, boolean r1) {
        r0.mVideoPlay50 = r1;
        return r1;
    }

    public static /* synthetic */ int access$1200(TPInnerMediaView r0) {
        return r0.mVideoProgress50;
    }

    public static /* synthetic */ int access$1202(TPInnerMediaView r0, int r1) {
        r0.mVideoProgress50 = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$1300(TPInnerMediaView r0) {
        return r0.mVideoPlay75;
    }

    public static /* synthetic */ boolean access$1302(TPInnerMediaView r0, boolean r1) {
        r0.mVideoPlay75 = r1;
        return r1;
    }

    public static /* synthetic */ int access$1400(TPInnerMediaView r0) {
        return r0.mVideoProgress75;
    }

    public static /* synthetic */ int access$1402(TPInnerMediaView r0, int r1) {
        r0.mVideoProgress75 = r1;
        return r1;
    }

    public static /* synthetic */ Button access$1500(TPInnerMediaView r0) {
        return r0.mMuteBtn;
    }

    public static /* synthetic */ boolean access$1600(TPInnerMediaView r0) {
        return r0.mFlag;
    }

    public static /* synthetic */ Handler access$1700(TPInnerMediaView r0) {
        return r0.mMainHandler;
    }

    public static /* synthetic */ boolean access$1802(TPInnerMediaView r0, boolean r1) {
        r0.mIsMediaPlayerPrepared = r1;
        return r1;
    }

    public static /* synthetic */ void access$1900(TPInnerMediaView r0) {
        r0.stopProgressThread();
    }

    public static /* synthetic */ boolean access$200(TPInnerMediaView r0) {
        return r0.mIsVideoPlayCompletion;
    }

    public static /* synthetic */ boolean access$2000(TPInnerMediaView r0) {
        return r0.isSkipped;
    }

    public static /* synthetic */ boolean access$202(TPInnerMediaView r0, boolean r1) {
        r0.mIsVideoPlayCompletion = r1;
        return r1;
    }

    public static /* synthetic */ TextureView access$2100(TPInnerMediaView r0) {
        return r0.mTextureView;
    }

    public static /* synthetic */ MediaEvents access$300(TPInnerMediaView r0) {
        return r0.mediaEvents;
    }

    public static /* synthetic */ AdSession access$400(TPInnerMediaView r0) {
        return r0.adSession;
    }

    public static /* synthetic */ MediaPlayer access$500(TPInnerMediaView r0) {
        return r0.mMediaPlayer;
    }

    public static /* synthetic */ boolean access$600(TPInnerMediaView r0) {
        return r0.mIsMute;
    }

    public static /* synthetic */ boolean access$602(TPInnerMediaView r0, boolean r1) {
        r0.mIsMute = r1;
        return r1;
    }

    public static /* synthetic */ OnPlayerListener access$700(TPInnerMediaView r0) {
        return r0.mListener;
    }

    public static /* synthetic */ int access$800(TPInnerMediaView r0) {
        return r0.mDuration;
    }

    public static /* synthetic */ int access$802(TPInnerMediaView r0, int r1) {
        r0.mDuration = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$900(TPInnerMediaView r0) {
        return r0.mVideoPlay25;
    }

    public static /* synthetic */ boolean access$902(TPInnerMediaView r0, boolean r1) {
        r0.mVideoPlay25 = r1;
        return r1;
    }

    private void checkHardwareAccelerated() {
        if (this.isStartCheckHardwareAccelerated == true) goto L6;
        this.isStartCheckHardwareAccelerated = true;
        InnerTaskManager.getInstance().runOnMainThreadDelayed(new AnonymousClass8(this), 500);
        return;
    }

    private void init() {
        setSaveEnabled(true);
        final Looper r1 = Looper.getMainLooper();
        this.mMainHandler = new AnonymousClass1(this, r1);
        initView();
    }

    private void initMediaPlayer() {
        if (this.mMediaPlayer != null) goto L16;
        MediaPlayer r0 = new MediaPlayer();
        this.mMediaPlayer = r0;
        boolean r1 = this.mIsMute;
        float r2 = 0.0f;
        if (r1 == false) goto L7;
        float r4 = 0.0f;
    L8:
        if (r1 == true) goto L11;
        r2 = 1.0f;
    L11:
        r0.setVolume(r4, r2);
        this.mMediaPlayer.setAudioStreamType(3);
        this.mMediaPlayer.setOnPreparedListener(new AnonymousClass4(this));
        this.mMediaPlayer.setOnSeekCompleteListener(new AnonymousClass5(this));
        if (this.mIsVideoPlayCompletion == true) goto L14;
        this.mMediaPlayer.setOnCompletionListener(new AnonymousClass6(this));
    L14:
        this.mMediaPlayer.setOnErrorListener(new AnonymousClass7(this));
        return;
    L7:
        r4 = 1.0f;
        goto L8
    }

    private void initTextureView() {
        if (this.mTextureView != null) goto L6;
        TextureView r0 = new TextureView(getContext());
        this.mTextureView = r0;
        r0.setSurfaceTextureListener(this);
        this.mTextureView.setKeepScreenOn(true);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(13);
        removeAllViews();
        addView(this.mTextureView, r1);
        return;
    }

    private void initView() {
        initTextureView();
        initMediaPlayer();
    }

    private void openPlayer() {
        if (TextUtils.isEmpty(this.diskFileUrl) == false) goto L18;
        return;
    L18:
    L13:
        th = move-exception;
        th.printStackTrace();
        OnPlayerListener r0 = this.mListener;
        if (r0 == null) goto L20;
        r0.onVideoShowFailed();
        return;
    L20:
        return;
    L6:
        if (this.mMediaPlayer != null) goto L8;
        initMediaPlayer();     // Catch: Throwable -> L13
    L8:
        this.mMediaPlayer.reset();     // Catch: Throwable -> L13
        this.mMediaPlayer.setDataSource(getContext(), Uri.parse(this.diskFileUrl));     // Catch: Throwable -> L13
        if (this.mSurface != null) goto L11;
        this.mSurface = new Surface(this.mSurfaceTexture);     // Catch: Throwable -> L13
    L11:
        this.mMediaPlayer.setSurface(this.mSurface);     // Catch: Throwable -> L13
        this.mMediaPlayer.prepareAsync();     // Catch: Throwable -> L13
    }

    private void startProgressThread() {
        if (this.mProgressThread == null) goto L5;
        return;
    L5:
        this.mFlag = true;
        f r0 = new f(new AnonymousClass3(this), "\u200bcom.tp.adx.open.TPInnerMediaView", "com.tp.adx.open.TPInnerMediaView#startProgressThread");
        this.mProgressThread = r0;
        f.h(r0, "\u200bcom.tp.adx.open.TPInnerMediaView").start();
    }

    private void stopProgressThread() {
        this.mFlag = false;
        this.mProgressThread = null;
    }

    public int getCurrentPosition() {
        int r0 = this.mCurrentPosition;
        if (r0 >= 0) goto L6;
        return 0;
    L6:
        return r0;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public int getVideoLength() {
        return this.mDuration;
    }

    public void initMuteButton() {
        this.mMuteBtn = new Button(getContext());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(ViewUtils.dp2px(getContext(), 30), ViewUtils.dp2px(getContext(), 30));
        this.mMuteBtn.setVisibility(0);
        addView(this.mMuteBtn, r0);
        if (this.mIsMute == false) goto L5;
        Button r1 = this.mMuteBtn;
        int r2 = R.drawable.tp_inner_video_mute;
    L6:
        r1.setBackgroundResource(r2);
        this.mMuteBtn.setOnClickListener(new AnonymousClass2(this));
        return;
    L5:
        r1 = this.mMuteBtn;
        r2 = R.drawable.tp_inner_video_no_mute;
        goto L6
    }

    public boolean isPlaying() {
        MediaPlayer r0 = this.mMediaPlayer;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (this.mIsMediaPlayerPrepared == true) goto L7;
        return false;
    L7:
        return r0.isPlaying();
    }

    public boolean isSkipped() {
        return this.isSkipped;
    }

    public boolean isVideoVast() {
        return this.isVideoVast;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InnerLog.v("InnerSDK", "TPInnerMediaView onDetachedFromWindow()");
        release();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r3, int r4, int r5) {
        InnerLog.v("InnerSDK", "TPInnerMediaView onSurfaceTextureAvailable()...");
        this.mSurfaceTexture = r3;
        if (this.mVideoWidth > 0) goto L5;
    L7:
        openPlayer();
        return;
    L5:
        if (this.mVideoHeight <= 0) goto L7;
        float r6 = Math.min(getWidth() / this.mVideoWidth, getHeight() / this.mVideoHeight);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams((int) (this.mVideoWidth * r6), (int) (this.mVideoHeight * r6));
        r7.addRule(13);
        InnerLog.v("InnerSDK", "TPInnerMediaView setVastVideoConfig reset width:" + r7.width + " height:" + r7.height);
        setLayoutParams(r7);
        goto L7
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r2) {
        InnerLog.v("InnerSDK", "TPInnerMediaView onSurfaceTextureDestroyed()...");
        release();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r1, int r2, int r3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }

    public void pause() {
        stopProgressThread();
        if (isPlaying() == false) goto L10;
        this.mMediaPlayer.pause();
        MediaEvents r0 = this.mediaEvents;
        if (r0 != null) goto L7;
        return;
    L7:
        if (this.adSession == null) goto L12;
        r0.pause();
        return;
    L12:
        return;
    }

    public void release() {
        if (this.mIsMediaPlayerPrepared == true) goto L5;
        return;
    L5:
        InnerLog.v("InnerSDK", "TPInnerMediaView release");
        stopProgressThread();
        this.mSurfaceTexture = null;
        this.mSurface = null;
        MediaPlayer r1 = this.mMediaPlayer;
        if (r1 != null) goto L8;
    L11:
        Handler r2 = this.mMainHandler;
        if (r2 == null) goto L14;
        r2.removeCallbacksAndMessages(null);
    L14:
        this.mIsMediaPlayerPrepared = false;
        return;
    L8:
        if (r1.isPlaying() == false) goto L10;
        this.mMediaPlayer.stop();
    L10:
        this.mMediaPlayer.reset();
        this.mMediaPlayer.release();
        this.mMediaPlayer = null;
        goto L11
    }

    public void seekToEnd() {
        MediaPlayer r0 = this.mMediaPlayer;
        if (r0 == null) goto L6;
        r0.seekTo(r0.getDuration());
        return;
    }

    public void setClickEvent() {
        MediaEvents r0 = this.mediaEvents;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.adSession == null) goto L9;
        r0.adUserInteraction(InteractionType.CLICK);
        return;
    }

    public void setDestoryMediaEvent() {
        this.adSession = null;
        this.mediaEvents = null;
    }

    public void setIsMute(boolean r3) {
        InnerLog.v("InnerSDK", "TPInnerMediaView isMute - " + r3);
        this.mIsMute = r3;
    }

    public void setMediaEvent(AdSession r2, MediaEvents r3) {
        if (this.adSession != null) goto L6;
        this.adSession = r2;
    L6:
        if (this.mediaEvents != null) goto L9;
        this.mediaEvents = r3;
        return;
    }

    public void setMute(boolean r3) {
        if (r3 == false) goto L13;
        MediaPlayer r4 = this.mMediaPlayer;
        if (r4 == null) goto L24;
        r4.setVolume(0.0f, 0.0f);
        MediaEvents r5 = this.mediaEvents;
        if (r5 != null) goto L8;
    L10:
        OnPlayerListener r6 = this.mListener;
        if (r6 == null) goto L25;
        r6.onVideoMute();
        return;
    L25:
        return;
    L8:
        if (this.adSession == null) goto L10;
        r5.volumeChange(0.0f);
        goto L10
    L24:
        return;
    L13:
        MediaPlayer r7 = this.mMediaPlayer;
        if (r7 == null) goto L27;
        r7.setVolume(1.0f, 1.0f);
        MediaEvents r8 = this.mediaEvents;
        if (r8 != null) goto L18;
    L20:
        OnPlayerListener r9 = this.mListener;
        if (r9 == null) goto L28;
        r9.onVideoNoMute();
        return;
    L28:
        return;
    L18:
        if (this.adSession == null) goto L20;
        r8.volumeChange(1.0f);
        goto L20
    }

    public void setOnPlayerListener(OnPlayerListener r1) {
        this.mListener = r1;
    }

    public void setSkipped(boolean r1) {
        this.isSkipped = r1;
    }

    public void setVastVideoConfig(TPInnerNativeAd r4) {
        if (r4 != null) goto L7;
        InnerLog.v("InnerSDK", "TPInnerMediaView setVastVideoConfig config is null");
        return;
    L7:
        if (r4.getVastVideoConfig() == null) goto L11;
        this.diskFileUrl = r4.getVastVideoConfig().getDiskMediaFileUrl();
        this.mVideoHeight = r4.getVastVideoConfig().getVideoHeight();
        this.mVideoWidth = r4.getVastVideoConfig().getVideoWidth();
        StringBuilder r1 = b.a("TPInnerMediaView setVastVideoConfig config DiskMediaFileUrl:");
        r1.append(r4.getVastVideoConfig().getDiskMediaFileUrl());
        InnerLog.v("InnerSDK", r1.toString());
        InnerLog.v("InnerSDK", "TPInnerMediaView setVastVideoConfig config width:" + this.mVideoWidth + " height:" + this.mVideoHeight);
        this.isVideoVast = true;
        return;
    L11:
        if (r4.getImageUrl() == null) goto L14;
        ImageView r0 = new ImageView(getContext());
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -1);
        r2.addRule(13);
        addView(r0, r2);
        InnerImageLoader.getInstance().loadImage(r0, r4.getImageUrl());
        return;
    }

    public void setVastVideoConfig(TPPayloadInfo.SeatBid.Bid r2, VastVideoConfig r3) {
        if (r2 == null) goto L8;
        if (r3 == null) goto L8;
        this.diskFileUrl = r3.getDiskMediaFileUrl();
        this.mVideoHeight = r3.getVideoHeight();
        this.mVideoWidth = r3.getVideoWidth();
        StringBuilder r4 = b.a("TPInnerMediaView setVastVideoConfig config DiskMediaFileUrl:");
        r4.append(r3.getDiskMediaFileUrl());
        InnerLog.v("InnerSDK", r4.toString());
        InnerLog.v("InnerSDK", "TPInnerMediaView setVastVideoConfig config width:" + this.mVideoWidth + " height:" + this.mVideoHeight);
        this.isVideoVast = true;
        return;
    L8:
        InnerLog.v("InnerSDK", "TPInnerMediaView setVastVideoConfig config is null");
    }

    public void start() {
        if (this.mIsVideoPlayCompletion == false) goto L5;
        return;
    L5:
        InnerLog.v("InnerSDK", "TPInnerMediaView start");
        MediaPlayer r0 = this.mMediaPlayer;
        if (r0 != null) goto L8;
    L10:
        MediaEvents r1 = this.mediaEvents;
        if (r1 != null) goto L13;
    L15:
        checkHardwareAccelerated();
        startProgressThread();
        return;
    L13:
        if (this.adSession == null) goto L15;
        r1.resume();
        goto L15
    L8:
        if (this.mIsMediaPlayerPrepared == false) goto L10;
        r0.start();
        goto L10
    }
}
