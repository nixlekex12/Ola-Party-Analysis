package com.yy.mediaframework.encoder;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Surface;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.UploadStreamStateParams;
import com.yy.mediaframework.YYVideoCodec;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.stat.UploadStatManager;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.stat.VideoDataStatUtil;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.utils.HardEncoderDump;
import com.yy.mediaframework.utils.MediaCodecUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(18)
public abstract class HardSurfaceEncoder {
    private static String TAG = "HardSurfaceEncoder";
    private static String mCodecName;
    private int check_drainEncoder_data_calc;
    int mBFrameNum;
    int mBps;
    MediaCodec.BufferInfo mBufferInfo;
    private LinkedList<Long> mCachedPtsList;
    private int mColorFormat;
    private HardEncoderDump mDumper;
    private AtomicLong mEncodeId;
    private long mEncodedDeltaPts;
    MediaCodec mEncoder;
    private boolean mEofFlag;
    private boolean mFirstEncodedFrame;
    int mFps;
    private boolean mHasEncodeData;
    int mHeight;
    boolean mInitialized;
    private Constant.EncoderInputMode mInputMode;
    private Surface mInputSurface;
    int mLevel;
    HardEncodeListner mListener;
    private boolean mLowDelay;
    private boolean mLowDelayError;
    private MediaFormat mMediaformat;
    String mMime;
    int mProfile;
    private String mStrFormat;
    int mWidth;
    private byte[] mYuvData;

    static {
    }

    HardSurfaceEncoder(String r5, String r6, long r7) {
        this.mCachedPtsList = new LinkedList();
        this.mInitialized = false;
        AtomicLong r1 = new AtomicLong(-1);
        this.mEncodeId = r1;
        this.mInputMode = Constant.EncoderInputMode.UDEF;
        this.mEncodedDeltaPts = 0;
        this.mFirstEncodedFrame = true;
        this.mStrFormat = "";
        this.mLowDelay = false;
        this.mHasEncodeData = false;
        this.mLowDelayError = false;
        this.check_drainEncoder_data_calc = 0;
        this.mYuvData = null;
        this.mEofFlag = false;
        TAG = r5;
        this.mMime = r6;
        r1.set(r7);
    }

    public static boolean IsAvailable() {
        return true;
    }

    static /* synthetic */ MediaFormat access$002(HardSurfaceEncoder r0, MediaFormat r1) {
        r0.mMediaformat = r1;
        return r1;
    }

    private static boolean awaitUninterruptibly(CountDownLatch r9, long r10) {
        long r0 = SystemClock.elapsedRealtime();
        boolean r2 = false;
        long r3 = r10;
        boolean r5 = false;
    L10:
        r2 = r9.await(r3, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L5
    L7:
        if (r5 == false) goto L9;
        Thread.currentThread().interrupt();
    L9:
        return r2;
    L5:
        r5 = true;
        r3 = r10 - (SystemClock.elapsedRealtime() - r0);
        if (r3 > 0) goto L10;
        goto L7
    }

    private void checkAndSetBFrameEncode(MediaFormat r9, VideoEncoderConfig r10) {
        int r11 = r10.mBFrameNum;
        boolean r1 = false;
        if (r11 != 0) goto L6;
        this.mBFrameNum = 0;
        r9.setInteger("max-bframes", 0);
        UploadStreamStateParams.mBFrameEncode.set(false);
        return;
    L6:
        this.mBFrameNum = r11;
        if ("video/avc".equalsIgnoreCase(this.mMime) == true) goto L9;
    L15:
        boolean r12 = true;
    L17:
        if ("video/hevc".equalsIgnoreCase(this.mMime) == true) goto L19;
    L25:
        r1 = r12;
    L26:
        StringBuilder r13 = new StringBuilder();
        r13.append("Build.HARDWARE : ");
        String r2 = Build.HARDWARE;
        r13.append(r2);
        YMFLog.warn(this, "[Encoder ]", r13.toString());
        if (r1 == true) goto L29;
    L31:
        r9.setInteger("max-bframes", this.mBFrameNum);
        return;
    L29:
        if (r2.startsWith("qcom") == false) goto L31;
        YMFLog.warn(this, "[Encoder ]", this.mMime + " B-frame encoding ...");
        UploadStreamStateParams.mBFrameEncode.set(true);
        goto L31
    L19:
        if (this.mProfile >= 1) goto L21;
    L24:
        YMFLog.warn(this, "[Encoder ]", "Warning, device may not support B-frame hevc encoding.");
        goto L26
    L21:
        if (this.mLevel < 256) goto L24;
        if (Build.VERSION.SDK_INT >= 29) goto L25;
    L9:
        if (this.mProfile >= 2) goto L11;
    L14:
        YMFLog.warn(this, "[Encoder ]", "Warning, device may not support B-frame avc encoding.");
        r12 = false;
        goto L17
    L11:
        if (this.mLevel < 256) goto L14;
        if (Build.VERSION.SDK_INT >= 29) goto L15;
        goto L14
    }

    public static String getCodecName() {
        return mCodecName;
    }

    private void releaseEncoder() {
        if (this.mEncoder == null) goto L5;
        return;
    L5:
        final CountDownLatch r0 = new CountDownLatch(1);
        f.h(new f(new AnonymousClass1(this, r0), "\u200bcom.yy.mediaframework.encoder.HardSurfaceEncoder", "com.yy.mediaframework.encoder.HardSurfaceEncoder#releaseEncoder"), "\u200bcom.yy.mediaframework.encoder.HardSurfaceEncoder").start();
        YMFLog.error(this, "[Encoder ]", "releaseEncoder thread start!");
        if (awaitUninterruptibly(r0, 2000) == true) goto L10;
        YMFLog.error(this, "[Encoder ]", "releaseEncoder Block in :2000ms");
        HardEncodeListner r1 = this.mListener;
        if (r1 == null) goto L12;
        r1.onError(this.mEncodeId.get(), "6", "Blocked");
        return;
    L12:
        return;
    L10:
        YMFLog.error(this, "[Encoder ]", "releaseEncoder end!");
    }

    private YMFImageBuffer selectImageBuffer(YYMediaSample r8) {
        boolean r0 = MediaCodecUtil.isSemiPlanar(this.mColorFormat);
        if (r0 == false) goto L12;
        if (r8.mImageFormat == 1) goto L12;
        StringBuilder r1 = new StringBuilder();
    L7:
        r1.append("input image format:");
        r1.append(r8.mImageFormat);
        r1.append(" not match encoder color format:");
        r1.append(MediaCodecUtil.colorFormatToName(this.mColorFormat));
    L8:
        String r9 = r1.toString();
    L9:
        YMFLog.error(this, "[Encoder ]", r9);
        return null;
    L12:
        if (r0 == false) goto L14;
    L16:
        int r2 = r8.mImageFormat;
        if (r2 == 1) goto L25;
        if (r2 == 2) goto L20;
        r1 = new StringBuilder();
        r1.append("invalid YUV format for media codec:");
        r1.append(r8.mImageFormat);
        goto L8
    L20:
        YMFImageBuffer r10 = r8.mI420;
        if (r10 != null) goto L23;
    L24:
        r9 = "invalid I420 image buffer for media codec.";
        goto L9
    L23:
        if (r10.mData == null) goto L24;
    L30:
        return r10;
    L25:
        r10 = r8.mNV12;
        if (r10 != null) goto L28;
    L31:
        r9 = "invalid NV12 image buffer for media codec.";
        goto L9
    L28:
        if (r10.mData != null) goto L30;
    L14:
        if (r8.mImageFormat == 2) goto L16;
        r1 = new StringBuilder();
        goto L7
    }

    private boolean setColorFormat(MediaFormat r3, Constant.EncoderInputMode r4) {
        if (r4 != Constant.EncoderInputMode.BUFFER) goto L8;
        int r5 = MediaCodecUtil.instance().getColorFormat(this.mMime);
        if (r5 >= 0) goto L9;
        YMFLog.error(this, "[Encoder ]", "hardware encoder do not support YUV420P and YUV420SP as input !");
        return false;
    L9:
        r3.setInteger("color-format", r5);
        this.mColorFormat = r5;
        return true;
    L8:
        r5 = 2130708361;
        goto L9
    }

    private void setEncodeParamFromServer(MediaFormat r10, VideoEncoderConfig r11) {
        YMFLog.info(this, "[Encoder ]", "MediaCodec params:" + r11.mEncodeParameter);
        String r12 = r11.mEncodeParameter;     // Catch: Exception -> L13
        if (r12 == null) goto L21;
        String[] r13 = r12.split(":");     // Catch: Exception -> L13
        int r3 = 0;
    L6:
        if (r3 >= r13.length) goto L22;
        YMFLog.info(this, "[Encoder ]", "MediaCodec parse token:" + r13[r3]);     // Catch: Exception -> L13
        String[] r4 = r13[r3].split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L13
        if (r4.length != 2) goto L11;
        YMFLog.info(TAG, "[Encoder ]", "MediaCodec param item, name:" + r4[0] + ", value:" + r4[1]);     // Catch: Exception -> L13
        setEncoderParams(r10, r4[0], r4[1]);     // Catch: Exception -> L13
    L12:
        r3 = r3 + 1;
        goto L6
    L11:
        YMFLog.info(TAG, "[Encoder ]", "MediaCodec invalid param item:" + Arrays.toString(r4));     // Catch: Exception -> L13
        goto L12
    L22:
        return;
    L21:
        return;
    L13:
        e = move-exception;
        YMFLog.info(TAG, "[Encoder ]", "MediaCodec parse exception:" + e);
        UploadStatManager.getInstance().reportException("0", "4", e.toString());
    }

    private void setProfileLevel(MediaFormat r8, VideoEncoderConfig r9) {
        MediaCodecInfo.CodecProfileLevel[] r0 = this.mEncoder.getCodecInfo().getCapabilitiesForType(this.mMime).profileLevels;
        int r1 = 0;
        this.mLevel = 0;
        this.mProfile = 0;
        if (this.mMime.equals("video/hevc") == false) goto L28;
        if (r9.mBFrameNum == 0) goto L20;
        int r10 = r0.length;
    L8:
        if (r1 >= r10) goto L20;
        MediaCodecInfo.CodecProfileLevel r2 = r0[r1];
        int r5 = r2.profile;
        if (r5 > 1) goto L19;
        int r6 = this.mProfile;
        if (r6 >= r5) goto L15;
        this.mProfile = r5;
        int r3 = r2.level;
    L14:
        this.mLevel = r3;
        goto L19
    L15:
        if (r6 != r5) goto L19;
        int r7 = this.mLevel;
        r3 = r2.level;
        if (r7 >= r3) goto L19;
        this.mProfile = r5;
    L19:
        r1 = r1 + 1;
    L20:
        int r11 = this.mProfile;
        if (r11 <= 0) goto L50;
        int r4 = this.mLevel;
        if (r4 <= 4096) goto L25;
        r4 = 4096;
    L25:
        this.mLevel = r4;
    L26:
        r8.setInteger("profile", r11);
        r8.setInteger("level", this.mLevel);
        return;
    L50:
        return;
    L28:
        if (r9.mLowDelay == false) goto L30;
        return;
    L30:
        if (r9.mEncodeType != VideoEncoderType.HARD_ENCODER_H264) goto L63;
        int r12 = r0.length;
    L32:
        if (r1 >= r12) goto L44;
        MediaCodecInfo.CodecProfileLevel r13 = r0[r1];
        int r14 = r13.profile;
        if (r14 > 64) goto L43;
        int r15 = this.mProfile;
        if (r15 >= r14) goto L39;
        this.mProfile = r14;
        int r16 = r13.level;
    L38:
        this.mLevel = r16;
        goto L43
    L39:
        if (r15 != r14) goto L43;
        int r17 = this.mLevel;
        r16 = r13.level;
        if (r17 >= r16) goto L43;
        this.mProfile = r14;
    L43:
        r1 = r1 + 1;
        goto L32
    L44:
        r11 = this.mProfile;
        if (r11 <= 0) goto L64;
        int r18 = this.mLevel;
        if (r18 <= 8192) goto L49;
        r18 = Segment.SIZE;
    L49:
        this.mLevel = r18;
        goto L26
    L64:
        return;
    }

    public void adjustBitRate(int r4) {
        if (this.mEncoder != null) goto L5;
        return;
    L5:
        int r5 = r4 * 1000;
        Bundle r1 = new Bundle();     // Catch: Throwable -> L8
        r1.putInt("video-bitrate", r5);     // Catch: Throwable -> L8
        this.mEncoder.setParameters(r1);     // Catch: Throwable -> L8
        YMFLog.info(this, "[Encoder ]", "succeed to adjustBitRate:" + r5);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        YMFLog.error(this, "[Encoder ]", "adjustBitRate exception:" + th.toString());
    }

    public void deInit() {
        releaseEncoder();
    }

    public void drainEncoder(long r24, boolean r26) {
    L91:
        e = move-exception;
        deInit();
        UploadStatManager.getInstance().reportException("0", "1", e.toString());
        YMFLog.error(this, "[Encoder ]", "drainEncoder exception:" + e.toString());
        HardEncodeListner r3 = this.mListener;
        if (r3 == null) goto L123;
        r3.onError(this.mEncodeId.get(), "1", e.toString());
        return;
    L123:
        return;
    L4:
        if (this.mInitialized == true) goto L8;
        YMFLog.info(this, "[Encoder ]", "drainEncoder but encoder not started, just return!");     // Catch: Exception -> L91
        return;
    L8:
        if (r26 == false) goto L16;
        this.mCachedPtsList.clear();     // Catch: Exception -> L91
        this.mFirstEncodedFrame = true;     // Catch: Exception -> L91
        if (this.mInputSurface == null) goto L12;
        this.mEncoder.signalEndOfInputStream();     // Catch: Exception -> L91
        return;
    L12:
        int r7 = this.mEncoder.dequeueInputBuffer(100);     // Catch: Exception -> L91
        if (r7 < 0) goto L119;
        this.mEncoder.queueInputBuffer(r7, 0, 0, 0, 4);     // Catch: Exception -> L91
        return;
    L119:
        return;
    L16:
        this.mCachedPtsList.add(Long.valueOf(r24));     // Catch: Exception -> L91
        this.mHasEncodeData = false;     // Catch: Exception -> L91
        ByteBuffer[] r8 = this.mEncoder.getOutputBuffers();     // Catch: Exception -> L91
        int r9 = 0;
    L17:
        int r10 = this.mEncoder.dequeueOutputBuffer(this.mBufferInfo, 100);     // Catch: Exception -> L91
        int r11 = this.check_drainEncoder_data_calc;     // Catch: Exception -> L91
        this.check_drainEncoder_data_calc = r11 + 1;     // Catch: Exception -> L91
        if (r11 <= 2147483646) goto L21;
        this.check_drainEncoder_data_calc = 0;     // Catch: Exception -> L91
    L21:
        if (r10 == (-1)) goto L23;
        if (r10 == (-3)) goto L34;
        if (r10 == (-2)) goto L37;
        if (r10 < 0) goto L41;
        ByteBuffer r15 = r8[r10];     // Catch: Exception -> L91
        if (r15 == null) goto L90;
        r15.position(this.mBufferInfo.offset);     // Catch: Exception -> L91
        MediaCodec.BufferInfo r12 = this.mBufferInfo;     // Catch: Exception -> L91
        r15.limit(r12.offset + r12.size);     // Catch: Exception -> L91
        long r13 = this.mBufferInfo.presentationTimeUs / 1000;     // Catch: Exception -> L91
        YMFLiveStatisticManager.getInstance().endEncode(0, r13);     // Catch: Exception -> L91
        if (this.mCachedPtsList.size() <= 0) goto L48;
        long r16 = this.mCachedPtsList.pop().longValue();     // Catch: Exception -> L91
    L50:
        if (r16 != 0) goto L52;
        long r18 = r13;
    L54:
        if ((this.mBufferInfo.flags & 2) != 0) goto L56;
        long r20 = r13;
    L61:
        if (this.mBufferInfo.size != 0) goto L63;
    L74:
        this.mEncoder.releaseOutputBuffer(r10, false);     // Catch: Exception -> L91
        if ((this.mBufferInfo.flags & 4) != 0) goto L82;
        if (this.mLowDelay == false) goto L17;
        if (this.mHasEncodeData == false) goto L17;
    L82:
        if (this.mHasEncodeData == true) goto L85;
        this.mListener.onNoEncodedDataOut();     // Catch: Exception -> L91
    L85:
        if (this.mLowDelayError == false) goto L120;
        HardEncodeListner r0 = this.mListener;     // Catch: Exception -> L91
        if (r0 == null) goto L121;
        r0.onError(this.mEncodeId.get(), "1", "LowDelay onNoEncodedDataOut!");     // Catch: Exception -> L91
        return;
    L121:
        return;
    L120:
        return;
    L63:
        if (this.mMediaformat != null) goto L66;
        this.mMediaformat = this.mEncoder.getOutputFormat();     // Catch: Exception -> L91
    L66:
        if (this.mFirstEncodedFrame == false) goto L70;
        this.mFirstEncodedFrame = false;     // Catch: Exception -> L91
        if (r20 == r18) goto L70;
        this.mEncodedDeltaPts = r18 - r20;     // Catch: Exception -> L91
        YMFLog.info(this, "[Encoder ]", " mEncodedDeltaPts " + this.mEncodedDeltaPts);     // Catch: Exception -> L91
    L70:
        this.mListener.onEncodedDataAvailableSample(r15, this.mBufferInfo, r18, r20 + this.mEncodedDeltaPts, this.mMediaformat);     // Catch: Exception -> L91
        if (this.mLowDelay == false) goto L73;
        this.mHasEncodeData = true;     // Catch: Exception -> L91
    L73:
        this.check_drainEncoder_data_calc = 0;     // Catch: Exception -> L91
        goto L74
    L56:
        if (this.mMediaformat != null) goto L58;
        this.mMediaformat = this.mEncoder.getOutputFormat();     // Catch: Exception -> L91
    L58:
        r20 = r13;
        this.mListener.onEncodedHeaderAvailableSample(r15, this.mBufferInfo, r18, r20, this.mMediaformat);     // Catch: Exception -> L91
        this.mBufferInfo.size = 0;     // Catch: Exception -> L91
        goto L61
    L52:
        r18 = r16;
        goto L54
    L48:
        r16 = 0;
        goto L50
    L90:
        throw new RuntimeException("encoderOutputBuffer " + r10 + " was null");     // Catch: Exception -> L91
    L41:
        YMFLog.warn(this, "[Encoder ]", "Catch, MediaCodec.EncoderStatus : " + r10);     // Catch: Exception -> L91
        return;
    L37:
        MediaFormat r14 = this.mEncoder.getOutputFormat();     // Catch: Exception -> L91
        this.mMediaformat = r14;     // Catch: Exception -> L91
        HardEncodeListner r17 = this.mListener;     // Catch: Exception -> L91
        if (r17 == null) goto L17;
        r17.onEncoderFomratChanged(r14);     // Catch: Exception -> L91
        goto L17
    L34:
        r8 = this.mEncoder.getOutputBuffers();     // Catch: Exception -> L91
        goto L17
    L23:
        if (this.mLowDelay == false) goto L25;
        int r19 = r9 + 1;     // Catch: Exception -> L91
        if (r9 > 400) goto L30;
        r9 = r19;
        goto L17
    L30:
        this.mLowDelayError = true;     // Catch: Exception -> L91
        String r1 = "Run LowDelay, MediaCodec.INFO_TRY_AGAIN_LATER, InputMode:" + this.mInputMode.ordinal();     // Catch: Exception -> L91
    L27:
        YMFLog.warn(this, "[Encoder ]", r1);     // Catch: Exception -> L91
        goto L82
    L25:
        if ((this.check_drainEncoder_data_calc % (this.mFps * 10)) != 0) goto L82;
        r1 = "Not LowDelay, MediaCodec.INFO_TRY_AGAIN_LATER, InputMode:" + this.mInputMode.ordinal();     // Catch: Exception -> L91
        goto L27
    }

    public void feedEncoder(YYMediaSample r14) {
        if (this.mInitialized == true) goto L6;
        YMFLog.info(this, "[Encoder ]", "feedEncoder but encoder not started, just return!");
        return;
    L6:
        YMFImageBuffer r0 = selectImageBuffer(r14);
        if (r0 != null) goto L9;
        return;
    L9:
        ByteBuffer[] r2 = this.mEncoder.getInputBuffers();
    L10:
        int r7 = this.mEncoder.dequeueInputBuffer(1000);
        if (r7 < 0) goto L10;
        ByteBuffer r3 = r2[r7];
        r3.clear();
        int r4 = r3.capacity();
        int r6 = r0.mBufSize;
        if (r4 < r6) goto L20;
        byte[] r1 = this.mYuvData;
        if (r1 != null) goto L17;
    L18:
        this.mYuvData = new byte[r6];
    L19:
        r0.mData.rewind();
        r0.mData.get(this.mYuvData);
        r3.put(this.mYuvData);
        this.mEncoder.queueInputBuffer(r7, 0, r0.mBufSize, r14.mYYPtsMillions * 1000, 0);
        return;
    L17:
        if (r1.length == r6) goto L19;
    L20:
        YMFLog.error(this, "[Encoder ]", "invalid data buffer size.");
    }

    public boolean getCacheEncodedData() {
        boolean r3 = false;
    L71:
        th = th;
    L72:
        deInit();
        UploadStatManager.getInstance().reportException("0", "1", th.toString());
        YMFLog.error(this, "[Encoder ]", "getCacheEncodedData exception:" + th.toString());
        HardEncodeListner r2 = this.mListener;
        if (r2 == null) goto L92;
        r2.onError(this.mEncodeId.get(), "1", th.toString());
        return r3;
    L92:
        return r3;
    L4:
        if (this.mInitialized == true) goto L7;
        YMFLog.info(this, "[Encoder ]", "drainEncoder but encoder not started, just return!");     // Catch: Throwable -> L71
        return false;
    L7:
        int r0 = 3;
        boolean r4 = this.mEofFlag;     // Catch: Throwable -> L71
        long r5 = 100;
        if (r4 == false) goto L10;
    L13:
        if (r4 == false) goto L15;
    L19:
        this.mHasEncodeData = false;     // Catch: Throwable -> L71
        ByteBuffer[] r6 = this.mEncoder.getOutputBuffers();     // Catch: Throwable -> L71
        boolean r8 = false;
    L76:
        int r9 = this.mEncoder.dequeueOutputBuffer(this.mBufferInfo, r5);     // Catch: Throwable -> L69
        if (r9 != (-1)) goto L28;
        int r10 = r0 - 1;     // Catch: Throwable -> L69
        if (r0 == 0) goto L90;
        YMFLog.warn(this, "[Encoder ]", "getCacheEncodedData INFO_TRY_AGAIN_LATER!");     // Catch: Throwable -> L69
        r0 = r10;
    L66:
        r5 = 100;
    L90:
        return r8;
    L28:
        if (r9 != (-3)) goto L31;
        r6 = this.mEncoder.getOutputBuffers();     // Catch: Throwable -> L69
        goto L66
    L31:
        if (r9 != (-2)) goto L36;
        MediaFormat r11 = this.mEncoder.getOutputFormat();     // Catch: Throwable -> L69
        HardEncodeListner r12 = this.mListener;     // Catch: Throwable -> L69
        if (r12 == null) goto L66;
        r12.onEncoderFomratChanged(r11);     // Catch: Throwable -> L69
        goto L66
    L36:
        if (r9 == 4) goto L37;
        if (r9 < 0) goto L40;
        ByteBuffer r14 = r6[r9];     // Catch: Throwable -> L69
        if (r14 == null) goto L68;
        r14.position(this.mBufferInfo.offset);     // Catch: Throwable -> L69
        MediaCodec.BufferInfo r13 = this.mBufferInfo;     // Catch: Throwable -> L69
        r14.limit(r13.offset + r13.size);     // Catch: Throwable -> L69
        YMFLiveStatisticManager.getInstance().endEncode(0, this.mBufferInfo.presentationTimeUs / 1000);     // Catch: Throwable -> L69
        long r15 = this.mBufferInfo.presentationTimeUs / 1000;     // Catch: Throwable -> L69
        if (this.mCachedPtsList.size() <= 0) goto L46;
        long r17 = this.mCachedPtsList.pop().longValue();     // Catch: Throwable -> L69
    L48:
        if (r17 != 0) goto L50;
        long r19 = r15;
    L51:
        MediaCodec.BufferInfo r16 = this.mBufferInfo;     // Catch: Throwable -> L69
        if ((r16.flags & 2) == 0) goto L54;
        long r7 = r15;
        this.mListener.onEncodedHeaderAvailableSample(r14, r16, r19, r7, this.mEncoder.getOutputFormat());     // Catch: Throwable -> L69
        this.mBufferInfo.size = 0;     // Catch: Throwable -> L69
    L56:
        if (this.mBufferInfo.size == 0) goto L58;
        YMFLog.info(this, "[Encoder ]", "getCacheEncodedData pts:" + r7 + "->" + this.mCachedPtsList.size());     // Catch: Throwable -> L69
        this.mListener.onEncodedDataAvailableSample(r14, this.mBufferInfo, r19, r7 + this.mEncodedDeltaPts, this.mEncoder.getOutputFormat());     // Catch: Throwable -> L69
        r8 = true;
    L58:
        this.mEncoder.releaseOutputBuffer(r9, false);     // Catch: Throwable -> L69
        if ((this.mBufferInfo.flags & 4) != 0) goto L60;
        if (this.mLowDelay == false) goto L66;
        if (this.mHasEncodeData == false) goto L66;
    L60:
        YMFLog.info(this, "[Encoder ]", "out: BUFFER_FLAG_END_OF_STREAM:" + this.mCachedPtsList.size());     // Catch: Throwable -> L69
        return false;
    L54:
        r7 = r15;
        goto L56
    L50:
        r19 = r17;
        goto L51
    L46:
        r17 = 0;
        goto L48
    L68:
        throw new RuntimeException("encoderOutputBuffer " + r9 + " was null");     // Catch: Throwable -> L69
    L40:
        return r8;
    L37:
        YMFLog.error(this, "[Encoder ]", "input frame:BUFFER_FLAG_END_OF_STREAM" + this.mCachedPtsList.size());     // Catch: Throwable -> L69
        return r8;
    L69:
        th = th;
        r3 = r8;
        goto L72
    L15:
        if (this.mInputSurface != null) goto L19;
        int r18 = this.mEncoder.dequeueInputBuffer(100);     // Catch: Throwable -> L71
        if (r18 < 0) goto L19;
        this.mEncoder.queueInputBuffer(r18, 0, 0, 0, 4);     // Catch: Throwable -> L71
    L12:
        this.mEofFlag = true;     // Catch: Throwable -> L71
        goto L19
    L10:
        if (this.mInputSurface == null) goto L13;
        this.mEncoder.signalEndOfInputStream();     // Catch: Throwable -> L71
        goto L12
    }

    public String getFormat() {
        return this.mStrFormat;
    }

    public Surface getInputSurface() {
        return this.mInputSurface;
    }

    public boolean init(VideoEncoderConfig r7, HardEncodeListner r8, Constant.EncoderInputMode r9) {
        if (IsAvailable() == true) goto L6;
        YMFLog.error(this, "[Encoder ]", "hardware encoder is not available");
        return false;
    L6:
        deInit();
        monitor-enter(this);
        YMFLog.info(this, "[Encoder ]", "encoder init, configure:" + r7.toString());     // Catch: Throwable -> L22
        this.mWidth = r7.getEncodeWidth();     // Catch: Throwable -> L22
        this.mHeight = r7.getEncodeHeight();     // Catch: Throwable -> L22
        UploadStatManager.getInstance().setDecoderResolution(VideoDataStatUtil.getDPI(this.mWidth, this.mHeight));     // Catch: Throwable -> L22
        VideoDataStat.getInstance().setDynamicEncodeFrameRate(r7.mFrameRate);     // Catch: Throwable -> L22
        this.mFps = r7.mFrameRate;     // Catch: Throwable -> L22
        this.mBps = r7.mBitRate;     // Catch: Throwable -> L22
        this.mLowDelay = r7.mLowDelay;     // Catch: Throwable -> L22
        MediaCodec r2 = MediaCodec.createEncoderByType(this.mMime);     // Catch: Throwable -> L22
        this.mEncoder = r2;     // Catch: Throwable -> L22
        mCodecName = r2.getName();     // Catch: Throwable -> L22
        MediaFormat r3 = MediaFormat.createVideoFormat(this.mMime, this.mWidth, this.mHeight);     // Catch: Throwable -> L22
        setProfileLevel(r3, r7);     // Catch: Throwable -> L22
        if (setColorFormat(r3, r9) == true) goto L14;
        deInit();     // Catch: Throwable -> L22
        monitor-exit(this);     // Catch: Throwable -> L32
        return false;
    L14:
        this.mInputMode = r9;     // Catch: Throwable -> L22
        this.check_drainEncoder_data_calc = 0;     // Catch: Throwable -> L22
        r3.setInteger("bitrate", this.mBps);     // Catch: Throwable -> L22
        r3.setInteger("bitrate-mode", 2);     // Catch: Throwable -> L22
        r3.setInteger("frame-rate", this.mFps);     // Catch: Throwable -> L22
        r3.setInteger("i-frame-interval", 3);     // Catch: Throwable -> L22
        setEncodeParamFromServer(r3, r7);     // Catch: Throwable -> L22
        checkAndSetBFrameEncode(r3, r7);     // Catch: Throwable -> L22
        if (this.mLowDelay == false) goto L17;
        r3.setInteger("i-frame-interval", 1);     // Catch: Throwable -> L22
    L17:
        this.mStrFormat = r3.toString();     // Catch: Throwable -> L22
        YMFLog.info(this, "[Encoder ]", "MediaCodec format:" + this.mStrFormat);     // Catch: Throwable -> L22
        this.mEncoder.configure(r3, null, null, 1);     // Catch: Throwable -> L22
        if (r9 != Constant.EncoderInputMode.SURFACE) goto L20;
        this.mInputSurface = this.mEncoder.createInputSurface();     // Catch: Throwable -> L22
    L20:
        this.mBufferInfo = new MediaCodec.BufferInfo();     // Catch: Throwable -> L22
        this.mEncoder.start();     // Catch: Throwable -> L22
        this.mInitialized = true;     // Catch: Throwable -> L22
        this.mFirstEncodedFrame = true;     // Catch: Throwable -> L22
        this.mEncodedDeltaPts = 0;     // Catch: Throwable -> L22
        this.mListener = r8;     // Catch: Throwable -> L22
        YMFLog.info(this, "[Encoder ]", "codec:" + mCodecName + " start success, level:" + this.mLevel + ", profile:" + this.mProfile + " inputMode:" + r9 + " colorFormat:" + MediaCodecUtil.colorFormatToName(this.mColorFormat));     // Catch: Throwable -> L22
        YYVideoCodec.setCurrentEncodeName(mCodecName);     // Catch: Throwable -> L22
    L29:
        boolean r10 = this.mInitialized;     // Catch: Throwable -> L32
        monitor-exit(this);     // Catch: Throwable -> L32
        return r10;
    L22:
        th = move-exception;
        YMFLog.error(this, "[Encoder ]", "init exception:" + th.toString());     // Catch: Throwable -> L32
        int r4 = r7.mBFrameNum;     // Catch: Throwable -> L32
        if (r4 <= 0) goto L28;
        r7.mBFrameNum = r4 - 1;     // Catch: Throwable -> L32
        return init(r7, r8, r9);
    L28:
        this.mInitialized = false;     // Catch: Throwable -> L32
        UploadStatManager.getInstance().reportException("0", "2", th.toString());     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    }

    public void recoverCachedPtsList(long r2) {
        this.mCachedPtsList.addFirst(Long.valueOf(r2));
    }

    public void requestSyncFrame() {
        if (this.mEncoder != null) goto L5;
        return;
    L5:
        if (this.mInitialized == false) goto L15;
        Bundle r1 = new Bundle();     // Catch: Throwable -> L9
        r1.putInt("request-sync", 0);     // Catch: Throwable -> L9
        this.mEncoder.setParameters(r1);     // Catch: Throwable -> L9
        YMFLog.info(this, "[Encoder ]", "requestSyncFrame");     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        YMFLog.error(this, "[Encoder ]", "requestSyncFrame exception:" + th.toString());
        return;
    }

    public void setEncoderParams(MediaFormat r20, String r21, String r22) {
        r21.hashCode();
        switch(r21.hashCode()) {
            case -1228625131: goto L46;
            case -1196879385: goto L42;
            case -1165461084: goto L38;
            case -1086653437: goto L34;
            case -541084162: goto L30;
            case -309425751: goto L26;
            case -271617982: goto L22;
            case -108059053: goto L18;
            case 102865796: goto L14;
            case 376309611: goto L10;
            case 1570203800: goto L6;
            default: goto L4;
        };
    L4:
        byte r4 = -1;
    L50:
        switch(r4) {
            case 0: goto L103;
            case 1: goto L102;
            case 2: goto L101;
            case 3: goto L100;
            case 4: goto L99;
            case 5: goto L58;
            case 6: goto L57;
            case 7: goto L56;
            case 8: goto L55;
            case 9: goto L54;
            case 10: goto L53;
            default: goto L51;
        };
    L51:
        String r1 = "unsupported params:" + r21;
    L52:
        YMFLog.info(this, "[Encoder ]", r1);
        return;
    L53:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set repeat-previous-frame-after:" + r22);
        r20.setInteger("repeat-previous-frame-after", Integer.parseInt(r22));
        return;
    L54:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set i-frame-interval:" + r22);
        int r2 = Integer.parseInt(r22);
        String r3 = "i-frame-interval";
    L104:
        r20.setInteger(r3, r2);
        return;
    L55:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set level:" + r22);
        r20.setInteger("level", Integer.parseInt(r22));
        return;
    L56:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set color-range:" + r22);
        r20.setInteger("color-range", Integer.parseInt(r22));
        return;
    L57:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set i-frame-interval:" + r22);
        r20.setInteger("intra-refresh-period", Integer.parseInt(r22));
        return;
    L58:
        String r5 = r22.toLowerCase();
        r5.hashCode();
        switch(r5.hashCode()) {
            case -1820889799: goto L86;
            case -1720785339: goto L82;
            case -1217395903: goto L78;
            case 3202466: goto L74;
            case 3343801: goto L70;
            case 915435666: goto L66;
            case 915435730: goto L62;
            default: goto L60;
        };
    L60:
        byte r9 = -1;
    L89:
        switch(r9) {
            case 0: goto L98;
            case 1: goto L96;
            case 2: goto L95;
            case 3: goto L94;
            case 4: goto L93;
            case 5: goto L92;
            case 6: goto L91;
            default: goto L90;
        };
    L90:
        r1 = "MediaCodec set profile:error keyword";
        goto L52
    L91:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set profile:High444");
        int r6 = 64;
    L97:
        r20.setInteger("profile", r6);
        return;
    L92:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set profile:High422");
        r6 = 32;
        goto L97
    L93:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set profile:Main");
        r6 = 2;
        goto L97
    L94:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set profile:High");
        r6 = 8;
        goto L97
    L95:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set profile:High10");
        r6 = 16;
        goto L97
    L96:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set profile:Baseline");
        r6 = 1;
        goto L97
    L98:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set profile:Extended");
        r6 = 4;
        goto L97
    L62:
        if (r5.equals("high444") == false) goto L60;
        r9 = 6;
        goto L89
    L66:
        if (r5.equals("high422") == false) goto L60;
        r9 = 5;
        goto L89
    L70:
        if (r5.equals("main") == false) goto L60;
        r9 = 4;
        goto L89
    L74:
        if (r5.equals("high") == false) goto L60;
        r9 = 3;
        goto L89
    L78:
        if (r5.equals("high10") == false) goto L60;
        r9 = 2;
        goto L89
    L82:
        if (r5.equals("baseline") == false) goto L60;
        r9 = 1;
        goto L89
    L86:
        if (r5.equals("extended") == false) goto L60;
        r9 = 0;
        goto L89
    L99:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set complexity:" + r22);
        r20.setInteger("complexity", Integer.parseInt(r22));
        return;
    L100:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set bitrate-mode:" + r22);
        r20.setInteger("bitrate-mode", Integer.parseInt(r22));
        return;
    L101:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set priority:" + r22);
        r20.setInteger(RemoteMessageConst.Notification.PRIORITY, Integer.parseInt(r22));
        return;
    L102:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set color-standard:" + r22);
        r20.setInteger("color-standard", Integer.parseInt(r22));
        return;
    L103:
        YMFLog.info(this, "[Encoder ]", "MediaCodec set color-transfer:" + r22);
        r2 = Integer.parseInt(r22);
        r3 = "color-transfer";
        goto L104
    L6:
        if (r21.equals("repeat-previous-frame-after") == false) goto L4;
        r4 = 10;
        goto L50
    L10:
        if (r21.equals("gop_duration") == false) goto L4;
        r4 = 9;
        goto L50
    L14:
        if (r21.equals("level") == false) goto L4;
        r4 = 8;
        goto L50
    L18:
        if (r21.equals("color-range") == false) goto L4;
        r4 = 7;
        goto L50
    L22:
        if (r21.equals("intra-refresh-period") == false) goto L4;
        r4 = 6;
        goto L50
    L26:
        if (r21.equals("profile") == false) goto L4;
        r4 = 5;
        goto L50
    L30:
        if (r21.equals("complexity") == false) goto L4;
        r4 = 4;
        goto L50
    L34:
        if (r21.equals("bitrate-mode") == false) goto L4;
        r4 = 3;
        goto L50
    L38:
        if (r21.equals(RemoteMessageConst.Notification.PRIORITY) == false) goto L4;
        r4 = 2;
        goto L50
    L42:
        if (r21.equals("color-standard") == false) goto L4;
        r4 = 1;
        goto L50
    L46:
        if (r21.equals("color-transfer") == false) goto L4;
        r4 = 0;
        goto L50
    }
}
