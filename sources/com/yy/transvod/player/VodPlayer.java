package com.yy.transvod.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import com.yy.transvod.player.common.YYCodecRankReflector;
import com.yy.transvod.player.core.BuildConfig;
import com.yy.transvod.player.core.MediaPlaySession;
import com.yy.transvod.player.cronet.CronetInitializer;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediafilter.VideoDecodeFilter;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class VodPlayer {
    private AtomicInteger mCacheTime;
    private Context mContext;
    private String mCurUrl;
    private AtomicInteger mCurrentPosition;
    private AtomicInteger mDashSwitchCount;
    private AtomicInteger mDuration;
    private Handler mHandler;
    private MediaPlaySession mMediaPlaySession;
    private MediaPlaySession.OnMediaSessionMessageListener mOnMediaSessionMessageListener;
    private WeakReference<OnPlayerAVExtraInfoListener> mOnPlayerAVExtraInfoListener;
    private WeakReference<OnPlayerCachePositionUpdateListener> mOnPlayerCachePositionUpdateListener;
    private WeakReference<OnPlayerErrorListener> mOnPlayerErrorListener;
    private WeakReference<OnPlayerFirstVideoFrameShowListener> mOnPlayerFirstVideoFrameShowListener;
    private WeakReference<OnPlayerInfoListener> mOnPlayerInfoListener;
    private WeakReference<OnPlayerLoadingUpdateListener> mOnPlayerLoadingUpdateListener;
    private WeakReference<OnPlayerNetRequestStatusListener> mOnPlayerNetRequestStatusListener;
    private WeakReference<OnPlayerPlayCompletionListener> mOnPlayerPlayCompletionListener;
    private WeakReference<OnPlayerPlayPositionUpdateListener> mOnPlayerPlayPositionUpdateListener;
    private WeakReference<OnPlayerQualityMonitorListener> mOnPlayerQualityMonitorListener;
    private WeakReference<OnPlayerStateUpdateListener> mOnPlayerStateUpdateListener;
    private WeakReference<OnPlayerStatisticsListener> mOnPlayerStatisListener;
    private WeakReference<OnPlayerVideoPlayStatChangedListener> mOnPlayerVideoPlayStatChangedListener;
    private AtomicInteger mPlayerEngineState;
    private int mPlayerUID;
    private Object mPlayerView;
    private AtomicInteger mTotalSize;
    private AtomicInteger mVideoHeight;
    private AtomicInteger mVideoWidth;

    private class MsgParamsEventArgs {
        public Bundle bundle;
        public long param1;
        public long param2;
        public String param3;
        public Object paramObj;
        final /* synthetic */ VodPlayer this$0;
        public int type;

        public MsgParamsEventArgs(VodPlayer r1) {
            this.this$0 = r1;
        }
    }

    public interface VodPlayerScreenShotCallback {
        void onScreenShot(Bitmap r1);
    }

    private VodPlayer() {
        this.mPlayerUID = hashCode();
        this.mCurUrl = null;
        this.mHandler = null;
        this.mMediaPlaySession = null;
        this.mOnPlayerInfoListener = new WeakReference(null);
        this.mOnPlayerErrorListener = new WeakReference(null);
        this.mOnPlayerStatisListener = new WeakReference(null);
        this.mOnPlayerStateUpdateListener = new WeakReference(null);
        this.mOnPlayerPlayCompletionListener = new WeakReference(null);
        this.mOnPlayerLoadingUpdateListener = new WeakReference(null);
        this.mOnPlayerPlayPositionUpdateListener = new WeakReference(null);
        this.mOnPlayerFirstVideoFrameShowListener = new WeakReference(null);
        this.mOnPlayerCachePositionUpdateListener = new WeakReference(null);
        this.mOnPlayerAVExtraInfoListener = new WeakReference(null);
        this.mOnPlayerNetRequestStatusListener = new WeakReference(null);
        this.mOnPlayerQualityMonitorListener = new WeakReference(null);
        this.mOnPlayerVideoPlayStatChangedListener = new WeakReference(null);
        this.mDuration = new AtomicInteger(0);
        this.mCacheTime = new AtomicInteger(0);
        this.mTotalSize = new AtomicInteger(0);
        this.mVideoWidth = new AtomicInteger(0);
        this.mVideoHeight = new AtomicInteger(0);
        this.mCurrentPosition = new AtomicInteger(0);
        this.mDashSwitchCount = new AtomicInteger(0);
        this.mPlayerEngineState = new AtomicInteger(0);
        this.mPlayerView = null;
        this.mOnMediaSessionMessageListener = new AnonymousClass3(this);
    }

    public VodPlayer(Context r5, PlayerOptions r6) {
        this.mPlayerUID = hashCode();
        this.mCurUrl = null;
        this.mHandler = null;
        this.mMediaPlaySession = null;
        this.mOnPlayerInfoListener = new WeakReference(null);
        this.mOnPlayerErrorListener = new WeakReference(null);
        this.mOnPlayerStatisListener = new WeakReference(null);
        this.mOnPlayerStateUpdateListener = new WeakReference(null);
        this.mOnPlayerPlayCompletionListener = new WeakReference(null);
        this.mOnPlayerLoadingUpdateListener = new WeakReference(null);
        this.mOnPlayerPlayPositionUpdateListener = new WeakReference(null);
        this.mOnPlayerFirstVideoFrameShowListener = new WeakReference(null);
        this.mOnPlayerCachePositionUpdateListener = new WeakReference(null);
        this.mOnPlayerAVExtraInfoListener = new WeakReference(null);
        this.mOnPlayerNetRequestStatusListener = new WeakReference(null);
        this.mOnPlayerQualityMonitorListener = new WeakReference(null);
        this.mOnPlayerVideoPlayStatChangedListener = new WeakReference(null);
        this.mDuration = new AtomicInteger(0);
        this.mCacheTime = new AtomicInteger(0);
        this.mTotalSize = new AtomicInteger(0);
        this.mVideoWidth = new AtomicInteger(0);
        this.mVideoHeight = new AtomicInteger(0);
        this.mCurrentPosition = new AtomicInteger(0);
        this.mDashSwitchCount = new AtomicInteger(0);
        this.mPlayerEngineState = new AtomicInteger(0);
        this.mPlayerView = null;
        this.mOnMediaSessionMessageListener = new AnonymousClass3(this);
        long r0 = System.currentTimeMillis();
        this.mContext = r5;
        doInit(r5, r6);
        TLog.error(this, "[transvod] create VodPlayer cost: " + (System.currentTimeMillis() - r0) + " sdkVersion: " + getVersion() + " forceUse601ColorStandard " + r6.forceUse601ColorStandard + " usingSurfaceView " + r6.usingSurfaceView + " audioCodec " + r6.audioCodec + " videoCodec " + r6.videoCodec + " clearRender " + r6.clearRender + " samplerFilter " + r6.samplerFilter + " videoSeekMode " + r6.videoSeekMode + " playerMode " + r6.playerMode + " cacheDirectory " + r6.cacheDirectory + " useCustomGLRender " + r6.getCustomOpenGLRender() + " id " + r6.toString() + " mPlayerUID " + this.mPlayerUID);
    }

    static /* synthetic */ int access$000(VodPlayer r0) {
        return r0.mPlayerUID;
    }

    static /* synthetic */ AtomicInteger access$100(VodPlayer r0) {
        return r0.mPlayerEngineState;
    }

    static /* synthetic */ String access$1000(VodPlayer r0) {
        return r0.mCurUrl;
    }

    static /* synthetic */ WeakReference access$1100(VodPlayer r0) {
        return r0.mOnPlayerStatisListener;
    }

    static /* synthetic */ WeakReference access$1200(VodPlayer r0) {
        return r0.mOnPlayerNetRequestStatusListener;
    }

    static /* synthetic */ WeakReference access$1300(VodPlayer r0) {
        return r0.mOnPlayerVideoPlayStatChangedListener;
    }

    static /* synthetic */ WeakReference access$1400(VodPlayer r0) {
        return r0.mOnPlayerQualityMonitorListener;
    }

    static /* synthetic */ AtomicInteger access$1500(VodPlayer r0) {
        return r0.mTotalSize;
    }

    static /* synthetic */ AtomicInteger access$1600(VodPlayer r0) {
        return r0.mDuration;
    }

    static /* synthetic */ AtomicInteger access$1700(VodPlayer r0) {
        return r0.mCurrentPosition;
    }

    static /* synthetic */ AtomicInteger access$1800(VodPlayer r0) {
        return r0.mCacheTime;
    }

    static /* synthetic */ AtomicInteger access$1900(VodPlayer r0) {
        return r0.mVideoWidth;
    }

    static /* synthetic */ WeakReference access$200(VodPlayer r0) {
        return r0.mOnPlayerStateUpdateListener;
    }

    static /* synthetic */ AtomicInteger access$2000(VodPlayer r0) {
        return r0.mVideoHeight;
    }

    static /* synthetic */ MediaPlaySession access$2100(VodPlayer r0) {
        return r0.mMediaPlaySession;
    }

    static /* synthetic */ void access$2200(VodPlayer r0, int r1, MsgParamsEventArgs r2) {
        r0.innerPlayerStateChange(r1, r2);
    }

    static /* synthetic */ WeakReference access$2300(VodPlayer r0) {
        return r0.mOnPlayerAVExtraInfoListener;
    }

    static /* synthetic */ Handler access$2400(VodPlayer r0) {
        return r0.mHandler;
    }

    static /* synthetic */ WeakReference access$300(VodPlayer r0) {
        return r0.mOnPlayerPlayCompletionListener;
    }

    static /* synthetic */ WeakReference access$400(VodPlayer r0) {
        return r0.mOnPlayerInfoListener;
    }

    static /* synthetic */ WeakReference access$500(VodPlayer r0) {
        return r0.mOnPlayerCachePositionUpdateListener;
    }

    static /* synthetic */ WeakReference access$600(VodPlayer r0) {
        return r0.mOnPlayerFirstVideoFrameShowListener;
    }

    static /* synthetic */ WeakReference access$700(VodPlayer r0) {
        return r0.mOnPlayerLoadingUpdateListener;
    }

    static /* synthetic */ WeakReference access$800(VodPlayer r0) {
        return r0.mOnPlayerPlayPositionUpdateListener;
    }

    static /* synthetic */ WeakReference access$900(VodPlayer r0) {
        return r0.mOnPlayerErrorListener;
    }

    private void doInit(Context r2, PlayerOptions r3) {
        if (r3.usingSurfaceView == false) goto L5;
        Object r0 = new SurfaceView(r2);
    L6:
        this.mPlayerView = r0;
        MediaPlaySession r1 = new MediaPlaySession(r3);
        this.mMediaPlaySession = r1;
        r1.setOnMediaSessionMessageListener(this.mOnMediaSessionMessageListener);
        this.mMediaPlaySession.setup(r2, this.mPlayerView);
        this.mPlayerUID = this.mMediaPlaySession.getUid();
        final Looper r4 = Looper.getMainLooper();
        this.mHandler = new AnonymousClass1(this, r4);
        this.mMediaPlaySession.setMediaPlaySessionCallback(new AnonymousClass2(this));
        return;
    L5:
        r0 = new TextureView(r2);
        goto L6
    }

    public static String getVersion() {
        return BuildConfig.VERSION_NAME;
    }

    private void innerPlayerStateChange(int r3, MsgParamsEventArgs r4) {
        TLog.info(this, "mPlayerUID = " + this.mPlayerUID + ", MET_CALLBACK_PLAYER_STATE_CHANGE state = " + r3);
        switch(r3) {
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L14;
        };
    L5:
        r4.type = 6;
        r4.param1 = this.mCurrentPosition.get();
        r4.param2 = this.mDuration.get();
        this.mCurrentPosition.set(0);
        this.mCacheTime.set(0);
        return;
    L6:
        int r5 = 5;
    L11:
        r4.type = r5;
        return;
    L7:
        r5 = 4;
        goto L11
    L8:
        r5 = 3;
        goto L11
    L9:
        r5 = 2;
        goto L11
    L10:
        r5 = 1;
        goto L11
    }

    public static boolean isSupport265Decode() {
        boolean r0 = YYCodecRankReflector.Instance().isSupportHW265Decode();
        boolean r1 = YYCodecRankReflector.Instance().isSupportSW265Decode();
        if (r0 == true) goto L7;
        if (r1 == true) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean isSupportH264HwDecode() {
        return YYCodecRankReflector.Instance().isSupportHW264Decode();
    }

    public static boolean isSupportH265HwDecode() {
        return YYCodecRankReflector.Instance().isSupportHW265Decode();
    }

    public static boolean isSupportHdrDecode() {
        return VideoDecodeFilter.isSupportHdrDecode();
    }

    protected void finalize() throws Throwable {
        super.finalize();
    }

    public long getCurrentPosition() {
        return this.mCurrentPosition.get();
    }

    public int getCurrentState() {
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        int r1 = r0.getCurrentState();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r1;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public long getCurrentVideoNetCodec() {
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        long r1 = r0.getCurrentVideoNetCodec();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r1;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public int getDashSwitchCount() {
        return this.mDashSwitchCount.get();
    }

    public long getDuration() {
        return this.mDuration.get();
    }

    public String getHDRDebugInfo() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.mMediaPlaySession == null) goto L12;
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L15
        r0.append("hdrDecode = ");     // Catch: Throwable -> L15
        if (isSupportHdrDecode() == false) goto L8;
        String r1 = "yes";
    L9:
        r0.append(r1);     // Catch: Throwable -> L15
        r0.append(", ");     // Catch: Throwable -> L15
        r0.append(this.mMediaPlaySession.getHDRDebugInfo());     // Catch: Throwable -> L15
        String r2 = r0.toString();     // Catch: Throwable -> L15
        TLog.error(this, "getHDRDebugInfo : " + r2);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return r2;
    L8:
        r1 = "no";
        goto L9
    L12:
        monitor-exit(this);     // Catch: Throwable -> L15
        return "null";
    }

    public int getPlayerUID() {
        return this.mPlayerUID;
    }

    public Object getPlayerView() {
        TLog.info(this, this.mPlayerUID + " VodPlay.getPlayerView :" + this.mPlayerView);
        return this.mPlayerView;
    }

    public String getPlayingUrl() {
        monitor-enter(this);
        String r0 = this.mCurUrl;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public int getVideoHeight() {
        return this.mVideoHeight.get();
    }

    public int getVideoWidth() {
        return this.mVideoWidth.get();
    }

    public boolean isH264HwDecodeEnabled() {
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        boolean r1 = r0.isH264HwDecodeEnabled();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r1;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L11:
        th = move-exception;
        throw th;
    }

    public boolean isH265HwDecodeEnabled() {
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        boolean r1 = r0.isH265HwDecodeEnabled();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r1;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L11:
        th = move-exception;
        throw th;
    }

    public boolean listenVideo(boolean r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.disableVideoDecode: flag " + r3 + " " + this.mMediaPlaySession);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.listenVideo(r3);
    }

    public void pause() {
        TLog.error(this, this.mPlayerUID + " VodPlay.pause ");
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.pause();
        return;
    }

    public void pausePlayWithAudio() {
        TLog.error(this, this.mPlayerUID + "VodPlay.pausePlayWithAudio enter.");
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.pausePlayWithAudio();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void pausePlayWithVideo() {
        TLog.error(this, this.mPlayerUID + "VodPlay.pausePlayWithVideo enter.");
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.pausePlayWithVideo();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void release() {
        TLog.error(this, this.mPlayerUID + " VodPlay.release ");
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L5;
        r0.release();
        this.mMediaPlaySession = null;
    L5:
        monitor-enter(this);
        Handler r1 = this.mHandler;     // Catch: Throwable -> L11
        if (r1 == null) goto L9;
        r1.removeCallbacksAndMessages(null);     // Catch: Throwable -> L11
        this.mHandler = null;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void resume() {
        TLog.error(this, this.mPlayerUID + " VodPlay.resume ");
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.resume();
        return;
    }

    public void resumePlayWithAudio() {
        TLog.error(this, this.mPlayerUID + "VodPlay.resumePlayWithAudio enter.");
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.resumePlayWithAudio();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void resumePlayWithVideo() {
        TLog.error(this, this.mPlayerUID + "VodPlay.resumePlayWithVideo enter.");
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.resumePlayWithVideo();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void screenShot(Executor r2, VodPlayerScreenShotCallback r3) {
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.screenShot(r2, r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void seekTo(long r4) {
        TLog.info(this, this.mPlayerUID + " VodPlay.seekTo :seekToTime " + r4);
        if (r4 <= this.mDuration.get()) goto L6;
        r4 = this.mDuration.get();
    L6:
        if (r4 >= 0) goto L8;
        r4 = 0;
    L8:
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L12;
        r0.seekTo(r4);
        return;
    }

    public void setAudioVolumeIndication(int r3, int r4, int r5, int r6) {
        TLog.error(this, this.mPlayerUID + "VodPlay.setAudioVolumeIndication:  interval " + r3 + " moreThanThd " + r4 + " lessThanThd " + r5 + " smooth " + r6);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setAudioVolumeIndication(r3, r4, r5, r6);
        return;
    }

    public void setAvAlignEnable(boolean r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setAvAlignEnable " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setAvAlignEnable(r3);
        return;
    }

    public void setAvSyncStrategy(int r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setAvSyncStrategy " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setAvSyncStrategy(r3);
        return;
    }

    public void setDashLiveMode(int r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setDashLiveMode " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setDashLiveMode(r3);
        return;
    }

    public void setDataSource(DataSource r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setDataSource  sdkVersion: " + getVersion() + " Url =" + r3.getUrl() + " UrlProtocol =" + r3.getUrlProtocol() + " SourceFormat =" + r3.getSourceFormat() + " Quality =" + r3.getQuality() + " LiveMode =" + r3.getLiveMode() + " CachePolicy =" + r3.getCachePolicy());
        if (r3.getUrlProtocol() != 1) goto L9;
        if (TextUtils.equals("full", "nocronet") == false) goto L7;
        TLog.error(this, "flavor not support quic BuildConfig.FLAVOR=full,nocronet_flavor_name =nocronet");
        r3.setUrlProtocol(0);
    L7:
        CronetInitializer.initial(this.mContext);
    L9:
        if (this.mMediaPlaySession == null) goto L12;
        this.mCurUrl = r3.getUrl();
        this.mMediaPlaySession.setDataSource(r3);
        return;
    }

    public void setDisplayMode(int r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setDisplayMode: displayMode " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setDisplayMode(r3);
        return;
    }

    public void setIsSpecialMp4WithAlpha(boolean r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setIsSpecialMp4WithAlpha: isSpecialMp4WithAlpha " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setIsSpecialMp4WithAlpha(r3);
        return;
    }

    public void setNumberOfLoops(int r3) {
        TLog.error(this, this.mPlayerUID + "VodPlay.setNumberOfLoops: numberOfLoops " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setNumberOfLoops(r3);
        return;
    }

    public void setOnPlayerAVExtraInfoListener(OnPlayerAVExtraInfoListener r2) {
        this.mOnPlayerAVExtraInfoListener = new WeakReference(r2);
    }

    public void setOnPlayerCachePositionUpdateListener(OnPlayerCachePositionUpdateListener r2) {
        this.mOnPlayerCachePositionUpdateListener = new WeakReference(r2);
    }

    public void setOnPlayerErrorListener(OnPlayerErrorListener r2) {
        this.mOnPlayerErrorListener = new WeakReference(r2);
    }

    public void setOnPlayerFirstVideoFrameShowListener(OnPlayerFirstVideoFrameShowListener r2) {
        this.mOnPlayerFirstVideoFrameShowListener = new WeakReference(r2);
    }

    public void setOnPlayerInfoListener(OnPlayerInfoListener r2) {
        this.mOnPlayerInfoListener = new WeakReference(r2);
    }

    public void setOnPlayerLoadingUpdateListener(OnPlayerLoadingUpdateListener r2) {
        this.mOnPlayerLoadingUpdateListener = new WeakReference(r2);
    }

    public void setOnPlayerNetRequestStatusListener(OnPlayerNetRequestStatusListener r2) {
        this.mOnPlayerNetRequestStatusListener = new WeakReference(r2);
    }

    public void setOnPlayerPlayCompletionListener(OnPlayerPlayCompletionListener r2) {
        this.mOnPlayerPlayCompletionListener = new WeakReference(r2);
    }

    public void setOnPlayerPlayPositionUpdateListener(OnPlayerPlayPositionUpdateListener r2) {
        this.mOnPlayerPlayPositionUpdateListener = new WeakReference(r2);
    }

    public void setOnPlayerQualityMonitorListener(OnPlayerQualityMonitorListener r2) {
        this.mOnPlayerQualityMonitorListener = new WeakReference(r2);
    }

    public void setOnPlayerStateUpdateListener(OnPlayerStateUpdateListener r2) {
        this.mOnPlayerStateUpdateListener = new WeakReference(r2);
    }

    public void setOnPlayerStatisticsListener(OnPlayerStatisticsListener r2) {
        this.mOnPlayerStatisListener = new WeakReference(r2);
    }

    public void setOnPlayerVideoPlayStatChangedListener(OnPlayerVideoPlayStatChangedListener r2) {
        this.mOnPlayerVideoPlayStatChangedListener = new WeakReference(r2);
    }

    public void setOrientateMode(int r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setOrientateMode: orientateMode " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setOrientationMode(r3);
        return;
    }

    public void setQuality(int r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setQuality " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setQuality(r3);
        return;
    }

    public void setRotateMode(int r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setRotateMode: rotateMode " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setRotateMode(r3);
        return;
    }

    public void setVideoExtrasInfoEnable(boolean r3) {
        TLog.error(this, this.mPlayerUID + "VodPlay.setVideoExtrasInfoEnable: enable " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setVideoExtrasInfoEnable(r3);
        return;
    }

    public void setVolume(int r3) {
        TLog.error(this, this.mPlayerUID + " VodPlay.setVolume: volume " + r3);
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L6;
        r0.setVolume(r3);
        return;
    }

    public int start() {
        TLog.error(this, this.mPlayerUID + " VodPlay.start [trace-vfvs] start");
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.start();
    }

    public void stop() {
        TLog.error(this, this.mPlayerUID + " VodPlay.stop ");
        MediaPlaySession r0 = this.mMediaPlaySession;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.mTotalSize.set(0);
        this.mCacheTime.set(0);
        this.mDuration.set(0);
        this.mCurrentPosition.set(0);
        this.mDashSwitchCount.set(0);
        this.mVideoWidth.set(0);
        this.mVideoHeight.set(0);
    }

    public void testHwDecodeSwitchToBufferMode() {
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.testHwDecodeSwitchToBufferMode();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void testHwDecodeSwitchToSwDecode() {
        monitor-enter(this);
        MediaPlaySession r0 = this.mMediaPlaySession;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.testHwDecodeSwitchToSwDecode();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void testPlayerThrowError() {
        stop();
        OnPlayerErrorListener r0 = this.mOnPlayerErrorListener.get();
        if (r0 == null) goto L6;
        r0.onPlayerError(this, this.mCurUrl, 5200, 0);
        return;
    }
}
