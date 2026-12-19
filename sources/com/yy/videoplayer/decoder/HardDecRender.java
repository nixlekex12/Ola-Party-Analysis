package com.yy.videoplayer.decoder;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.view.Surface;
import com.applovin.impl.pw;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.videoplayer.VideoPlayer;
import com.yy.videoplayer.stat.f;
import com.yy.videoplayer.utils.n;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public abstract class HardDecRender {
    private IDecoderDataOutCallBack decoderDataOutCallBack;
    private int mColorFormat;
    protected String mCrashTsFirst;
    protected String mCrashTsSecond;
    protected MediaCodec mDecoder;
    private HashMap<String, Object> mDecoderInfoMap;
    protected String mDumpFrameName;
    protected byte[] mDumpIDRFrame;
    protected byte[] mDumpSpsPps;
    private boolean mEndOfStream;
    private boolean mFirstDecodedDataOut;
    final Object mForceFlushLock;
    protected MediaFormat mFormat;
    protected long mGroupId;
    protected int mHeight;
    protected MediaCodec.BufferInfo mInfo;
    protected boolean mInitialized;
    protected ByteBuffer[] mInputBuffers;
    protected int mInputIndex;
    protected boolean mIsExceptionOccured;
    private long mLastInputPts;
    private long mLastOutputPts;
    private HashMap<Long, VideoConstant.ExtraData> mLayoutInfoMap;
    protected AtomicBoolean mMediaCodecStopState;
    protected boolean mNeedConfig;
    protected int mNoFrameCnt;
    private long mNoFrameCount;
    private OnDecoderYUVListener mOnDecoderYUVListener;
    private long mOutFrameNum;
    protected ByteBuffer[] mOutputBuffers;
    private boolean mOutputSurfaceChange;
    protected AtomicBoolean mSecondTsWriten;
    protected long mStreamId;
    protected int mStride;
    protected Surface mSurface;
    protected int mWidth;

    public interface IDecoderDataOutCallBack {
        void onFirstDecodedDataOut();
    }

    public static class MediaCodecErrorType {
        public MediaCodecErrorType() {
        }
    }

    public interface OnDecoderYUVListener {
        void OnDecoderYUVListener(int r1, int r2, ByteBuffer r3, int r4, VideoConstant.ExtraData r5, long r6, int r8, int r9, MediaFormat r10);
    }

    protected HardDecRender() {
        this.mNeedConfig = true;
        this.mWidth = 720;
        this.mHeight = 1280;
        this.mStride = 720;
        this.mMediaCodecStopState = new AtomicBoolean(false);
        this.mDumpSpsPps = null;
        this.mDumpIDRFrame = null;
        this.mDumpFrameName = null;
        this.mLastInputPts = -1;
        this.mLastOutputPts = -1;
        this.mOutFrameNum = -1;
        this.mInputIndex = 0;
        this.mNoFrameCount = 0;
        this.mColorFormat = 0;
        this.mDecoderInfoMap = new HashMap();
        this.mLayoutInfoMap = new HashMap();
        this.mOutputSurfaceChange = false;
        this.mForceFlushLock = new Object();
        this.mFirstDecodedDataOut = false;
        this.decoderDataOutCallBack = null;
        this.mEndOfStream = false;
    }

    protected static boolean IsAvailable(String r0) {
        if (r0 == null) goto L4;
        return true;
    L4:
        return false;
    }

    private long PushFrameWithoutSurface(String r28, String r29, byte[] r30, VideoConstant.ExtraData r31, long r32, boolean r34) {
        monitor-enter(this);
        long r11 = 0;
        int r13 = 1;
        if (this.mNeedConfig == false) goto L10;
        if (r34 == true) goto L10;
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L72
        monitor-exit(this);     // Catch: Throwable -> L72
        return 0;
    L10:
        if (r30 != null) goto L15;
        n.c(this, "[Decoder ]", "HardDecRender  bf is null!!!");     // Catch: Throwable -> L72
        monitor-exit(this);     // Catch: Throwable -> L72
        return 0;
    L15:
        if (this.mInitialized == true) goto L17;
        reset(this.mSurface, r28, r29, this.mWidth, this.mHeight);     // Catch: Throwable -> L72
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L72
    L17:
        this.mLastInputPts = r32;     // Catch: Throwable -> L72
        if (r34 == false) goto L20;
        byte[] r2 = new byte[r30.length];     // Catch: Throwable -> L72
        this.mDumpSpsPps = r2;     // Catch: Throwable -> L72
        System.arraycopy(r30, 0, r2, 0, r30.length);     // Catch: Throwable -> L72
    L21:
        int r3 = -1;
        int r4 = this.mDecoder.dequeueInputBuffer(500000);     // Catch: Exception -> L66 Throwable -> L72
        long r5 = 1000;
        if (r4 < 0) goto L29;
        ByteBuffer r6 = this.mInputBuffers[r4];     // Catch: Exception -> L64 Throwable -> L72
        r6.clear();     // Catch: Exception -> L64 Throwable -> L72
        r6.put(r30);     // Catch: Exception -> L64 Throwable -> L72
        if (r34 == false) goto L28;
        n.e(this, "[Decoder ]", "HardDecRender PushFrame config video");     // Catch: Exception -> L64 Throwable -> L72
        this.mDecoder.queueInputBuffer(r4, 0, r30.length, r32 * 1000, 2);     // Catch: Exception -> L64 Throwable -> L72
        this.mInputIndex = 0;     // Catch: Exception -> L64 Throwable -> L72
        goto L29
    L28:
        this.mDecoder.queueInputBuffer(r4, 0, r30.length, r32 * 1000, 0);     // Catch: Exception -> L64 Throwable -> L72
        this.mInputIndex++;     // Catch: Exception -> L64 Throwable -> L72
    L64:
        e = e;
        r3 = r4;
    L67:
        this.mNoFrameCnt++;     // Catch: Throwable -> L72
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L72
        f.a().e("pushFrame_codec_" + r28);     // Catch: Throwable -> L72
        n.c(this, "[Decoder ]", "HardDecRender PushFrame exception " + n.n(e));     // Catch: Throwable -> L72
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 4);     // Catch: Throwable -> L72
        r4 = r3;
    L68:
        if (r4 >= 0) goto L70;
        n.p(this, "[Decoder ]", "HardDecRender PushFrame will skip current frame pts:" + r32 + " size:" + r30.length);     // Catch: Throwable -> L72
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 2);     // Catch: Throwable -> L72
    L70:
        monitor-exit(this);     // Catch: Throwable -> L72
        return r11;
    L29:
        int r7 = this.mDecoder.dequeueOutputBuffer(this.mInfo, 0);     // Catch: Exception -> L64 Throwable -> L72
        if (r7 >= 0) goto L31;
        if (r7 != (-3)) goto L51;
        this.mOutputBuffers = this.mDecoder.getOutputBuffers();     // Catch: Exception -> L64 Throwable -> L72
        n.e(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_BUFFERS_CHANGED");     // Catch: Exception -> L64 Throwable -> L72
    L49:
        r13 = 1;
        goto L29
    L51:
        if (r7 != (-2)) goto L56;
        MediaFormat r8 = this.mDecoder.getOutputFormat();     // Catch: Exception -> L64 Throwable -> L72
        this.mFormat = r8;     // Catch: Exception -> L64 Throwable -> L72
        int r9 = r8.getInteger("color-format");     // Catch: Exception -> L64 Throwable -> L72
        if (this.mColorFormat == r9) goto L55;
        n.p(this, "[Decoder ]", "FORMAT change " + this.mColorFormat + ">" + r9);     // Catch: Exception -> L64 Throwable -> L72
        this.mColorFormat = r9;     // Catch: Exception -> L64 Throwable -> L72
    L55:
        this.mWidth = this.mFormat.getInteger("width");     // Catch: Exception -> L64 Throwable -> L72
        this.mHeight = this.mFormat.getInteger("height");     // Catch: Exception -> L64 Throwable -> L72
        this.mStride = this.mFormat.getInteger("stride");     // Catch: Exception -> L64 Throwable -> L72
        VideoPlayer.c().d(this.mStreamId, VideoPlayer.VideoPlayerInfoEnum.RESOLUTION);     // Catch: Exception -> L64 Throwable -> L72
        n.e(this, "[Decoder ]", "HardDecRender PushFrame INFO_OUTPUT_FORMAT_CHANGED format " + this.mDecoder.getOutputFormat() + " width " + this.mWidth + " height " + this.mHeight + " mStride " + this.mStride);     // Catch: Exception -> L64 Throwable -> L72
        r5 = 1000;
        goto L49
    L56:
        if (r7 != (-1)) goto L62;
        int r0 = this.mNoFrameCnt + 1;     // Catch: Exception -> L64 Throwable -> L72
        this.mNoFrameCnt = r0;     // Catch: Exception -> L64 Throwable -> L72
        if ((r0 % CrashConfig.DEFAULT_MAX_NO_OF_LINES) != 0) goto L60;
        n.c(this, "[Decoder ]", "HardDecRender PushFrameWithoutSurface noFrameCnt " + this.mNoFrameCnt);     // Catch: Exception -> L64 Throwable -> L72
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 1);     // Catch: Exception -> L64 Throwable -> L72
    L60:
        String r1 = "[Decoder ]";
        String r10 = "HardDecRender PushFrameWithoutSurface INFO_TRY_AGAIN_LATER, no frame count:" + this.mNoFrameCnt;     // Catch: Exception -> L64 Throwable -> L72
    L61:
        n.e(this, r1, r10);     // Catch: Exception -> L64 Throwable -> L72
        goto L68
    L62:
        r1 = "[Decoder ]";
        r10 = "HardDecRender...";
        goto L61
    L31:
        r11 = this.mInfo.presentationTimeUs / r5;     // Catch: Exception -> L64 Throwable -> L72
        this.mNoFrameCnt = 0;     // Catch: Exception -> L64 Throwable -> L72
        this.mLastOutputPts = r11;     // Catch: Exception -> L64 Throwable -> L72
        this.mOutFrameNum++;     // Catch: Exception -> L64 Throwable -> L72
        if (this.mInputIndex != r13) goto L34;
        dumpIDRFrame(r29, r30, r11);     // Catch: Exception -> L64 Throwable -> L72
        n.e(this, "[Decoder ]", "IDRFrame direct1 decoded " + r11);     // Catch: Exception -> L64 Throwable -> L72
    L34:
        ByteBuffer r19 = this.mOutputBuffers[r7];     // Catch: Exception -> L64 Throwable -> L72
        if (this.mLayoutInfoMap.containsKey(Long.valueOf(r11)) == true) goto L37;
    L41:
        VideoConstant.ExtraData r21 = null;
    L42:
        OnDecoderYUVListener r12 = this.mOnDecoderYUVListener;     // Catch: Exception -> L64 Throwable -> L72
        if (r12 == null) goto L45;
        int r14 = this.mWidth;     // Catch: Exception -> L64 Throwable -> L72
        int r15 = this.mHeight;     // Catch: Exception -> L64 Throwable -> L72
        MediaCodec.BufferInfo r16 = this.mInfo;     // Catch: Exception -> L64 Throwable -> L72
        r12.OnDecoderYUVListener(r14, r15, r19, r16.size, r21, r11, r16.flags, this.mColorFormat, this.mFormat);     // Catch: Exception -> L64 Throwable -> L72
    L45:
        this.mDecoder.releaseOutputBuffer(r7, false);     // Catch: Exception -> L64 Throwable -> L72
        goto L68
    L37:
        if (this.mLayoutInfoMap.get(Long.valueOf(r11)) == null) goto L41;
        if (this.mLayoutInfoMap.get(Long.valueOf(r11)).layouts.length < 4) goto L41;
        VideoConstant.ExtraData r17 = this.mLayoutInfoMap.get(Long.valueOf(r11));     // Catch: Exception -> L64 Throwable -> L72
        this.mLayoutInfoMap.remove(Long.valueOf(r11));     // Catch: Exception -> L64 Throwable -> L72
        r21 = r17;
    L66:
        e = e;
        goto L67
    L20:
        this.mLayoutInfoMap.put(Long.valueOf(r32), r31);     // Catch: Throwable -> L72
    L72:
        th = move-exception;
        throw th;
    }

    private void UnBlockingForceFlush() {
        com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(new AnonymousClass1(this), "YY_yylivesdk_HardDecRenderForceFlush_Thread", "\u200bcom.yy.videoplayer.decoder.HardDecRender", "com.yy.videoplayer.decoder.HardDecRender#UnBlockingForceFlush");
        Object r1 = this.mForceFlushLock;     // Catch: Throwable -> L11
        monitor-enter(r1);     // Catch: Throwable -> L11
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.yy.videoplayer.decoder.HardDecRender").start();     // Catch: Throwable -> L8
        this.mForceFlushLock.wait(1000);     // Catch: Throwable -> L8
        r0.interrupt();     // Catch: Throwable -> L8
        monitor-exit(r1);     // Catch: Throwable -> L8
    L18:
        return;
    L8:
        th = move-exception;
        throw th;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        n.c(this, "[Decoder ]", "UnBlockingForceFlush thread start exception:" + th.getMessage());
    }

    static /* synthetic */ long access$000(HardDecRender r2) {
        return r2.mLastInputPts;
    }

    static /* synthetic */ long access$100(HardDecRender r2) {
        return r2.mLastOutputPts;
    }

    static /* synthetic */ long access$200(HardDecRender r2) {
        return r2.mOutFrameNum;
    }

    public static boolean awaitUninterruptibly(Thread r8, CountDownLatch r9, long r10) {
        long r0 = SystemClock.elapsedRealtime();
        boolean r11 = false;
        long r2 = r10;
        boolean r4 = false;
    L10:
        r11 = r9.await(r2, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L5
    L7:
        if (r4 == false) goto L9;
        Thread.currentThread().interrupt();
    L9:
        return r11;
    L5:
        r4 = true;
        r2 = r10 - (SystemClock.elapsedRealtime() - r0);
        if (r2 > 0) goto L10;
        goto L7
    }

    public static String bin2hex(byte[] r7) {
        if (r7 != null) goto L5;
        int r1 = 0;
    L6:
        String r2 = null;
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L13;
        if (r2 == null) goto L11;
        r2 = r2 + String.format("%02x ", new Object[]{Byte.valueOf(r7[r3])});
    L12:
        r3 = r3 + 1;
        goto L7
    L11:
        r2 = String.format("%02x ", new Object[]{Byte.valueOf(r7[r3])});
        goto L12
    L13:
        return r2;
    L5:
        r1 = r7.length;
        goto L6
    }

    protected static String findCodecName(String r8, String[] r9, String[] r10, boolean r11) {
        n.e(null, "[Decoder ]", "findCodecName mime:" + r8 + " supportedPrefixes:" + Arrays.toString(r9) + " unSupportedPrefixes:" + Arrays.toString(r10) + " isIgnoreCodecWhiteList:" + r11);
        ArrayList r0 = new ArrayList();
        int r3 = MediaCodecList.getCodecCount() + (-1);
    L3:
        if (r3 < 0) goto L15;
        MediaCodecInfo r4 = MediaCodecList.getCodecInfoAt(r3);
        if (r4.isEncoder() == true) goto L14;
        if (isSupportMime(r4, r8) == false) goto L14;
        if (isDisabledCodec(r4.getName()) == true) goto L14;
        r0.add(r4.getName());
    L14:
        r3 = r3 - 1;
        goto L3
    L15:
        Iterator r12 = r0.iterator();
    L17:
        if (r12.hasNext() == false) goto L35;
        String r5 = (String) r12.next();
        int r6 = 0;
        int r7 = 0;
    L20:
        if (r7 >= r10.length) goto L26;
        if (r5.startsWith(r10[r7]) == true) goto L26;
        r7 = r7 + 1;
    L26:
        if (r7 < r10.length) goto L17;
        int r13 = r9.length;
    L29:
        if (r6 >= r13) goto L17;
        if (r5.startsWith(r9[r6]) == true) goto L32;
        r6 = r6 + 1;
        goto L29
    L32:
        n.e(null, "[Decoder ]", "findCodecName codecName:" + r5);
        return r5;
    L35:
        if (r11 == true) goto L38;
        return null;
    L38:
        if (r0.size() != 0) goto L41;
        n.c(null, "[Decoder ]", "findCodecName failed!! codecNames empty!");
        return null;
    L41:
        String r14 = (String) r0.get(r0.size() - 1);
        n.e(null, "[Decoder ]", "findCodecName codecName:" + r14);
        return r14;
    }

    private static boolean isDisabledCodec(String r2) {
        if (r2.startsWith("OMX.google.") == false) goto L6;
        return true;
    L6:
        if (r2.startsWith("OMX.PV.") == false) goto L9;
        return true;
    L9:
        if (r2.startsWith("OMX.ittiam") == false) goto L12;
        return true;
    L12:
        if (r2.endsWith(".sw.dec") == false) goto L15;
        return true;
    L15:
        return !r2.startsWith("OMX.");
    }

    private static boolean isSupportMime(MediaCodecInfo r3, String r4) {
        String[] r5 = r3.getSupportedTypes();
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L10;
        if (r4.equalsIgnoreCase(r5[r1]) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    private int resetWithoutSurface(String r9, String r10, int r11, int r12) {
        monitor-enter(this);
    L30:
        th = move-exception;
        throw th;
    L32:
        e = move-exception;
        n.c(this, "[Decoder ]", "HardDecRender reset codec:" + r9 + " exception:" + e.getMessage());     // Catch: Throwable -> L30
        f r13 = f.a();     // Catch: Throwable -> L30
        StringBuilder r14 = new StringBuilder();     // Catch: Throwable -> L30
        r14.append("reset_codec_");     // Catch: Throwable -> L30
        r14.append(r9);     // Catch: Throwable -> L30
        r13.e(r14.toString());     // Catch: Throwable -> L30
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 0);     // Catch: Throwable -> L30
    L35:
        if (this.mInitialized == true) goto L38;
        monitor-exit(this);     // Catch: Throwable -> L30
        return -1;
    L38:
        monitor-exit(this);     // Catch: Throwable -> L30
        return 0;
    L5:
        if (IsAvailable(r9) == true) goto L9;
        n.c(this, "[Decoder ]", "HardDecRender reset codecType:" + r10 + " codecName:" + r9 + " hardware decoder is not available");     // Catch: Throwable -> L30 Exception -> L32
        monitor-exit(this);     // Catch: Throwable -> L30
        return -1;
    L9:
        release();     // Catch: Throwable -> L30 Exception -> L32
        n.e(this, "[Decoder ]", "HardDecRender reset");     // Catch: Throwable -> L30 Exception -> L32
        this.mWidth = r11;     // Catch: Throwable -> L30 Exception -> L32
        this.mHeight = r12;     // Catch: Throwable -> L30 Exception -> L32
        VideoPlayer.c().d(this.mStreamId, VideoPlayer.VideoPlayerInfoEnum.RESOLUTION);     // Catch: Throwable -> L30 Exception -> L32
        this.mFormat = MediaFormat.createVideoFormat(r10, this.mWidth, this.mHeight);     // Catch: Throwable -> L30 Exception -> L32
        if (r9 != null) goto L12;
    L15:
        MediaCodec r15 = MediaCodec.createDecoderByType(r10);     // Catch: Throwable -> L30 Exception -> L32
    L14:
        this.mDecoder = r15;     // Catch: Throwable -> L30 Exception -> L32
        MediaCodecInfo.CodecCapabilities r16 = this.mDecoder.getCodecInfo().getCapabilitiesForType(r10);     // Catch: Throwable -> L30 Exception -> L32
        this.mColorFormat = 0;     // Catch: Throwable -> L30 Exception -> L32
        int[] r17 = r16.colorFormats;     // Catch: Throwable -> L30 Exception -> L32
        int r18 = r17.length;     // Catch: Throwable -> L30 Exception -> L32
        int r19 = 0;
        int r2 = 0;
    L17:
        if (r19 >= r18) goto L26;
        int r3 = r17[r19];     // Catch: Throwable -> L30 Exception -> L32
        if (r3 == 19) goto L20;
        if (r3 != 21) goto L24;
        r2 = 21;
    L24:
        n.e(this, "[Decoder ]", "color-format:" + r3);     // Catch: Throwable -> L30 Exception -> L32
        r19 = r19 + 1;     // Catch: Throwable -> L30 Exception -> L32
        goto L17
    L20:
        this.mColorFormat = 19;     // Catch: Throwable -> L30 Exception -> L32
    L26:
        if (this.mColorFormat != 0) goto L28;
        this.mColorFormat = r2;     // Catch: Throwable -> L30 Exception -> L32
    L28:
        this.mFormat.setInteger("color-format", this.mColorFormat);     // Catch: Throwable -> L30 Exception -> L32
        n.e(this, "[Decoder ]", "used color-format:" + this.mColorFormat);     // Catch: Throwable -> L30 Exception -> L32
        this.mDecoder.configure(this.mFormat, null, null, 0);     // Catch: Throwable -> L30 Exception -> L32
        this.mDecoder.start();     // Catch: Throwable -> L30 Exception -> L32
        this.mInputBuffers = this.mDecoder.getInputBuffers();     // Catch: Throwable -> L30 Exception -> L32
        this.mOutputBuffers = this.mDecoder.getOutputBuffers();     // Catch: Throwable -> L30 Exception -> L32
        this.mInfo = new MediaCodec.BufferInfo();     // Catch: Throwable -> L30 Exception -> L32
        this.mInitialized = true;     // Catch: Throwable -> L30 Exception -> L32
        this.mNeedConfig = true;     // Catch: Throwable -> L30 Exception -> L32
        this.mFirstDecodedDataOut = false;     // Catch: Throwable -> L30 Exception -> L32
        this.mEndOfStream = false;     // Catch: Throwable -> L30 Exception -> L32
        this.mLayoutInfoMap.clear();     // Catch: Throwable -> L30 Exception -> L32
        n.e(this, "[Decoder ]", "HardDecRender reset create yuv codec:" + r9 + " start success.");     // Catch: Throwable -> L30 Exception -> L32
        goto L35
    L12:
        if (r9.isEmpty() == true) goto L15;
        r15 = MediaCodec.createByCodecName(r9);     // Catch: Throwable -> L30 Exception -> L32
        goto L14
    }

    public void ConfigDone() {
        monitor-enter(this);
        this.mNeedConfig = false;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void EndofStream() {
        this.mNoFrameCnt = 0;
    }

    public boolean GetAndClearExceptionFlag() {
        boolean r0 = this.mIsExceptionOccured;
        this.mIsExceptionOccured = false;
        return r0;
    }

    public boolean IsNeedConfig() {
        return this.mNeedConfig;
    }

    protected long PushFrame(Surface r22, String r23, String r24, byte[] r25, VideoConstant.ExtraData r26, long r27, boolean r29) {
        if (r22 == null) goto L5;
        monitor-enter(this);
        long r12 = 0;
        if (this.mNeedConfig == false) goto L13;
        if (r29 == true) goto L13;
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L72
        monitor-exit(this);     // Catch: Throwable -> L72
        return 0;
    L13:
        if (r25 != null) goto L17;
        n.c(this, "[Decoder ]", "HardDecRender  bf is null!!!");     // Catch: Throwable -> L72
        monitor-exit(this);     // Catch: Throwable -> L72
        return 0;
    L17:
        Surface r1 = this.mSurface;     // Catch: Throwable -> L72
        if (r1 != null) goto L20;
    L21:
        this.mSurface = r22;     // Catch: Throwable -> L72
        this.mOutputSurfaceChange = true;     // Catch: Throwable -> L72
        n.c(this, "[Decoder ]", "HardDecRender setOutputSurface " + this.mSurface);     // Catch: Throwable -> L72
    L23:
        if (this.mInitialized == true) goto L26;
        reset(this.mSurface, r23, r24, this.mWidth, this.mHeight);     // Catch: Throwable -> L72
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L72
    L26:
        if (this.mOutputSurfaceChange == false) goto L28;
        pw.a(this.mDecoder, this.mSurface);     // Catch: Throwable -> L72
        this.mOutputSurfaceChange = false;     // Catch: Throwable -> L72
    L28:
        this.mLastInputPts = r27;     // Catch: Throwable -> L72
        if (r29 == false) goto L31;
        byte[] r0 = new byte[r25.length];     // Catch: Throwable -> L72
        this.mDumpSpsPps = r0;     // Catch: Throwable -> L72
        System.arraycopy(r25, 0, r0, 0, r25.length);     // Catch: Throwable -> L72
    L31:
        int r2 = -1;
        int r3 = this.mDecoder.dequeueInputBuffer(200000);     // Catch: Exception -> L66 Throwable -> L72
        if (r3 < 0) goto L39;
        ByteBuffer r4 = this.mInputBuffers[r3];     // Catch: Exception -> L64 Throwable -> L72
        r4.clear();     // Catch: Exception -> L64 Throwable -> L72
        r4.put(r25);     // Catch: Exception -> L64 Throwable -> L72
        if (r29 == false) goto L38;
        n.e(this, "[Decoder ]", "HardDecRender PushFrame config video");     // Catch: Exception -> L64 Throwable -> L72
        this.mDecoder.queueInputBuffer(r3, 0, r25.length, r27 * 1000, 2);     // Catch: Exception -> L64 Throwable -> L72
        this.mInputIndex = 0;     // Catch: Exception -> L64 Throwable -> L72
        goto L39
    L38:
        this.mDecoder.queueInputBuffer(r3, 0, r25.length, r27 * 1000, 0);     // Catch: Exception -> L64 Throwable -> L72
        this.mInputIndex++;     // Catch: Exception -> L64 Throwable -> L72
    L64:
        e = e;
        r2 = r3;
    L67:
        this.mNoFrameCnt++;     // Catch: Throwable -> L72
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L72
        f.a().e("pushFrame_codec_" + r23);     // Catch: Throwable -> L72
        n.c(this, "[Decoder ]", "HardDecRender PushFrame exception:" + n.n(e));     // Catch: Throwable -> L72
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 4);     // Catch: Throwable -> L72
        r3 = r2;
    L68:
        if (r3 >= 0) goto L70;
        n.p(this, "[Decoder ]", "HardDecRender PushFrame will skip current frame pts:" + r27 + " size:" + r25.length);     // Catch: Throwable -> L72
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 2);     // Catch: Throwable -> L72
    L70:
        monitor-exit(this);     // Catch: Throwable -> L72
        return r12;
    L39:
        int r5 = this.mDecoder.dequeueOutputBuffer(this.mInfo, 0);     // Catch: Exception -> L64 Throwable -> L72
        if (r5 >= 0) goto L42;
        if (r5 != (-3)) goto L55;
        String r6 = "[Decoder ]";
        String r14 = "HardDecRender PushFrame INFO_OUTPUT_BUFFERS_CHANGED";
    L53:
        n.e(this, r6, r14);     // Catch: Exception -> L64 Throwable -> L72
        goto L39
    L55:
        if (r5 != (-2)) goto L57;
        MediaFormat r7 = this.mDecoder.getOutputFormat();     // Catch: Exception -> L64 Throwable -> L72
        this.mFormat = r7;     // Catch: Exception -> L64 Throwable -> L72
        this.mWidth = r7.getInteger("width");     // Catch: Exception -> L64 Throwable -> L72
        this.mHeight = this.mFormat.getInteger("height");     // Catch: Exception -> L64 Throwable -> L72
        r6 = "[Decoder ]";
        r14 = "HardDecRender PushFrame INFO_OUTPUT_FORMAT_CHANGED format " + this.mDecoder.getOutputFormat() + " width " + this.mWidth + " height " + this.mHeight;     // Catch: Exception -> L64 Throwable -> L72
        goto L53
    L57:
        if (r5 != (-1)) goto L62;
        int r8 = this.mNoFrameCnt + 1;     // Catch: Exception -> L64 Throwable -> L72
        this.mNoFrameCnt = r8;     // Catch: Exception -> L64 Throwable -> L72
        if ((r8 % CrashConfig.DEFAULT_MAX_NO_OF_LINES) != 0) goto L61;
        n.c(this, "[Decoder ]", "HardDecRender PushFrameWithSurface noFrameCnt " + this.mNoFrameCnt);     // Catch: Exception -> L64 Throwable -> L72
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 2);     // Catch: Exception -> L64 Throwable -> L72
    L61:
        String r9 = "[Decoder ]";
        String r10 = "HardDecRender PushFrameWithSurface INFO_TRY_AGAIN_LATER, no frame count:" + this.mNoFrameCnt;     // Catch: Exception -> L64 Throwable -> L72
    L49:
        n.e(this, r9, r10);     // Catch: Exception -> L64 Throwable -> L72
        goto L68
    L62:
        r9 = "[Decoder ]";
        r10 = "HardDecRender...";
        goto L49
    L42:
        if (this.mFirstDecodedDataOut == true) goto L46;
        IDecoderDataOutCallBack r11 = this.decoderDataOutCallBack;     // Catch: Exception -> L64 Throwable -> L72
        if (r11 == null) goto L46;
        this.mFirstDecodedDataOut = true;     // Catch: Exception -> L64 Throwable -> L72
        r11.onFirstDecodedDataOut();     // Catch: Exception -> L64 Throwable -> L72
    L46:
        this.mDecoder.releaseOutputBuffer(r5, true);     // Catch: Exception -> L64 Throwable -> L72
        r12 = this.mInfo.presentationTimeUs / 1000;     // Catch: Exception -> L64 Throwable -> L72
        this.mNoFrameCnt = 0;     // Catch: Exception -> L64 Throwable -> L72
        this.mLastOutputPts = r12;     // Catch: Exception -> L64 Throwable -> L72
        this.mOutFrameNum++;     // Catch: Exception -> L64 Throwable -> L72
        if (this.mInputIndex != 1) goto L68;
        dumpIDRFrame(r24, r25, r12);     // Catch: Exception -> L64 Throwable -> L72
        r9 = "[Decoder ]";
        r10 = "IDRFrame direct2 decoded " + r12;     // Catch: Exception -> L64 Throwable -> L72
    L66:
        e = e;
        goto L67
    L20:
        if (r1.hashCode() == r22.hashCode()) goto L23;
    L72:
        th = move-exception;
        throw th;
    L5:
        return PushFrameWithoutSurface(r23, r24, r25, r26, r27, r29);
    }

    public abstract long PushFrame(Surface r1, byte[] r2, VideoConstant.ExtraData r3, long r4, boolean r6);

    protected void dumpIDRFrame(String r4, byte[] r5, long r6) {
        byte[] r0 = new byte[r5.length];
        this.mDumpIDRFrame = r0;
        System.arraycopy(r5, 0, r0, 0, r5.length);
        StringBuilder r7 = new StringBuilder();
        if (r4.equalsIgnoreCase("video/avc") == false) goto L5;
        String r8 = "H264";
    L6:
        r7.append(r8);
        r7.append("_");
        r7.append(r6);
        this.mDumpFrameName = r7.toString();
        n.c(this, "[Decoder ]", "IDRFrame direct decoded!");
        return;
    L5:
        r8 = "H265";
        goto L6
    }

    public long getCacheFrame() {
        monitor-enter(this);
        long r2 = 0;
        if (this.mNeedConfig == true) goto L6;
    L46:
        int r7 = this.mDecoder.dequeueInputBuffer(150000);     // Catch: Exception -> L39 Throwable -> L43
        if (r7 >= 0) goto L13;
    L15:
        int r4 = 0;
    L16:
        int r5 = this.mDecoder.dequeueOutputBuffer(this.mInfo, 10000);     // Catch: Exception -> L39 Throwable -> L43
        if (r5 >= 0) goto L18;
        if (r5 == (-3)) goto L25;
        if (r5 == (-2)) goto L29;
        if (r5 != (-1)) goto L35;
        r4 = r4 + 1;     // Catch: Exception -> L39 Throwable -> L43
        if (r4 < 3) goto L16;
        n.c(this, "[Decoder ]", "getCacheFrame INFO_TRY_AGAIN_LATER 30ms");     // Catch: Exception -> L39 Throwable -> L43
    L41:
        monitor-exit(this);     // Catch: Throwable -> L43
        return r2;
    L35:
        if (r5 != 4) goto L37;
        String r0 = "[Decoder ]";
        String r6 = "getCacheFrame BUFFER_FLAG_END_OF_STREAM " + this.mLastOutputPts;     // Catch: Exception -> L39 Throwable -> L43
    L22:
        n.e(this, r0, r6);     // Catch: Exception -> L39 Throwable -> L43
        goto L41
    L37:
        r0 = "[Decoder ]";
        r6 = "getCacheFrame outIndex:" + r5;     // Catch: Exception -> L39 Throwable -> L43
        goto L22
    L29:
        MediaFormat r8 = this.mDecoder.getOutputFormat();     // Catch: Exception -> L39 Throwable -> L43
        this.mFormat = r8;     // Catch: Exception -> L39 Throwable -> L43
        this.mWidth = r8.getInteger("width");     // Catch: Exception -> L39 Throwable -> L43
        this.mHeight = this.mFormat.getInteger("height");     // Catch: Exception -> L39 Throwable -> L43
        VideoPlayer.c().d(this.mStreamId, VideoPlayer.VideoPlayerInfoEnum.RESOLUTION);     // Catch: Exception -> L39 Throwable -> L43
        String r9 = "[Decoder ]";
        String r10 = "getCacheFrame INFO_OUTPUT_FORMAT_CHANGED format:" + this.mDecoder.getOutputFormat() + " width:" + this.mWidth + " height:" + this.mHeight;     // Catch: Exception -> L39 Throwable -> L43
    L26:
        n.e(this, r9, r10);     // Catch: Exception -> L39 Throwable -> L43
        goto L16
    L25:
        r9 = "[Decoder ]";
        r10 = "getCacheFrame INFO_OUTPUT_BUFFERS_CHANGED";
        goto L26
    L18:
        this.mDecoder.releaseOutputBuffer(r5, true);     // Catch: Exception -> L39 Throwable -> L43
        MediaCodec.BufferInfo r11 = this.mInfo;     // Catch: Exception -> L39 Throwable -> L43
        r2 = r11.presentationTimeUs / 1000;     // Catch: Exception -> L39 Throwable -> L43
        this.mNoFrameCnt = 0;     // Catch: Exception -> L39 Throwable -> L43
        this.mLastOutputPts = r2;     // Catch: Exception -> L39 Throwable -> L43
        this.mOutFrameNum++;     // Catch: Exception -> L39 Throwable -> L43
        if (r11.flags != 4) goto L21;
        n.e(this, "[Decoder ]", "getCacheFrame flags BUFFER_FLAG_END_OF_STREAM " + this.mLastOutputPts);     // Catch: Exception -> L39 Throwable -> L43
    L21:
        r0 = "[Decoder ]";
        r6 = "getCacheFrame outPts " + r2 + " flag:" + this.mInfo.flags;     // Catch: Exception -> L39 Throwable -> L43
        goto L22
    L13:
        if (this.mEndOfStream == true) goto L15;
        this.mDecoder.queueInputBuffer(r7, 0, 0, 0, 4);     // Catch: Exception -> L39 Throwable -> L43
        n.e(this, "[Decoder ]", "getCacheFrame BUFFER_FLAG_END_OF_STREAM ");     // Catch: Exception -> L39 Throwable -> L43
        this.mEndOfStream = true;     // Catch: Exception -> L39 Throwable -> L43
    L39:
        e = move-exception;
        this.mNoFrameCnt++;     // Catch: Throwable -> L43
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L43
        n.c(this, "[Decoder ]", "getCacheFrame exception:" + n.n(e));     // Catch: Throwable -> L43
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 4);     // Catch: Throwable -> L43
        goto L41
    L6:
        if (this.mInitialized == true) goto L46;
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L43
        n.e(this, "[Decoder ]", "getCacheFrame mNeedConfig");     // Catch: Throwable -> L43
        monitor-exit(this);     // Catch: Throwable -> L43
        return 0;
    L43:
        th = move-exception;
        throw th;
    }

    public abstract String getCodeType();

    public AtomicBoolean getMediaCodecStopState() {
        return this.mMediaCodecStopState;
    }

    protected MediaFormat getMediaFormat() {
        return this.mFormat;
    }

    public void release() {
        final CountDownLatch r0 = new CountDownLatch(1);
        com.yy.base.taskexecutor.hook.f r2 = new com.yy.base.taskexecutor.hook.f(new AnonymousClass2(this, r0), "YMF_StopDecoderThread", "\u200bcom.yy.videoplayer.decoder.HardDecRender", "com.yy.videoplayer.decoder.HardDecRender#release");
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bcom.yy.videoplayer.decoder.HardDecRender").start();
        n.c(this, "[Decoder ]", "release mediacodec thread start!");
        if (awaitUninterruptibly(r2, r0, 4000) == true) goto L5;
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 3);
        return;
    L5:
        n.c(this, "[Decoder ]", "release mediacodec success!");
    }

    public void releaseOnCurrentThread() {
        n.e(this, "[Decoder ]", "begin stop mediacodec:" + this.mDecoder + "LastOutputPts:" + this.mLastInputPts + "/" + this.mLastOutputPts + " num:" + this.mInputIndex + "/" + this.mOutFrameNum);
        MediaCodec r4 = this.mDecoder;     // Catch: Throwable -> L14
        if (r4 == null) goto L6;
        this.mInitialized = false;     // Catch: Throwable -> L14
        r4.flush();     // Catch: Throwable -> L14
        this.mDecoder.stop();     // Catch: Throwable -> L14
        this.mInputBuffers = null;     // Catch: Throwable -> L14
    L6:
        MediaCodec r5 = this.mDecoder;
        if (r5 != null) goto L34;
    L13:
        n.e(this, "[Decoder ]", "release mediacodec done");
        return;
    L34:
        r5.release();     // Catch: Exception -> L10
        this.mDecoder = null;     // Catch: Exception -> L10
    L10:
        e = e;
        StringBuilder r6 = new StringBuilder();
    L12:
        r6.append("HardDecRender decoder release exception:");
        r6.append(n.n(e));
        n.c(this, "[Decoder ]", r6.toString());
    L14:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecRender decoder stop exception: " + n.n(th));     // Catch: Throwable -> L23
        MediaCodec r7 = this.mDecoder;
        if (r7 == null) goto L13;
        r7.release();     // Catch: Exception -> L20
        this.mDecoder = null;     // Catch: Exception -> L20
    L20:
        e = e;
        r6 = new StringBuilder();
    L23:
        th = move-exception;
        MediaCodec r8 = this.mDecoder;
        if (r8 != null) goto L32;
    L30:
        n.e(this, "[Decoder ]", "release mediacodec done");
        throw th;
    L32:
        r8.release();     // Catch: Exception -> L28
        this.mDecoder = null;     // Catch: Exception -> L28
    L28:
        e = move-exception;
        n.c(this, "[Decoder ]", "HardDecRender decoder release exception:" + n.n(e));
        goto L30
    }

    public abstract int reset();

    public abstract int reset(Surface r1, int r2, int r3);

    protected int reset(Surface r9, String r10, String r11, int r12, int r13) {
        if (r9 == null) goto L4;
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L23:
        e = move-exception;
        n.c(this, "[Decoder ]", "HardDecRender reset codec:" + r10 + " exception:" + e.getMessage());     // Catch: Throwable -> L21
        f r14 = f.a();     // Catch: Throwable -> L21
        StringBuilder r15 = new StringBuilder();     // Catch: Throwable -> L21
        r15.append("reset_codec_");     // Catch: Throwable -> L21
        r15.append(r10);     // Catch: Throwable -> L21
        r14.e(r15.toString());     // Catch: Throwable -> L21
        YYVideoLibMgr.instance().onHardwareDecodeErrorNotify(this.mGroupId, this.mStreamId, 0);     // Catch: Throwable -> L21
    L26:
        if (this.mInitialized == true) goto L29;
        monitor-exit(this);     // Catch: Throwable -> L21
        return -1;
    L29:
        monitor-exit(this);     // Catch: Throwable -> L21
        return 0;
    L8:
        if (IsAvailable(r10) == true) goto L12;
        n.c(this, "[Decoder ]", "HardDecRender reset codecType:" + r11 + " codecName:" + r10 + " hardware decoder is not available");     // Catch: Throwable -> L21 Exception -> L23
        monitor-exit(this);     // Catch: Throwable -> L21
        return -1;
    L12:
        release();     // Catch: Throwable -> L21 Exception -> L23
        n.e(this, "[Decoder ]", "HardDecRender reset");     // Catch: Throwable -> L21 Exception -> L23
        this.mWidth = r12;     // Catch: Throwable -> L21 Exception -> L23
        this.mHeight = r13;     // Catch: Throwable -> L21 Exception -> L23
        VideoPlayer.c().d(this.mStreamId, VideoPlayer.VideoPlayerInfoEnum.RESOLUTION);     // Catch: Throwable -> L21 Exception -> L23
        this.mSurface = r9;     // Catch: Throwable -> L21 Exception -> L23
        this.mFormat = MediaFormat.createVideoFormat(r11, this.mWidth, this.mHeight);     // Catch: Throwable -> L21 Exception -> L23
        if (r10 != null) goto L15;
    L18:
        MediaCodec r16 = MediaCodec.createDecoderByType(r11);     // Catch: Throwable -> L21 Exception -> L23
    L17:
        this.mDecoder = r16;     // Catch: Throwable -> L21 Exception -> L23
        this.mDecoder.configure(this.mFormat, this.mSurface, null, 0);     // Catch: Throwable -> L21 Exception -> L23
        this.mDecoder.start();     // Catch: Throwable -> L21 Exception -> L23
        this.mInputBuffers = this.mDecoder.getInputBuffers();     // Catch: Throwable -> L21 Exception -> L23
        this.mInfo = new MediaCodec.BufferInfo();     // Catch: Throwable -> L21 Exception -> L23
        this.mInitialized = true;     // Catch: Throwable -> L21 Exception -> L23
        this.mNeedConfig = true;     // Catch: Throwable -> L21 Exception -> L23
        this.mFirstDecodedDataOut = false;     // Catch: Throwable -> L21 Exception -> L23
        this.mEndOfStream = false;     // Catch: Throwable -> L21 Exception -> L23
        n.e(this, "[Decoder ]", "HardDecRender reset create codec:" + r10 + " start success.");     // Catch: Throwable -> L21 Exception -> L23
        goto L26
    L15:
        if (r10.isEmpty() == true) goto L18;
        r16 = MediaCodec.createByCodecName(r10);     // Catch: Throwable -> L21 Exception -> L23
        goto L17
    L4:
        return resetWithoutSurface(r10, r11, r12, r13);
    }

    public void setDecoderDataOutCallBack(IDecoderDataOutCallBack r1) {
        this.decoderDataOutCallBack = r1;
    }

    public void setGroupId(long r1) {
        this.mGroupId = r1;
    }

    public void setOnDecoderYUVListener(OnDecoderYUVListener r1) {
        this.mOnDecoderYUVListener = r1;
    }

    public abstract void setOutputSurface(Surface r1);

    public void setStreamId(long r1) {
        this.mStreamId = r1;
    }
}
