package com.yy.transvod.player.core;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import com.yy.transvod.player.DataSource;
import com.yy.transvod.player.PlayerOptions;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.common.AppStateHelper;
import com.yy.transvod.player.common.IYYThread;
import com.yy.transvod.player.common.MediaAllocator;
import com.yy.transvod.player.common.MsgObjWrap;
import com.yy.transvod.player.common.VodConst;
import com.yy.transvod.player.common.YYThread;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.MediaUtils;
import com.yy.transvod.player.mediafilter.AudioDecodeFilter;
import com.yy.transvod.player.mediafilter.AudioTrackFilter;
import com.yy.transvod.player.mediafilter.DummyOutputFilter;
import com.yy.transvod.player.mediafilter.MediaController;
import com.yy.transvod.player.mediafilter.MediaFilter;
import com.yy.transvod.player.mediafilter.OpenGLFilter;
import com.yy.transvod.player.mediafilter.VideoDecodeFilter;
import com.yy.transvod.player.opengles.IVideoRender;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class MediaPlaySession {
    private String enterFunc;
    private boolean isRenderExceptionModel;
    private String leaveFunc;
    private Context mAppContext;
    private AppStateHelper mAppStateHelper;
    private MediaFilter mAudioDecodeFilter;
    private MediaFilter mAudioInputFilter;
    private MediaFilter mAudioOutputFilter;
    private int mCachePolicy;
    private AtomicInteger mCurrentState;
    private int mDashLiveMode;
    private boolean mDumpFile;
    private FileChannel mFileChannel;
    private long mFirstPTS;
    private boolean mHasAudio;
    private boolean mHasVideo;
    private AppStateHelper.IAppStateChangedListener mIAppStateChangedListener;
    private boolean mIsCurrentPlayTask;
    private boolean mIsLive;
    private boolean mIsLogFirstVideoPacket;
    private final Object mLock;
    private boolean mLsListenVideoMode;
    private MediaController mMediaController;
    private MediaPlaySessionCallback mMediaPlaySessionCallback;
    private String mMediaSource;
    private WeakReference<OnMediaSessionMessageListener> mOnMediaSessionMessageListener;
    private int mPlayTaskID;
    private PlayerOptions mPlayerOptions;
    private final int mPlayerUID;
    private int mQuality;
    private QualityMonitor mQualityMonitor;
    private Handler mReleaseHandler;
    private int mSourceFormat;
    private long mTargetSeekTime;
    private YYThread mThread;
    private final IYYThread.Callback mThreadCallback;
    private TransVodManager mTransVodManager;
    private TransVodProxy mTransVodProxy;
    private int mUrlProtocol;
    private long mVideoBitrateStaticsTimeStart;
    private long mVideoDataCnt;
    private MediaFilter mVideoDecodeFilter;
    private MediaFilter mVideoInputFilter;
    private MediaFilter mVideoOutputFilter;
    private final TransVodProxy.ITransVodListener mVodHandler;
    private IVodMessageHandler mVodMessageHandler;
    private final String tag;
    private long totalVideoBitrateInTime;

    public interface MediaPlaySessionCallback {
        void onVideoFrameDataInfo(long r1, int r3);
    }

    public interface OnMediaSessionMessageListener {
        void onMediaSessionMessage(Message r1);
    }

    public MediaPlaySession(PlayerOptions r8) {
        this.tag = MediaPlaySession.class.getSimpleName();
        int r0 = hashCode();
        this.mPlayerUID = r0;
        this.enterFunc = r0 + " enter.";
        this.leaveFunc = r0 + " leave.";
        this.mLock = new Object();
        this.mAppContext = null;
        this.mPlayerOptions = null;
        this.mVideoInputFilter = null;
        this.mAudioInputFilter = null;
        this.mVideoOutputFilter = null;
        this.mAudioOutputFilter = null;
        this.mVideoDecodeFilter = null;
        this.mAudioDecodeFilter = null;
        this.mMediaController = null;
        this.mQualityMonitor = null;
        this.mMediaSource = null;
        this.mUrlProtocol = 0;
        this.mSourceFormat = 1;
        this.mCachePolicy = 1;
        this.mIsLive = false;
        this.mReleaseHandler = null;
        this.mTransVodProxy = null;
        this.mTransVodManager = null;
        this.mAppStateHelper = null;
        this.mThread = new YYThread(String.valueOf(r0));
        this.mCurrentState = new AtomicInteger(2);
        this.mPlayTaskID = 0;
        this.mTargetSeekTime = 0;
        this.mIsCurrentPlayTask = true;
        this.mHasAudio = false;
        this.mHasVideo = false;
        this.isRenderExceptionModel = false;
        this.mFirstPTS = 0;
        this.mDumpFile = true;
        this.mIsLogFirstVideoPacket = false;
        this.mOnMediaSessionMessageListener = new WeakReference(null);
        this.mVodMessageHandler = new AnonymousClass1(this);
        this.mVideoBitrateStaticsTimeStart = 0;
        this.totalVideoBitrateInTime = 0;
        this.mVideoDataCnt = 0;
        this.mLsListenVideoMode = false;
        this.mVodHandler = new AnonymousClass2(this);
        IYYThread.Callback r2 = new AnonymousClass3(this);
        this.mThreadCallback = r2;
        this.mIAppStateChangedListener = new AnonymousClass5(this);
        this.mPlayTaskID = r0;
        this.mPlayerOptions = r8;
        if (Build.MODEL.equals("GT-N7100") == false) goto L5;
        this.isRenderExceptionModel = true;
        this.mPlayerOptions.registerCustomOpenGLRender(null);
    L5:
        this.mThread.setCallback(r2);
    }

    static /* synthetic */ WeakReference access$000(MediaPlaySession r0) {
        return r0.mOnMediaSessionMessageListener;
    }

    static /* synthetic */ MediaFilter access$100(MediaPlaySession r0) {
        return r0.mVideoOutputFilter;
    }

    static /* synthetic */ MediaPlaySessionCallback access$1000(MediaPlaySession r0) {
        return r0.mMediaPlaySessionCallback;
    }

    static /* synthetic */ MediaFilter access$102(MediaPlaySession r0, MediaFilter r1) {
        r0.mVideoOutputFilter = r1;
        return r1;
    }

    static /* synthetic */ long access$1100(MediaPlaySession r2) {
        return r2.totalVideoBitrateInTime;
    }

    static /* synthetic */ long access$1102(MediaPlaySession r0, long r1) {
        r0.totalVideoBitrateInTime = r1;
        return r1;
    }

    static /* synthetic */ long access$1200(MediaPlaySession r2) {
        return r2.mVideoDataCnt;
    }

    static /* synthetic */ long access$1202(MediaPlaySession r0, long r1) {
        r0.mVideoDataCnt = r1;
        return r1;
    }

    static /* synthetic */ long access$1204(MediaPlaySession r4) {
        long r0 = r4.mVideoDataCnt + 1;
        r4.mVideoDataCnt = r0;
        return r0;
    }

    static /* synthetic */ long access$1300(MediaPlaySession r2) {
        return r2.mVideoBitrateStaticsTimeStart;
    }

    static /* synthetic */ long access$1302(MediaPlaySession r0, long r1) {
        r0.mVideoBitrateStaticsTimeStart = r1;
        return r1;
    }

    static /* synthetic */ int access$1400(MediaPlaySession r0) {
        return r0.mPlayerUID;
    }

    static /* synthetic */ PlayerOptions access$1500(MediaPlaySession r0) {
        return r0.mPlayerOptions;
    }

    static /* synthetic */ long access$1600(MediaPlaySession r2) {
        return r2.mTargetSeekTime;
    }

    static /* synthetic */ boolean access$1700(MediaPlaySession r0) {
        return r0.mHasVideo;
    }

    static /* synthetic */ boolean access$1702(MediaPlaySession r0, boolean r1) {
        r0.mHasVideo = r1;
        return r1;
    }

    static /* synthetic */ MediaFilter access$1800(MediaPlaySession r0) {
        return r0.mAudioDecodeFilter;
    }

    static /* synthetic */ MediaFilter access$1802(MediaPlaySession r0, MediaFilter r1) {
        r0.mAudioDecodeFilter = r1;
        return r1;
    }

    static /* synthetic */ MediaFilter access$1900(MediaPlaySession r0) {
        return r0.mAudioInputFilter;
    }

    static /* synthetic */ MediaFilter access$1902(MediaPlaySession r0, MediaFilter r1) {
        r0.mAudioInputFilter = r1;
        return r1;
    }

    static /* synthetic */ QualityMonitor access$200(MediaPlaySession r0) {
        return r0.mQualityMonitor;
    }

    static /* synthetic */ boolean access$2002(MediaPlaySession r0, boolean r1) {
        r0.mHasAudio = r1;
        return r1;
    }

    static /* synthetic */ int access$2100(MediaPlaySession r0) {
        return r0.mPlayTaskID;
    }

    static /* synthetic */ MediaController access$2200(MediaPlaySession r0) {
        return r0.mMediaController;
    }

    static /* synthetic */ MediaController access$2202(MediaPlaySession r0, MediaController r1) {
        r0.mMediaController = r1;
        return r1;
    }

    static /* synthetic */ void access$2300(MediaPlaySession r0, int r1, float r2) {
        r0.updateRTypeAndDARatio(r1, r2);
    }

    static /* synthetic */ String access$2400(MediaPlaySession r0) {
        return r0.enterFunc;
    }

    static /* synthetic */ TransVodManager access$2500(MediaPlaySession r0) {
        return r0.mTransVodManager;
    }

    static /* synthetic */ TransVodManager access$2502(MediaPlaySession r0, TransVodManager r1) {
        r0.mTransVodManager = r1;
        return r1;
    }

    static /* synthetic */ Context access$2600(MediaPlaySession r0) {
        return r0.mAppContext;
    }

    static /* synthetic */ Context access$2602(MediaPlaySession r0, Context r1) {
        r0.mAppContext = r1;
        return r1;
    }

    static /* synthetic */ TransVodProxy access$2700(MediaPlaySession r0) {
        return r0.mTransVodProxy;
    }

    static /* synthetic */ TransVodProxy access$2702(MediaPlaySession r0, TransVodProxy r1) {
        r0.mTransVodProxy = r1;
        return r1;
    }

    static /* synthetic */ TransVodProxy.ITransVodListener access$2800(MediaPlaySession r0) {
        return r0.mVodHandler;
    }

    static /* synthetic */ IVodMessageHandler access$2900(MediaPlaySession r0) {
        return r0.mVodMessageHandler;
    }

    static /* synthetic */ String access$300(MediaPlaySession r0) {
        return r0.tag;
    }

    static /* synthetic */ AppStateHelper access$3000(MediaPlaySession r0) {
        return r0.mAppStateHelper;
    }

    static /* synthetic */ AppStateHelper access$3002(MediaPlaySession r0, AppStateHelper r1) {
        r0.mAppStateHelper = r1;
        return r1;
    }

    static /* synthetic */ AppStateHelper.IAppStateChangedListener access$3100(MediaPlaySession r0) {
        return r0.mIAppStateChangedListener;
    }

    static /* synthetic */ MediaFilter access$3200(MediaPlaySession r0) {
        return r0.mAudioOutputFilter;
    }

    static /* synthetic */ MediaFilter access$3202(MediaPlaySession r0, MediaFilter r1) {
        r0.mAudioOutputFilter = r1;
        return r1;
    }

    static /* synthetic */ String access$3300(MediaPlaySession r0) {
        return r0.leaveFunc;
    }

    static /* synthetic */ void access$3400(MediaPlaySession r0, int r1, long r2) {
        r0.internalPlay(r1, r2);
    }

    static /* synthetic */ void access$3500(MediaPlaySession r0) {
        r0.internalStop();
    }

    static /* synthetic */ void access$3600(MediaPlaySession r0) {
        r0.internalRelease();
    }

    static /* synthetic */ void access$3700(MediaPlaySession r0, int r1, int r2, int r3) {
        r0.internalSetCacheTime(r1, r2, r3);
    }

    static /* synthetic */ void access$3800(MediaPlaySession r0, int r1) {
        r0.internalSeekTo(r1);
    }

    static /* synthetic */ void access$3900(MediaPlaySession r0) {
        r0.internalClearRender();
    }

    static /* synthetic */ MediaFilter access$400(MediaPlaySession r0) {
        return r0.mVideoDecodeFilter;
    }

    static /* synthetic */ void access$4000(MediaPlaySession r0) {
        r0.internalClearVideoOutput();
    }

    static /* synthetic */ MediaFilter access$402(MediaPlaySession r0, MediaFilter r1) {
        r0.mVideoDecodeFilter = r1;
        return r1;
    }

    static /* synthetic */ void access$4100(MediaPlaySession r0, int r1) {
        r0.internalAudioVolume(r1);
    }

    static /* synthetic */ void access$4200(MediaPlaySession r0, int r1) {
        r0.internalSetNumberOfLoops(r1);
    }

    static /* synthetic */ void access$4300(MediaPlaySession r0, int r1) {
        r0.innerSetQuality(r1);
    }

    static /* synthetic */ void access$4400(MediaPlaySession r0, int r1) {
        r0.innerSetDashLiveMode(r1);
    }

    static /* synthetic */ void access$4500(MediaPlaySession r0) {
        r0.internalPauseAudio();
    }

    static /* synthetic */ void access$4600(MediaPlaySession r0) {
        r0.internalResumeAudio();
    }

    static /* synthetic */ void access$4700(MediaPlaySession r0) {
        r0.internalPauseVideo();
    }

    static /* synthetic */ void access$4800(MediaPlaySession r0) {
        r0.internalResumeVideo();
    }

    static /* synthetic */ void access$4900(MediaPlaySession r0, Executor r1, Object r2) {
        r0.internalScreenShot(r1, r2);
    }

    static /* synthetic */ boolean access$500(MediaPlaySession r0) {
        return r0.mIsCurrentPlayTask;
    }

    static /* synthetic */ YYThread access$5000(MediaPlaySession r0) {
        return r0.mThread;
    }

    static /* synthetic */ boolean access$502(MediaPlaySession r0, boolean r1) {
        r0.mIsCurrentPlayTask = r1;
        return r1;
    }

    static /* synthetic */ Object access$5100(MediaPlaySession r0) {
        return r0.mLock;
    }

    static /* synthetic */ Handler access$5200(MediaPlaySession r0) {
        return r0.mReleaseHandler;
    }

    static /* synthetic */ boolean access$5300(MediaPlaySession r0) {
        return r0.mLsListenVideoMode;
    }

    static /* synthetic */ AtomicInteger access$600(MediaPlaySession r0) {
        return r0.mCurrentState;
    }

    static /* synthetic */ MediaSample access$700(MediaPlaySession r0, AVframe r1, int r2, boolean r3) {
        return r0.getMediaSample(r1, r2, r3);
    }

    static /* synthetic */ boolean access$800(MediaPlaySession r0) {
        return r0.mIsLogFirstVideoPacket;
    }

    static /* synthetic */ boolean access$802(MediaPlaySession r0, boolean r1) {
        r0.mIsLogFirstVideoPacket = r1;
        return r1;
    }

    static /* synthetic */ MediaFilter access$900(MediaPlaySession r0) {
        return r0.mVideoInputFilter;
    }

    static /* synthetic */ MediaFilter access$902(MediaPlaySession r0, MediaFilter r1) {
        r0.mVideoInputFilter = r1;
        return r1;
    }

    private void dumpVideoDataToH264(AVframe r7) {
    L18:
        e = move-exception;
        TLog.error(this.tag, "dumpVideoDataToH264 err = " + e.toString());
        return;
    L3:
        if (this.mFileChannel != null) goto L8;
        File r0 = new File("/data/user/0/com.ycloud.squareplayer/cache/test.h264");     // Catch: Exception -> L18
        r0.delete();     // Catch: Exception -> L18
        if (r0.exists() == true) goto L7;
        r0.createNewFile();     // Catch: Exception -> L18
    L7:
        this.mFileChannel = new FileOutputStream(r0, false).getChannel();     // Catch: Exception -> L18
        this.mFirstPTS = r7.pts;     // Catch: Exception -> L18
        TLog.error(this.tag, "dumpVideoDataToH264 start");     // Catch: Exception -> L18
    L8:
        int r1 = r7.data.mark().limit();     // Catch: Exception -> L18
        if (r7.bKeyFrame == false) goto L12;
        ByteBuffer r2 = MediaUtils.h264GetSps(ByteBuffer.wrap(r7.extraData));     // Catch: Exception -> L18
        ByteBuffer r3 = MediaUtils.h264GetPps(ByteBuffer.wrap(r7.extraData));     // Catch: Exception -> L18
        this.mFileChannel.write(r2);     // Catch: Exception -> L18
        this.mFileChannel.write(r3);     // Catch: Exception -> L18
    L12:
        if (r7.data.remaining() <= 0) goto L14;
        int r4 = r7.data.getInt();     // Catch: Exception -> L18
        ByteBuffer r5 = r7.data;     // Catch: Exception -> L18
        r5.limit(r5.position() + r4);     // Catch: Exception -> L18
        this.mFileChannel.write(ByteBuffer.wrap(MediaUtils.NALU_START_CODE));     // Catch: Exception -> L18
        this.mFileChannel.write(r7.data);     // Catch: Exception -> L18
        r7.data.limit(r1);     // Catch: Exception -> L18
        goto L12
    L14:
        r7.data.reset().limit(r1);     // Catch: Exception -> L18
        if ((r7.pts - this.mFirstPTS) <= 10000) goto L25;
        this.mFileChannel.close();     // Catch: Exception -> L18
        this.mDumpFile = false;     // Catch: Exception -> L18
        TLog.error(this.tag, "dumpVideoDataToH264 stop");     // Catch: Exception -> L18
        return;
    }

    private void dumpVideoDataToH265(AVframe r7) {
    L15:
        e = move-exception;
        TLog.error(this.tag, "dumpVideoDataToH265 err = " + e.toString());
        return;
    L3:
        if (this.mFileChannel != null) goto L8;
        File r0 = new File("/data/user/0/com.ycloud.squareplayer/cache/test.h265");     // Catch: Exception -> L15
        r0.delete();     // Catch: Exception -> L15
        if (r0.exists() == true) goto L7;
        r0.createNewFile();     // Catch: Exception -> L15
    L7:
        this.mFileChannel = new FileOutputStream(r0, false).getChannel();     // Catch: Exception -> L15
        this.mFirstPTS = r7.pts;     // Catch: Exception -> L15
        TLog.error(this.tag, "dumpVideoDataToH265 start");     // Catch: Exception -> L15
    L8:
        int r1 = r7.data.mark().limit();     // Catch: Exception -> L15
        if (r7.bKeyFrame == false) goto L11;
        r7.data.getInt();     // Catch: Exception -> L15
    L11:
        this.mFileChannel.write(r7.data);     // Catch: Exception -> L15
        r7.data.reset().limit(r1);     // Catch: Exception -> L15
        if ((r7.pts - this.mFirstPTS) <= 10000) goto L20;
        this.mFileChannel.close();     // Catch: Exception -> L15
        this.mDumpFile = false;     // Catch: Exception -> L15
        TLog.error(this.tag, "dumpVideoDataToH265 stop");     // Catch: Exception -> L15
        return;
    }

    private MediaSample getMediaSample(AVframe r5, int r6, boolean r7) {
        MediaSample r8 = MediaAllocator.getInstance().alloc(null, r5.data);
        if (this.mPlayerOptions.videoSeekMode != 1) goto L5;
        boolean r0 = true;
    L6:
        r8.isSeekAccurteFlag = r0;
        r8.avFrame = r5;
        r8.keyFrame = r5.bKeyFrame;
        r8.recvStamp = r5.recvStamp;
        r8.capStamp = r5.capStamp;
        r8.isAudio = r7;
        r8.decodeInBitrate = r5.data.remaining();
        int r9 = r5.netCodec;
        if (r9 != 22) goto L9;
    L18:
        MediaInfo r10 = r8.info;
        int r1 = 5;
    L19:
        r10.type = r1;
    L20:
        TransVodStatistic.plant(r8, 1, r5.idx);
        TransVodStatistic.plant(r8, 2, r5.dts);
        TransVodStatistic.plant(r8, 3, r5.pts);
        TransVodStatistic.plant(r8, 4);
        return r8;
    L9:
        if (r9 == 53) goto L18;
        if (r9 != 2000) goto L13;
        r10 = r8.info;
        r1 = 10;
        goto L19
    L13:
        if (r9 == 2002) goto L16;
        switch(r9) {
            case 35: goto L18;
            case 36: goto L18;
            case 37: goto L18;
            case 38: goto L18;
            case 39: goto L18;
            case 40: goto L18;
            case 41: goto L18;
            case 42: goto L18;
            case 43: goto L18;
            case 44: goto L18;
            case 45: goto L18;
            case 46: goto L18;
            default: goto L20;
        };
    L16:
        r10 = r8.info;
        r1 = 11;
        goto L19
    L5:
        r0 = false;
        goto L6
    }

    private void innerSetDashLiveMode(int r2) {
        TransVodProxy r0 = this.mTransVodProxy;
        if (r0 == null) goto L6;
        r0.setDashLiveMode(r2);
        return;
    }

    private void innerSetQuality(int r2) {
        TransVodProxy r0 = this.mTransVodProxy;
        if (r0 == null) goto L6;
        r0.setQuality(r2);
        return;
    }

    private void internalAudioVolume(int r2) {
        MediaFilter r0 = this.mAudioOutputFilter;
        if (r0 == null) goto L6;
        r0.setVolume(r2);
        return;
    }

    private void internalClearRender() {
        TLog.info(this, String.format(Locale.getDefault(), "%d internalClearRender enter.", new Object[]{Integer.valueOf(this.mPlayerUID)}));
        MediaFilter r0 = this.mVideoOutputFilter;
        if (r0 == null) goto L5;
        r0.processClear();
    L5:
        TLog.info(this, String.format(Locale.getDefault(), "%d internalClearRender leave.", new Object[]{Integer.valueOf(this.mPlayerUID)}));
    }

    private void internalClearVideoOutput() {
    }

    private void internalPauseAudio() {
        MediaFilter r0 = this.mAudioOutputFilter;
        if (r0 == null) goto L6;
        ((AudioTrackFilter) r0).pause(this.mPlayTaskID);
        return;
    }

    private void internalPauseVideo() {
        MediaFilter r0 = this.mVideoOutputFilter;
        if (r0 == null) goto L6;
        ((OpenGLFilter) r0).pause(this.mPlayTaskID);
        return;
    }

    private void internalPlay(int r16, long r17) {
        TLog.info(this, "MediaPlaySession internalPlay" + this.enterFunc);
        Object r2 = this.mLock;
        monitor-enter(r2);
    L29:
        th = move-exception;
        throw th;
    L5:
        if (this.mVideoDecodeFilter != null) goto L18;
        VideoDecodeFilter r0 = new VideoDecodeFilter(this.mQualityMonitor);     // Catch: Throwable -> L29
        if (this.mPlayerOptions.videoCodec != 1) goto L9;
        r0.h264HwDecodeFirst(true);     // Catch: Throwable -> L29
        r0.h265SwDecodeFirst(false);     // Catch: Throwable -> L29
    L10:
        MediaFilter r5 = this.mVideoOutputFilter;     // Catch: Throwable -> L29
        if ((r5 instanceof OpenGLFilter) == false) goto L15;
        IVideoRender r6 = ((OpenGLFilter) r5).getVideoRender();     // Catch: Throwable -> L29
        boolean r7 = this.mPlayerOptions.forceUse601ColorStandard;     // Catch: Throwable -> L29
    L13:
        r0.setOpenGLRender(r6, r7);     // Catch: Throwable -> L29
    L17:
        r0.setRenderExceptionModel(this.isRenderExceptionModel);     // Catch: Throwable -> L29
        this.mVideoDecodeFilter = r0;     // Catch: Throwable -> L29
        goto L18
    L15:
        if ((r5 instanceof DummyOutputFilter) == false) goto L17;
        r6 = ((DummyOutputFilter) r5).getRender();     // Catch: Throwable -> L29
        r7 = this.mPlayerOptions.forceUse601ColorStandard;     // Catch: Throwable -> L29
        goto L13
    L9:
        r0.h264HwDecodeFirst(false);     // Catch: Throwable -> L29
        r0.h265SwDecodeFirst(true);     // Catch: Throwable -> L29
    L18:
        this.mVideoDecodeFilter.setMediaSource(this.mMediaSource);     // Catch: Throwable -> L29
        this.mVideoDecodeFilter.setMessageHandler(this.mVodMessageHandler);     // Catch: Throwable -> L29
        if (this.mAudioDecodeFilter != null) goto L25;
        AudioDecodeFilter r1 = new AudioDecodeFilter(this.mQualityMonitor);     // Catch: Throwable -> L29
        this.mAudioDecodeFilter = r1;     // Catch: Throwable -> L29
        if (this.mPlayerOptions.audioCodec != 1) goto L23;
        boolean r8 = true;
    L24:
        r1.useHwDecoder(r8);     // Catch: Throwable -> L29
        goto L25
    L23:
        r8 = false;
    L25:
        this.mAudioDecodeFilter.setMediaSource(this.mMediaSource);     // Catch: Throwable -> L29
        this.mAudioDecodeFilter.setMessageHandler(this.mVodMessageHandler);     // Catch: Throwable -> L29
        this.mAudioDecodeFilter.setFilterEnable(false);     // Catch: Throwable -> L29
        this.mMediaController.init(this.mThread.getHandler(), this.mTransVodProxy, this.mAppContext);     // Catch: Throwable -> L29
        this.mMediaController.addFilter(0, this.mVideoInputFilter).addFilter(0, this.mVideoDecodeFilter).addFilter(0, this.mVideoOutputFilter);     // Catch: Throwable -> L29
        this.mMediaController.addFilter(1, this.mAudioInputFilter).addFilter(1, this.mAudioDecodeFilter).addFilter(1, this.mAudioOutputFilter);     // Catch: Throwable -> L29
        this.mMediaController.connect();     // Catch: Throwable -> L29
        this.mMediaController.setup();     // Catch: Throwable -> L29
        this.mTransVodProxy.play(this.mMediaSource, this.mUrlProtocol, this.mSourceFormat, this.mCachePolicy, r16, this.mIsLive, r17, this.mQuality);     // Catch: Throwable -> L29
        this.mHasAudio = false;     // Catch: Throwable -> L29
        this.mHasVideo = false;     // Catch: Throwable -> L29
        this.mQualityMonitor.start(r16);     // Catch: Throwable -> L29
        monitor-exit(r2);     // Catch: Throwable -> L29
        TLog.info(this, "MediaPlaySession internalPlay" + this.leaveFunc);
    }

    private void internalRelease() {
        TransVodManager r0 = this.mTransVodManager;
        if (r0 == null) goto L5;
        r0.stopForRelease();
    L6:
        b r1 = new b("release", "\u200bcom.yy.transvod.player.core.MediaPlaySession", "com.yy.transvod.player.core.MediaPlaySession#internalRelease");
        r1.setPriority(YYThread.matchPriority(-2));
        f.h(r1, "\u200bcom.yy.transvod.player.core.MediaPlaySession").start();
        Handler r2 = new Handler(r1.getLooper());
        this.mReleaseHandler = r2;
        r2.post(new AnonymousClass4(this));
        return;
    L5:
        TLog.info(this.tag, "mTransVodProxy is invalid, no need to release.");
        goto L6
    }

    private void internalResumeAudio() {
        MediaFilter r0 = this.mAudioOutputFilter;
        if (r0 == null) goto L6;
        ((AudioTrackFilter) r0).resume(this.mPlayTaskID);
        return;
    }

    private void internalResumeVideo() {
        MediaFilter r0 = this.mVideoOutputFilter;
        if (r0 == null) goto L6;
        ((OpenGLFilter) r0).resume(this.mPlayTaskID);
        return;
    }

    private void internalScreenShot(Executor r2, Object r3) {
        MediaFilter r0 = this.mVideoOutputFilter;
        if (r0 == null) goto L6;
        ((OpenGLFilter) r0).readPixels(r2, r3);
        return;
    }

    private void internalSeekTo(int r7) {
        TLog.info(this, String.format(Locale.getDefault(), "%d internalSeekTo(%d) enter.", new Object[]{Integer.valueOf(this.mPlayerUID), Integer.valueOf(r7)}));
        this.mTargetSeekTime = r7;
        TransVodProxy r0 = this.mTransVodProxy;
        if (r0 == null) goto L5;
        r0.seekTo(r7);
    L5:
        TLog.info(this, String.format(Locale.getDefault(), "%d internalSeekTo(%d) leave.", new Object[]{Integer.valueOf(this.mPlayerUID), Integer.valueOf(r7)}));
    }

    private void internalSetCacheTime(int r16, int r17, int r18) {
        TLog.info(this, String.format(Locale.getDefault(), "%d internalSetCacheTime(%d, %d) enter.", new Object[]{Integer.valueOf(this.mPlayerUID), Integer.valueOf(r16), Integer.valueOf(r17)}));
        TransVodProxy r8 = this.mTransVodProxy;
        if (r8 == null) goto L6;
        r8.setCacheTime(r16, r17, r18);
    L6:
        TLog.info(this, String.format(Locale.getDefault(), "%d internalSetCacheTime(%d, %d) leave.", new Object[]{Integer.valueOf(this.mPlayerUID), Integer.valueOf(r16), Integer.valueOf(r17)}));
    }

    private void internalSetNumberOfLoops(int r7) {
        TLog.info(this, String.format(Locale.getDefault(), "%d internalSetNumberOfLoops(%d) enter.", new Object[]{Integer.valueOf(this.mPlayerUID), Integer.valueOf(r7)}));
        TransVodProxy r0 = this.mTransVodProxy;
        if (r0 == null) goto L5;
        r0.setNumberOfLoops(r7);
    L5:
        TLog.info(this, String.format(Locale.getDefault(), "%d internalSetNumberOfLoops(%d) leave.", new Object[]{Integer.valueOf(this.mPlayerUID), Integer.valueOf(r7)}));
    }

    private void internalStop() {
        TLog.info(this, "MediaPlaySession internalStop " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        TransVodProxy r1 = this.mTransVodProxy;     // Catch: Throwable -> L11
        if (r1 == null) goto L7;
        r1.stop(false);     // Catch: Throwable -> L11
    L7:
        this.mMediaController.disconnect();     // Catch: Throwable -> L11
        this.mMediaController.stop();     // Catch: Throwable -> L11
        this.mMediaController.clear();     // Catch: Throwable -> L11
        this.mQualityMonitor.stop();     // Catch: Throwable -> L11
        this.mIsLogFirstVideoPacket = false;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        TLog.info(this, "MediaPlaySession internalStop " + this.leaveFunc);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private void updateRTypeAndDARatio(int r3, float r4) {
        if (r3 != 90) goto L5;
    L20:
        int r5 = 3;
    L21:
        MediaFilter r0 = this.mVideoOutputFilter;
        if ((r0 instanceof OpenGLFilter) == false) goto L25;
        ((OpenGLFilter) r0).setVideoRTypeAndDARatio(r5, r4);
        return;
    L25:
        return;
    L5:
        if (r3 == (-270)) goto L20;
        if (r3 != 180) goto L10;
    L19:
        r5 = 2;
        goto L21
    L10:
        if (r3 == (-180)) goto L19;
        if (r3 != (-90)) goto L15;
    L18:
        r5 = 1;
        goto L21
    L15:
        if (r3 == 270) goto L18;
        r5 = 0;
        goto L21
    }

    public void clearRender() {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mThread.removeMessages(1008);     // Catch: Throwable -> L7
        this.mThread.sendEmptyMessage(1008);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    protected void finalize() throws Throwable {
        super.finalize();
    }

    public int getCurrentState() {
        return this.mCurrentState.get();
    }

    public long getCurrentVideoNetCodec() {
        MediaFilter r0 = this.mVideoDecodeFilter;
        if (r0 != null) goto L5;
        return 0;
    L5:
        if ((r0 instanceof VideoDecodeFilter) == true) goto L7;
        return 0;
    L7:
        return ((VideoDecodeFilter) r0).getCurrentVideoNetCodec();
    }

    public String getHDRDebugInfo() {
        MediaFilter r0 = this.mVideoDecodeFilter;
        if (r0 != null) goto L5;
        return "null";
    L5:
        if ((r0 instanceof VideoDecodeFilter) == true) goto L7;
        return "null";
    L7:
        return ((VideoDecodeFilter) r0).getHDRDebugInfo();
    }

    public final int getUid() {
        return this.mPlayerUID;
    }

    public boolean isH264HwDecodeEnabled() {
        MediaFilter r0 = this.mVideoDecodeFilter;
        if (r0 != null) goto L5;
        return false;
    L5:
        if ((r0 instanceof VideoDecodeFilter) == true) goto L7;
        return false;
    L7:
        return ((VideoDecodeFilter) r0).getH264HwDecodeFirst();
    }

    public boolean isH265HwDecodeEnabled() {
        MediaFilter r0 = this.mVideoDecodeFilter;
        if (r0 != null) goto L5;
        return false;
    L5:
        if ((r0 instanceof VideoDecodeFilter) == true) goto L7;
        return false;
    L7:
        return !((VideoDecodeFilter) r0).getH265SwDecodeFirst();
    }

    public boolean listenVideo(boolean r2) {
        MediaFilter r0 = this.mVideoDecodeFilter;
        if (r0 != null) goto L6;
        return false;
    L6:
        this.mLsListenVideoMode = r2;
        return r0.disableVideoDecode(r2);
    }

    public void onFirstFramePresented() {
        MediaFilter r0 = this.mAudioDecodeFilter;
        if (r0 == null) goto L6;
        r0.setFilterEnable(true);
        return;
    }

    public void pause() {
        TLog.info(this, "MediaPlaySession pause " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        int r1 = this.mCurrentState.get();     // Catch: Throwable -> L11
        if (r1 != 4) goto L7;
        this.mCurrentState.set(5);     // Catch: Throwable -> L11
        this.mThread.pause();     // Catch: Throwable -> L11
        TLog.info(this, this.mPlayerUID + "paused source = " + this.mMediaSource);     // Catch: Throwable -> L11
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        TLog.info(this, "MediaPlaySession pause " + this.leaveFunc);
        return;
    L7:
        TLog.error(this, this.mPlayerUID + "state=" + r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public void pausePlayWithAudio() {
        TLog.info(this, "MediaPlaySession pausePlayWithAudio " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mCurrentState.get();     // Catch: Throwable -> L8
        this.mThread.removeMessages(1015);     // Catch: Throwable -> L8
        this.mThread.sendEmptyMessage(1015);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        TLog.info(this, "MediaPlaySession pausePlayWithAudio " + this.leaveFunc);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void pausePlayWithVideo() {
        TLog.info(this, "MediaPlaySession pausePlayWithVideo " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mCurrentState.get();     // Catch: Throwable -> L8
        this.mThread.removeMessages(1017);     // Catch: Throwable -> L8
        this.mThread.sendEmptyMessage(1017);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        TLog.info(this, "MediaPlaySession pausePlayWithVideo " + this.leaveFunc);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void release() {
        TLog.info(this, "MediaPlaySession release " + this.enterFunc);
        if (this.mCurrentState.get() == 1) goto L5;
        this.mCurrentState.set(1);
        this.mThread.removeMessages(1002);
        this.mThread.sendEmptyMessage(1002);
    L5:
        this.mCurrentState.set(7);
        this.mThread.removeMessages(1010);
        this.mThread.sendEmptyMessage(1010);
        TLog.info(this, "MediaPlaySession release " + this.leaveFunc);
    }

    public void resetSeekTime() {
        TLog.info(this, "MediaPlaySession reset seek time");
        this.mTargetSeekTime = 0;
    }

    public void resume() {
        TLog.info(this, "MediaPlaySession resume " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        int r1 = this.mCurrentState.get();     // Catch: Throwable -> L11
        if (r1 != 5) goto L7;
        this.mThread.resume();     // Catch: Throwable -> L11
        this.mCurrentState.set(4);     // Catch: Throwable -> L11
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L11
        TLog.info(this, "MediaPlaySession resume " + this.leaveFunc);
        return;
    L7:
        TLog.error(this, this.mPlayerUID + "state=" + r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public void resumePlayWithAudio() {
        TLog.info(this, "MediaPlaySession resumePlayWithAudio " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mCurrentState.get();     // Catch: Throwable -> L8
        this.mThread.removeMessages(1016);     // Catch: Throwable -> L8
        this.mThread.sendEmptyMessage(1016);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        TLog.info(this, "MediaPlaySession resumePlayWithAudio " + this.leaveFunc);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void resumePlayWithVideo() {
        TLog.info(this, "MediaPlaySession resumePlayWithVideo " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mCurrentState.get();     // Catch: Throwable -> L8
        this.mThread.removeMessages(1018);     // Catch: Throwable -> L8
        this.mThread.sendEmptyMessage(1018);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        TLog.info(this, "MediaPlaySession resumePlayWithVideo " + this.leaveFunc);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void screenShot(Executor r4, Object r5) {
        TLog.info(this, "MediaPlaySession screenShot " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        MsgObjWrap r1 = new MsgObjWrap(r4, r5);     // Catch: Throwable -> L8
        this.mThread.removeMessages(2205);     // Catch: Throwable -> L8
        this.mThread.sendMessage(Message.obtain(null, 2205, r1));     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        TLog.info(this, "MediaPlaySession screenShot " + this.leaveFunc);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void seekTo(long r5) {
        TLog.info(this, "MediaPlaySession seekTo " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mCurrentState.get();     // Catch: Throwable -> L8
        this.mTargetSeekTime = r5;     // Catch: Throwable -> L8
        this.mThread.removeMessages(1005);     // Catch: Throwable -> L8
        this.mThread.sendMessage(Message.obtain(null, 1005, (int) r5, 0));     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        TLog.info(this, "MediaPlaySession seekTo " + this.leaveFunc);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void setAudioVolumeIndication(int r2, int r3, int r4, int r5) {
        MediaController r0 = this.mMediaController;
        if (r0 != null) goto L5;
        return;
    L5:
        TransVodMisc r1 = r0.getVodMisc();
        if (r1 != null) goto L8;
        return;
    L8:
        r1.setAudioVolumeIndication(r2, r3, r4, r5);
    }

    public void setAvAlignEnable(boolean r2) {
        MediaController r0 = this.mMediaController;
        if (r0 == null) goto L6;
        r0.setAvAlignEnable(r2);
        return;
    }

    public void setAvSyncStrategy(int r2) {
        MediaController r0 = this.mMediaController;
        if (r0 == null) goto L6;
        r0.setAvSyncStrategy(r2);
        return;
    }

    public void setCacheTime(int r5, int r6) {
        TLog.info(this, "MediaPlaySession setCacheTime " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mThread.removeMessages(1004);     // Catch: Throwable -> L8
        this.mThread.sendMessage(Message.obtain(null, 1004, r5, r6));     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        TLog.info(this, "MediaPlaySession setCacheTime " + this.leaveFunc);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void setDashLiveMode(int r4) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mThread.removeMessages(2501);     // Catch: Throwable -> L8
        Message r1 = Message.obtain(null, 2501);     // Catch: Throwable -> L8
        r1.arg1 = r4;     // Catch: Throwable -> L8
        this.mThread.sendMessage(r1);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.mDashLiveMode = r4;
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void setDataSource(DataSource r3) {
        if (this.mCurrentState.get() != 7) goto L6;
        TLog.error(this, this.mPlayerUID + "invalid state");
    L6:
        if (r3.getUrl() != null) goto L8;
    L9:
        TLog.error(this, this.mPlayerUID + "DataSource is empty");
    L10:
        this.mMediaSource = r3.getUrl();
        this.mUrlProtocol = r3.getUrlProtocol();
        this.mSourceFormat = r3.getSourceFormat();
        this.mCachePolicy = r3.getCachePolicy();
        this.mIsLive = r3.getLiveMode();
        this.mQuality = r3.getQuality();
        return;
    L8:
        if (r3.getUrl().isEmpty() == false) goto L10;
        goto L9
    }

    public void setDisplayMode(int r3) {
        MediaFilter r0 = this.mVideoOutputFilter;
        if ((r0 instanceof OpenGLFilter) == false) goto L6;
        ((OpenGLFilter) r0).setDisplayMode(r3);
        return;
    }

    public void setIsSpecialMp4WithAlpha(boolean r3) {
        MediaFilter r0 = this.mVideoOutputFilter;
        if ((r0 instanceof OpenGLFilter) == false) goto L6;
        ((OpenGLFilter) r0).setIsSpecialMp4WithAlpha(r3);
        return;
    }

    public void setMediaPlaySessionCallback(MediaPlaySessionCallback r3) {
        if (r3 != null) goto L6;
        r3 = null;
    L4:
        this.mMediaPlaySessionCallback = r3;
        return;
    L6:
        this.mVideoBitrateStaticsTimeStart = 0;
        this.totalVideoBitrateInTime = 0;
        this.mVideoDataCnt = 0;
        goto L4
    }

    public void setNumberOfLoops(int r6) {
        TLog.info(this, "MediaPlaySession setNumberOfLoops" + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mThread.removeMessages(1014);     // Catch: Throwable -> L7
        this.mThread.sendMessage(Message.obtain(null, 1014, r6, 0));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setOnMediaSessionMessageListener(OnMediaSessionMessageListener r2) {
        this.mOnMediaSessionMessageListener = new WeakReference(r2);
    }

    public void setOrientationMode(int r3) {
        MediaFilter r0 = this.mVideoOutputFilter;
        if ((r0 instanceof OpenGLFilter) == false) goto L6;
        ((OpenGLFilter) r0).setOrientationMode(r3);
        return;
    }

    public void setQuality(int r4) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mThread.removeMessages(1011);     // Catch: Throwable -> L8
        Message r1 = Message.obtain(null, 1011);     // Catch: Throwable -> L8
        r1.arg1 = r4;     // Catch: Throwable -> L8
        this.mThread.sendMessage(r1);     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.mQuality = r4;
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void setRotateMode(int r3) {
        MediaFilter r0 = this.mVideoOutputFilter;
        if ((r0 instanceof OpenGLFilter) == false) goto L6;
        ((OpenGLFilter) r0).setRotateMode(r3);
        return;
    }

    public void setVideoExtrasInfoEnable(boolean r2) {
        MediaController r0 = this.mMediaController;
        if (r0 != null) goto L5;
        return;
    L5:
        TransVodMisc r1 = r0.getVodMisc();
        if (r1 != null) goto L8;
        return;
    L8:
        r1.setVideoExtrasInfoEnable(r2);
    }

    public void setVolume(int r6) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mThread.removeMessages(1012);     // Catch: Throwable -> L7
        this.mThread.sendMessage(Message.obtain(null, 1012, r6, 0));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setup(Context r12, Object r13) {
        TLog.info(this, "MediaPlaySession.setup enter");
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mAppContext = r12.getApplicationContext();     // Catch: Throwable -> L8
        this.mCurrentState.set(2);     // Catch: Throwable -> L8
        this.mMediaController = new MediaController();     // Catch: Throwable -> L8
        QualityMonitor r1 = new QualityMonitor();     // Catch: Throwable -> L8
        this.mQualityMonitor = r1;     // Catch: Throwable -> L8
        r1.setCallback(this.mVodMessageHandler);     // Catch: Throwable -> L8
        int r6 = this.mPlayerUID;     // Catch: Throwable -> L8
        PlayerOptions r2 = this.mPlayerOptions;     // Catch: Throwable -> L8
        this.mVideoOutputFilter = new OpenGLFilter(r12, r13, r6, r2.clearRender, r2.samplerFilter, this.mQualityMonitor, r2.getCustomOpenGLRender());     // Catch: Throwable -> L8
        TLog.info(this.tag, "setup create OpenGLFilter");     // Catch: Throwable -> L8
        this.mVideoOutputFilter.setMessageHandler(this.mVodMessageHandler);     // Catch: Throwable -> L8
        this.mThread.start();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        TLog.info(this, "MediaPlaySession.setup leave");
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public int start() {
        this.mMediaController.setPlayStartTime(System.currentTimeMillis());
        TLog.info(this, "MediaPlaySession start " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        int r1 = this.mCurrentState.get();     // Catch: Throwable -> L19
        if (r1 == 1) goto L8;
        if (r1 == 2) goto L8;
        TLog.warn(this, this.mPlayerUID + "want to play but is playing source = " + this.mMediaSource);     // Catch: Throwable -> L19
        this.mCurrentState.set(1);     // Catch: Throwable -> L19
        this.mThread.removeMessages(1002);     // Catch: Throwable -> L19
        this.mThread.sendEmptyMessage(1002);     // Catch: Throwable -> L19
        TLog.info(this, this.mPlayerUID + "sendEmptyMessage(MEDIA_PIPELINE_STOP) source = " + this.mMediaSource);     // Catch: Throwable -> L19
        this.mPlayTaskID = this.mPlayTaskID + 1;     // Catch: Throwable -> L19
        r1 = 1;
    L8:
        if (r1 == 2) goto L15;
        if (r1 == 1) goto L15;
        if (r1 == 6) goto L15;
        String r2 = this.mPlayerUID + "already playing? mCurrentState = " + VodConst.PLAYER_STATE_TXT[r1];     // Catch: Throwable -> L19
    L14:
        TLog.warn(this, r2);     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        TLog.info(this, "MediaPlaySession start " + this.leaveFunc);
        return this.mPlayTaskID;
    L15:
        this.mCurrentState.set(4);     // Catch: Throwable -> L19
        this.mThread.setStatus(2);     // Catch: Throwable -> L19
        Message r3 = new Message();     // Catch: Throwable -> L19
        r3.what = 1001;     // Catch: Throwable -> L19
        r3.arg1 = this.mPlayTaskID;     // Catch: Throwable -> L19
        this.mThread.removeMessages(1001);     // Catch: Throwable -> L19
        this.mThread.sendMessage(r3);     // Catch: Throwable -> L19
        r2 = this.mPlayerUID + "sendEmptyMessage(MEDIA_PIPELINE_PLAY) source = " + this.mMediaSource;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    public void stop() {
        TLog.info(this, "MediaPlaySession stop " + this.enterFunc);
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mTargetSeekTime = 0;     // Catch: Throwable -> L21
        int r1 = this.mCurrentState.get();     // Catch: Throwable -> L21
        if (r1 != 4) goto L8;
    L17:
        this.mPlayTaskID++;     // Catch: Throwable -> L21
        this.mCurrentState.set(1);     // Catch: Throwable -> L21
        this.mThread.removeMessages(1002);     // Catch: Throwable -> L21
        this.mThread.sendEmptyMessage(1002);     // Catch: Throwable -> L21
        TLog.info(this, this.mPlayerUID + "stop source = " + this.mMediaSource);     // Catch: Throwable -> L21
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L21
        TLog.info(this, "MediaPlaySession stop " + this.leaveFunc);
        return;
    L8:
        if (r1 == 5) goto L17;
        if (r1 == 6) goto L17;
        if (r1 == 7) goto L17;
        if (r1 == 2) goto L17;
        TLog.error(this, String.format(Locale.getDefault(), "want to stop,Illegal state ,mCurrentState = %s", new Object[]{VodConst.PLAYER_STATE_TXT[r1]}));     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    public void testHwDecodeSwitchToBufferMode() {
        this.mVodMessageHandler.handleMessage(Message.obtain(null, 5104));
    }

    public void testHwDecodeSwitchToSwDecode() {
        this.mVodMessageHandler.handleMessage(Message.obtain(null, 5103));
    }
}
