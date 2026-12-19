package com.yy.mediaframework.filters;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.encoder.AbstractTextureMoiveEncoder;
import com.yy.mediaframework.encoder.HardEncodeListner;
import com.yy.mediaframework.encoder.TextureMoiveEncoderSync;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.model.YYMediaSampleAlloc;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.stat.YMFLiveExceptionStat;
import com.yy.mediaframework.stat.YMFLiveExceptionType;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.mediaframework.utils.StringUtils;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
public class H264HardwareEncoderFilter extends AbstractEncoderFilter implements HardEncodeListner {
    private AtomicLong mCurrentEID;
    protected AbstractTextureMoiveEncoder mEncoder;
    private byte[] mFilteData;
    private boolean mFirstFrameEncode;
    private boolean mFirstPFrameDtsCompensate;
    private boolean mHasBFrame;
    private long mIDRFrameDts;
    public YYMediaSample mPpsSample;
    private int mPpsSize;
    private boolean mPtsLog;
    public YYMediaSample mSpsSample;
    private int mSpsSize;
    private AtomicInteger mState;

    public H264HardwareEncoderFilter(VideoLiveFilterContext r5) {
        this.mState = new AtomicInteger(0);
        this.mCurrentEID = new AtomicLong(-1);
        this.mEncoder = null;
        this.mHasBFrame = false;
        this.mIDRFrameDts = 0;
        this.mFirstPFrameDtsCompensate = false;
        this.mPtsLog = true;
        this.mSpsSample = new YYMediaSample();
        this.mPpsSample = new YYMediaSample();
        this.mFilterContext = r5;
        this.mInputMode = r5.getEncoderInputMode();
        VideoLiveFilterContext r0 = this.mFilterContext;
        this.mEncoder = new TextureMoiveEncoderSync(r0, r0.getGlManager(), this);
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderFilter construct");
    }

    static /* synthetic */ AtomicInteger access$000(H264HardwareEncoderFilter r0) {
        return r0.mState;
    }

    private int fetchFrameType(int r5) {
        int r0 = r5 & 31;
        if (r0 == 1) goto L15;
        if (r0 != 2) goto L6;
    L17:
        return 1;
    L6:
        if (r0 == 3) goto L17;
        if (r0 == 4) goto L17;
        if (r0 != 5) goto L11;
    L14:
        return 4;
    L11:
        if (r0 != 9) goto L14;
        return 255;
    L15:
        if (r5 != 1) goto L17;
        return 2;
    }

    @TargetApi(16)
    private void filteSpsPpsFormIDRFrame(ByteBuffer r6, MediaCodec.BufferInfo r7, YYMediaSample r8) {
        byte[] r0 = this.mFilteData;
        if (r0 != null) goto L5;
    L6:
        int r1 = 40;
        if (r6.limit() > 40) goto L10;
        r1 = r6.limit();
    L10:
        this.mFilteData = new byte[r1];
    L11:
        r6.position(r7.offset);
        byte[] r2 = this.mFilteData;
        int r3 = 0;
        r6.get(r2, 0, r2.length);
        int r9 = 2;
    L12:
        byte[] r4 = this.mFilteData;
        if (r9 >= (r4.length - 5)) goto L26;
        if (r4[r9] != 0) goto L25;
        if (r4[r9 + 1] != 0) goto L25;
        if (r4[r9 + 2] != 0) goto L25;
        if (r4[r9 + 3] != 1) goto L25;
        if ((r4[r9 + 4] & 31) != 5) goto L25;
        r3 = r9;
    L25:
        r9 = r9 + 1;
    L26:
        r8.mBufferOffset = r7.offset + r3;
        r8.mBufferSize = r7.size - r3;
        return;
    L5:
        if (r0.length <= r6.limit()) goto L11;
        goto L6
    }

    public static boolean isAvaible() {
        return true;
    }

    private boolean startEncode_private(int r7, int r8) {
        YMFLog.info(this, "[Encoder ]", "encode width:%d, height:%d", new Object[]{Integer.valueOf(r7), Integer.valueOf(r8)});
        if (Constant.EncoderState.isStart(this.mState.get()) == false) goto L6;
        YMFLog.info(this, "[Encoder ]", "startEncode already, so return");
        return true;
    L6:
        YMFLog.info(this, "[Encoder ]", "H264HardwareEncoderFilter startEncode begin");
        setEncodeCfg(this.mFilterContext.getVideoEncoderConfig());
        this.mEncoderConfig.setEncodeSize(this.mFilterContext.getVideoEncoderConfig().getEncodeWidth(), this.mFilterContext.getVideoEncoderConfig().getEncodeHeight());
        this.mEncoder.setEncoderInputMode(this.mInputMode);
        long r2 = this.mEncoder.startEncode(this.mEncoderConfig);
        if (r2 <= 0) goto L10;
        this.mCurrentEID.set(r2);
        this.mState.set(1);
        VideoDataStat.getInstance().setVideoEncodingState(true);
        YMFLog.info(this, "[Encoder ]", "H264HardwareEncoderFilter startEncode succeed end");
        this.mEncodeParam = "config:" + this.mEncoderConfig.toString() + ", real:" + this.mEncoder.getMediaFormat();
        this.mFilterContext.getEncodeParamTipsMgr().setEncoderParam(this.mEncodeParam);
        return true;
    L10:
        this.mbEncodingState = false;
        YMFLiveExceptionStat.getInstance().notifyException(YMFLiveExceptionType.AnchorStatus_ENCODE_ERROR);
        YMFLog.info(this, "[Encoder ]", "H264HardwareEncoderFilter startEncode fail end");
        return false;
    }

    public void _OnError(long r1, String r3, String r4) {
        YMFLog.error(this, "[Encoder ]", "_onError get in");
        onEncodeError(r3);
        this.mState.set(4);
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void adjustBitRate(final int r3) {
        YMFLog.info(this, "[Encoder ]", "adjust bitrate:" + r3);
        if (this.mFilterContext.getGlManager().checkSameThread() == true) goto L5;
        this.mFilterContext.getGlManager().post(new AnonymousClass2(this, r3));
        return;
    L5:
        if (Constant.EncoderState.isStart(this.mState.get()) == false) goto L9;
        this.mEncoder.adjustBitRate(r3);
        return;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void createGlElementEnvOnly() {
        AbstractTextureMoiveEncoder r0 = this.mEncoder;
        if (r0 == null) goto L6;
        r0.createGlElementEnv();
        return;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void destoryGlElementEnvOnly() {
        AbstractTextureMoiveEncoder r0 = this.mEncoder;
        if (r0 == null) goto L6;
        r0.destoryGlElementEnvOnly();
        return;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public boolean getCacheEncodedData() {
        AbstractTextureMoiveEncoder r0 = this.mEncoder;
        if (r0 != null) goto L5;
        YMFLog.error(this, "[Encoder ]", " getCacheEncodedData mEncoder == null");
        return false;
    L5:
        return ((TextureMoiveEncoderSync) r0).getCacheEncodedData();
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public VideoEncoderType getEncoderFilterType() {
        return VideoEncoderType.HARD_ENCODER_H264;
    }

    public int getInputFrameByteSize() {
        return (this.mEncoderConfig.getEncodeHeight() * this.mEncoderConfig.getEncodeWidth()) * 4;
    }

    protected void onEncodeError(String r3) {
        AbstractEncoderFilter.IEncodeStateCallBack r0 = this.mEncodeStateCallBack;
        if (r0 == null) goto L6;
        r0.onEncodeError(r3);
        YMFLog.info(this, "[Encoder ]", "onEncodeError exceptionId:" + r3);
        return;
    }

    @Override // com.yy.mediaframework.encoder.HardEncodeListner
    public void onEncodedDataAvailable(ByteBuffer r1, int r2, int r3, long r4, long r6) {
    }

    @Override // com.yy.mediaframework.encoder.HardEncodeListner
    @TargetApi(16)
    public void onEncodedDataAvailableSample(ByteBuffer r7, MediaCodec.BufferInfo r8, long r9, long r11, MediaFormat r13) {
        YMFLog.debug(this, "[Encoder ]", "OnEncodeDataAvailableSample get in");
        YYMediaSample r1 = YYMediaSampleAlloc.instance().alloc();
        r1.mYYPtsMillions = r11;
        r1.mMediaFormat = r13;
        r1.mFrameFlag = r8.flags;
        r1.mWidth = r13.getInteger("width");
        r1.mHeight = r13.getInteger("height");
        r1.mDataByteBuffer = r7;
        r1.mBufferOffset = r8.offset;
        r1.mBufferSize = r8.size;
        r1.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        if (this.mFirstFrameEncode == true) goto L6;
        YMFLiveUsrBehaviorStat.getInstance().notifyFirstFrameEncode(r1.mYYPtsMillions);
        this.mFirstFrameEncode = true;
    L6:
        if ((r8.flags & 1) == 0) goto L11;
        r1.mFrameType = 4;
        if ((r7.get(4) & 31) == 5) goto L10;
        filteSpsPpsFormIDRFrame(r7, r8, r1);
    L10:
        r7.rewind();
    L13:
        if (r1.mFrameType != 2) goto L18;
        if (this.mHasBFrame == true) goto L18;
        this.mHasBFrame = true;
        YMFLog.info(this, "[Encoder ]", "onEncodedDataAvailableSample hasBframe:" + this.mHasBFrame);
    L18:
        if (r11 != r9) goto L20;
    L22:
        r1.mDtsMillions = r9;
    L24:
        if (r1.mFrameType != 4) goto L31;
        YYMediaSample r10 = this.mSpsSample;
        if (r10 == null) goto L31;
        if (this.mPpsSample == null) goto L31;
        deliverToDownStream(r10);
        deliverToDownStream(this.mPpsSample);
    L31:
        if (this.mPtsLog == true) goto L33;
    L35:
        deliverToDownStream(r1);
        handleEncodedFrameStats(r1.mBufferSize, getInputFrameByteSize(), r1.mFrameType);
        r1.decRef();
        return;
    L33:
        if (r1.mDtsMillions <= r1.mYYPtsMillions) goto L35;
        YMFLog.error(this, "[Encoder ]", "onEncodedDataAvailableSample  H264 pts:" + r1.mYYPtsMillions + " dts:" + r1.mDtsMillions + " gap:" + (r1.mYYPtsMillions - r1.mDtsMillions) + " frameType:" + r1.mFrameType);
        this.mPtsLog = false;
        goto L35
    L20:
        if (this.mFirstPFrameDtsCompensate == true) goto L22;
        long r12 = this.mIDRFrameDts;
        r1.mDtsMillions = r12 + ((r9 - r12) / 2);
        this.mEncoder.recoverCachedPtsList(r9);
        this.mFirstPFrameDtsCompensate = true;
        YMFLog.info(this, "[Encoder ]", "firstPframe H264 dts:" + r1.mDtsMillions);
        goto L24
    L11:
        r1.mDataByteBuffer.position(r1.mBufferOffset);
        byte r14 = r1.mDataByteBuffer.get(4);
        r1.mDataByteBuffer.position(r1.mBufferOffset);
        r1.mFrameType = fetchFrameType(r14);
        goto L13
    }

    @Override // com.yy.mediaframework.encoder.HardEncodeListner
    public void onEncodedHeaderAvailable(ByteBuffer r1, int r2, int r3, String r4) {
        YMFLog.info(this, "[Encoder ]", "OnEncodedHeaderAvailable get in");
    }

    @Override // com.yy.mediaframework.encoder.HardEncodeListner
    @TargetApi(16)
    public void onEncodedHeaderAvailableSample(ByteBuffer r17, MediaCodec.BufferInfo r18, long r19, long r21, MediaFormat r23) {
        YMFLog.info(this, "[Encoder ]", "onEncodeHeadAvailable get in");
        if (r17 == null) goto L55;
        if (r18 == null) goto L55;
        if ((r18.flags & 2) != 0) goto L9;
        return;
    L9:
        if (this.mSpsSize > 0) goto L11;
    L53:
        String r1 = "OnEncodedHeaderAvailableSample error, should set setMediaFormatChanged first!";
    L16:
        YMFLog.error(this, "[Encoder ]", r1);
        return;
    L11:
        if (this.mPpsSize <= 0) goto L53;
        r17.position(r18.offset);
        if (r17.remaining() >= (this.mSpsSize + this.mPpsSize)) goto L19;
        r1 = "setVideoCodecConfigBuffer error, buffer length error!";
        goto L16
    L19:
        if (this.mFirstEncoderDataOut.get() == true) goto L22;
        onFirstEncodedDataOut();
    L22:
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L24;
        boolean r7 = true;
    L25:
        if (r7 == false) goto L27;
        int r8 = 1;
    L28:
        int r9 = r17.getInt();
        int r11 = this.mSpsSize;
        if (r9 != r8) goto L31;
        r11 = r11 - 4;
    L32:
        byte[] r10 = new byte[r11];
        r17.get(r10);
        YYMediaSample r13 = YYMediaSampleAlloc.instance().alloc();
        ByteBuffer r14 = ByteBuffer.wrap(r10);
        r13.mDataByteBuffer = r14;
        r14.order(ByteOrder.nativeOrder());
        r13.mBufferSize = r11;
        r13.mBufferOffset = 0;
        r13.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        r13.mFrameType = 5;
        r13.mYYPtsMillions = 0;
        r13.mDtsMillions = 0;
        this.mSpsSample.assigne(r13);
        deliverToDownStream(r13);
        r13.decRef();
        YMFLog.info(this, "[Encoder ]", "OnEncodedHeaderAvailableSample sps:" + StringUtils.bytesToHexString(r10) + " sps size:" + this.mSpsSize);
        int r12 = this.mPpsSize;
        if (r17.getInt() != r8) goto L35;
        int r15 = r12 - 4;
    L42:
        byte[] r16 = new byte[r15];
        r17.get(r16);
        YYMediaSample r110 = YYMediaSampleAlloc.instance().alloc();
        ByteBuffer r111 = ByteBuffer.wrap(r16);
        r110.mDataByteBuffer = r111;
        r111.order(ByteOrder.nativeOrder());
        r110.mBufferSize = r15;
        VideoEncoderType r20 = VideoEncoderType.HARD_ENCODER_H264;
        r110.mEncoderType = r20;
        r110.mFrameType = 6;
        r110.mYYPtsMillions = 0;
        r110.mDtsMillions = 0;
        this.mPpsSample.assigne(r110);
        deliverToDownStream(r110);
        r110.decRef();
        this.mIDRFrameDts = r19;
        this.mFirstPFrameDtsCompensate = false;
        YMFLog.info(this, "[Encoder ]", "OnEncodedHeaderAvailableSample pps:" + StringUtils.bytesToHexString(r16) + " pps size:" + this.mPpsSize);
        if (r17.remaining() <= 0) goto L52;
        YMFLog.info(this, "[Encoder ]", "H264SurfaceEndoerFilter OnEncodeDataAvailableSample");
        YYMediaSample r6 = YYMediaSampleAlloc.instance().alloc();
        r6.mDtsMillions = r19;
        r6.mYYPtsMillions = r21;
        r6.mMediaFormat = r23;
        r6.mFrameFlag = r18.flags;
        r6.mWidth = r23.getInteger("width");
        r6.mHeight = r23.getInteger("height");
        r6.mDataByteBuffer = r17;
        r6.mBufferOffset = r17.position();
        r6.mBufferSize = r17.remaining();
        r6.mEncoderType = r20;
        if ((r18.flags & 1) == 0) goto L47;
        r6.mFrameType = 4;
    L49:
        if (this.mFirstFrameEncode == true) goto L51;
        YMFLiveUsrBehaviorStat.getInstance().notifyFirstFrameEncode(r6.mYYPtsMillions);
        this.mFirstFrameEncode = true;
    L51:
        deliverToDownStream(r6);
        handleEncodedFrameStats(r6.mBufferSize, getInputFrameByteSize(), r6.mFrameType);
        r6.decRef();
        return;
    L47:
        r6.mDataByteBuffer.position(r6.mBufferOffset);
        int r2 = r6.mDataByteBuffer.getInt(4);
        r6.mDataByteBuffer.position(r6.mBufferOffset);
        r6.mFrameType = fetchFrameType(r2);
        goto L49
    L52:
        this.mEncoder.recoverCachedPtsList(r19);
        return;
    L35:
        r17.position(r17.position() - 4);
        int r22 = 0;
    L36:
        r22 = r22 + 1;
        if (r22 > 5) goto L38;
        if ((r17.get() & 31) != 8) goto L36;
    L41:
        r17.position(r17.position() - r22);
        r15 = r12 - r22;
        goto L42
    L38:
        r22 = 0;
        goto L41
    L31:
        r17.position(r17.position() - 4);
        goto L32
    L27:
        r8 = 16777216;
        goto L28
    L24:
        r7 = false;
    L55:
        r1 = "H264SurfaceEndoerFilter onEncodeHeadAvailable error, buffer or bufferInfo is null";
        goto L16
    }

    @Override // com.yy.mediaframework.encoder.HardEncodeListner
    @TargetApi(16)
    public void onEncoderFomratChanged(MediaFormat r5) {
        if (r5 != null) goto L6;
        YMFLog.error(this, "[Encoder ]", "setMediaFormatChanged error, format null!");
        return;
    L6:
        YMFLog.info(this, "[Encoder ]", "setMediaFormatChanged spsSize:" + this.mSpsSize + ", ppsSize:" + this.mPpsSize);
        handleEncodeResolution(r5.getInteger("width"), r5.getInteger("height"));
        ByteBuffer r1 = r5.getByteBuffer("csd-0");
        ByteBuffer r6 = r5.getByteBuffer("csd-1");
        if (r1 == null) goto L12;
        if (r6 == null) goto L12;
        this.mSpsSize = r1.limit() - r1.position();
        this.mPpsSize = r6.limit() - r6.position();
        return;
    L12:
        YMFLog.error(this, "[Encoder ]", "setMediaFormatChanged error, csd-0:" + r1 + ", csd-1:" + r6);
    }

    @Override // com.yy.mediaframework.encoder.HardEncodeListner
    public void onError(final long r9, final String r11, final String r12) {
        StringBuilder r0 = new StringBuilder();
        r0.append("hardware encoder error:");
        if (r12 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append(", retryCnt:");
        int r2 = this.mRetryCnt;
        this.mRetryCnt = r2 + 1;
        r0.append(r2);
        YMFLog.error(this, "[Encoder ]", r0.toString());
        if ("2".equals(r11) == false) goto L9;
    L14:
        this.mbEncodingState = false;
        YMFLiveExceptionStat.getInstance().notifyException(YMFLiveExceptionType.AnchorStatus_ENCODE_ERROR);
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L17;
        _OnError(r9, r11, r12);
        return;
    L17:
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this, r9, r11, r12));
        return;
    L9:
        if (r9 != (-1)) goto L11;
    L12:
        YMFLog.info(this, "[Encoder ]", "encoder error, but it is out of date!!");
        return;
    L11:
        if (r9 == this.mCurrentEID.get()) goto L14;
    L5:
        r1 = r12;
        goto L6
    }

    protected void onFirstEncodedDataOut() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.encodedCallBack != null) goto L6;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L6:
        if (this.mFirstEncoderDataOut.get() == true) goto L8;
        this.encodedCallBack.onFirstEncodedDataOut();     // Catch: Throwable -> L10
        this.mFirstEncoderDataOut.set(true);     // Catch: Throwable -> L10
        YMFLog.info(this, "[Encoder ]", "onNoEncodedDataOut onFirstEncodedDataOut!");     // Catch: Throwable -> L10
        goto L8
    }

    @Override // com.yy.mediaframework.encoder.HardEncodeListner
    public void onNoEncodedDataOut() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.encodedCallBack != null) goto L6;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L6:
        if (this.mFirstEncoderDataOut.get() == true) goto L8;
        this.encodedCallBack.onNoEncodedDataOut();     // Catch: Throwable -> L10
        YMFLog.info(this, "[Encoder ]", "encodedCallBack onNoEncodedDataOut!");     // Catch: Throwable -> L10
        goto L8
    }

    @Override // com.yy.mediaframework.encoder.HardEncodeListner
    public void onPreviewTextureAvailable(SurfaceTexture r1) {
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r13, Object r14) {
        if (Constant.EncoderState.blockStream(this.mState.get()) == false) goto L7;
        YMFLog.error(this, "[Encoder ]", "encoder is not started or stoped!!");
        return false;
    L7:
        if (this.mFilterContext.getLiveMode() == LiveSessionType.LIVE_MODE_SCREEN_RECORD) goto L13;
        if (checkEncoderSwitch() == false) goto L13;
        handleEncoderSwitch();
        return true;
    L13:
        if (checkEncodeUpdate(r13.mEncodeWidth, r13.mEncodeHeight, this.mFilterContext.getVideoEncoderConfig().mLowDelay, this.mFilterContext.getVideoEncoderConfig().mFrameRate, this.mFilterContext.getVideoEncoderConfig().mBitRate, this.mFilterContext.getVideoEncoderConfig().mEncodeParameter, r13.mEncoderInputMode) == false) goto L20;
        YMFLog.info(this, "[Encoder ]", "image size changed, so restart the hardware encoder!!");
        stopEncode();
        if (startEncode_private(r13.mEncodeWidth, r13.mEncodeHeight) == false) goto L17;
        YMFLog.info(this, "[Encoder ]", "image size changed, restart hardeware encoder success!!");
        goto L20
    L17:
        YMFLog.info(this, "[Encoder ]", "image size changed, restart hardeware encoder fail!!");
        this.mState.set(4);
        this.mFilterContext.setHardwareEncode(false);
        handleEncoderSwitch();
        return true;
    L20:
        if (this.mState.get() != 4) goto L23;
        YMFLog.error(this, "[Encoder ]", "encoder is now in error state");
        return false;
    L23:
        r13.addRef();
        long r1 = System.currentTimeMillis();
        if (r13.mEncoderInputMode != Constant.EncoderInputMode.SURFACE) goto L26;
        this.mEncoder.encodeFrame(r13, this.mFilterContext.getWatermarkTextureID(), this.mFilterContext.getDynamicTextureID(), r13.mSlaveTextureId, this.mSlaveVertexBuffer);
    L27:
        YMFLiveStatisticManager.getInstance().calcPureEncodeLatency(r1);
        r13.decRef();
        return false;
    L26:
        this.mEncoder.encodeFrame(r13);
        goto L27
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void requestSyncFrame() {
        AbstractTextureMoiveEncoder r0 = this.mEncoder;
        if (r0 == null) goto L6;
        r0.requestSyncFrame();
        return;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public boolean startEncode() {
        monitor-enter(this);
        this.encodedCallBack = null;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        this.mFirstEncoderDataOut.set(false);
        return startEncode_private(this.mFilterContext.getVideoEncoderConfig().getEncodeWidth(), this.mFilterContext.getVideoEncoderConfig().getEncodeHeight());
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public boolean startEncoderOnly(VideoEncoderConfig r8) {
        YMFLog.info(this, "[Encoder ]", "startEncoderOnly, config:" + r8.toString());
        if (Constant.EncoderState.isStart(this.mState.get()) == false) goto L6;
        YMFLog.info(this, "[Encoder ]", "startEncoderOnly already, so return");
        return true;
    L6:
        setEncodeCfg(r8);
        this.mEncoder.setEncoderInputMode(this.mInputMode);
        YMFLog.info(this, "[Encoder ]", "H264HardwareEncoderFilter startEncoderOnly begin mInputMode:" + this.mInputMode);
        long r3 = this.mEncoder.startEncoerAsync(this.mEncoderConfig);
        if (r3 <= 0) goto L10;
        this.mCurrentEID.set(r3);
        this.mState.set(1);
        VideoDataStat.getInstance().setVideoEncodingState(true);
        YMFLog.info(this, "[Encoder ]", "H264HardwareEncoderFilter startEncoderOnly succeed end");
        this.mEncodeParam = "config:" + this.mEncoderConfig.toString() + ", real:" + this.mEncoder.getMediaFormat();
        this.mFilterContext.getEncodeParamTipsMgr().setEncoderParam(this.mEncodeParam);
        return true;
    L10:
        YMFLog.info(this, "[Encoder ]", "H264HardwareEncoderFilter startEncoderOnly fail end");
        return false;
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public void stopEncode() {
        YMFLog.info(this, "[Encoder ]", "H264 stopEncode begin");
        if (Constant.EncoderState.isStoped(this.mState.getAndSet(3)) == false) goto L6;
        YMFLog.info(this, "[Encoder ]", "H264 stopEncode: no initialized state, so return");
        return;
    L6:
        this.mFilterContext.getEncodeParamTipsMgr().setNoEncoder();
        this.mState.set(3);
        VideoDataStat.getInstance().setVideoEncodingState(false);
        this.mEncoder.releaseEncoder();
        YMFLiveUsrBehaviorStat.getInstance().notifyVideoEncoderState(VideoEncoderType.HARD_ENCODER_H264, false);
        YMFLog.info(this, "[Encoder ]", "H264 stopEncode done");
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (this.encodedCallBack == null) goto L11;
        this.encodedCallBack = null;     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
    }

    @Override // com.yy.mediaframework.filters.IEncodeFilter
    public boolean stopEncoderAsync() {
        YMFLog.info(this, "[Encoder ]", "H264 stopEncoderAsyenc begin");
        if (Constant.EncoderState.isStoped(this.mState.getAndSet(3)) == false) goto L6;
        YMFLog.info(this, "[Encoder ]", "H264 stopEncoderAsyenc: no initialized state, so return");
        return false;
    L6:
        this.mState.set(3);
        VideoDataStat.getInstance().setVideoEncodingState(false);
        this.mEncoder.releaseEncoderAsync();
        YMFLog.info(this, "[Encoder ]", "H264 stopEncoderAsyenc done");
        return true;
    }
}
