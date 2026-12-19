package com.yy.mediaframework.filters;

import com.yy.mediaframework.Constant;
import com.yy.mediaframework.IEncoderListener;
import com.yy.mediaframework.YMFStreamSyncSourceManager;
import com.yy.mediaframework.api.YMFEncoderStatisticInfo;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.stat.YMFLiveExceptionStat;
import com.yy.mediaframework.stat.YMFLiveExceptionType;
import com.yy.mediaframework.utils.YMFLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractEncoderFilter extends IEncodeFilter {
    private int capFrameRate;
    public long currentPrintTime;
    private long encodeTime;
    protected IEncodedDataOutCallBack encodedCallBack;
    private long lastCapCountTime;
    public long lastPrintTime;
    private int mBitRate;
    private List<Integer> mBitrateRateLister;
    public long mEncodeFrameCount;
    public String mEncodeParam;
    protected IEncodeStateCallBack mEncodeStateCallBack;
    VideoEncoderConfig mEncoderConfig;
    private IEncoderListener mEncoderListener;
    private boolean mEncoderSwitchEnable;
    protected VideoLiveFilterContext mFilterContext;
    protected AtomicBoolean mFirstEncoderDataOut;
    private int mFrameCnt;
    private int mFrameRate;
    private List<Integer> mFrameRateLister;
    private boolean mHasBFrame;
    private int mInputByteSize;
    protected Constant.EncoderInputMode mInputMode;
    private int mOutputByteSize;
    protected int mRetryCnt;
    protected int mStreamId;
    private YMFEncoderStatisticInfo mVideoPublishInfo;
    public boolean mbEncodingState;
    private boolean mbFirstFrame;
    private long mlastCountTime;
    private int statisticCnt;

    public interface IEncodeStateCallBack {
        void onEncodeError(String r1);
    }

    public interface IEncodedDataOutCallBack {
        void onFirstEncodedDataOut();

        void onNoEncodedDataOut();

        void onSwitchNewEncoderError();
    }

    public AbstractEncoderFilter() {
        this.mlastCountTime = System.currentTimeMillis();
        this.mInputByteSize = 0;
        this.mOutputByteSize = 0;
        this.mFrameCnt = 0;
        this.mBitRate = 0;
        this.mFrameRate = 0;
        this.mStreamId = 0;
        this.lastCapCountTime = 0;
        this.encodeTime = 0;
        this.mEncoderListener = null;
        this.mEncoderConfig = null;
        this.mRetryCnt = 0;
        this.mFilterContext = null;
        this.mbFirstFrame = true;
        this.mbEncodingState = false;
        this.mHasBFrame = false;
        this.mEncoderSwitchEnable = true;
        this.mEncodeParam = null;
        this.currentPrintTime = 0;
        this.lastPrintTime = 0;
        this.mEncodeFrameCount = 0;
        this.statisticCnt = 0;
        this.mFrameRateLister = new ArrayList();
        this.mBitrateRateLister = new ArrayList();
        this.mVideoPublishInfo = new YMFEncoderStatisticInfo(0);
        this.mFirstEncoderDataOut = new AtomicBoolean(false);
    }

    static /* synthetic */ IEncoderListener access$000(AbstractEncoderFilter r0) {
        return r0.mEncoderListener;
    }

    static /* synthetic */ boolean access$102(AbstractEncoderFilter r0, boolean r1) {
        r0.mEncoderSwitchEnable = r1;
        return r1;
    }

    public boolean checkEncodeUpdate(int r7, int r8, boolean r9, int r10, int r11, String r12, Constant.EncoderInputMode r13) {
        boolean r0 = false;
        if (this.mEncoderConfig.getEncodeHeight() == r8) goto L5;
    L8:
        YMFLog.info(this, "[Encoder ]", "checkEncodeUpdate:" + this.mEncoderConfig.getEncodeWidth() + "x" + this.mEncoderConfig.getEncodeHeight() + " -> " + r7 + "x" + r8);
        this.mEncoderConfig.setEncodeSize(r7, r8);
        boolean r14 = true;
    L10:
        if (this.mEncoderConfig.mLowDelay == r9) goto L13;
        YMFLog.info(this, "[Encoder ]", "checkEncodeUpdate lowDelay:" + this.mEncoderConfig.mLowDelay + " -> " + r9);
        this.mEncoderConfig.mLowDelay = r9;
        YMFStreamSyncSourceManager.getInstance().changeEncoderConfig();
        r14 = true;
    L13:
        if (this.mEncoderConfig.mBitRate == r11) goto L15;
        YMFLog.info(this, "[Encoder ]", "checkEncodeUpdate biteRate:" + this.mEncoderConfig.mBitRate + " -> " + r11);
        adjustBitRate((r11 + 999) / 1000);
        this.mEncoderConfig.mBitRate = r11;
    L16:
        VideoEncoderConfig r15 = this.mEncoderConfig;
        if (r15.mLowDelay == true) goto L19;
    L20:
        if (r15 == null) goto L27;
        String r16 = r15.mEncodeParameter;
        if (r16 == null) goto L27;
        if (r16.equals(r12) == true) goto L27;
        YMFLog.info(this, "[Encoder ]", "checkEncodeUpdate param:" + this.mEncoderConfig.mEncodeParameter + " -> " + r12);
        this.mEncoderConfig.mEncodeParameter = r12;
        r0 = true;
    L27:
        if (this.mInputMode == r13) goto L30;
        YMFLog.info(this, "[Encoder ]", "Encoder input mode change:" + this.mInputMode + " -> " + r13 + ", restart encoder.");
        this.mInputMode = r13;
        return true;
    L30:
        return r0;
    L19:
        if (r15.mEncodeType == VideoEncoderType.SOFT_ENCODER_X264) goto L27;
    L15:
        r0 = r14;
        goto L16
    L5:
        if (this.mEncoderConfig.getEncodeWidth() != r7) goto L8;
        r14 = false;
        goto L10
    }

    public boolean checkEncoderSwitch() {
        if (this.mFilterContext.mVideoEncoderConfig.mEncodeType.equals(getEncoderFilterType()) == false) goto L5;
        return false;
    L5:
        YMFLog.info(this, "[Encoder ]", "encoder switch, new encoder:%s", new Object[]{this.mFilterContext.mVideoEncoderConfig.mEncodeType});
        return true;
    }

    public IEncoderListener getEncoderListener() {
        return this.mEncoderListener;
    }

    public void handleCaptureFrameStats() {
        if ((System.currentTimeMillis() - this.lastCapCountTime) < 3000) goto L5;
        this.capFrameRate /= 3;
        YMFLog.info(this, "[Encoder ]", "encoded capture mFrameCnt:" + this.capFrameRate);
        this.lastCapCountTime = System.currentTimeMillis();
        this.capFrameRate = 0;
    L5:
        this.capFrameRate++;
    }

    public void handleEncodeResolution(int r3, int r4) {
        if (this.mEncoderListener == null) goto L6;
        YMFLog.info(this, "[Encoder ]", this.mVideoPublishInfo.mStreamId + " handleEncodeResolution:" + r3 + "x" + r4);
        this.mEncoderListener.onEncodeResolution(this.mVideoPublishInfo.mStreamId, r3, r4);
        return;
    }

    public void handleEncodedFrameStats(long r6, int r8, int r9) {
        if (this.mbFirstFrame == false) goto L8;
        if (this.mEncoderListener == null) goto L8;
        YMFLog.info(this, "[Encoder ]", "handleEncodedFrameStats onEncodeFirstFrame:" + r9);
        this.mEncoderListener.onEncodeFirstFrame();
    L8:
        if (this.mbEncodingState == true) goto L10;
        YMFLiveExceptionStat.getInstance().notifyException(YMFLiveExceptionType.AnchorStatus_BACK_TO_NORMAL);
        this.mbEncodingState = true;
    L10:
        this.mbFirstFrame = false;
        if (r9 != 5) goto L13;
        return;
    L13:
        if (r9 != 6) goto L16;
        return;
    L16:
        if (r9 == 2) goto L18;
    L22:
        this.mFrameCnt++;
        this.mOutputByteSize = (int) (((long) this.mOutputByteSize) + r6);
        this.mInputByteSize += r8;
        if (this.mlastCountTime != 0) goto L25;
        this.mlastCountTime = System.currentTimeMillis();
    L25:
        float r7 = (System.currentTimeMillis() - this.mlastCountTime) / 1000.0f;
        if (r7 < 1.0f) goto L37;
        this.mBitRate = (int) ((this.mOutputByteSize * 8) / r7);
        this.mFrameRate = (int) (this.mFrameCnt / r7);
        VideoDataStat.getInstance().setEncodeFrameRate(this.mFrameRate);
        if (this.mEncoderListener == null) goto L30;
        YMFEncoderStatisticInfo r10 = this.mVideoPublishInfo;
        r10.mBitRate = this.mBitRate;
        r10.mFrameRate = this.mFrameRate;
        r10.mStreamId = this.mStreamId;
        r10.mWidth = this.mEncoderConfig.getEncodeWidth();
        this.mVideoPublishInfo.mHeight = this.mEncoderConfig.getEncodeHeight();
        YMFEncoderStatisticInfo r11 = this.mVideoPublishInfo;
        r11.mEncoderType = this.mEncoderConfig.mEncodeType;
        this.mEncoderListener.onEncodeStat(r11);
    L30:
        this.mFrameRateLister.add(Integer.valueOf(this.mFrameRate));
        this.mBitrateRateLister.add(Integer.valueOf(this.mBitRate));
        this.mlastCountTime = System.currentTimeMillis();
        this.mOutputByteSize = 0;
        this.mInputByteSize = 0;
        this.mFrameCnt = 0;
        int r12 = this.statisticCnt;
        this.statisticCnt = r12 + 1;
        if (r12 < 3) goto L37;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
    L34:
        if (r13 >= this.mFrameRateLister.size()) goto L36;
        r14 = r14 + this.mBitrateRateLister.get(r13).intValue();
        r15 = r15 + this.mFrameRateLister.get(r13).intValue();
        r13 = r13 + 1;
        goto L34
    L36:
        int r16 = r14 / this.mFrameRateLister.size();
        int r17 = r15 / this.mFrameRateLister.size();
        VideoDataStat.getInstance().setEncodeFrameRate(r17);
        YMFLog.info(this, "[Encoder ]", "handleEncodedFrameStats 3s average encoded bitRate:" + r16 + ", mFrameCnt:" + r17);
        this.statisticCnt = 0;
        this.mBitrateRateLister.clear();
        this.mFrameRateLister.clear();
    L37:
        this.mRetryCnt = 0;
        return;
    L18:
        if (this.mHasBFrame == true) goto L22;
        YMFLog.info(this, "[Encoder ]", "handleEncodedFrameStats B frame enable");
        this.mHasBFrame = true;
        IEncoderListener r18 = this.mEncoderListener;
        if (r18 == null) goto L22;
        r18.onEncodeEncParam(this.mEncodeParam + ":haveBFrame:true");
        goto L22
    }

    public void handleEncoderSwitch() {
        if (this.mEncoderSwitchEnable == false) goto L6;
        YMFLog.info(this, "[Encoder ]", "encoder switch in AbstractEncoderFilter");
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this));
        return;
    }

    public void notifyEncoderParam(String r2) {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onEncodeEncParam(r2);
        return;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void reSetEncodingState() {
        this.mbEncodingState = false;
    }

    public void setEncodeCfg(VideoEncoderConfig r3) {
        YMFLog.info(this, "[Encoder ]", "setEncodeCfg:" + r3.toString());
        VideoEncoderConfig r0 = this.mEncoderConfig;
        if (r0 != null) goto L5;
        this.mEncoderConfig = new VideoEncoderConfig(r3);
        return;
    L5:
        r0.assign(r3);
    }

    public void setEncodeStateCallback(IEncodeStateCallBack r2) {
        this.mEncodeStateCallBack = r2;
        YMFLog.info(this, "[Encoder ]", "setEncodeStateCallback");
    }

    public void setEncodedCallback(IEncodedDataOutCallBack r2) {
        this.encodedCallBack = r2;
        YMFLog.info(this, "[Encoder ]", "setEncodedCallback");
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void setEncoderListener(IEncoderListener r1) {
        this.mEncoderListener = r1;
    }

    public void setStreamId(int r2) {
        this.mVideoPublishInfo = new YMFEncoderStatisticInfo(r2);
        this.mStreamId = r2;
    }
}
