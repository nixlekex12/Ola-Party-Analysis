package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.orangefilter.OrangeFilter;
import com.ycloud.api.common.SampleType;
import com.ycloud.common.b;
import com.ycloud.common.d;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.mediacodec.videocodec.AbstractTextureMoiveEncoder;
import com.ycloud.mediacodec.videocodec.HardEncodeListner;
import com.ycloud.mediacodec.videocodec.TextureMoiveEncoderAsync;
import com.ycloud.toolbox.gles.render.e;
import com.ycloud.toolbox.gles.utils.f;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.string.a;
import com.ycloud.ymrmodel.EncodeMediaSample;
import com.ycloud.ymrmodel.EncodeMediaSampleAlloc;
import com.ycloud.ymrmodel.YYMediaSample;
import com.ycloud.ymrmodel.YYMediaSampleAlloc;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class H264HardwareEncoderFilter extends AbstractEncoderFilter implements HardEncodeListner {
    private boolean mCameraFacingFront;
    private AtomicLong mCurrentEID;
    private int mDebugCount;
    private EncodeMediaSampleAlloc mEncodeMediaSampleAlloc;
    private AbstractTextureMoiveEncoder mEncoder;
    protected MediaFilterContext mFilterContrext;
    private f mGLFrameBufferAlloc;
    private boolean mHasBFrame;
    private e mMvpTextureRenderer;
    private int mPpsSize;
    private boolean mRecordEncodeSync;
    private int mSpsSize;
    private AtomicInteger mState;

    public H264HardwareEncoderFilter(MediaFilterContext r5) {
        this.mState = new AtomicInteger(0);
        this.mCurrentEID = new AtomicLong(-1);
        this.mEncoder = null;
        this.mHasBFrame = false;
        this.mDebugCount = 0;
        this.mRecordEncodeSync = true;
        this.mGLFrameBufferAlloc = null;
        this.mEncodeMediaSampleAlloc = null;
        this.mMvpTextureRenderer = null;
        boolean r0 = d.d().u();
        this.mRecordEncodeSync = r0;
        if (r0 == false) goto L5;
        MediaFilterContext r1 = new MediaFilterContext(r5.getAndroidContext(), r5.getGLManager().getEglContext(), new YYMediaSampleAlloc());
        this.mFilterContrext = r1;
        r1.setRecordConfig(r5.getRecordConfig());
        this.mFilterContrext.setVideoEncodeConfig(r5.getVideoEncoderConfig());
    L6:
        this.mGLFrameBufferAlloc = new f();
        this.mEncodeMediaSampleAlloc = new EncodeMediaSampleAlloc();
        this.mEncoder = new TextureMoiveEncoderAsync(this.mFilterContrext.getGLManager(), this);
        c.j(this, "[Encoder]H264HardwareEncoderFilter.constructor, vconfig-");
        return;
    L5:
        this.mFilterContrext = r5;
        goto L6
    }

    static /* synthetic */ boolean access$000(H264HardwareEncoderFilter r0) {
        return r0.doStartEncode();
    }

    static /* synthetic */ void access$100(H264HardwareEncoderFilter r0) {
        r0.doSwitchEncoder();
    }

    static /* synthetic */ AbstractTextureMoiveEncoder access$200(H264HardwareEncoderFilter r0) {
        return r0.mEncoder;
    }

    static /* synthetic */ f access$300(H264HardwareEncoderFilter r0) {
        return r0.mGLFrameBufferAlloc;
    }

    static /* synthetic */ EncodeMediaSampleAlloc access$400(H264HardwareEncoderFilter r0) {
        return r0.mEncodeMediaSampleAlloc;
    }

    static /* synthetic */ AtomicInteger access$500(H264HardwareEncoderFilter r0) {
        return r0.mState;
    }

    private boolean doStartEncode() {
        if (b.b(this.mState.get()) == false) goto L6;
        c.j(this, "[Encoder][procedure] startEncode already, so return");
        return true;
    L6:
        c.j(this, "[Encoder][procedure] H264HardwareEncoderFilter.startEncode begin");
        setEncodeCfg(this.mFilterContrext.getVideoEncoderConfig());
        long r2 = this.mEncoder.startEncode(this.mEncoderConfig, this.mFilterContrext.getRecordConfig());
        if (r2 <= 0) goto L10;
        this.mCurrentEID.set(r2);
        this.mState.set(1);
        c.j(this, "[Encoder][procedure] H264HardwareEncoderFilter.startEncode succeed end");
        this.mEncodeParam = "config:" + this.mEncoderConfig.toString() + ", real:" + this.mEncoder.getMediaFormat();
        return true;
    L10:
        c.j(this, "[Encoder][procedure] H264HardwareEncoderFilter.startEncode fail end");
        return false;
    }

    private void doSwitchEncoder() {
        c.j(this, "[Encoder]H264 switchEncoder begin");
        if (b.c(this.mState.getAndSet(3)) == false) goto L7;
        String r0 = "[Encoder]H264 switchEncoder: no initialized state, so return";
    L5:
        c.j(this, r0);
        return;
    L7:
        this.mEncoder.switchEncoder();
        r0 = "[Encoder]H264 switchEncoder end";
        goto L5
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

    private String getFrameTypeStr(int r2) {
        if (r2 == 255) goto L21;
        switch(r2) {
            case 0: goto L19;
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        return " Unknown ";
    L7:
        return " PPS ";
    L9:
        return " SPS ";
    L11:
        return " IDR ";
    L13:
        return " SEI ";
    L15:
        return " B ";
    L17:
        return " P ";
    L19:
        return " I ";
    L21:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    }

    public static boolean isAvaible() {
        return true;
    }

    private void switchEncoder() {
        if (this.mRecordEncodeSync == true) goto L5;
    L8:
        doSwitchEncoder();
        return;
    L5:
        if (this.mFilterContrext.getGLManager().checkSameThread() == true) goto L8;
        this.mFilterContrext.getGLManager().post(new AnonymousClass2(this));
    }

    public void _OnError(long r3, String r5) {
        if (this.mCurrentEID.get() == r3) goto L6;
        return;
    L6:
        if (b.c(this.mState.get()) == false) goto L9;
        c.j(this, "[Encoder]encoder error, but encoder is stoped, so just return!!");
        return;
    L9:
        this.mRetryCnt++;
        stopEncode();
        this.mState.set(4);
        if (startEncode() == true) goto L13;
        this.mRetryCnt++;
        stopEncode();
        return;
    }

    @TargetApi(16)
    public void __onEncoderFormatChanged(MediaFormat r4) {
        if (r4 != null) goto L5;
        c.e(this, "[Encoder]setMediaFormatChanged error, format null!");
        return;
    L5:
        ByteBuffer r0 = r4.getByteBuffer("csd-0");
        ByteBuffer r1 = r4.getByteBuffer("csd-1");
        if (r0 == null) goto L11;
        if (r1 == null) goto L11;
        this.mSpsSize = r0.limit() - r0.position();
        this.mPpsSize = r1.limit() - r1.position();
        c.j(this, "[Encoder]setMediaFormatChanged spsSize:" + this.mSpsSize + ", ppsSize:" + this.mPpsSize);
        handleEncodeResolution(r4.getInteger("width"), r4.getInteger("height"));
        return;
    L11:
        c.e(this, "[Encoder]setMediaFormatChanged error, csd-0:" + r0 + ", csd-1:" + r1);
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public void adjustBitRate(final int r3) {
        c.j(this, "[Encoder][tracer] adjust bitrate: " + r3);
        if (this.mFilterContrext.getGLManager().checkSameThread() == true) goto L5;
        this.mFilterContrext.getGLManager().post(new AnonymousClass6(this, r3));
        return;
    L5:
        if (b.b(this.mState.get()) == false) goto L9;
        this.mEncoder.adjustBitRate(r3);
        return;
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter, com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mRecordEncodeSync == false) goto L5;
        this.mFilterContrext.getGLManager().quit();
    L5:
        f r0 = this.mGLFrameBufferAlloc;
        if (r0 == null) goto L8;
        r0.b();
        this.mGLFrameBufferAlloc = null;
    L8:
        e r1 = this.mMvpTextureRenderer;
        if (r1 == null) goto L12;
        r1.a();
        this.mMvpTextureRenderer = null;
        return;
    }

    public void doStopEncode() {
        c.j(this, "[Encoder]H264 stopEncode begin");
        if (b.c(this.mState.getAndSet(3)) == false) goto L7;
        String r0 = "[Encoder]H264 stopEncode: no initialized state, so return";
    L5:
        c.j(this, r0);
        return;
    L7:
        this.mState.set(3);
        this.mEncoder.releaseEncoder();
        this.mCameraFacingFront = false;
        r0 = "[Encoder]H264 stopEncode end";
        goto L5
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public VideoEncoderType getEncoderFilterType() {
        return VideoEncoderType.HARD_ENCODER_H264;
    }

    public int getInputFrameByteSize() {
        return (this.mEncoderConfig.getEncodeHeight() * this.mEncoderConfig.getEncodeWidth()) * 4;
    }

    @Override // com.ycloud.mediacodec.videocodec.HardEncodeListner
    @TargetApi(16)
    public void onEncodeOutputBuffer(ByteBuffer r4, MediaCodec.BufferInfo r5, long r6, long r8, MediaFormat r10, EncodeMediaSample r11) {
        YYMediaSample r0 = this.mFilterContrext.getSampleAllocator().alloc();
        r0.mSampleType = SampleType.VIDEO;
        r0.mDataByteBuffer = r4;
        int r1 = r5.offset;
        r0.mBufferOffset = r1;
        r0.mBufferSize = r5.size;
        r0.mBufferFlag = r5.flags;
        r0.mMediaFormat = r10;
        r0.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        r4.position(r1);
        if (r0.mDataByteBuffer.remaining() <= 4) goto L5;
        int r7 = fetchFrameType(r0.mDataByteBuffer.get(4));
    L6:
        r0.mFrameType = r7;
        r0.mDataByteBuffer.position(r0.mBufferOffset);
        if ((r0.mBufferFlag & 1) != 0) goto L11;
        int r9 = this.mDebugCount;
        this.mDebugCount = r9 + 1;
        if (r9 >= 3) goto L11;
        c.b(this, "get Frame which not key frame-------------------!!!, sampleFrameTyp:" + r0.mFrameType);
    L11:
        r0.mAndoridPtsNanos = r5.presentationTimeUs * 1000;
        r0.mYYPtsMillions = r8;
        r0.mDtsMillions = r6;
        OrangeFilter.OF_FaceFrameData[] r12 = null;
        if (r11 == null) goto L14;
        OrangeFilter.OF_BodyFrameData[] r13 = r11.mBodyFrameDataArr;
    L15:
        r0.mBodyFrameDataArr = r13;
        if (r11 == null) goto L18;
        r12 = r11.mFaceFrameDataArr;
    L18:
        r0.mFaceFrameDataArr = r12;
        deliverToDownStream(r0);
        r0.decRef();
        return;
    L14:
        r13 = null;
        goto L15
    L5:
        r7 = 255;
        goto L6
    }

    @TargetApi(16)
    public void onEncodedDataAvailableSample(ByteBuffer r2, MediaCodec.BufferInfo r3, long r4, long r6, MediaFormat r8) {
        c.b(this, "[Encoder]H264SurfaceEndoerFilter.OnEncodeDataAvailableSample");
        YYMediaSample r0 = this.mFilterContrext.getSampleAllocator().alloc();
        r0.mYYPtsMillions = r6;
        r0.mMediaFormat = r8;
        r0.mFrameFlag = r3.flags;
        r0.mWidth = r8.getInteger("width");
        r0.mHeight = r8.getInteger("height");
        r0.mDataByteBuffer = r2;
        int r7 = r3.offset;
        r0.mBufferOffset = r7;
        r0.mBufferSize = r3.size;
        r0.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        if ((r3.flags & 1) == 0) goto L5;
        r0.mFrameType = 4;
    L7:
        if (r0.mFrameType != 2) goto L12;
        if (this.mHasBFrame == true) goto L12;
        c.j(this, "onEncodedDataAvailableSample hasBframe:" + this.mHasBFrame);
        this.mHasBFrame = true;
    L12:
        if (this.mHasBFrame == true) goto L14;
        long r5 = r0.mYYPtsMillions;
    L18:
        r0.mDtsMillions = r5;
        deliverToDownStream(r0);
        handleEncodedFrameStats(r0.mBufferSize, getInputFrameByteSize(), r0.mFrameType);
        r0.decRef();
        return;
    L14:
        if (r4 != 0) goto L16;
        r5 = r0.mYYPtsMillions - 200;
        goto L18
    L16:
        r5 = r4 - 200;
        goto L18
    L5:
        r2.position(r7);
        byte r9 = r0.mDataByteBuffer.get(4);
        r0.mDataByteBuffer.position(r0.mBufferOffset);
        r0.mFrameType = fetchFrameType(r9);
        goto L7
    }

    @TargetApi(16)
    public void onEncodedHeaderAvailableSample(ByteBuffer r15, MediaCodec.BufferInfo r16, long r17, long r19, MediaFormat r21) {
        c.j(this, "[Encoder]H264SurfaceEndoerFilter.onEncodeHeadAvailable");
        if (r15 == null) goto L42;
        if (r16 == null) goto L42;
        if ((r16.flags & 2) != 0) goto L9;
        return;
    L9:
        if (this.mSpsSize > 0) goto L11;
    L40:
        String r1 = "[Encoder]OnEncodedHeaderAvailableSample error, should set setMediaFormatChanged first!";
    L16:
        c.e(this, r1);
        return;
    L11:
        if (this.mPpsSize <= 0) goto L40;
        r15.position(r16.offset);
        if (r15.remaining() >= (this.mSpsSize + this.mPpsSize)) goto L19;
        r1 = "[Encoder]setVideoCodecConfigBuffer error, buffer length error!";
        goto L16
    L19:
        if (ByteOrder.nativeOrder() != ByteOrder.BIG_ENDIAN) goto L21;
        boolean r4 = true;
    L22:
        if (r4 == false) goto L24;
        int r5 = 1;
    L25:
        int r6 = r15.getInt();
        int r8 = this.mSpsSize;
        if (r6 != r5) goto L28;
        r8 = r8 - 4;
    L29:
        byte[] r7 = new byte[r8];
        r15.get(r7);
        YYMediaSample r10 = this.mFilterContrext.getSampleAllocator().alloc();
        ByteBuffer r11 = ByteBuffer.wrap(r7);
        r10.mDataByteBuffer = r11;
        r11.order(ByteOrder.nativeOrder());
        r10.mBufferSize = r8;
        r10.mBufferOffset = 0;
        VideoEncoderType r9 = VideoEncoderType.HARD_ENCODER_H264;
        r10.mEncoderType = r9;
        r10.mFrameType = 5;
        r10.mYYPtsMillions = 0;
        r10.mDtsMillions = 0;
        deliverToDownStream(r10);
        r10.decRef();
        c.j(this, "[Encoder]OnEncodedHeaderAvailableSample sps:" + a.a(r7) + " sps size:" + this.mSpsSize);
        int r12 = this.mPpsSize;
        if (r15.getInt() != r5) goto L32;
        r12 = r12 - 4;
    L33:
        byte[] r13 = new byte[r12];
        r15.get(r13);
        YYMediaSample r14 = this.mFilterContrext.getSampleAllocator().alloc();
        ByteBuffer r18 = ByteBuffer.wrap(r13);
        r14.mDataByteBuffer = r18;
        r18.order(ByteOrder.nativeOrder());
        r14.mBufferSize = r12;
        r14.mEncoderType = r9;
        r14.mFrameType = 6;
        r14.mYYPtsMillions = 0;
        r14.mDtsMillions = 0;
        deliverToDownStream(r14);
        r14.decRef();
        c.j(this, "[Encoder]OnEncodedHeaderAvailableSample pps:" + a.a(r13) + " pps size:" + this.mPpsSize);
        if (r15.remaining() <= 0) goto L43;
        c.b(this, "[Encoder]H264SurfaceEndoerFilter.OnEncodeDataAvailableSample");
        YYMediaSample r20 = this.mFilterContrext.getSampleAllocator().alloc();
        r20.mDtsMillions = r17;
        r20.mYYPtsMillions = r19;
        r20.mMediaFormat = r21;
        r20.mFrameFlag = r16.flags;
        r20.mWidth = r21.getInteger("width");
        r20.mHeight = r21.getInteger("height");
        r20.mDataByteBuffer = r15;
        r20.mBufferOffset = r15.position();
        r20.mBufferSize = r15.remaining();
        r20.mEncoderType = r9;
        if ((r16.flags & 1) == 0) goto L38;
        r20.mFrameType = 4;
    L39:
        deliverToDownStream(r20);
        handleEncodedFrameStats(r20.mBufferSize, getInputFrameByteSize(), r20.mFrameType);
        r20.decRef();
        return;
    L38:
        r20.mDataByteBuffer.position(r20.mBufferOffset);
        int r2 = r20.mDataByteBuffer.getInt(4);
        r20.mDataByteBuffer.position(r20.mBufferOffset);
        r20.mFrameType = fetchFrameType(r2);
        goto L39
    L43:
        return;
    L32:
        r15.position(r15.position() - 4);
        goto L33
    L28:
        r15.position(r15.position() - 4);
        goto L29
    L24:
        r5 = 16777216;
        goto L25
    L21:
        r4 = false;
    L42:
        r1 = "[Encoder]H264SurfaceEndoerFilter.onEncodeHeadAvailable error, buffer or bufferInfo is null";
        goto L16
    }

    @Override // com.ycloud.mediacodec.videocodec.HardEncodeListner
    @TargetApi(16)
    public void onEncoderFormatChanged(MediaFormat r3) {
        YYMediaSample r0 = this.mFilterContrext.getSampleAllocator().alloc();
        r0.mSampleType = SampleType.VIDEO;
        r0.mMediaFormat = r3;
        r0.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        deliverToDownStream(r0);
        r0.decRef();
        handleEncodeResolution(r3.getInteger("width"), r3.getInteger("height"));
    }

    @Override // com.ycloud.mediacodec.videocodec.HardEncodeListner
    public void onEndOfInputStream() {
        YYMediaSample r0 = this.mFilterContrext.getSampleAllocator().alloc();
        r0.mSampleType = SampleType.VIDEO;
        r0.mBufferFlag |= 4;
        r0.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        deliverToDownStream(r0);
        r0.decRef();
    }

    @Override // com.ycloud.mediacodec.videocodec.HardEncodeListner
    public void onError(final long r4, final String r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("[Encoder]hardware encoder error: ");
        if (r6 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append(", retryCnt=");
        int r2 = this.mRetryCnt;
        this.mRetryCnt = r2 + 1;
        r0.append(r2);
        c.e(this, r0.toString());
        if (r4 != (-1)) goto L9;
    L16:
        c.j(this, "[Encoder]encoder error, but it is out of date!!");
        return;
    L9:
        if (r4 != this.mCurrentEID.get()) goto L16;
        if (this.mFilterContrext.getGLManager().checkSameThread() == false) goto L14;
        _OnError(r4, r6);
        return;
    L14:
        this.mFilterContrext.getGLManager().post(new AnonymousClass5(this, r4, r6));
        return;
    L5:
        r1 = r6;
        goto L6
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r12, Object r13) {
        int r14 = this.mState.get();
        if (b.a(r14) == false) goto L7;
        c.j(this, "[Encoder]processMediaSample, encoder is not started or stoped!!");
        return false;
    L7:
        if (r14 != 4) goto L11;
        c.j(this, "[Encoder]processMediaSample, encoder is now in error state");
        return false;
    L11:
        if ((r12.mBufferFlag & 4) == 0) goto L15;
        c.b(this, "[Encoder]processMediaSample: end of stream");
        stopEncode();
        return false;
    L15:
        if (checkEncodeUpdate(r12.mEncodeWidth, r12.mEncodeHeight, this.mFilterContrext.getVideoEncoderConfig().mLowDelay, this.mFilterContrext.getVideoEncoderConfig().mFrameRate, this.mFilterContrext.getVideoEncoderConfig().mBitRate, this.mFilterContrext.getVideoEncoderConfig().mEncodeParameter) == false) goto L17;
        c.j(this, "[Encoder]image size changed, so restart the hardware encoder!!");
        switchEncoder();
        startEncode();
        c.j(this, "[Encoder]image size changed, so restart hardeware encoder success!!");
    L17:
        final EncodeMediaSample r15 = this.mEncodeMediaSampleAlloc.alloc();
        r15.assigne(r12);
        if (this.mRecordEncodeSync == false) goto L26;
        final f.a r0 = this.mGLFrameBufferAlloc.a(r12.mWidth, r12.mHeight);
        if (this.mMvpTextureRenderer != null) goto L22;
        this.mMvpTextureRenderer = new e();
    L22:
        r0.a.a();
        e r3 = this.mMvpTextureRenderer;
        int r4 = r12.mTextureId;
        float[] r5 = r12.mTransform;
        int r8 = r12.mWidth;
        int r9 = r12.mHeight;
        r3.p(r4, r5, r8, r9, r8, r9, true);
        r0.a.l();
        final int r16 = r0.a.g();
        if (this.mFilterContrext.getGLManager().checkSameThread() == false) goto L25;
        this.mEncoder.encodeFrame(r15, r16, this.mFilterContrext.getWatermarkTextureID(), this.mFilterContrext.getDynamicTextureID());
        this.mGLFrameBufferAlloc.c(r0);
    L27:
        this.mEncodeMediaSampleAlloc.free(r15);
    L28:
        c.b(this, "[Encoder]H264HardwareEncoderFilter.encodeFrame!!");
        return false;
    L25:
        this.mFilterContrext.getGLManager().post(new AnonymousClass4(this, r15, r16, r0));
        goto L28
    L26:
        this.mEncoder.encodeFrame(r15, r12.mTextureId, this.mFilterContrext.getWatermarkTextureID(), this.mFilterContrext.getDynamicTextureID());
        goto L27
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public void requestSyncFrame() {
        AbstractTextureMoiveEncoder r0 = this.mEncoder;
        if (r0 == null) goto L6;
        r0.requestSyncFrame();
        return;
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public boolean startEncode() {
        if (this.mRecordEncodeSync == false) goto L11;
        if (this.mFilterContrext.getGLManager().checkSameThread() == false) goto L7;
        doStartEncode();
        return true;
    L7:
        this.mFilterContrext.getGLManager().post(new AnonymousClass1(this));
        return true;
    L11:
        return doStartEncode();
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public void stopEncode() {
        if (this.mRecordEncodeSync == true) goto L5;
    L8:
        doStopEncode();
        return;
    L5:
        if (this.mFilterContrext.getGLManager().checkSameThread() == true) goto L8;
        this.mFilterContrext.getGLManager().post(new AnonymousClass3(this));
    }
}
