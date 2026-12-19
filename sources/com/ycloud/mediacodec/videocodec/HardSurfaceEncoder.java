package com.ycloud.mediacodec.videocodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import com.huawei.hms.framework.common.ContainerUtils;
import com.ycloud.a;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.mediacodec.format.YYMediaFormatStrategy;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.EncodeMediaSample;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicLong;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public abstract class HardSurfaceEncoder {
    private static final String TAG = "HardSurfaceEncoder";
    private static MediaCodec mEncoder;
    private static boolean mInitialized;
    private static Surface mInputSurface;
    static MediaFormat mMediaFormat;
    int mBaseLineLevel;
    private int mBitRateModel;
    private int mBps;
    MediaCodec.BufferInfo mBufferInfo;
    private LinkedList<Long> mCachedPtsList;
    private String mCodecName;
    private boolean mEnableProfile;
    private AtomicLong mEncodeId;
    private int mFps;
    private int mFrameCnt;
    private int mGopSize;
    private int mHeight;
    int mLevel;
    HardEncodeListner mListener;
    String mMime;
    int mProfile;
    private int mRequestSyncCnt;
    private String mStrFormat;
    VideoEncoderConfig mVideoEncoderConfig;
    private int mWidth;

    static {
    }

    HardSurfaceEncoder(String r3, String r4, long r5) {
        this.mCachedPtsList = new LinkedList();
        AtomicLong r6 = new AtomicLong(-1);
        this.mEncodeId = r6;
        this.mRequestSyncCnt = 0;
        this.mFrameCnt = 0;
        this.mStrFormat = "";
        this.mMime = r4;
        r6.set(r5);
    }

    private void initEncoder() {
    L79:
        e = move-exception;
        c.e(TAG, "video initEncoder error," + e.getMessage());
        e.printStackTrace();
        return;
    L4:
        if (mEncoder != null) goto L74;
        MediaCodec r2 = MediaCodec.createEncoderByType(this.mMime);     // Catch: Exception -> L79
        mEncoder = r2;     // Catch: Exception -> L79
        this.mCodecName = r2.getName();     // Catch: Exception -> L79
        mMediaFormat = MediaFormat.createVideoFormat(this.mMime, this.mWidth, this.mHeight);     // Catch: Exception -> L79
        MediaCodecInfo.CodecProfileLevel[] r3 = mEncoder.getCodecInfo().getCapabilitiesForType(this.mMime).profileLevels;     // Catch: Exception -> L79
        this.mLevel = 0;     // Catch: Exception -> L79
        this.mProfile = 0;     // Catch: Exception -> L79
        if (this.mMime.equals("video/hevc") == false) goto L15;
        int r5 = r3.length;     // Catch: Exception -> L79
        int r6 = 0;
    L8:
        if (r6 >= r5) goto L51;
        MediaCodecInfo.CodecProfileLevel r7 = r3[r6];     // Catch: Exception -> L79
        int r8 = this.mProfile;     // Catch: Exception -> L79
        int r9 = r7.profile;     // Catch: Exception -> L79
        if (r8 != r9) goto L14;
        int r10 = this.mLevel;     // Catch: Exception -> L79
        int r11 = r7.level;     // Catch: Exception -> L79
        if (r10 > r11) goto L14;
        this.mProfile = r9;     // Catch: Exception -> L79
        this.mLevel = r11;     // Catch: Exception -> L79
    L14:
        r6 = r6 + 1;     // Catch: Exception -> L79
    L51:
        mMediaFormat.setInteger("color-format", 2130708361);     // Catch: Exception -> L79
        mMediaFormat.setInteger("bitrate", this.mBps);     // Catch: Exception -> L79
        mMediaFormat.setInteger("frame-rate", this.mFps);     // Catch: Exception -> L79
        int r4 = this.mGopSize;     // Catch: Exception -> L79
        if (r4 == 0) goto L55;
        MediaFormat r12 = mMediaFormat;     // Catch: Exception -> L79
    L58:
        r12.setInteger("i-frame-interval", r4);     // Catch: Exception -> L79
    L60:
        mMediaFormat.setInteger("bitrate-mode", this.mBitRateModel);     // Catch: Exception -> L79
        c.l(TAG, "[Encoder]MediaCodec params:" + this.mVideoEncoderConfig.mEncodeParameter);     // Catch: Exception -> L79
    L71:
        e = move-exception;
        c.l(TAG, "[Encoder]MediaCodec parse error:" + e);     // Catch: Exception -> L79
    L73:
        this.mStrFormat = mMediaFormat.toString();     // Catch: Exception -> L79
        c.j(this, "[Encoder]before configure, MediaCodec format-----:" + this.mStrFormat);     // Catch: Exception -> L79
        a.c().i(mMediaFormat.getInteger("width") + "x" + mMediaFormat.getInteger("height"));     // Catch: Exception -> L79
        this.mVideoEncoderConfig.setPlaneEncodeSize(mMediaFormat.getInteger("width"), mMediaFormat.getInteger("height"));     // Catch: Exception -> L79
        goto L74
    L62:
        if (this.mVideoEncoderConfig.encodeParameterEmpty() == true) goto L73;
        String[] r13 = this.mVideoEncoderConfig.mEncodeParameter.split(":");     // Catch: Exception -> L71
        int r14 = 0;
    L64:
        if (r14 >= r13.length) goto L73;
        String r15 = TAG;     // Catch: Exception -> L71
        c.l(r15, "[Encoder]MediaCodec parse:" + r13[r14]);     // Catch: Exception -> L71
        String[] r16 = r13[r14].split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L71
        if (r16.length != 2) goto L69;
        c.l(r15, "[Encoder]MediaCodec param item: name " + r16[0] + ", value " + r16[1]);     // Catch: Exception -> L71
        YYMediaFormatStrategy.setEncoderParams(mMediaFormat, r16[0], r16[1]);     // Catch: Exception -> L71
    L70:
        r14 = r14 + 1;
        goto L64
    L69:
        c.l(r15, "[Encoder]MediaCodec invalid param item:" + Arrays.toString(r16));     // Catch: Exception -> L71
        goto L70
    L55:
        if (Build.VERSION.SDK_INT < 23) goto L57;
        mMediaFormat.setInteger("i-frame-interval", 1);     // Catch: Exception -> L79
        goto L60
    L57:
        r12 = mMediaFormat;     // Catch: Exception -> L79
        goto L58
    L15:
        VideoEncoderConfig r17 = this.mVideoEncoderConfig;     // Catch: Exception -> L79
        if (r17.mLowDelay == true) goto L51;
        if (r17.mEncodeType != VideoEncoderType.HARD_ENCODER_H264) goto L51;
        int r18 = r3.length;     // Catch: Exception -> L79
        int r19 = 0;
    L20:
        if (r19 >= r18) goto L35;
        MediaCodecInfo.CodecProfileLevel r20 = r3[r19];     // Catch: Exception -> L79
        int r21 = r20.profile;     // Catch: Exception -> L79
        if (r21 > 64) goto L30;
        int r22 = this.mProfile;     // Catch: Exception -> L79
        if (r22 >= r21) goto L26;
        this.mProfile = r21;     // Catch: Exception -> L79
        this.mLevel = r20.level;     // Catch: Exception -> L79
        goto L30
    L26:
        if (r22 != r21) goto L30;
        int r23 = this.mLevel;     // Catch: Exception -> L79
        int r110 = r20.level;     // Catch: Exception -> L79
        if (r23 >= r110) goto L30;
        this.mProfile = r21;     // Catch: Exception -> L79
        this.mLevel = r110;     // Catch: Exception -> L79
    L30:
        if (r21 != 1) goto L34;
        int r24 = this.mBaseLineLevel;     // Catch: Exception -> L79
        int r25 = r20.level;     // Catch: Exception -> L79
        if (r24 >= r25) goto L34;
        this.mBaseLineLevel = r25;     // Catch: Exception -> L79
    L34:
        r19 = r19 + 1;     // Catch: Exception -> L79
        goto L20
    L35:
        boolean r26 = this.mEnableProfile;     // Catch: Exception -> L79
        int r27 = Segment.SIZE;
        if (r26 == false) goto L46;
        int r28 = this.mProfile;     // Catch: Exception -> L79
        if (r28 <= 0) goto L46;
        int r29 = this.mLevel;     // Catch: Exception -> L79
        if (r29 > 8192) goto L44;
        r27 = r29;
    L44:
        this.mLevel = r27;     // Catch: Exception -> L79
        mMediaFormat.setInteger("profile", r28);     // Catch: Exception -> L79
        c.j(this, "mediaFormat.level:" + this.mLevel);     // Catch: Exception -> L79
        MediaFormat r30 = mMediaFormat;     // Catch: Exception -> L79
        int r31 = this.mLevel;     // Catch: Exception -> L79
    L45:
        r30.setInteger("level", r31);     // Catch: Exception -> L79
    L46:
        int r32 = this.mBaseLineLevel;     // Catch: Exception -> L79
        if (r32 > 8192) goto L50;
        r27 = r32;
    L50:
        this.mBaseLineLevel = r27;     // Catch: Exception -> L79
        mMediaFormat.setInteger("profile", 1);     // Catch: Exception -> L79
        c.j(this, "mediaFormat.Baseline level:" + this.mBaseLineLevel);     // Catch: Exception -> L79
        r30 = mMediaFormat;     // Catch: Exception -> L79
        r31 = this.mBaseLineLevel;     // Catch: Exception -> L79
    L74:
        mEncoder.configure(mMediaFormat, null, null, 1);     // Catch: Exception -> L79
        Surface r0 = mInputSurface;     // Catch: Exception -> L79
        if (r0 == null) goto L77;
        r0.release();     // Catch: Exception -> L79
        mInputSurface = null;     // Catch: Exception -> L79
    L77:
        mInputSurface = mEncoder.createInputSurface();     // Catch: Exception -> L79
        mEncoder.start();     // Catch: Exception -> L79
        mInitialized = true;     // Catch: Exception -> L79
    }

    public static boolean isAvailable() {
        return true;
    }

    public static void releaseEncoder() {
        MediaCodec r2 = mEncoder;     // Catch: Throwable -> L10
        if (r2 == null) goto L6;
        r2.stop();     // Catch: Throwable -> L10
        c.l(TAG, "[Encoder] mEncoder.stop");     // Catch: Throwable -> L10
    L6:
        MediaCodec r3 = mEncoder;
        if (r3 == null) goto L9;
        r3.release();
        c.l(TAG, "[Encoder] mEncoder.release");
    L9:
        mEncoder = null;
        Surface r0 = mInputSurface;
        if (r0 == null) goto L19;
        r0.release();
        mInputSurface = null;
    L19:
        if (mMediaFormat == null) goto L21;
        mMediaFormat = null;
    L21:
        mInitialized = false;
        return;
    L10:
        th = move-exception;
        String r4 = TAG;     // Catch: Throwable -> L23
        c.e(r4, "[exception]" + th.getMessage());     // Catch: Throwable -> L23
        MediaCodec r5 = mEncoder;
        if (r5 == null) goto L9;
        r5.release();
        c.l(r4, "[Encoder] mEncoder.release");
    L23:
        th = move-exception;
        MediaCodec r6 = mEncoder;
        if (r6 == null) goto L27;
        r6.release();
        c.l(TAG, "[Encoder] mEncoder.release");
    L27:
        mEncoder = null;
        throw th;
    }

    public void adjustBitRate(int r3) {
        if (mEncoder != null) goto L5;
        return;
    L5:
        int r4 = r3 * Segment.SHARE_MINIMUM;
        Bundle r0 = new Bundle();     // Catch: Throwable -> L8
        r0.putInt("video-bitrate", r4);     // Catch: Throwable -> L8
        mEncoder.setParameters(r0);     // Catch: Throwable -> L8
        c.j(this, "[Encoder]succeed to adjustBitRate " + r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        c.e(this, "[Encoder][exception] adjustBitRate. " + th.toString());
    }

    public void deInit() {
        monitor-enter(this);
        MediaCodec r1 = mEncoder;     // Catch: Throwable -> L14
        if (r1 == null) goto L7;
        r1.stop();     // Catch: Throwable -> L14
        mInitialized = false;     // Catch: Throwable -> L14
        c.j(this, "[Encoder] mEncoder.stop");     // Catch: Throwable -> L14
    L7:
        MediaCodec r2 = mEncoder;     // Catch: Throwable -> L12
        if (r2 == null) goto L10;
        r2.release();     // Catch: Throwable -> L12
        c.j(this, "[Encoder] mEncoder.release");     // Catch: Throwable -> L12
    L10:
        mEncoder = null;     // Catch: Throwable -> L12
    L26:
        monitor-exit(this);     // Catch: Throwable -> L28
        return;
    L12:
        th = move-exception;
        c.e(TAG, "[exception]" + th.getMessage());     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    L14:
        th = move-exception;
        c.e(TAG, "[exception]" + th.getMessage());     // Catch: Throwable -> L19
        MediaCodec r3 = mEncoder;     // Catch: Throwable -> L12
        if (r3 == null) goto L10;
        r3.release();     // Catch: Throwable -> L12
        c.j(this, "[Encoder] mEncoder.release");     // Catch: Throwable -> L12
        goto L10
    L19:
        th = move-exception;
        MediaCodec r4 = mEncoder;     // Catch: Throwable -> L12
        if (r4 == null) goto L23;
        r4.release();     // Catch: Throwable -> L12
        c.j(this, "[Encoder] mEncoder.release");     // Catch: Throwable -> L12
    L23:
        mEncoder = null;     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    }

    public void drainEncoder(EncodeMediaSample r16, boolean r17) {
        c.b(this, "[Encoder]drainEncoder begin");
    L48:
        th = move-exception;
        c.e(TAG, "[Encoder][exception]" + th.toString());
        deInit();
        this.mListener.onError(this.mEncodeId.get(), th.toString());
    L50:
        c.b(this, "[Encoder]drainEncoder end");
        return;
    L4:
        if (mInitialized == true) goto L7;
        c.j(this, "[Encoder]drainEncoder but encoder not started, just return!");     // Catch: Throwable -> L48
        return;
    L7:
        if (r17 == false) goto L10;
        this.mCachedPtsList.clear();     // Catch: Throwable -> L48
        mEncoder.signalEndOfInputStream();     // Catch: Throwable -> L48
        c.j(this, "[Encoder]drainEncoder and siganl that end the encoder!!!! ");     // Catch: Throwable -> L48
    L10:
        if (r16 != null) goto L12;
        long r2 = 0;
    L13:
        this.mCachedPtsList.add(Long.valueOf(r2));     // Catch: Throwable -> L48
        ByteBuffer[] r3 = mEncoder.getOutputBuffers();     // Catch: Throwable -> L48
    L14:
        ByteBuffer[] r13 = r3;
    L15:
        int r14 = mEncoder.dequeueOutputBuffer(this.mBufferInfo, 10000);     // Catch: Throwable -> L48
        if (r14 == (-1)) goto L17;
        if (r14 == (-3)) goto L23;
        if (r14 == (-2)) goto L26;
        if (r14 < 0) goto L31;
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L48
        r4.append("[Encoder]drainEncoder get a frame!! , frameCnt=");     // Catch: Throwable -> L48
        int r5 = this.mFrameCnt + 1;     // Catch: Throwable -> L48
        this.mFrameCnt = r5;     // Catch: Throwable -> L48
        r4.append(r5);     // Catch: Throwable -> L48
        c.b(this, r4.toString());     // Catch: Throwable -> L48
        ByteBuffer r6 = r13[r14];     // Catch: Throwable -> L48
        if (r6 == null) goto L47;
        r6.position(this.mBufferInfo.offset);     // Catch: Throwable -> L48
        MediaCodec.BufferInfo r7 = this.mBufferInfo;     // Catch: Throwable -> L48
        r6.limit(r7.offset + r7.size);     // Catch: Throwable -> L48
        long r8 = this.mBufferInfo.presentationTimeUs / 1000;     // Catch: Throwable -> L48
        if (r8 < 0) goto L36;
        if (this.mCachedPtsList.size() <= 0) goto L41;
        long r9 = this.mCachedPtsList.pop().longValue();     // Catch: Throwable -> L48
    L42:
        this.mListener.onEncodeOutputBuffer(r6, this.mBufferInfo, r9, r8, mEncoder.getOutputFormat(), r16);     // Catch: Throwable -> L48
        mEncoder.releaseOutputBuffer(r14, false);     // Catch: Throwable -> L48
        if ((this.mBufferInfo.flags & 4) == 0) goto L15;
    L44:
        if (r17 == false) goto L50;
        this.mListener.onEndOfInputStream();     // Catch: Throwable -> L48
        goto L50
    L41:
        r9 = 0;
        goto L42
    L36:
        c.l(TAG, "error pts get from encode:" + r8 + ",just return");     // Catch: Throwable -> L48
        return;
    L47:
        throw new RuntimeException("encoderOutputBuffer " + r14 + " was null");     // Catch: Throwable -> L48
    L31:
        String r10 = "[Encoder]drainEncoder error!! ";
    L20:
        c.b(this, r10);     // Catch: Throwable -> L48
        goto L15
    L26:
        MediaFormat r11 = mEncoder.getOutputFormat();     // Catch: Throwable -> L48
        HardEncodeListner r12 = this.mListener;     // Catch: Throwable -> L48
        if (r12 == null) goto L29;
        r12.onEncoderFormatChanged(r11);     // Catch: Throwable -> L48
    L29:
        r10 = "[Encoder]drainEncoder INFO_OUTPUT_FORMAT_CHANGED ";
        goto L20
    L23:
        r3 = mEncoder.getOutputBuffers();     // Catch: Throwable -> L48
        c.b(this, "[Encoder]drainEncoder INFO_OUTPUT_BUFFERS_CHANGED ");     // Catch: Throwable -> L48
        goto L14
    L17:
        if (r17 == false) goto L44;
        r10 = "[Encoder]drainEncoder INFO_TRY_AGAIN_LATER ";
        goto L20
    L12:
        r2 = r16.mAndoridPtsNanos;     // Catch: Throwable -> L48
        goto L13
    }

    public String getFormat() {
        return this.mStrFormat;
    }

    public Surface getInputSurface() {
        return mInputSurface;
    }

    public boolean init(VideoEncoderConfig r3, HardEncodeListner r4) {
        this.mVideoEncoderConfig = r3;
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L15:
        th = move-exception;
        c.e(TAG, "[Encoder][exception]" + th.toString());     // Catch: Throwable -> L20
    L17:
        boolean r5 = mInitialized;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return r5;
    L5:
        if (isAvailable() == true) goto L10;
        c.e(TAG, "hardware encoder is not available");     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L20
        return false;
    L10:
        c.j(this, "[Encoder][procedure] encoder init, configure： " + r3.toString());     // Catch: Throwable -> L15
        this.mWidth = r3.getEncodeWidth();     // Catch: Throwable -> L15
        this.mHeight = r3.getEncodeHeight();     // Catch: Throwable -> L15
        this.mFps = r3.mFrameRate;     // Catch: Throwable -> L15
        this.mBps = r3.mBitRate;     // Catch: Throwable -> L15
        this.mGopSize = r3.mGopSize;     // Catch: Throwable -> L15
        this.mBitRateModel = r3.mBitRateModel;     // Catch: Throwable -> L15
        this.mEnableProfile = r3.mEnableProfile;     // Catch: Throwable -> L15
        if (mInitialized == true) goto L13;
        initEncoder();     // Catch: Throwable -> L15
    L13:
        this.mBufferInfo = new MediaCodec.BufferInfo();     // Catch: Throwable -> L15
        this.mListener = r4;     // Catch: Throwable -> L15
        c.j(this, "[Encoder]MediaCodec format:" + this.mStrFormat);     // Catch: Throwable -> L15
        goto L17
    }

    public void requestSyncFrame() {
        if (mEncoder != null) goto L5;
        return;
    L5:
        if (mInitialized == false) goto L18;
        Bundle r0 = new Bundle();     // Catch: Throwable -> L11
        r0.putInt("request-sync", 0);     // Catch: Throwable -> L11
        mEncoder.setParameters(r0);     // Catch: Throwable -> L11
        int r1 = this.mRequestSyncCnt;     // Catch: Throwable -> L11
        this.mRequestSyncCnt = r1 + 1;     // Catch: Throwable -> L11
        if ((r1 % 30) != 0) goto L17;
        c.l(TAG, "[Encoder]requestSyncFrame, cnt=" + this.mRequestSyncCnt);     // Catch: Throwable -> L11
        return;
    L17:
        return;
    L11:
        th = move-exception;
        c.e(this, "[Encoder][exception] requestSyncFrame: " + th.toString());
        return;
    }
}
