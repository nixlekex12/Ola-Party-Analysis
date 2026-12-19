package com.yy.mediaframework.filters;

import android.os.Handler;
import android.os.HandlerThread;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.ExternalInterface;
import com.yy.mediaframework.IEncoderListener;
import com.yy.mediaframework.ILiveSession;
import com.yy.mediaframework.YMFStreamSyncSourceManager;
import com.yy.mediaframework.YYVideoCodec;
import com.yy.mediaframework.YYVideoSDK;
import com.yy.mediaframework.api.YMFEncoderStatisticInfo;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.encoder.HardSurfaceEncoder;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.model.ExternalYYMediaSample;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.stat.IEncodeParamListener;
import com.yy.mediaframework.stat.UploadStatManager;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.mediaframework.utils.CommonUtil;
import com.yy.mediaframework.utils.TimeUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes8.dex */
public class VideoEncoderGroupFilter extends AbstractYYMediaFilter implements IEncoderListener, IEncodeParamListener, AbstractVideoLiveQualityFilter.IWeakerNetworkCallback, AbstractEncoderFilter.IEncodedDataOutCallBack, AbstractEncoderFilter.IEncodeStateCallBack {
    private int dstFps;
    private long dstFrameDuration;
    private final AtomicBoolean mChangeEncoderFlag;
    private final AtomicBoolean mDiscardAsyncMessageFlag;
    private AtomicBoolean mEnable;
    private IEncodeFilter mEncoderFilter;
    private IEncoderListener mEncoderListener;
    private final AtomicBoolean mEncoderSwitchingFlag;
    private VideoLiveFilterContext mFilterContext;
    private boolean mFirstGetIn;
    private ExternalInterface.IExternalCameraData mIExternalCameraData;
    private ExternalInterface.IExternalDecode mIExternalDecode;
    private AtomicBoolean mInited;
    private boolean mIsExternalEncode;
    private int mLastEncoderInitBitrate;
    private int mLastEncoderInitFrameRate;
    private long mLastFramTime;
    private int mLastSuggestCodeRate;
    YMFLowStreamEncoderFilter mMultiStreamEncoderFilter;
    private final ReentrantLock mNewEncoderDealLock;
    private IEncodeFilter mNewEncoderFilter;
    private AtomicBoolean mQoeFilterUsed;
    protected List<ResolutionModifyConfig> mResolutionModifyConfigs;
    protected int mResolutionModifyInterval;
    private boolean mSoftEncoderSteadyEncodedMode;
    private TransmitUploadFilter mUploaderFilter;
    private ILiveSession mVideoLiveSession;
    private AbstractVideoLiveQualityFilter mVideoQualityFilter;
    private AtomicBoolean mWeakNetworkFlag;
    private Handler mWeakNetworkHandler;
    private HandlerThread mWeakNetworkHandlerThread;
    private boolean skipCurrentCameraFrameMode;
    private AtomicBoolean skipFlag;

    public VideoEncoderGroupFilter(VideoLiveFilterContext r6, ILiveSession r7) {
        this.mInited = new AtomicBoolean(false);
        this.mEnable = new AtomicBoolean(false);
        this.mVideoQualityFilter = null;
        this.mUploaderFilter = null;
        this.mResolutionModifyConfigs = null;
        this.mResolutionModifyInterval = 0;
        this.mEncoderListener = null;
        this.skipCurrentCameraFrameMode = true;
        this.mIsExternalEncode = false;
        this.mQoeFilterUsed = new AtomicBoolean(false);
        this.mWeakNetworkHandler = null;
        this.mWeakNetworkHandlerThread = null;
        this.mWeakNetworkFlag = new AtomicBoolean(false);
        this.mLastSuggestCodeRate = 0;
        this.mLastEncoderInitBitrate = 0;
        this.mLastEncoderInitFrameRate = 0;
        this.mSoftEncoderSteadyEncodedMode = false;
        this.mMultiStreamEncoderFilter = null;
        this.dstFps = 0;
        this.dstFrameDuration = 0;
        this.mLastFramTime = 0;
        this.skipFlag = new AtomicBoolean(false);
        this.mFirstGetIn = true;
        this.mNewEncoderDealLock = new ReentrantLock(true);
        this.mNewEncoderFilter = null;
        this.mChangeEncoderFlag = new AtomicBoolean(false);
        this.mDiscardAsyncMessageFlag = new AtomicBoolean(false);
        this.mEncoderSwitchingFlag = new AtomicBoolean(false);
        this.mFilterContext = r6;
        this.mVideoLiveSession = r7;
        r6.getEncodeParamTipsMgr().setParamListener(this);
        this.mMultiStreamEncoderFilter = new YMFLowStreamEncoderFilter(this.mFilterContext, this.mVideoLiveSession);
    }

    static /* synthetic */ void access$000(VideoEncoderGroupFilter r0, VideoEncoderConfig r1, long r2) {
        r0.reCreateEncoderAsync(r1, r2);
    }

    static /* synthetic */ AtomicBoolean access$100(VideoEncoderGroupFilter r0) {
        return r0.mDiscardAsyncMessageFlag;
    }

    static /* synthetic */ IEncodeFilter access$200(VideoEncoderGroupFilter r0) {
        return r0.mNewEncoderFilter;
    }

    static /* synthetic */ AtomicBoolean access$300(VideoEncoderGroupFilter r0) {
        return r0.mEnable;
    }

    static /* synthetic */ VideoLiveFilterContext access$400(VideoEncoderGroupFilter r0) {
        return r0.mFilterContext;
    }

    static /* synthetic */ IEncoderListener access$500(VideoEncoderGroupFilter r0) {
        return r0.mEncoderListener;
    }

    static /* synthetic */ boolean access$602(VideoEncoderGroupFilter r0, boolean r1) {
        r0.skipCurrentCameraFrameMode = r1;
        return r1;
    }

    static /* synthetic */ AtomicBoolean access$700(VideoEncoderGroupFilter r0) {
        return r0.mChangeEncoderFlag;
    }

    private void checkWaterMarkSize() {
        if (this.mFilterContext.getWaterMarkTexture() != null) goto L5;
        return;
    L5:
        if (this.mFilterContext.getVideoEncoderConfig().mEncodeHeight == this.mFilterContext.getWaterMarkTexture().mWatermarkHeight) goto L7;
    L8:
        this.mEncoderListener.onWaterMarkSizeChange(this.mFilterContext.getVideoEncoderConfig().mEncodeWidth, this.mFilterContext.getVideoEncoderConfig().mEncodeHeight);
        return;
    L7:
        if (this.mFilterContext.getVideoEncoderConfig().mEncodeWidth != this.mFilterContext.getWaterMarkTexture().mWatermarkWidth) goto L8;
    }

    private IEncodeFilter createEncoder(VideoEncoderConfig r5) {
        VideoEncoderType r0 = r5.mEncodeType;
        VideoEncoderType r1 = VideoEncoderType.HARD_ENCODER_H264;
        if (r0 == r1) goto L5;
        r1 = VideoEncoderType.SOFT_ENCODER_X264;
        if (r0 != r1) goto L11;
        IEncodeFilter r2 = new X264SoftEncoderFilter(this.mFilterContext);
    L15:
        YMFLiveUsrBehaviorStat.getInstance().notifyVideoEncoderState(r1, true);
        YMFLiveStatisticManager.getInstance().setVideoEncodeTypeId(0, CommonUtil.wrapperHiidoEncodeId(r1));
        YMFLiveStatisticManager.getInstance().setVideoEncodeWidth(0, r5.mEncodeWidth);
        YMFLiveStatisticManager.getInstance().setVideoEncodeHeight(0, r5.mEncodeHeight);
        YMFLiveStatisticManager.getInstance().setVideoDesiredEncodeBitrate(0, r5.mBitRate);
        YMFLiveStatisticManager.getInstance().setVideoEncodeDesiredFps(0, r5.mFrameRate);
        return r2;
    L11:
        r1 = VideoEncoderType.HARD_ENCODER_H265;
        if (r0 != r1) goto L14;
        r2 = new H265HardwareEncoderFilter(this.mFilterContext);
        goto L15
    L14:
        YMFLog.error(this, "[Encoder ]", "codec type is not support, codeId:" + r5.mEncodeType);
        r1 = VideoEncoderType.ERROR;
        r2 = null;
        goto L15
    L5:
        if (HardSurfaceEncoder.IsAvailable() == false) goto L7;
        r2 = new H264HardwareEncoderFilter(this.mFilterContext);
        goto L15
    L7:
        YMFLog.info(this, "[Encoder ]", "SDK_INT < 18，changed to soft encode");
        UploadStatManager.getInstance().reportException("0", "5", "changed to soft encode");
        r2 = new X264SoftEncoderFilter(this.mFilterContext);
        r1 = VideoEncoderType.SOFT_ENCODER_X264;
        this.mFilterContext.getVideoEncoderConfig().mEncodeType = r1;
        this.mFilterContext.getVideoEncoderConfig().mEncodeParameter = "";
        goto L15
    }

    private void enableWeakNetworkAdjust(IEncodeFilter r7, boolean r8) {
        if (r8 == false) goto L19;
        if (r7 == null) goto L19;
        if (this.mWeakNetworkFlag.get() == true) goto L19;
        YMFLog.info(this, "[Encoder ]", "Enable weak network adjustment.");
        VideoEncoderType r9 = r7.getEncoderFilterType();
        if (this.mVideoQualityFilter == null) goto L11;
        YMFLog.info(this, "[Encoder ]", "Enable weak network adjustment remove old mVideoQualityFilter.");
        removeDownStream(this.mVideoQualityFilter);
        this.mVideoQualityFilter = null;
    L11:
        if (r9 != VideoEncoderType.HARD_ENCODER_H264) goto L13;
    L16:
        AbstractVideoLiveQualityFilter r10 = new HardEncodeVideoLiveQualityFilter(this.mFilterContext, this.mVideoLiveSession);
    L17:
        this.mVideoQualityFilter = r10;
        this.mVideoQualityFilter.setResolutionModifyConfigs(this.mResolutionModifyConfigs, this.mResolutionModifyInterval);
        this.mVideoQualityFilter.setWeakNetworkCallback(this);
        this.mVideoQualityFilter.installAdaptor();
        addDownStream(this.mVideoQualityFilter);
        this.skipCurrentCameraFrameMode = false;
        this.mWeakNetworkFlag.set(true);
        YMFLog.info(this, "[Encoder ]", "enableWeakNetworkAdjust:" + r8 + " skipCurrentCameraFrameMode:" + this.skipCurrentCameraFrameMode);
        return;
    L13:
        if (r9 == VideoEncoderType.HARD_ENCODER_H265) goto L16;
        r10 = new SoftEncodeVideoLiveQualityFilter(this.mFilterContext, this.mVideoLiveSession);
    L19:
        if (this.mWeakNetworkFlag.get() == false) goto L31;
        if (r8 == true) goto L32;
        this.skipCurrentCameraFrameMode = true;
        if (this.mVideoQualityFilter == null) goto L24;
        YMFLog.info(this, "[Encoder ]", " Disable weak network adjustment.");
        removeDownStream(this.mVideoQualityFilter);
        this.mVideoQualityFilter = null;
    L24:
        StringBuilder r11 = new StringBuilder();
        r11.append(" enableWeakNetworkAdjust:");
        r11.append(r8);
        r11.append(" skipCurrentCameraFrameMode:");
        r11.append(this.skipCurrentCameraFrameMode);
        r11.append(" mResolutionModifyConfigs == null");
        List<ResolutionModifyConfig> r12 = this.mResolutionModifyConfigs;
        if (r12 != null) goto L27;
        Object r13 = " true";
    L28:
        r11.append(r13);
        YMFLog.info(this, "[Encoder ]", r11.toString());
        this.mWeakNetworkFlag.set(false);
        return;
    L27:
        r13 = Integer.valueOf(r12.size());
        goto L28
    L32:
        return;
    }

    private void reCreateEncoderAsync(VideoEncoderConfig r8, long r9) {
        if (this.mEncoderFilter == null) goto L59;
        if (r8 == null) goto L59;
        if (this.mInited.get() == false) goto L59;
        tryLockNewEncoderDealLock();
        if (this.mEnable.get() == true) goto L12;
        YMFLog.error(this, "[Encoder ]", "creCreateEncoderAsync no mEnable false!");
        tryUnlockNewEncoderDealLock();
        return;
    L12:
        IEncodeFilter r0 = this.mEncoderFilter;
        if (r0 != null) goto L15;
    L57:
        YMFLog.error(this, "[Encoder ]", "creCreateEncoderAsync encoder released :" + r9);
        tryUnlockNewEncoderDealLock();
        return;
    L15:
        if (r9 != r0.hashCode()) goto L57;
        IEncodeFilter r10 = this.mNewEncoderFilter;
        if (r10 == null) goto L20;
        r10.stopEncoderAsync();
    L20:
        this.mFilterContext.mChangeEncoderFlag.set(true);
        VideoEncoderConfig r11 = ((AbstractEncoderFilter) this.mEncoderFilter).mEncoderConfig;
        r8.mLowDelay = r11.mLowDelay;
        r8.mMaxBitRate = r11.mMaxBitRate;
        r8.mBFrameNum = r11.mBFrameNum;
        r8.mH264H265CodeRateRatio = r11.mH264H265CodeRateRatio;
        IEncodeFilter r1 = null;
        if (this.mFilterContext.isHardwareEncode() == true) goto L25;
        VideoEncoderType r12 = r8.mEncodeType;
        VideoEncoderType r2 = VideoEncoderType.SOFT_ENCODER_X264;
        if (r12 == r2) goto L25;
        r8.mEncodeType = r2;
        r8.mEncodeParameter = null;
    L25:
        IEncodeFilter r13 = createEncoder(r8);
        if (r13 != null) goto L29;
        YMFLog.error(this, "[Encoder ]", "reCreateEncoderAsync no encoder match the encoderConfig:" + r8.toString());
        tryUnlockNewEncoderDealLock();
        return;
    L29:
        boolean r3 = false;
        if (r13.startEncoderOnly(r8) == false) goto L32;
        YMFLog.info(this, "[Encoder ]", "startEncoderOnly success");
        r3 = true;
    L33:
        if (r3 == true) goto L48;
        UploadStatManager.getInstance().reportException("0", "5", "changed to soft encode");
        VideoEncoderType r4 = r13.getEncoderFilterType();
        VideoEncoderType r5 = VideoEncoderType.HARD_ENCODER_H264;
        if (r4 != r5) goto L41;
        this.mFilterContext.mVideoEncoderConfig.setEncodeType(VideoEncoderType.SOFT_ENCODER_X264);
        this.mFilterContext.mVideoEncoderConfig.mEncodeParameter = "";
        r13 = new X264SoftEncoderFilter(this.mFilterContext);
        if (r13.startEncoderOnly(r8) == false) goto L39;
    L38:
        YMFLog.info(this, "[Encoder ]", "hardware h264 encoder switch to software 264 encoder succeed!!");
    L39:
        YMFLog.info(this, "[Encoder ]", "hardware h264 encoder switch to software 264 encoder fail!!");
    L49:
        if (r1 == null) goto L63;
        this.mNewEncoderFilter = r1;
        ((AbstractEncoderFilter) r1).setEncodedCallback(this);
        ((AbstractEncoderFilter) this.mNewEncoderFilter).setEncodeStateCallback(this);
        tryUnlockNewEncoderDealLock();
        final CountDownLatch r14 = new CountDownLatch(1);
        this.mFilterContext.getGLManager().getHandler().post(new AnonymousClass2(this, r14));
        r14.await();     // Catch: InterruptedException -> L53
    L55:
        updateEncoderConfig();
        return;
    L53:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "updateEncoderConfig  .barrier.await exception:" + e.toString());
        goto L55
    L63:
        return;
    L41:
        if (r13.getEncoderFilterType() != VideoEncoderType.HARD_ENCODER_H265) goto L49;
        this.mFilterContext.mVideoEncoderConfig.setEncodeType(r5);
        r13 = new H264HardwareEncoderFilter(this.mFilterContext);
        if (r13.startEncoderOnly(r8) == false) goto L45;
        YMFLog.info(this, "[Encoder ]", "hardware h265 encoder switch to hardware 264 encoder succeed!!");
        goto L48
    L45:
        YMFLog.info(this, "[Encoder ]", "hardware h265 encoder switch to hardware 264 encoder fail!!");
        this.mFilterContext.mVideoEncoderConfig.setEncodeType(VideoEncoderType.SOFT_ENCODER_X264);
        this.mFilterContext.mVideoEncoderConfig.mEncodeParameter = "";
        r13 = new X264SoftEncoderFilter(this.mFilterContext);
        if (r13.startEncoderOnly(r8) == false) goto L39;
    L48:
        r1 = r13;
        goto L49
    L32:
        YMFLog.info(this, "[Encoder ]", "startEncoderOnly failed");
        r13.stopEncoderAsync();
        r13.deInit();
    L59:
        YMFLog.error(this, "[Encoder ]", "reCreateEncoderAsync no EncoderFilter:" + r8.toString());
    }

    private Boolean skipCurrentFrame(YYMediaSample r9) {
        if (this.mFilterContext.getVideoEncoderConfig() == null) goto L5;
        this.skipFlag.set(false);
        int r0 = this.dstFps;
        if (r0 != 0) goto L9;
    L10:
        int r1 = this.mFilterContext.getVideoEncoderConfig().getFrameRate();
        this.dstFps = r1;
        this.dstFrameDuration = 1000 / r1;
    L12:
        if ((TimeUtil.getTickCountLong() - this.mLastFramTime) <= (this.dstFrameDuration * 2)) goto L15;
        this.mLastFramTime = 0;
    L15:
        if (this.mLastFramTime != 0) goto L22;
        this.skipFlag.set(false);
        this.mFirstGetIn = true;
        if (r9.mUsedExternPts == false) goto L19;
        long r2 = r9.mYYPtsMillions;
    L20:
        this.mLastFramTime = r2;
    L34:
        return Boolean.valueOf(this.skipFlag.get());
    L19:
        r2 = TimeUtil.getTickCountLong();
        goto L20
    L22:
        if (this.mFirstGetIn == false) goto L28;
        if ((TimeUtil.getTickCountLong() - this.mLastFramTime) >= this.dstFrameDuration) goto L28;
        this.skipFlag.set(false);
    L26:
        this.mFirstGetIn = false;
    L28:
        if (this.mFirstGetIn == false) goto L30;
    L32:
        this.skipFlag.set(false);
        this.mFirstGetIn = false;
        r2 = this.mLastFramTime + this.dstFrameDuration;
        goto L20
    L30:
        if ((TimeUtil.getTickCountLong() - this.mLastFramTime) >= this.dstFrameDuration) goto L32;
        this.skipFlag.set(true);
        goto L26
    L9:
        if (r0 == this.mFilterContext.getVideoEncoderConfig().getFrameRate()) goto L12;
    L5:
        return Boolean.FALSE;
    }

    private void smoothingChangeEncoder(YYMediaSample r3) {
        YMFLog.info(this, "[Encoder ]", "smoothingChangeEncoder ChangeEncoderFlag:" + this.mChangeEncoderFlag.get());
        if (this.mChangeEncoderFlag.get() == true) goto L5;
        return;
    L5:
        if (this.mNewEncoderFilter == null) goto L10;
        checkWaterMarkSize();
        this.mNewEncoderFilter.processMediaSample(r3, this);
        return;
    }

    private void tryLockNewEncoderDealLock() {
        if (this.mNewEncoderDealLock.getHoldCount() != 0) goto L6;
        this.mNewEncoderDealLock.lock();
        return;
    }

    private void tryUnlockNewEncoderDealLock() {
    L8:
    L6:
        YMFLog.warn(this, "[Encoder ]", "HardDecodeWayGpu tryUnlockSurfaceDestroyLock more than once");
        return;
    L3:
        if (this.mNewEncoderDealLock.getHoldCount() == 0) goto L12;
        this.mNewEncoderDealLock.unlock();     // Catch: IllegalMonitorStateException -> L6
        goto L8
    }

    private void updateEncoderConfig() {
        final CountDownLatch r0 = new CountDownLatch(1);
        this.mFilterContext.getGLManager().getHandler().post(new AnonymousClass3(this, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "updateEncoderConfig  .barrier.await exception:" + e.toString());
    }

    public void adjustBitRate(int r2) {
        IEncodeFilter r0 = this.mEncoderFilter;
        if (r0 == null) goto L6;
        r0.adjustBitRate(r2);
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mInited.get() == true) goto L5;
        return;
    L5:
        this.mInited.set(false);
        stopEncode();
        tryLockNewEncoderDealLock();
        Handler r0 = this.mWeakNetworkHandler;
        if (r0 == null) goto L8;
        r0.removeCallbacksAndMessages(null);
        this.mWeakNetworkHandlerThread.quitSafely();
        this.mWeakNetworkHandlerThread = null;
    L8:
        tryUnlockNewEncoderDealLock();
    }

    @Override // com.yy.mediaframework.stat.IEncodeParamListener
    public void encodeParamChanged(String r1) {
        onEncodeEncParam(r1);
    }

    public void init() {
        if (this.mInited.get() == false) goto L6;
        return;
    L6:
        if (this.mWeakNetworkHandler != null) goto L8;
        b r0 = new b("YY_yyvideolib_VideoGroupThread", "\u200bcom.yy.mediaframework.filters.VideoEncoderGroupFilter", "com.yy.mediaframework.filters.VideoEncoderGroupFilter#init");
        this.mWeakNetworkHandlerThread = r0;
        f.h(r0, "\u200bcom.yy.mediaframework.filters.VideoEncoderGroupFilter").start();
        this.mWeakNetworkHandler = new Handler(this.mWeakNetworkHandlerThread.getLooper());
        YMFLog.info(this, "[Encoder ]", "mWeakNetworkHandler start!.");
    L8:
        this.mInited.set(true);
    }

    public boolean isEnable() {
        return this.mEnable.get();
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter.IWeakerNetworkCallback
    public void notifyInitEncoderParams(int r1, int r2) {
        this.mLastEncoderInitBitrate = r2;
        this.mLastEncoderInitFrameRate = r1;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeEncParam(String r2) {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onEncodeEncParam(r2);
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractEncoderFilter.IEncodeStateCallBack
    public void onEncodeError(String r4) {
        r4.hashCode();
        byte r2 = -1;
        switch(r4.hashCode()) {
            case 49: goto L14;
            case 50: goto L10;
            case 54: goto L6;
            default: goto L18;
        };
    L6:
        if (r4.equals("6") == false) goto L18;
        r2 = 2;
        goto L18
    L10:
        if (r4.equals("2") == false) goto L18;
        r2 = 1;
        goto L18
    L14:
        if (r4.equals("1") == false) goto L18;
        r2 = 0;
    L18:
        switch(r2) {
            case 0: goto L24;
            case 1: goto L24;
            case 2: goto L21;
            default: goto L30;
        };
    L30:
        return;
    L21:
        if (this.mEncoderListener == null) goto L27;
        YMFLog.info(this, "[Encoder ]", "encoder switch in onEncodeError");
        this.mFilterContext.setHardwareEncode(false);
        this.mEncoderListener.onHardEncoderError();
        return;
    L27:
        return;
    L24:
        if (this.mEncoderListener == null) goto L29;
        YMFLog.info(this, "[Encoder ]", "encoder switch in onEncodeError");
        this.mFilterContext.setHardwareEncode(false);
        this.mEncoderListener.onHardEncoderError();
        VideoEncoderConfig r5 = this.mFilterContext.mVideoEncoderConfig;
        r5.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFirstFrame() {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onEncodeFirstFrame();
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFrameData(YMFVideoEncodeFrame r1) {
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeResolution(int r2, int r3, int r4) {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onEncodeResolution(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeStat(YMFEncoderStatisticInfo r3) {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L5;
        r0.onEncodeStat(r3);
    L5:
        AbstractVideoLiveQualityFilter r1 = this.mVideoQualityFilter;
        if (r1 != null) goto L8;
        return;
    L8:
        if ((r1 instanceof HardEncodeVideoLiveQualityFilter) == false) goto L16;
        VideoLiveFilterContext r2 = this.mFilterContext;
        if (r2.mUsedAbroadNetWorkStrategy == true) goto L12;
        return;
    L12:
        if (r2.mChangeEncoderFlag.get() == true) goto L18;
        this.mVideoQualityFilter.estimateRebootEncoder(r3.mBitRate, r3.mFrameRate);
        return;
    L18:
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderSwitch() {
        if (this.mEncoderSwitchingFlag.get() == false) goto L5;
        return;
    L5:
        this.mEncoderSwitchingFlag.set(true);
        YMFLog.info(this, "[Encoder ]", "encoder switch in VideoEncoderGroupFilter");
        stopEncode();
        startEncode(this.mFilterContext.mVideoEncoderConfig);
        YMFStreamSyncSourceManager.getInstance().changeEncoderConfig();
        this.mEncoderSwitchingFlag.set(false);
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderTypeChanged(int r2, int r3, VideoEncoderConfig r4) {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onEncoderTypeChanged(r2, r3, r4);
        return;
    }

    public void onExternalVideoEnd() {
        YMFLog.info(this, "[Encoder ]", "onExternalVideoEnd");
        this.mIExternalCameraData = null;
        this.mIsExternalEncode = false;
    }

    @Override // com.yy.mediaframework.filters.AbstractEncoderFilter.IEncodedDataOutCallBack
    public void onFirstEncodedDataOut() {
        if (this.mInited.get() == true) goto L6;
        YMFLog.info(this, "[Encoder ]", "onFirstEncodedDataOut mInited:" + this.mInited.get());
        return;
    L6:
        tryLockNewEncoderDealLock();
        if (this.mEnable.get() == true) goto L10;
        YMFLog.error(this, "[Encoder ]", "reCreateEncoderAsync no mEnable false!");
        tryUnlockNewEncoderDealLock();
        return;
    L10:
        long r0 = System.currentTimeMillis();
    L12:
        if (this.mEncoderFilter.getCacheEncodedData() == false) goto L14;
        YMFLog.info(this, "[Encoder ]", "onFirstEncodedDataOut get cache data");
        goto L12
    L14:
        final IEncodeFilter r2 = this.mEncoderFilter;
        monitor-enter(this);
        YMFLog.info(this, "[Encoder ]", "onFirstEncodedDataOut begin real change");     // Catch: Throwable -> L51
        this.mEnable.set(false);     // Catch: Throwable -> L51
        IEncodeFilter r3 = this.mEncoderFilter;     // Catch: Throwable -> L51
        if (r3 == null) goto L19;
        r3.setEncoderListener(null);     // Catch: Throwable -> L51
        this.mEncoderFilter.removeAllDownStream();     // Catch: Throwable -> L51
        removeDownStream(this.mEncoderFilter);     // Catch: Throwable -> L51
    L19:
        float r4 = ((AbstractEncoderFilter) this.mNewEncoderFilter).mEncoderConfig.mFrameRate;     // Catch: Throwable -> L51
        AbstractVideoLiveQualityFilter r6 = this.mVideoQualityFilter;     // Catch: Throwable -> L51
        if (r6 == null) goto L23;
        r4 = r6.getLastFrameRate();     // Catch: Throwable -> L51
        this.mVideoQualityFilter.deInit();     // Catch: Throwable -> L51
        removeDownStream(this.mVideoQualityFilter);     // Catch: Throwable -> L51
        this.mVideoQualityFilter = null;     // Catch: Throwable -> L51
    L23:
        if (this.mUploaderFilter == null) goto L25;
        this.mUploaderFilter = null;     // Catch: Throwable -> L51
    L25:
        IEncodeFilter r7 = this.mNewEncoderFilter;     // Catch: Throwable -> L51
        this.mEncoderFilter = r7;     // Catch: Throwable -> L51
        addDownStream(r7);     // Catch: Throwable -> L51
        this.mEncoderFilter.setEncoderListener(this);     // Catch: Throwable -> L51
        ((AbstractEncoderFilter) this.mEncoderFilter).setEncodedCallback(null);     // Catch: Throwable -> L51
        this.mWeakNetworkFlag.set(false);     // Catch: Throwable -> L51
        YMFLog.info(this, "[Encoder ]", "current mode:" + this.mFilterContext.getLiveMode());     // Catch: Throwable -> L51
        List<ResolutionModifyConfig> r8 = this.mResolutionModifyConfigs;     // Catch: Throwable -> L51
        if (r8 != null) goto L28;
    L30:
        enableWeakNetworkAdjust(this.mEncoderFilter, false);     // Catch: Throwable -> L51
    L31:
        AbstractVideoLiveQualityFilter r9 = this.mVideoQualityFilter;     // Catch: Throwable -> L51
        if (r9 != null) goto L34;
    L44:
        int r5 = this.mLastSuggestCodeRate;     // Catch: Throwable -> L51
        if (r5 == 0) goto L47;
        adjustBitRate((r5 + 999) / 1000);     // Catch: Throwable -> L51
    L47:
        TransmitUploadFilter r10 = new TransmitUploadFilter(this.mFilterContext, this.mEncoderListener);     // Catch: Throwable -> L51
        this.mUploaderFilter = r10;     // Catch: Throwable -> L51
        this.mEncoderFilter.addDownStream(r10);     // Catch: Throwable -> L51
        this.mEnable.set(true);     // Catch: Throwable -> L51
        this.mNewEncoderFilter = null;     // Catch: Throwable -> L51
        YMFLog.info(this, "[Encoder ]", "schangeExistEncoder encoderConfig:" + ((AbstractEncoderFilter) this.mEncoderFilter).mEncoderConfig.toString());     // Catch: Throwable -> L51
        monitor-exit(this);     // Catch: Throwable -> L51
        tryUnlockNewEncoderDealLock();
        this.mWeakNetworkHandler.post(new AnonymousClass4(this, r2));
        this.mChangeEncoderFlag.set(false);
        this.mFilterContext.mChangeEncoderFlag.set(false);
        YMFLog.info(this, "[Encoder ]", "onFirstEncodedDataOut cost:" + (System.currentTimeMillis() - r0));
        return;
    L34:
        if (r4 == 0.0f) goto L36;
        r9.setLastFrameRate(r4);     // Catch: Throwable -> L51
    L36:
        int r11 = this.mLastSuggestCodeRate;     // Catch: Throwable -> L51
        if (r11 == 0) goto L39;
        this.mVideoQualityFilter.setLastNetWorkBitrate(r11);     // Catch: Throwable -> L51
    L39:
        int r12 = this.mLastEncoderInitFrameRate;     // Catch: Throwable -> L51
        if (r12 == 0) goto L42;
    L43:
        AbstractVideoLiveQualityFilter r13 = this.mVideoQualityFilter;     // Catch: Throwable -> L51
        r13.mLastEncoderInitBitrate = this.mLastEncoderInitBitrate;     // Catch: Throwable -> L51
        r13.mLastEncoderInitFrameRate = r12;     // Catch: Throwable -> L51
        goto L44
    L42:
        if (this.mLastEncoderInitBitrate == 0) goto L44;
    L28:
        if (r8.size() == 0) goto L30;
        enableWeakNetworkAdjust(this.mEncoderFilter, true);     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onHardEncoderError() {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onHardEncoderError();
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractEncoderFilter.IEncodedDataOutCallBack
    public void onNoEncodedDataOut() {
        if (this.mEncoderFilter != null) goto L5;
    L7:
        YMFLog.error(this, "[Encoder ]", "onNoEncodedDataOut mEncoder:" + this.mEncoderFilter + " mInited:" + this.mInited.get());
        return;
    L5:
        if (this.mInited.get() == false) goto L7;
        this.mEncoderFilter.getCacheEncodedData();
    }

    @Override // com.yy.mediaframework.filters.AbstractVideoLiveQualityFilter.IWeakerNetworkCallback
    public void onReCreateEncoder(final VideoEncoderConfig r6) {
        if (this.mWeakNetworkHandler == null) goto L8;
        if (r6 == null) goto L8;
        IEncodeFilter r0 = this.mEncoderFilter;
        if (r0 == null) goto L8;
        final long r2 = r0.hashCode();
        this.mWeakNetworkHandler.post(new AnonymousClass1(this, r6, r2));
        YMFLog.info(this, "[Encoder ]", "onReCreateEncoder config:" + r6.toString());
        return;
    L8:
        YMFLog.error(this, "[Encoder ]", "onReCreateEncoder no handler:" + r6.toString());
    }

    @Override // com.yy.mediaframework.filters.AbstractEncoderFilter.IEncodedDataOutCallBack
    public void onSwitchNewEncoderError() {
        onEncoderSwitch();
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onWaterMarkSizeChange(int r1, int r2) {
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r5, Object r6) {
        YMFLowStreamEncoderFilter r0 = this.mMultiStreamEncoderFilter;
        if (r0 == null) goto L6;
        r0.processMediaSample(r5, r6);
    L6:
        if (this.mIExternalCameraData == null) goto L14;
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_EXTERNAL) goto L14;
        if (this.mIsExternalEncode == true) goto L14;
        Object r7 = this.mFilterContext.getGlManager().getEglCore().getEGLContext();
        ExternalYYMediaSample r1 = new ExternalYYMediaSample(r5);
        r1.mPts = r5.mYYPtsMillions;
        r1.mEGLContext = r7;
        r1.mMasterTextureId = r5.mMasterTextureId;
        this.mIExternalCameraData.onCameraDataProcessCallback(r1);
        return false;
    L14:
        if (this.mIExternalDecode != null) goto L16;
    L21:
        this.mIsExternalEncode = false;
        if (this.mFilterContext.getScreenLiveMode().get() == false) goto L24;
    L25:
        r5.mMasterTextureId = this.mFilterContext.getScreenLiveTextureId();
    L27:
        if (this.mInited.get() == true) goto L29;
    L52:
        return false;
    L29:
        if (this.mEnable.get() == false) goto L52;
        List<ResolutionModifyConfig> r8 = this.mResolutionModifyConfigs;
        if (r8 != null) goto L34;
    L36:
        enableWeakNetworkAdjust(this.mEncoderFilter, false);
    L38:
        if (this.skipCurrentCameraFrameMode == false) goto L43;
        if (skipCurrentFrame(r5).booleanValue() == false) goto L43;
        return false;
    L43:
        if (this.mChangeEncoderFlag.get() == false) goto L45;
        smoothingChangeEncoder(r5);
    L48:
        return false;
    L45:
        monitor-enter(this);
        deliverToDownStream(r5);     // Catch: Throwable -> L49
        monitor-exit(this);     // Catch: Throwable -> L49
    L49:
        th = move-exception;
        throw th;
    L34:
        if (r8.size() == 0) goto L36;
        enableWeakNetworkAdjust(this.mEncoderFilter, true);
        goto L38
    L24:
        if (this.mFilterContext.getScreenLiveTextureId() == (-1)) goto L27;
    L16:
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_EXTERNAL) goto L21;
        if (this.mIsExternalEncode == true) goto L21;
        Object r9 = this.mFilterContext.getGlManager().getEglCore().getEGLContext();
        ExternalYYMediaSample r2 = new ExternalYYMediaSample(r5);
        r2.mPts = r5.mYYPtsMillions;
        r2.mEGLContext = r9;
        r2.mMasterTextureId = r5.mMasterTextureId;
        this.mIExternalDecode.onExternalDecodeCallback(r2);
        return false;
    }

    public void reSetEncodingState() {
        IEncodeFilter r0 = this.mEncoderFilter;
        if (r0 == null) goto L6;
        r0.reSetEncodingState();
        return;
    }

    public void requestSyncFrame() {
        IEncodeFilter r0 = this.mEncoderFilter;
        if (r0 == null) goto L5;
        r0.requestSyncFrame();
    L5:
        YMFLowStreamEncoderFilter r1 = this.mMultiStreamEncoderFilter;
        if (r1 == null) goto L9;
        r1.requestSyncFrame();
        return;
    }

    public void setEncoderListener(IEncoderListener r2) {
        this.mEncoderListener = r2;
        YMFLowStreamEncoderFilter r0 = this.mMultiStreamEncoderFilter;
        if (r0 == null) goto L6;
        r0.setEncoderListener(r2);
        return;
    }

    public void setExternalCameraDataCallback(ExternalInterface.IExternalCameraData r1) {
        this.mIExternalCameraData = r1;
    }

    public void setExternalDecodeCallback(ExternalInterface.IExternalDecode r1) {
        this.mIExternalDecode = r1;
    }

    public void setIsExternalEncode(boolean r1) {
        this.mIsExternalEncode = r1;
    }

    public void setNetworkBitrateSuggest(int r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setNetworkBitrateSuggest, mVideoQualityFilter is null:");
        if (this.mVideoQualityFilter != null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        r0.append(", has adapter:");
        AbstractVideoLiveQualityFilter r2 = this.mVideoQualityFilter;
        if (r2 != null) goto L9;
        Object r3 = "no";
    L10:
        r0.append(r3);
        r0.append(", bitrate:");
        r0.append(r6);
        YMFLog.info(this, "[Encoder ]", r0.toString());
        this.mLastSuggestCodeRate = r6;
        AbstractVideoLiveQualityFilter r4 = this.mVideoQualityFilter;
        if (r4 == null) goto L25;
        if (r4.hasAdapator() == false) goto L25;
        AbstractVideoLiveQualityFilter r5 = this.mVideoQualityFilter;
        if ((r5 instanceof SoftEncodeVideoLiveQualityFilter) == true) goto L17;
    L23:
        r5.setNetworkBitrateSuggest(r6);
        return;
    L17:
        if (this.mSoftEncoderSteadyEncodedMode == true) goto L23;
        int r7 = this.mLastSuggestCodeRate;
        VideoLiveFilterContext r8 = this.mFilterContext;
        if (r7 == r8.mVideoEncoderConfig.mBitRate) goto L23;
        if (r8.mUsedAbroadNetWorkStrategy == false) goto L23;
        this.mSoftEncoderSteadyEncodedMode = true;
        VideoEncoderConfig r9 = new VideoEncoderConfig();
        r9.assign(this.mFilterContext.mVideoEncoderConfig);
        ((SoftEncodeVideoLiveQualityFilter) this.mVideoQualityFilter).forceRebootEncoder(r9);
        return;
    L25:
        if (YYVideoSDK.getInstance().isMultiVideoLianmaiMode() == false) goto L27;
        r6 = this.mFilterContext.getVideoEncoderConfig().mBitRate;
    L27:
        adjustBitRate((r6 + 999) / 1000);
        return;
    L9:
        r3 = Boolean.valueOf(r2.hasAdapator());
        goto L10
    L5:
        r1 = false;
        goto L6
    }

    public void setResolutionModifyConfigs(List<ResolutionModifyConfig> r2, int r3) {
        this.mResolutionModifyConfigs = r2;
        this.mResolutionModifyInterval = r3;
        AbstractVideoLiveQualityFilter r0 = this.mVideoQualityFilter;
        if (r0 == null) goto L6;
        r0.setResolutionModifyConfigs(r2, r3);
        return;
    }

    public boolean startEncode(VideoEncoderConfig r12) {
        YMFLowStreamEncoderFilter r0 = this.mMultiStreamEncoderFilter;
        if (r0 == null) goto L6;
        r0.startEncode();
    L6:
        if (this.mFilterContext.isHardwareEncode() == true) goto L11;
        VideoEncoderType r1 = r12.mEncodeType;
        VideoEncoderType r2 = VideoEncoderType.SOFT_ENCODER_X264;
        if (r1 == r2) goto L11;
        r12.mEncodeType = r2;
        this.mFilterContext.mVideoEncoderConfig.setEncodeType(r2);
        r12.mEncodeParameter = "";
        this.mFilterContext.mVideoEncoderConfig.mEncodeParameter = "";
    L11:
        if (r12.mEncodeType != VideoEncoderType.SOFT_ENCODER_X264) goto L13;
        this.mSoftEncoderSteadyEncodedMode = false;
    L14:
        IEncodeFilter r3 = createEncoder(r12);
        if (r3 != null) goto L18;
        YMFLog.error(this, "[Encoder ]", "no encoder match the encoderConfig:" + r12.toString());
        return false;
    L18:
        ((AbstractEncoderFilter) r3).setEncodeStateCallback(this);
        int r5 = 0;
    L19:
        int r6 = r5 + 1;
        if (r5 >= 3) goto L25;
        if (r3.startEncode() == true) goto L23;
        YMFLog.info(this, "[Encoder ]", "startEncode failed");
        r3.stopEncode();
        r3.deInit();
        r5 = r6;
        goto L19
    L23:
        YMFLog.info(this, "[Encoder ]", "startEncode success");
        YMFLiveUsrBehaviorStat.getInstance().notifyVideoEncodingState(true);
        boolean r7 = true;
    L27:
        if (r7 == true) goto L46;
        UploadStatManager.getInstance().reportException("0", "5", "changed to soft encode");
        VideoEncoderType r8 = r3.getEncoderFilterType();
        VideoEncoderType r9 = VideoEncoderType.HARD_ENCODER_H264;
        if (r8 != r9) goto L36;
        this.mFilterContext.mVideoEncoderConfig.setEncodeType(VideoEncoderType.SOFT_ENCODER_X264);
        r3 = new X264SoftEncoderFilter(this.mFilterContext);
        this.mFilterContext.getVideoEncoderConfig().mEncodeParameter = "";
        if (r3.startEncode() == false) goto L33;
        YMFLog.info(this, "[Encoder ]", "hardware h264 encoder switch to software 264 encoder succeed!!");
        onEncoderTypeChanged(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 201, this.mFilterContext.getVideoEncoderConfig());
        goto L46
    L33:
        String r4 = "hardware h264 encoder switch to software 264 encoder fail!!";
    L34:
        YMFLog.info(this, "[Encoder ]", r4);
    L45:
        r3 = null;
        goto L46
    L36:
        if (r3.getEncoderFilterType() != VideoEncoderType.HARD_ENCODER_H265) goto L44;
        VideoEncoderConfig r10 = new VideoEncoderConfig(this.mFilterContext.mVideoEncoderConfig);
        r10.setEncodeType(r9);
        float r11 = r10.mBitRate;
        float r13 = r10.mH264H265CodeRateRatio;
        r10.mBitRate = (int) (r11 * (r13 + 1.0f));
        r10.mMaxBitRate = (int) (r10.mMaxBitRate * (r13 + 1.0f));
        this.mFilterContext.mVideoEncoderConfig.assign(r10);
        r3 = new H264HardwareEncoderFilter(this.mFilterContext);
        if (r3.startEncode() == false) goto L40;
        YMFLog.info(this, "[Encoder ]", "hardware h265 encoder switch to hard 264 encoder succeed!!");
        onEncoderTypeChanged(220, CrashConfig.DEFAULT_MAX_NO_OF_LINES, this.mFilterContext.getVideoEncoderConfig());
        goto L46
    L40:
        YMFLog.info(this, "[Encoder ]", "hardware h265 encoder switch to hard 264 encoder fail!!");
        this.mFilterContext.mVideoEncoderConfig.setEncodeType(VideoEncoderType.SOFT_ENCODER_X264);
        r3 = new X264SoftEncoderFilter(this.mFilterContext);
        if (r3.startEncode() == false) goto L43;
        YMFLog.info(this, "[Encoder ]", "hardware h265 encoder switch to software 264 encoder succeed!!");
        onEncoderTypeChanged(220, 201, this.mFilterContext.getVideoEncoderConfig());
        goto L46
    L43:
        r4 = "hardware h265 encoder switch to software 264 encoder fail!!";
        goto L34
    L44:
        YMFLog.warn(this, "[Encoder ]", "switch encoder with unknown case. ");
    L46:
        if (r3 == null) goto L55;
        this.mEncoderFilter = r3;
        addDownStream(r3);
        this.mEncoderFilter.setEncoderListener(this);
        ((AbstractEncoderFilter) this.mEncoderFilter).setEncodeStateCallback(this);
        YMFLog.info(this, "[Encoder ]", "current mode: " + this.mFilterContext.getLiveMode());
        List<ResolutionModifyConfig> r14 = this.mResolutionModifyConfigs;
        if (r14 != null) goto L50;
    L52:
        enableWeakNetworkAdjust(this.mEncoderFilter, false);
    L53:
        TransmitUploadFilter r15 = new TransmitUploadFilter(this.mFilterContext, this.mEncoderListener);
        this.mUploaderFilter = r15;
        this.mEncoderFilter.addDownStream(r15);
        this.mEnable.set(true);
        YMFLog.info(this, "[Encoder ]", "startEncode encoderConfig:" + r12.toString());
        return true;
    L50:
        if (r14.size() == 0) goto L52;
        enableWeakNetworkAdjust(this.mEncoderFilter, true);
        goto L53
    L55:
        return false;
    L25:
        r7 = false;
        goto L27
    L13:
        this.mSoftEncoderSteadyEncodedMode = true;
        goto L14
    }

    public void stopEncode() {
        YMFLog.info(this, "[Encoder ]", "stopEncode");
        YMFLiveUsrBehaviorStat.getInstance().notifyVideoEncodingState(false);
        long r3 = System.currentTimeMillis();
        this.mEnable.set(false);
        this.mFilterContext.mChangeEncoderFlag.set(false);
        tryLockNewEncoderDealLock();
        YMFLowStreamEncoderFilter r1 = this.mMultiStreamEncoderFilter;
        if (r1 == null) goto L6;
        r1.stopEncoder();
    L6:
        if (this.mNewEncoderFilter != null) goto L8;
    L11:
        this.mChangeEncoderFlag.set(false);
        tryUnlockNewEncoderDealLock();
        IEncodeFilter r2 = this.mNewEncoderFilter;
        if (r2 == null) goto L14;
        r2.destoryGlElementEnvOnly();
    L14:
        IEncodeFilter r4 = this.mEncoderFilter;
        if (r4 == null) goto L17;
        r4.setEncoderListener(null);
        this.mEncoderFilter.stopEncode();
        this.mEncoderFilter.removeAllDownStream();
        removeDownStream(this.mEncoderFilter);
        this.mEncoderFilter = null;
    L17:
        AbstractVideoLiveQualityFilter r5 = this.mVideoQualityFilter;
        if (r5 == null) goto L21;
        r5.deInit();
        removeDownStream(this.mVideoQualityFilter);
        this.mVideoQualityFilter = null;
    L21:
        if (this.mUploaderFilter == null) goto L23;
        this.mUploaderFilter = null;
    L23:
        this.mWeakNetworkFlag.set(false);
        this.skipCurrentCameraFrameMode = true;
        YYVideoCodec.resetCurrentEncodeName();
        YMFLog.info(this, "[Encoder ]", "stopEncoder cost time:" + (System.currentTimeMillis() - r3));
        return;
    L8:
        if (this.mChangeEncoderFlag.get() == true) goto L10;
        this.mDiscardAsyncMessageFlag.set(true);
        YMFLog.info(this, "[Encoder ]", "stopEncode mDiscardAsyncMessageFlag true");
    L10:
        this.mNewEncoderFilter.stopEncoderAsync();
        goto L11
    }
}
