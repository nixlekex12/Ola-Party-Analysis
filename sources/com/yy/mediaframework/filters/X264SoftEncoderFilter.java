package com.yy.mediaframework.filters;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.IMediaFilter;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.encoder.X264SoftEncoder;
import com.yy.mediaframework.gpuimage.adapter.GlTextureBlender;
import com.yy.mediaframework.gpuimage.adapter.GlTextureImageReader;
import com.yy.mediaframework.model.ByteVector;
import com.yy.mediaframework.model.ImageBufferPool;
import com.yy.mediaframework.model.JVideoEncodedData;
import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YUVImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.stat.UploadStatManager;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.stat.YMFLiveExceptionStat;
import com.yy.mediaframework.stat.YMFLiveExceptionType;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.utils.YMFSkipFrameTool;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"NewApi"})
public class X264SoftEncoderFilter extends AbstractEncoderFilter implements Runnable {
    private static String mEncoderNameCurrent;
    private long encodeTime;
    private AtomicBoolean mBSwitchHardEncoder;
    private long mBeginEncode;
    private AtomicInteger mBitRateReqInKbps;
    private ByteVector mBytesVector;
    private HashMap<Long, Long> mCachedPtsList;
    private int mCameraFacing;
    private String mConfigStr;
    private int mEncodeHeight;
    private int mEncodeWidth;
    private X264SoftEncoder mEncoder;
    private boolean mFirstFrameEncode;
    private boolean mFirstInputFrame;
    private GlTextureBlender mGLBlender;
    private GlTextureImageReader mGlImageReader;
    private String mGopParamStr;
    private volatile EncoderHandler mHandler;
    private String mHeightSteadyBitrateConfigStr;
    private int mHighStreamHight;
    private int mHighStreamWidth;
    private long mLastInputFramePts;
    private String mLowDelayConfigStr;
    private String mLowSteadyBitrateConfigStr;
    private int mLowStreamClipX;
    private int mLowStreamClipY;
    private int mLowStreamInputFrames;
    private int mLowStreamScaleHight;
    private int mLowStreamScaleWidth;
    private int mLowStreamSkipFrames;
    public YYMediaSample mPpsSample;
    private long mPreviousFramePts;
    private boolean mReady;
    private Object mReadyFence;
    private boolean mRunning;
    private YMFSkipFrameTool mSkipFrameTool;
    public YYMediaSample mSpecialEncodeConfigSample;
    public YYMediaSample mSpsSample;
    private String mSvcConfigStr;
    private AtomicInteger mSyncFrameCnt;
    private boolean mUseColorChart;
    private boolean mUseSpecialEncodeConfig;
    private ImageBufferPool mYUVImagePool;
    private long readPixelTime;

    private static class EncoderHandler extends Handler {
        private WeakReference<X264SoftEncoderFilter> mWeakEncoder;

        public EncoderHandler(X264SoftEncoderFilter r2) {
            this.mWeakEncoder = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            int r0 = r5.what;
            X264SoftEncoderFilter r1 = this.mWeakEncoder.get();
            if (r1 != null) goto L7;
            YMFLog.warn(this, "[Encoder ]", "handleMessage: encoder is null");
            return;
        L7:
            if (r0 != 1) goto L9;
            X264SoftEncoderFilter.access$000(r1, (YUVImageBuffer) r5.obj);
            return;
        L9:
            if (r0 == 2) goto L16;
            if (r0 != 3) goto L14;
            ((CountDownLatch) r5.obj).countDown();
            YMFLog.info(this, "[Encoder ]", "mHandler MSG_CHECK_IDLE !");
            return;
        L14:
            throw new RuntimeException("Unhandled msg what=" + r0);
        L16:
            if (Looper.myLooper() == null) goto L21;
            Looper.myLooper().quit();
            return;
        }
    }

    static {
        JVideoEncodedData.nativeClassInit();
        mEncoderNameCurrent = "X264Soft";
    }

    public X264SoftEncoderFilter(VideoLiveFilterContext r6) {
        this.mBitRateReqInKbps = new AtomicInteger(0);
        this.mConfigStr = "preset=yyveryfast:bframes=2:b-pyramid=none:threads=2:sliced-threads=0:rc-lookahead=0:sync-lookahead=1:mbtree=0:force-cfr=0:me=dia:chroma_me=0:psy=0:b-adapt=0:";
        this.mLowDelayConfigStr = "preset=yyveryfast:scenecut=0:bframes=0:b-adapt=0:b-pyramid=none:threads=2:sliced-threads=0:ref=2:subme=3:me=dia:analyse=i4x4,i8x8,p8x8,b8x8:direct=spatial:weightp=0:weightb=0:8x8dct=1:cabac=1:deblock=0,0:psy=0:trellis=0:aq-mode=0:rc-lookahead=0:sync-lookahead=0:mbtree=0:force-cfr=1:";
        this.mLowSteadyBitrateConfigStr = "preset=yy:scenecut=0:bframes=0:b-adapt=0:b-pyramid=none:threads=2:sliced-threads=0:ref=2:subme=6:me=hex:analyse=i4x4,i8x8,p8x8,p4x4,b8x8:direct=spatial:weightp=1:weightb=1:8x8dct=1:cabac=1:deblock=0,0:psy=0:trellis=0:aq-mode=0:rc-lookahead=0:sync-lookahead=0:mbtree=0:force-cfr=0:strict-vfr=1:strict-vfr-tol=0.02:strict-vfr-imar=1";
        this.mHeightSteadyBitrateConfigStr = "preset=yyveryfast:scenecut=0:bframes=0:b-adapt=0:b-pyramid=none:threads=2:sliced-threads=0:ref=1:subme=2:me=dia:analyse=i4x4,i8x8,p8x8,b8x8:direct=spatial:weightp=1:weightb=0:8x8dct=1:cabac=1:deblock=0,0:psy=0:trellis=0:aq-mode=0:rc-lookahead=0:sync-lookahead=0:mbtree=0:force-cfr=0:strict-vfr=1:strict-vfr-tol=0.02:strict-vfr-imar=1";
        this.mGopParamStr = "";
        this.mFirstFrameEncode = false;
        this.mYUVImagePool = null;
        this.mEncoder = null;
        this.mEncodeWidth = 0;
        this.mEncodeHeight = 0;
        this.mPreviousFramePts = 0;
        this.mReadyFence = new Object();
        this.mRunning = false;
        this.mGlImageReader = null;
        this.mGLBlender = null;
        this.encodeTime = 0;
        this.readPixelTime = 0;
        this.mSyncFrameCnt = new AtomicInteger(0);
        this.mCameraFacing = -1;
        this.mSvcConfigStr = "temporalnum=2:spatialid=1:annexg=1:";
        this.mSpsSample = new YYMediaSample();
        this.mPpsSample = new YYMediaSample();
        this.mUseColorChart = false;
        this.mSpecialEncodeConfigSample = new YYMediaSample();
        this.mUseSpecialEncodeConfig = false;
        this.mFirstInputFrame = false;
        this.mLastInputFramePts = 0;
        this.mLowStreamInputFrames = 0;
        this.mLowStreamSkipFrames = 0;
        this.mCachedPtsList = new HashMap();
        this.mBSwitchHardEncoder = new AtomicBoolean(false);
        this.mLowStreamScaleWidth = 0;
        this.mLowStreamScaleHight = 0;
        this.mHighStreamWidth = 0;
        this.mHighStreamHight = 0;
        this.mLowStreamClipX = 0;
        this.mLowStreamClipY = 0;
        this.mBytesVector = null;
        this.mBeginEncode = 0;
        this.mFilterContext = r6;
        YMFLog.info(this, "[Encoder ]", "X264SoftEncoderFilter construct!!");
    }

    static /* synthetic */ void access$000(X264SoftEncoderFilter r0, YUVImageBuffer r1) {
        r0.handleFrameAvailable(r1);
    }

    static /* synthetic */ void access$100(X264SoftEncoderFilter r0) {
        r0.destroyGlElementEnv();
    }

    private void convertHighStreamToLowStream(YYMediaSample r17, YUVImageBuffer r18) {
        YMFImageBuffer r2 = r17.mI420;
        int r3 = this.mHighStreamWidth;
        int r4 = r2.mWidth;
        if (r3 == r4) goto L5;
    L6:
        int r5 = r17.mEncodeWidth;
        double r6 = (((double) r5) * 1.0d) / ((double) r4);
        int r9 = r17.mEncodeHeight;
        int r7 = r2.mHeight;
        double r10 = (((double) r9) * 1.0d) / ((double) r7);
        if (r6 < r10) goto L9;
        this.mLowStreamScaleHight = ((int) ((r6 * ((double) r17.mHeight)) + 0.5d)) & (-2);
        this.mLowStreamScaleWidth = r5;
    L10:
        this.mHighStreamWidth = r4;
        this.mHighStreamHight = r7;
        this.mLowStreamClipX = ((this.mLowStreamScaleWidth - r5) / 2) & (-2);
        this.mLowStreamClipY = ((this.mLowStreamScaleHight - r9) / 2) & (-2);
        YMFLog.info(this, IMediaFilter.TAG, " buffer mode clip" + this.mHighStreamWidth + "x" + this.mHighStreamHight + "->" + this.mLowStreamScaleWidth + "x" + this.mLowStreamScaleHight + " ; <" + this.mLowStreamClipX + "," + this.mLowStreamClipY + "," + r17.mEncodeWidth + "," + r17.mEncodeHeight + ">");
    L12:
        if (this.mBytesVector != null) goto L14;
        this.mBytesVector = new ByteVector(((this.mHighStreamWidth * this.mHighStreamHight) * 3) / 2);
    L14:
        this.mBytesVector.reserve(((this.mHighStreamWidth * this.mHighStreamHight) * 3) / 2);
        byte[] r8 = r17.mI420.mData.array();
        int r11 = r17.mI420.mData.arrayOffset();
        YMFImageBuffer r12 = r17.mI420;
        ImageUtil.I420Scale(r8, r11, r12.mWidth, r12.mHeight, this.mBytesVector.getBytes(), this.mLowStreamScaleWidth, this.mLowStreamScaleHight, 0, false);
        ImageUtil.ConvertToI420Ex(this.mBytesVector.getBytes(), r17.mI420.mData.arrayOffset(), ((this.mLowStreamScaleWidth * this.mLowStreamScaleHight) * 3) / 2, r18.mDataBuffer.array(), 0, this.mLowStreamClipX, this.mLowStreamClipY, this.mLowStreamScaleWidth, this.mLowStreamScaleHight, r17.mEncodeWidth, r17.mEncodeHeight, 0, 2);
        this.mBytesVector.clear();
        return;
    L9:
        this.mLowStreamScaleWidth = ((int) ((r10 * ((double) r17.mWidth)) + 0.5d)) & (-2);
        this.mLowStreamScaleHight = r9;
        goto L10
    L5:
        if (this.mHighStreamHight == r2.mHeight) goto L12;
        goto L6
    }

    private void destroyGlElementEnv() {
        GlTextureImageReader r0 = this.mGlImageReader;
        if (r0 == null) goto L5;
        r0.destroy();
        this.mGlImageReader = null;
    L5:
        GlTextureBlender r1 = this.mGLBlender;
        if (r1 == null) goto L9;
        r1.destroy();
        this.mGLBlender = null;
        return;
    }

    private String genGopParamStr(int r3) {
        return "keyint=" + r3 + ":min-keyint=" + r3 + ":";
    }

    public static String getEncoderName() {
        return mEncoderNameCurrent;
    }

    private void handleFrameAvailable(YUVImageBuffer r15) {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
    L113:
        th = move-exception;
        throw th;
    L5:
        if (this.mEncoder != null) goto L9;
        YMFLog.error(this, "[Encoder ]", "handleFrameAvailable encoder is null!");     // Catch: Throwable -> L113
        monitor-exit(r0);     // Catch: Throwable -> L113
        return;
    L9:
        int r1 = this.mEncodeWidth;     // Catch: Throwable -> L113
        int r2 = r15.mWidth;     // Catch: Throwable -> L113
        if (r1 == r2) goto L12;
    L13:
        handleEncodeResolution(r2, r15.mHeight);     // Catch: Throwable -> L113
        this.mEncodeWidth = r15.mWidth;     // Catch: Throwable -> L113
        this.mEncodeHeight = r15.mHeight;     // Catch: Throwable -> L113
    L15:
        if (this.mBSwitchHardEncoder.get() == false) goto L20;
        YMFLog.warn(this, "[Encoder ]", "Switch to HardEncoder!");     // Catch: Throwable -> L113
        monitor-exit(r0);     // Catch: Throwable -> L113
        return;
    L20:
        if (this.mFilterContext.getLiveMode() == LiveSessionType.LIVE_MODE_NORMAL) goto L22;
    L30:
        int r4 = 0;
        if (checkEncodeUpdate(r15.mWidth, r15.mHeight, r15.mLowDelay, r15.mFrameRate, r15.mBitRate, r15.mEncodeParameter, this.mInputMode) == false) goto L54;
        Object r3 = this.mReadyFence;     // Catch: Throwable -> L113
        monitor-enter(r3);     // Catch: Throwable -> L113
        String r5 = this.mEncoderConfig.mEncodeParameter;     // Catch: Throwable -> L51
        if (r5 != null) goto L37;
    L38:
        this.mEncoderConfig.mEncodeParameter = this.mConfigStr;     // Catch: Throwable -> L51
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this));     // Catch: Throwable -> L51
    L39:
        VideoEncoderConfig r6 = this.mEncoderConfig;     // Catch: Throwable -> L51
        if (r6.mLowDelay == true) goto L42;
    L47:
        YMFLog.info(this, "[Encoder ]", "config changed, restart the encoder!! config:" + this.mEncoderConfig.toString());     // Catch: Throwable -> L51
        this.mBitRateReqInKbps.set(this.mEncoderConfig.mBitRate / 1000);     // Catch: Throwable -> L51
        X264SoftEncoder.destroyEncoder(this.mEncoder);     // Catch: Throwable -> L51
        X264SoftEncoder r7 = X264SoftEncoder.createEncoder();     // Catch: Throwable -> L51
        this.mEncoder = r7;     // Catch: Throwable -> L51
        r7.setSteadyBitrateControl(false);     // Catch: Throwable -> L51
        this.mEncoder.initEncoder(this.mEncoderConfig);     // Catch: Throwable -> L51
        this.mFirstInputFrame = false;     // Catch: Throwable -> L51
        this.mCachedPtsList.clear();     // Catch: Throwable -> L51
        this.mEncodeParam = this.mEncoderConfig.toString();     // Catch: Throwable -> L51
        monitor-exit(r3);     // Catch: Throwable -> L51
        this.mFilterContext.getEncodeParamTipsMgr().setEncoderParam(this.mFilterContext.getVideoEncoderConfig().toString() + ", localConfig:" + this.mEncodeParam);     // Catch: Throwable -> L113
        goto L54
    L42:
        if (r6.mEncodeParameter.contains("annexg") == false) goto L45;
        VideoEncoderConfig r8 = this.mEncoderConfig;     // Catch: Throwable -> L51
        String r9 = this.mLowDelayConfigStr + this.mSvcConfigStr + this.mGopParamStr;     // Catch: Throwable -> L51
    L44:
        r8.mEncodeParameter = r9;     // Catch: Throwable -> L51
        YMFLog.info(this, "[Encoder ]", "X264 handleFrame lowDelay, config:" + this.mEncoderConfig.mEncodeParameter);     // Catch: Throwable -> L51
        goto L47
    L45:
        r8 = this.mEncoderConfig;     // Catch: Throwable -> L51
        r9 = this.mLowDelayConfigStr + this.mGopParamStr;     // Catch: Throwable -> L51
        goto L44
    L37:
        if (r5.isEmpty() == false) goto L39;
    L51:
        th = move-exception;
        throw th;     // Catch: Throwable -> L113
    L54:
        long r10 = System.currentTimeMillis();     // Catch: Throwable -> L113
        if (this.mFilterContext.isUseYuvCapture() == true) goto L61;
        if (this.mFirstInputFrame == true) goto L59;
        this.mCachedPtsList.put(Long.valueOf(r15.mPts), Long.valueOf(1000 / this.mEncoderConfig.mFrameRate));     // Catch: Throwable -> L113
        this.mLastInputFramePts = r15.mPts;     // Catch: Throwable -> L113
        this.mFirstInputFrame = true;     // Catch: Throwable -> L113
        goto L61
    L59:
        this.mCachedPtsList.put(Long.valueOf(r15.mPts), Long.valueOf(r15.mPts - this.mLastInputFramePts));     // Catch: Throwable -> L113
        this.mLastInputFramePts = r15.mPts;     // Catch: Throwable -> L113
    L61:
        if (this.mSyncFrameCnt.get() <= 0) goto L63;
        JVideoEncodedData[] r11 = this.mEncoder.encode(r15.mDataBuffer, r15.mPts, 4);     // Catch: Throwable -> L113
        this.mSyncFrameCnt.decrementAndGet();     // Catch: Throwable -> L113
    L65:
        if (this.mFirstFrameEncode == true) goto L67;
        YMFLiveUsrBehaviorStat.getInstance().notifyFirstFrameEncode(r15.mPts);     // Catch: Throwable -> L113
        this.mFirstFrameEncode = true;     // Catch: Throwable -> L113
    L67:
        long r12 = System.currentTimeMillis();     // Catch: Throwable -> L113
        YMFLiveStatisticManager.getInstance().calcPureEncodeLatency(this.mBeginEncode);     // Catch: Throwable -> L113
        if ((System.currentTimeMillis() - this.encodeTime) < 3000) goto L70;
        YMFLog.info(this, "[Encoder ]", "processMediaSample encode time:" + (r12 - r10));     // Catch: Throwable -> L113
        this.encodeTime = System.currentTimeMillis();     // Catch: Throwable -> L113
    L70:
        if (r11 != null) goto L81;
        if (this.encodedCallBack != null) goto L74;
    L76:
        YMFLog.error(this, "[Encoder ]", "outputVideoArray null!");     // Catch: Throwable -> L113
    L77:
        this.mYUVImagePool.freeBuffer(r15);     // Catch: Throwable -> L113
        monitor-exit(r0);     // Catch: Throwable -> L113
        return;
    L74:
        if (this.mFirstEncoderDataOut.get() == true) goto L76;
        this.encodedCallBack.onNoEncodedDataOut();     // Catch: Throwable -> L113
        YMFLog.info(this, "[Encoder ]", "encodedCallBack onNoEncodedDataOut!");     // Catch: Throwable -> L113
        goto L77
    L81:
        if (this.mFirstEncoderDataOut.get() == true) goto L85;
        this.mFirstEncoderDataOut.set(true);     // Catch: Throwable -> L113
        AbstractEncoderFilter.IEncodedDataOutCallBack r13 = this.encodedCallBack;     // Catch: Throwable -> L113
        if (r13 == null) goto L85;
        r13.onFirstEncodedDataOut();     // Catch: Throwable -> L113
        YMFLog.info(this, "[Encoder ]", "encodedCallBack onFirstEncodedDataOut!");     // Catch: Throwable -> L113
    L85:
        YMFLiveStatisticManager.getInstance().endEncode(r15.mStreamId, r15.mPts);     // Catch: Throwable -> L113
        int r14 = 0;
    L87:
        if (r14 >= r11.length) goto L108;
        JVideoEncodedData r16 = r11[r14];     // Catch: Throwable -> L113
        r16.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;     // Catch: Throwable -> L113
        YYMediaSample r17 = r16.toYYMediaSample();     // Catch: Throwable -> L113
        int r18 = r17.mFrameType;     // Catch: Throwable -> L113
        if (r18 != 5) goto L93;
        YYMediaSample r19 = this.mSpsSample;     // Catch: Throwable -> L113
    L91:
        r19.assigne(r17);     // Catch: Throwable -> L113
    L103:
        r17.mStreamId = r15.mStreamId;     // Catch: Throwable -> L113
        r17.mWidth = r15.mWidth;     // Catch: Throwable -> L113
        r17.mHeight = r15.mHeight;     // Catch: Throwable -> L113
        if (r17.mFrameType != 0) goto L106;
        r17.mFrameType = 4;     // Catch: Throwable -> L113
    L106:
        deliverToDownStream(r17);     // Catch: Throwable -> L113
        handleEncodedFrameStats(r11[r14].mDataLen, r15.mDataBuffer.array().length, r17.mFrameType);     // Catch: Throwable -> L113
        r17.decRef();     // Catch: Throwable -> L113
        r14 = r14 + 1;     // Catch: Throwable -> L113
        goto L87
    L93:
        if (r18 != 6) goto L96;
        r19 = this.mPpsSample;     // Catch: Throwable -> L113
        goto L91
    L96:
        if (this.mGlImageReader.mGlPboSupported == false) goto L103;
        if (this.mFilterContext.isUseYuvCapture() == true) goto L103;
        r17.isUsePbo = true;     // Catch: Throwable -> L113
        if (this.mCachedPtsList.get(Long.valueOf(r17.mYYPtsMillions)) == null) goto L102;
        r17.mFrameDeltaDts = this.mCachedPtsList.get(Long.valueOf(r17.mYYPtsMillions)).longValue();     // Catch: Throwable -> L113
        goto L103
    L102:
        YMFLog.error(null, "[Encoder ]", "mCachedPtsList error get null");     // Catch: Throwable -> L113
    L108:
        if (r4 >= r11.length) goto L110;
        r11[r4].releaseVideoByteBuffer();     // Catch: Throwable -> L113
        r4 = r4 + 1;     // Catch: Throwable -> L113
        goto L108
    L110:
        this.mYUVImagePool.freeBuffer(r15);     // Catch: Throwable -> L113
        monitor-exit(r0);     // Catch: Throwable -> L113
        return;
    L63:
        r11 = this.mEncoder.encode(r15.mDataBuffer, r15.mPts, 255);     // Catch: Throwable -> L113
        goto L65
    L22:
        if (this.mFilterContext.getColorChartLiveEnable() == true) goto L30;
        if (this.mUseSpecialEncodeConfig == true) goto L30;
        if (checkEncoderSwitch() == false) goto L30;
        this.mBSwitchHardEncoder.set(true);     // Catch: Throwable -> L113
        handleEncoderSwitch();     // Catch: Throwable -> L113
        monitor-exit(r0);     // Catch: Throwable -> L113
        return;
    L12:
        if (this.mEncodeHeight == r15.mHeight) goto L15;
        goto L13
    }

    private boolean skipFrame(long r3) {
        YMFSkipFrameTool r0 = this.mSkipFrameTool;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (this.mEncoderConfig == null) goto L14;
        int r1 = r0.getTargetFrameRate();
        int r2 = this.mEncoderConfig.mFrameRate;
        if (r1 == r2) goto L11;
        this.mSkipFrameTool.updateTargetFrameRate(r2);
    L11:
        return this.mSkipFrameTool.skipCurrentFrame(r3);
    L14:
        return false;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void adjustBitRate(int r4) {
        if (this.mBitRateReqInKbps.get() != r4) goto L6;
        YMFLog.info(this, "[Encoder ]", "original bitrate is" + r4 + " already");
        return;
    L6:
        YMFLog.info(this, "[Encoder ]", "adjustBitRate, target bitRate:" + r4);
        this.mBitRateReqInKbps.set(r4);
        Object r5 = this.mReadyFence;
        monitor-enter(r5);
        X264SoftEncoder r0 = this.mEncoder;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        r0.adjustBitRate(this.mBitRateReqInKbps.get());     // Catch: Throwable -> L13
    L11:
        monitor-exit(r5);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void createGlElementEnvOnly() {
        long r0 = System.currentTimeMillis();
        this.mGlImageReader = new GlTextureImageReader(this.mFilterContext.getAndroidContext(), this.mFilterContext.getVideoEncoderConfig().getEncodeWidth(), this.mFilterContext.getVideoEncoderConfig().getEncodeHeight());
        this.mGLBlender = new GlTextureBlender(this.mFilterContext);
        YMFLog.info(this, "[Encoder ]", "createGlElementEnv success, cost time :" + (System.currentTimeMillis() - r0));
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void destoryGlElementEnvOnly() {
        final CountDownLatch r0 = new CountDownLatch(1);
        if (this.mFilterContext.getGLManager().checkSameThread() == true) goto L9;
        this.mFilterContext.getGLManager().getHandler().post(new AnonymousClass2(this, r0));
        r0.await();     // Catch: InterruptedException -> L7
        return;
    L7:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "stopEncoderAsyenc  .barrier.await exception:" + e.toString());
        return;
    L9:
        destroyGlElementEnv();
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public boolean getCacheEncodedData() {
        CountDownLatch r1 = new CountDownLatch(1);
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, r1));
        r1.await();     // Catch: InterruptedException -> L5
    L7:
        X264SoftEncoder r2 = this.mEncoder;
        int r3 = 0;
        if (r2 == null) goto L36;
        JVideoEncodedData[] r4 = r2.getCacheEncodedData();
        if (r4 != null) goto L13;
        YMFLog.warn(this, "[Encoder ]", "getCacheEncodedData no cache Encoded Data!");
        return false;
    L13:
        int r5 = 0;
    L15:
        if (r5 >= r4.length) goto L33;
        JVideoEncodedData r6 = r4[r5];
        r6.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        YYMediaSample r7 = r6.toYYMediaSample();
        YMFLog.info(this, "[Encoder ]", "getCacheEncodedData pts:" + r7.mYYPtsMillions + " dts:" + r7.mDtsMillions + " gap:" + (r7.mYYPtsMillions - r7.mDtsMillions) + " frameType:" + r7.mFrameType);
        int r8 = r7.mFrameType;
        if (r8 != 5) goto L21;
        YYMediaSample r9 = this.mSpsSample;
    L19:
        r9.assigne(r7);
    L31:
        deliverToDownStream(r7);
        handleEncodedFrameStats(r4[r5].mDataLen, 0, r7.mFrameType);
        r7.decRef();
        r5 = r5 + 1;
        goto L15
    L21:
        if (r8 != 6) goto L24;
        r9 = this.mPpsSample;
        goto L19
    L24:
        if (this.mGlImageReader.mGlPboSupported == false) goto L31;
        if (this.mFilterContext.isUseYuvCapture() == true) goto L31;
        r7.isUsePbo = true;
        if (this.mCachedPtsList.get(Long.valueOf(r7.mYYPtsMillions)) == null) goto L30;
        r7.mFrameDeltaDts = this.mCachedPtsList.get(Long.valueOf(r7.mYYPtsMillions)).longValue();
        goto L31
    L30:
        YMFLog.error(null, "[Encoder ]", "mCachedPtsList error get null");
    L33:
        if (r3 >= r4.length) goto L35;
        r4[r3].releaseVideoByteBuffer();
        r3 = r3 + 1;
        goto L33
    L35:
        return true;
    L36:
        return false;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "getCacheEncodedData exception:" + e.toString());
        goto L7
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public VideoEncoderType getEncoderFilterType() {
        return VideoEncoderType.SOFT_ENCODER_X264;
    }

    public boolean isRecording() {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
        boolean r1 = this.mRunning;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r13, Object r14) {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
    L49:
        th = move-exception;
        throw th;
    L5:
        if (this.mReady == true) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L49
        return false;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L49
        if (this.mUseSpecialEncodeConfig == false) goto L14;
        return processMediaSampleEx2(r13, r14);
    L14:
        if (r13.mImageFormat == 2) goto L16;
        YMFLiveStatisticManager.getInstance().beginEncode(r13.mStreamId, r13.mYYPtsMillions);
        long r1 = System.currentTimeMillis();
        this.mBeginEncode = r1;
        this.mFilterContext.getVideoEncoderConfig();
        int r15 = r13.mMasterTextureId;
        GlTextureBlender r3 = this.mGLBlender;
        if (r3 == null) goto L27;
        int r16 = this.mFilterContext.getWatermarkTextureID();
        int r5 = this.mFilterContext.getDynamicTextureID();
        if (this.mFilterContext.getPictureInPictureFlag() == true) goto L22;
    L24:
        boolean r6 = false;
    L25:
        r15 = r3.blend(r13, r16, r5, r6);
        r13.mBlenderTextureId = r15;
        goto L27
    L22:
        if (this.mFilterContext.getSwithPictureFlag() == false) goto L24;
        r6 = true;
    L27:
        if (this.mGlImageReader != null) goto L29;
        this.mGlImageReader = new GlTextureImageReader(this.mFilterContext.getAndroidContext(), this.mFilterContext.getVideoEncoderConfig().getEncodeWidth(), this.mFilterContext.getVideoEncoderConfig().getEncodeHeight());
        YMFLog.info(this, "[Encoder ]", "new GlTextureImageReader OK!");
    L29:
        byte[] r17 = this.mGlImageReader.read(r15, r13.mEncodeWidth, r13.mEncodeHeight);
        if (r17 != null) goto L32;
        return false;
    L32:
        long r7 = System.currentTimeMillis();
        Object r4 = this.mReadyFence;
        monitor-enter(r4);
        YUVImageBuffer r8 = (YUVImageBuffer) this.mYUVImagePool.newBuffer(r13.mEncodeWidth, r13.mEncodeHeight);     // Catch: Throwable -> L46
        if (r8 != null) goto L39;
        YMFLog.warn(this, "[Encoder ]", "ByteBufferPool is empty!");     // Catch: Throwable -> L46
        monitor-exit(r4);     // Catch: Throwable -> L46
        return false;
    L39:
        long r9 = System.currentTimeMillis();     // Catch: Throwable -> L46
        ImageUtil.RBGAtoYUV(r17, r13.mEncodeWidth, r13.mEncodeHeight, r8.mDataBuffer.array());     // Catch: Throwable -> L46
        long r10 = System.currentTimeMillis();     // Catch: Throwable -> L46
        r8.mPts = r13.mYYPtsMillions;     // Catch: Throwable -> L46
        r8.mFrameRate = this.mFilterContext.getVideoEncoderConfig().mFrameRate;     // Catch: Throwable -> L46
        r8.mBitRate = this.mFilterContext.getVideoEncoderConfig().mBitRate;     // Catch: Throwable -> L46
        r8.mLowDelay = this.mFilterContext.getVideoEncoderConfig().mLowDelay;     // Catch: Throwable -> L46
        r8.mEncodeParameter = this.mFilterContext.getVideoEncoderConfig().mEncodeParameter;     // Catch: Throwable -> L46
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, r8));     // Catch: Throwable -> L46
        monitor-exit(r4);     // Catch: Throwable -> L46
        if ((System.currentTimeMillis() - this.readPixelTime) < 3000) goto L44;
        YMFLog.info(this, "[Encoder ]", "processMediaSample read pixel buffer time:" + (r7 - r1));
        YMFLog.info(this, "[Encoder ]", "processMediaSample trans rgb2yuv time:" + (r10 - r9));
        this.readPixelTime = System.currentTimeMillis();
    L44:
        handleCaptureFrameStats();
        return true;
    L46:
        th = move-exception;
        throw th;
    L16:
        return processMediaSampleEx(r13, r14);
    }

    public boolean processMediaSampleEx(YYMediaSample r7, Object r8) {
        Object r9 = this.mReadyFence;
        monitor-enter(r9);
        YUVImageBuffer r0 = (YUVImageBuffer) this.mYUVImagePool.newBuffer(r7.mEncodeWidth, r7.mEncodeHeight);     // Catch: Throwable -> L13
        if (r0 != null) goto L9;
        YMFLog.warn(this, "[Encoder ]", "ByteBufferPool is empty!");     // Catch: Throwable -> L13
        monitor-exit(r9);     // Catch: Throwable -> L13
        return false;
    L9:
        YMFLiveStatisticManager.getInstance().beginEncode(r7.mStreamId, r7.mYYPtsMillions);     // Catch: Throwable -> L13
        System.arraycopy(r7.mI420.mData.array(), r7.mI420.mData.arrayOffset(), r0.mDataBuffer.array(), 0, r0.mDataBuffer.array().length);     // Catch: Throwable -> L13
        r0.mPts = r7.mYYPtsMillions;     // Catch: Throwable -> L13
        r0.mFrameRate = this.mFilterContext.getVideoEncoderConfig().mFrameRate;     // Catch: Throwable -> L13
        r0.mBitRate = this.mFilterContext.getVideoEncoderConfig().mBitRate;     // Catch: Throwable -> L13
        r0.mLowDelay = this.mFilterContext.getVideoEncoderConfig().mLowDelay;     // Catch: Throwable -> L13
        r0.mEncodeParameter = this.mFilterContext.getVideoEncoderConfig().mEncodeParameter;     // Catch: Throwable -> L13
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, r0));     // Catch: Throwable -> L13
        monitor-exit(r9);     // Catch: Throwable -> L13
        handleCaptureFrameStats();
        return false;
    L13:
        th = move-exception;
        throw th;
    }

    public boolean processMediaSampleEx2(YYMediaSample r16, Object r17) {
        this.mLowStreamInputFrames++;
        if (skipFrame(r16.mYYPtsMillions) == false) goto L8;
        this.mLowStreamSkipFrames++;
        if (this.mLowStreamInputFrames <= 40) goto L7;
        YMFLog.info(this, "[Encoder ]", r16.mYYPtsMillions + " lowStream IN:" + this.mLowStreamInputFrames + ",skip:" + this.mLowStreamSkipFrames);
        this.mLowStreamSkipFrames = 0;
        this.mLowStreamInputFrames = 0;
    L7:
        return true;
    L8:
        int r2 = r16.mImageFormat;
        if (r2 == 2) goto L45;
        if (r2 == 1) goto L45;
        this.mSpecialEncodeConfigSample.assigne(r16);
        YYMediaSample r0 = this.mSpecialEncodeConfigSample;
        r0.mEncodeWidth = this.mEncodeWidth;
        r0.mEncodeHeight = this.mEncodeHeight;
        r0.mStreamId = this.mStreamId;
        YMFLiveStatisticManager.getInstance().beginEncode(this.mSpecialEncodeConfigSample.mStreamId, r0.mYYPtsMillions);
        long r5 = System.currentTimeMillis();
        int r3 = r0.mMasterTextureId;
        GlTextureBlender r7 = this.mGLBlender;
        if (r7 == null) goto L22;
        int r4 = this.mFilterContext.getWatermarkTextureID();
        int r8 = this.mFilterContext.getDynamicTextureID();
        if (this.mFilterContext.getPictureInPictureFlag() == true) goto L17;
    L19:
        boolean r9 = false;
    L20:
        r3 = r7.blend(r0, r4, r8, r9);
        r0.mBlenderTextureId = r3;
        goto L22
    L17:
        if (this.mFilterContext.getSwithPictureFlag() == false) goto L19;
        r9 = true;
    L22:
        if (this.mGlImageReader != null) goto L24;
        this.mGlImageReader = new GlTextureImageReader(this.mFilterContext.getAndroidContext(), this.mEncoderConfig.getEncodeWidth(), this.mEncoderConfig.getEncodeHeight());
        YMFLog.info(this, "[Encoder ]", "new GlTextureImageReader OK!");
    L24:
        byte[] r6 = this.mGlImageReader.read(r3, r0.mEncodeWidth, r0.mEncodeHeight);
        if (r6 != null) goto L27;
        return false;
    L27:
        long r10 = System.currentTimeMillis();
        Object r11 = this.mReadyFence;
        monitor-enter(r11);
        YUVImageBuffer r12 = (YUVImageBuffer) this.mYUVImagePool.newBuffer(r0.mEncodeWidth, r0.mEncodeHeight);     // Catch: Throwable -> L41
        if (r12 != null) goto L34;
        YMFLog.warn(this, "[Encoder ]", "ByteBufferPool is empty!");     // Catch: Throwable -> L41
        monitor-exit(r11);     // Catch: Throwable -> L41
        return false;
    L34:
        long r13 = System.currentTimeMillis();     // Catch: Throwable -> L41
        ImageUtil.RBGAtoYUV(r6, r0.mEncodeWidth, r0.mEncodeHeight, r12.mDataBuffer.array());     // Catch: Throwable -> L41
        long r14 = System.currentTimeMillis();     // Catch: Throwable -> L41
        r12.mWidth = r0.mEncodeWidth;     // Catch: Throwable -> L41
        r12.mHeight = r0.mEncodeHeight;     // Catch: Throwable -> L41
        r12.mStreamId = r0.mStreamId;     // Catch: Throwable -> L41
        r12.mPts = r0.mYYPtsMillions;     // Catch: Throwable -> L41
        r12.mFrameRate = this.mEncoderConfig.getFrameRate();     // Catch: Throwable -> L41
        r12.mBitRate = this.mEncoderConfig.getBitRate();     // Catch: Throwable -> L41
        VideoEncoderConfig r1 = this.mEncoderConfig;     // Catch: Throwable -> L41
        r12.mLowDelay = r1.mLowDelay;     // Catch: Throwable -> L41
        r12.mEncodeParameter = r1.mEncodeParameter;     // Catch: Throwable -> L41
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, r12));     // Catch: Throwable -> L41
        monitor-exit(r11);     // Catch: Throwable -> L41
        if ((System.currentTimeMillis() - this.readPixelTime) < 3000) goto L39;
        YMFLog.info(this, "[Encoder ]", "processMediaSampleEx2 read pixel time:" + (r10 - r5) + " rgb2yuv time:" + (r14 - r13));
        this.readPixelTime = System.currentTimeMillis();
    L39:
        handleCaptureFrameStats();
        return true;
    L41:
        th = move-exception;
        throw th;
    L45:
        return processMediaSampleEx3(r16, r17);
    }

    public boolean processMediaSampleEx3(YYMediaSample r10, Object r11) {
        int r12 = r10.mImageFormat;
        if (r12 == 2) goto L5;
        if (r12 == 1) goto L5;
    L10:
        this.mSpecialEncodeConfigSample.assigne(r10);
        YYMediaSample r13 = this.mSpecialEncodeConfigSample;
        r13.mEncodeWidth = this.mEncodeWidth;
        r13.mEncodeHeight = this.mEncodeHeight;
        r13.mStreamId = this.mStreamId;
        r13.mNV12 = r10.mNV12;
        r13.mI420 = r10.mI420;
        UploadStatManager.getInstance().beginEncode((int) r13.mYYPtsMillions);
        Object r14 = this.mReadyFence;
        monitor-enter(r14);
        YUVImageBuffer r2 = (YUVImageBuffer) this.mYUVImagePool.newBuffer(r13.mEncodeWidth, r13.mEncodeHeight);     // Catch: Throwable -> L24
        if (r2 != null) goto L17;
        YMFLog.warn(this, "[Encoder ]", "ByteBufferPool is empty!");     // Catch: Throwable -> L24
        monitor-exit(r14);     // Catch: Throwable -> L24
        return false;
    L17:
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L24
        convertHighStreamToLowStream(r13, r2);     // Catch: Throwable -> L24
        long r5 = System.currentTimeMillis();     // Catch: Throwable -> L24
        r2.mWidth = r13.mEncodeWidth;     // Catch: Throwable -> L24
        r2.mHeight = r13.mEncodeHeight;     // Catch: Throwable -> L24
        r2.mStreamId = r13.mStreamId;     // Catch: Throwable -> L24
        r2.mPts = r13.mYYPtsMillions;     // Catch: Throwable -> L24
        r2.mFrameRate = this.mEncoderConfig.getFrameRate();     // Catch: Throwable -> L24
        r2.mBitRate = this.mEncoderConfig.getBitRate();     // Catch: Throwable -> L24
        VideoEncoderConfig r15 = this.mEncoderConfig;     // Catch: Throwable -> L24
        r2.mLowDelay = r15.mLowDelay;     // Catch: Throwable -> L24
        r2.mEncodeParameter = r15.mEncodeParameter;     // Catch: Throwable -> L24
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, r2));     // Catch: Throwable -> L24
        monitor-exit(r14);     // Catch: Throwable -> L24
        if ((System.currentTimeMillis() - this.readPixelTime) < 3000) goto L22;
        YMFLog.info(this, "[Encoder ]", "processMediaSampleEx3 I420Sacle time:" + (r5 - r3));
        this.readPixelTime = System.currentTimeMillis();
    L22:
        handleCaptureFrameStats();
        return true;
    L24:
        th = move-exception;
        throw th;
    L5:
        YMFImageBuffer r16 = r10.mI420;
        if (r16 != null) goto L8;
    L27:
        return false;
    L8:
        if (r16.mData != null) goto L10;
        goto L10
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void requestSyncFrame() {
        YMFLog.info(this, "[Encoder ]", "requestSyncFrame");
        this.mSyncFrameCnt.addAndGet(1);
    }

    @Override // java.lang.Runnable
    public void run() {
        YMFLog.info(this, "[Encoder ]", "run before prepare");
        Looper.prepare();
        Object r2 = this.mReadyFence;     // Catch: Throwable -> L19
        monitor-enter(r2);     // Catch: Throwable -> L19
        this.mHandler = new EncoderHandler(this);     // Catch: Throwable -> L16
        this.mReady = true;     // Catch: Throwable -> L16
        this.mReadyFence.notify();     // Catch: Throwable -> L16
        YMFLog.info(this, "[Encoder ]", "run notify ready");     // Catch: Throwable -> L16
        monitor-exit(r2);     // Catch: Throwable -> L16
        Looper.loop();     // Catch: Throwable -> L19
        YMFLog.info(this, "[Encoder ]", "x264 encoder thread exiting");
        Object r3 = this.mReadyFence;
        monitor-enter(r3);
        this.mRunning = false;     // Catch: Throwable -> L13
        this.mReady = false;     // Catch: Throwable -> L13
        this.mHandler = null;     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        YMFLog.error(this, "[Encoder ]", "x264 encoder thread run exception:" + th.getMessage());     // Catch: Throwable -> L29
        YMFLiveExceptionStat.getInstance().notifyException(YMFLiveExceptionType.AnchorStatus_ENCODE_ERROR);     // Catch: Throwable -> L29
        this.mbEncodingState = false;     // Catch: Throwable -> L29
        YMFLog.info(this, "[Encoder ]", "x264 encoder thread exiting");
        monitor-enter(this.mReadyFence);
        this.mRunning = false;     // Catch: Throwable -> L26
        this.mReady = false;     // Catch: Throwable -> L26
        this.mHandler = null;     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        throw th;
    L29:
        th = move-exception;
        YMFLog.info(this, "[Encoder ]", "x264 encoder thread exiting");
        monitor-enter(this.mReadyFence);
        this.mRunning = false;     // Catch: Throwable -> L35
        this.mReady = false;     // Catch: Throwable -> L35
        this.mHandler = null;     // Catch: Throwable -> L35
        throw th;
    L35:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public boolean startEncode() {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
    L40:
        th = move-exception;
        throw th;
    L5:
        if (this.mRunning == false) goto L9;
        YMFLog.warn(this, "[Encoder ]", "X264 Encoder thread already running");     // Catch: Throwable -> L40
        monitor-exit(r0);     // Catch: Throwable -> L40
        return true;
    L9:
        setEncodeCfg(this.mFilterContext.getVideoEncoderConfig());     // Catch: Throwable -> L40
        this.mGopParamStr = genGopParamStr(this.mFilterContext.getVideoEncoderConfig().getFrameRate());     // Catch: Throwable -> L40
        this.mSyncFrameCnt.set(0);     // Catch: Throwable -> L40
        this.mRunning = true;     // Catch: Throwable -> L40
        this.mGlImageReader = new GlTextureImageReader(this.mFilterContext.getAndroidContext(), this.mFilterContext.getVideoEncoderConfig().getEncodeWidth(), this.mFilterContext.getVideoEncoderConfig().getEncodeHeight());     // Catch: Throwable -> L40
        this.mGLBlender = new GlTextureBlender(this.mFilterContext);     // Catch: Throwable -> L40
        this.mYUVImagePool = new ImageBufferPool(this.mEncoderConfig.getEncodeWidth(), this.mEncoderConfig.getEncodeHeight(), 6, 35, YUVImageBuffer.class, 0);     // Catch: Throwable -> L40
        YMFLog.info(this, "[Encoder ]", "startEncode width:" + this.mEncoderConfig.getEncodeWidth() + " height:" + this.mEncoderConfig.getEncodeHeight() + " bitRate:" + this.mEncoderConfig.mBitRate + " mFrameCnt:" + this.mEncoderConfig.mFrameRate);     // Catch: Throwable -> L40
        this.mBitRateReqInKbps.set(this.mEncoderConfig.mBitRate / 1000);     // Catch: Throwable -> L40
        Object r1 = this.mReadyFence;     // Catch: Throwable -> L40
        monitor-enter(r1);     // Catch: Throwable -> L40
        String r4 = this.mEncoderConfig.mEncodeParameter;     // Catch: Throwable -> L37
        if (r4 != null) goto L14;
    L15:
        this.mEncoderConfig.mEncodeParameter = this.mConfigStr;     // Catch: Throwable -> L37
        this.mFilterContext.getVideoEncoderConfig().mEncodeParameter = this.mEncoderConfig.mEncodeParameter;     // Catch: Throwable -> L37
    L17:
        if (this.mEncoderConfig.mEncodeParameter.contains("bframes=2") == false) goto L26;
        VideoEncoderConfig r5 = this.mEncoderConfig;     // Catch: Throwable -> L37
        if (r5.mLowDelay == false) goto L26;
        if (r5.mEncodeParameter.contains("annexg") == false) goto L24;
        VideoEncoderConfig r6 = this.mEncoderConfig;     // Catch: Throwable -> L37
        String r7 = this.mLowDelayConfigStr + this.mSvcConfigStr + this.mGopParamStr;     // Catch: Throwable -> L37
    L23:
        r6.mEncodeParameter = r7;     // Catch: Throwable -> L37
        YMFLog.info(this, "[Encoder ]", "X264 startEncode lowDelay:" + this.mEncoderConfig.mEncodeParameter);     // Catch: Throwable -> L37
        goto L26
    L24:
        r6 = this.mEncoderConfig;     // Catch: Throwable -> L37
        r7 = this.mLowDelayConfigStr + this.mGopParamStr;     // Catch: Throwable -> L37
    L26:
        this.mEncodeParam = this.mEncoderConfig.toString();     // Catch: Throwable -> L37
        monitor-exit(r1);     // Catch: Throwable -> L37
        X264SoftEncoder r2 = X264SoftEncoder.createEncoder();     // Catch: Throwable -> L40
        this.mEncoder = r2;     // Catch: Throwable -> L40
        r2.setSteadyBitrateControl(false);     // Catch: Throwable -> L40
        this.mEncoder.initEncoder(this.mEncoderConfig);     // Catch: Throwable -> L40
        this.mFirstInputFrame = false;     // Catch: Throwable -> L40
        this.mCachedPtsList.clear();     // Catch: Throwable -> L40
        f.h(new f(this, "YY_yyvideolib_TextureMovieEncoder_Thread", "\u200bcom.yy.mediaframework.filters.X264SoftEncoderFilter", "com.yy.mediaframework.filters.X264SoftEncoderFilter#startEncode"), "\u200bcom.yy.mediaframework.filters.X264SoftEncoderFilter").start();     // Catch: Throwable -> L40
    L30:
        if (this.mReady == true) goto L33;
        YMFLog.info(this, "[Encoder ]", "ready fence waitting");     // Catch: InterruptedException -> L43 Throwable -> L40
        this.mReadyFence.wait();     // Catch: InterruptedException -> L43 Throwable -> L40
        YMFLog.info(this, "[Encoder ]", "got ready fence ");     // Catch: InterruptedException -> L43 Throwable -> L40
        goto L30
    L33:
        this.mFilterContext.getEncodeParamTipsMgr().setEncoderParam(this.mFilterContext.getVideoEncoderConfig().toString() + ", localConfig:" + this.mEncodeParam);     // Catch: Throwable -> L40
        monitor-exit(r0);     // Catch: Throwable -> L40
        this.mFirstEncoderDataOut.set(false);
        VideoDataStat.getInstance().setVideoEncodingState(true);
        YMFLog.info(this, "[Encoder ]", "X264SoftEncoderFilter startEncode done");
        return true;
    L14:
        if (r4.isEmpty() == false) goto L17;
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L40
    }

    public boolean startEncode(VideoEncoderConfig r15) {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
    L40:
        th = move-exception;
        throw th;
    L5:
        if (this.mRunning == false) goto L9;
        YMFLog.warn(this, "[Encoder ]", "X264 Encoder thread already running");     // Catch: Throwable -> L40
        monitor-exit(r0);     // Catch: Throwable -> L40
        return true;
    L9:
        this.mEncodeWidth = r15.getEncodeWidth();     // Catch: Throwable -> L40
        this.mEncodeHeight = r15.getEncodeHeight();     // Catch: Throwable -> L40
        setEncodeCfg(r15);     // Catch: Throwable -> L40
        this.mGopParamStr = genGopParamStr(r15.getFrameRate());     // Catch: Throwable -> L40
        this.mSyncFrameCnt.set(0);     // Catch: Throwable -> L40
        this.mRunning = true;     // Catch: Throwable -> L40
        this.mGlImageReader = new GlTextureImageReader(this.mFilterContext.getAndroidContext(), this.mEncodeWidth, this.mEncodeHeight);     // Catch: Throwable -> L40
        this.mGLBlender = new GlTextureBlender(this.mFilterContext, this.mEncodeWidth, this.mEncodeHeight);     // Catch: Throwable -> L40
        this.mYUVImagePool = new ImageBufferPool(this.mEncodeWidth, this.mEncodeHeight, 6, 35, YUVImageBuffer.class, 0);     // Catch: Throwable -> L40
        YMFLog.info(this, "[Encoder ]", "startEncode width:" + this.mEncodeWidth + " height:" + this.mEncodeHeight + " bitRate:" + this.mEncoderConfig.mBitRate + " mFrameCnt:" + this.mEncoderConfig.mFrameRate);     // Catch: Throwable -> L40
        this.mBitRateReqInKbps.set(this.mEncoderConfig.mBitRate / 1000);     // Catch: Throwable -> L40
        Object r1 = this.mReadyFence;     // Catch: Throwable -> L40
        monitor-enter(r1);     // Catch: Throwable -> L40
        String r4 = this.mEncoderConfig.mEncodeParameter;     // Catch: Throwable -> L37
        if (r4 != null) goto L14;
    L15:
        this.mEncoderConfig.mEncodeParameter = this.mConfigStr;     // Catch: Throwable -> L37
    L17:
        if (this.mEncoderConfig.mEncodeParameter.contains("bframes=2") == false) goto L26;
        VideoEncoderConfig r5 = this.mEncoderConfig;     // Catch: Throwable -> L37
        if (r5.mLowDelay == false) goto L26;
        if (r5.mEncodeParameter.contains("annexg") == false) goto L24;
        VideoEncoderConfig r6 = this.mEncoderConfig;     // Catch: Throwable -> L37
        String r7 = this.mLowDelayConfigStr + this.mSvcConfigStr + this.mGopParamStr;     // Catch: Throwable -> L37
    L23:
        r6.mEncodeParameter = r7;     // Catch: Throwable -> L37
        YMFLog.info(this, "[Encoder ]", "X264 startEncode lowDelay:" + this.mEncoderConfig.mEncodeParameter);     // Catch: Throwable -> L37
        goto L26
    L24:
        r6 = this.mEncoderConfig;     // Catch: Throwable -> L37
        r7 = this.mLowDelayConfigStr + this.mGopParamStr;     // Catch: Throwable -> L37
    L26:
        this.mEncodeParam = this.mEncoderConfig.toString();     // Catch: Throwable -> L37
        monitor-exit(r1);     // Catch: Throwable -> L37
        X264SoftEncoder r2 = X264SoftEncoder.createEncoder();     // Catch: Throwable -> L40
        this.mEncoder = r2;     // Catch: Throwable -> L40
        r2.setSteadyBitrateControl(false);     // Catch: Throwable -> L40
        this.mEncoder.initEncoder(this.mEncoderConfig);     // Catch: Throwable -> L40
        this.mFirstInputFrame = false;     // Catch: Throwable -> L40
        this.mCachedPtsList.clear();     // Catch: Throwable -> L40
        f.h(new f(this, "YMF_X264_Thread", "\u200bcom.yy.mediaframework.filters.X264SoftEncoderFilter", "com.yy.mediaframework.filters.X264SoftEncoderFilter#startEncode"), "\u200bcom.yy.mediaframework.filters.X264SoftEncoderFilter").start();     // Catch: Throwable -> L40
    L30:
        if (this.mReady == true) goto L33;
        YMFLog.info(this, "[Encoder ]", "ready fence waitting");     // Catch: InterruptedException -> L43 Throwable -> L40
        this.mReadyFence.wait();     // Catch: InterruptedException -> L43 Throwable -> L40
        YMFLog.info(this, "[Encoder ]", "got ready fence ");     // Catch: InterruptedException -> L43 Throwable -> L40
        goto L30
    L33:
        this.mFilterContext.getEncodeParamTipsMgr().setEncoderParam(this.mFilterContext.getLowStreamEncoderConfigs().toString() + ", localConfig:" + this.mEncodeParam);     // Catch: Throwable -> L40
        monitor-exit(r0);     // Catch: Throwable -> L40
        this.mFirstEncoderDataOut.set(false);
        this.mUseSpecialEncodeConfig = true;
        this.mSkipFrameTool = new YMFSkipFrameTool(r15.mFrameRate);
        VideoDataStat.getInstance().setVideoEncodingState(true);
        YMFLog.info(this, "[Encoder ]", "X264SoftEncoderFilter startEncode done");
        return true;
    L14:
        if (r4.isEmpty() == false) goto L17;
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L40
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public boolean startEncoderOnly(VideoEncoderConfig r12) {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
    L43:
        th = move-exception;
        throw th;
    L5:
        if (this.mRunning == false) goto L9;
        YMFLog.warn(this, "[Encoder ]", "X264 Encoder thread already running");     // Catch: Throwable -> L43
        monitor-exit(r0);     // Catch: Throwable -> L43
        return true;
    L9:
        setEncodeCfg(r12);     // Catch: Throwable -> L43
        this.mGopParamStr = genGopParamStr(r12.getFrameRate());     // Catch: Throwable -> L43
        this.mSyncFrameCnt.set(0);     // Catch: Throwable -> L43
        this.mRunning = true;     // Catch: Throwable -> L43
        this.mYUVImagePool = new ImageBufferPool(this.mEncoderConfig.getEncodeWidth(), this.mEncoderConfig.getEncodeHeight(), 6, 35, YUVImageBuffer.class, 0);     // Catch: Throwable -> L43
        YMFLog.info(this, "[Encoder ]", "X264SoftEncoderFilter startEncoderOnly width:" + this.mEncoderConfig.getEncodeWidth() + " height:" + this.mEncoderConfig.getEncodeHeight() + " bitRate:" + this.mEncoderConfig.mBitRate + " mFrameCnt " + this.mEncoderConfig.mFrameRate);     // Catch: Throwable -> L43
        this.mBitRateReqInKbps.set(this.mEncoderConfig.mBitRate / 1000);     // Catch: Throwable -> L43
        String r1 = this.mLowSteadyBitrateConfigStr;     // Catch: Throwable -> L43
        if ((r12.mEncodeHeight * r12.mEncodeWidth) < 235520) goto L12;
        r1 = this.mHeightSteadyBitrateConfigStr;     // Catch: Throwable -> L43
    L12:
        Object r13 = this.mReadyFence;     // Catch: Throwable -> L43
        monitor-enter(r13);     // Catch: Throwable -> L43
        String r4 = this.mEncoderConfig.mEncodeParameter;     // Catch: Throwable -> L40
        if (r4 != null) goto L17;
    L18:
        this.mEncoderConfig.mEncodeParameter = r1;     // Catch: Throwable -> L40
    L20:
        if (this.mEncoderConfig.mEncodeParameter.contains("bframes=2") == false) goto L29;
        VideoEncoderConfig r5 = this.mEncoderConfig;     // Catch: Throwable -> L40
        if (r5.mLowDelay == false) goto L29;
        if (r5.mEncodeParameter.contains("annexg") == false) goto L27;
        VideoEncoderConfig r6 = this.mEncoderConfig;     // Catch: Throwable -> L40
        String r2 = r1 + this.mSvcConfigStr + this.mGopParamStr;     // Catch: Throwable -> L40
    L26:
        r6.mEncodeParameter = r2;     // Catch: Throwable -> L40
        YMFLog.info(this, "[Encoder ]", "X264 startEncoderOnly lowDelay:" + this.mEncoderConfig.mEncodeParameter);     // Catch: Throwable -> L40
        goto L29
    L27:
        r6 = this.mEncoderConfig;     // Catch: Throwable -> L40
        r2 = r1 + this.mGopParamStr;     // Catch: Throwable -> L40
    L29:
        this.mEncodeParam = this.mEncoderConfig.toString();     // Catch: Throwable -> L40
        monitor-exit(r13);     // Catch: Throwable -> L40
        X264SoftEncoder r14 = X264SoftEncoder.createEncoder();     // Catch: Throwable -> L43
        this.mEncoder = r14;     // Catch: Throwable -> L43
        r14.setSteadyBitrateControl(true);     // Catch: Throwable -> L43
        this.mEncoder.initEncoder(this.mEncoderConfig);     // Catch: Throwable -> L43
        this.mFirstInputFrame = false;     // Catch: Throwable -> L43
        this.mCachedPtsList.clear();     // Catch: Throwable -> L43
        f.h(new f(this, "YY_yyvideolib_TextureMovieEncoder_Thread", "\u200bcom.yy.mediaframework.filters.X264SoftEncoderFilter", "com.yy.mediaframework.filters.X264SoftEncoderFilter#startEncoderOnly"), "\u200bcom.yy.mediaframework.filters.X264SoftEncoderFilter").start();     // Catch: Throwable -> L43
    L33:
        if (this.mReady == true) goto L36;
        YMFLog.info(this, "[Encoder ]", "ready fence waitting");     // Catch: InterruptedException -> L46 Throwable -> L43
        this.mReadyFence.wait();     // Catch: InterruptedException -> L46 Throwable -> L43
        YMFLog.info(this, "[Encoder ]", "got ready fence ");     // Catch: InterruptedException -> L46 Throwable -> L43
        goto L33
    L36:
        this.mFilterContext.getEncodeParamTipsMgr().setEncoderParam(this.mFilterContext.getVideoEncoderConfig().toString() + ", localConfig:" + this.mEncodeParam);     // Catch: Throwable -> L43
        monitor-exit(r0);     // Catch: Throwable -> L43
        this.mFirstEncoderDataOut.set(false);
        YMFLog.info(this, "[Encoder ]", "X264SoftEncoderFilter startEncoderOnly done!");
        return true;
    L17:
        if (r4.isEmpty() == false) goto L20;
    L40:
        th = move-exception;
        throw th;     // Catch: Throwable -> L43
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void stopEncode() {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
        YMFLog.info(this, "[Encoder ]", "X264 stopEncode begin");     // Catch: Throwable -> L19
        VideoDataStat.getInstance().setVideoEncodingState(false);     // Catch: Throwable -> L19
        this.mCameraFacing = -1;     // Catch: Throwable -> L19
        GlTextureImageReader r1 = this.mGlImageReader;     // Catch: Throwable -> L19
        if (r1 == null) goto L7;
        r1.destroy();     // Catch: Throwable -> L19
        this.mGlImageReader = null;     // Catch: Throwable -> L19
    L7:
        GlTextureBlender r2 = this.mGLBlender;     // Catch: Throwable -> L19
        if (r2 == null) goto L10;
        r2.destroy();     // Catch: Throwable -> L19
        this.mGLBlender = null;     // Catch: Throwable -> L19
    L10:
        X264SoftEncoder r3 = this.mEncoder;     // Catch: Throwable -> L19
        if (r3 == null) goto L13;
        X264SoftEncoder.destroyEncoder(r3);     // Catch: Throwable -> L19
        this.mEncoder = null;     // Catch: Throwable -> L19
    L13:
        YMFLog.info(this, "[Encoder ]", "X264 stopEncode done");     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        this.mFilterContext.getEncodeParamTipsMgr().setNoEncoder();
        YMFLiveUsrBehaviorStat.getInstance().notifyVideoEncoderState(VideoEncoderType.SOFT_ENCODER_X264, false);
        this.mSyncFrameCnt.set(0);
        if (this.mHandler == null) goto L24;
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2));
        return;
    L24:
        return;
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public boolean stopEncoderAsync() {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.mEncoder != null) goto L9;
        YMFLog.info(this, "[Encoder ]", "X264 stopEncoderAsyenc has realeased");     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return true;
    L9:
        YMFLog.info(this, "[Encoder ]", "X264 stopEncoderAsyenc begin");     // Catch: Throwable -> L18
        this.mCameraFacing = -1;     // Catch: Throwable -> L18
        X264SoftEncoder r1 = this.mEncoder;     // Catch: Throwable -> L18
        if (r1 == null) goto L12;
        X264SoftEncoder.destroyEncoder(r1);     // Catch: Throwable -> L18
        this.mEncoder = null;     // Catch: Throwable -> L18
    L12:
        YMFLog.info(this, "[Encoder ]", "X264 stopEncoderAsyenc done");     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        this.mFilterContext.getEncodeParamTipsMgr().setNoEncoder();
        this.mSyncFrameCnt.set(0);
        if (this.mHandler == null) goto L17;
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2));
    L17:
        return true;
    }

    public void stopRecording() {
        this.mSyncFrameCnt.set(0);
    }
}
