package com.ycloud.mediacodec.videocodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.view.Surface;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.f;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public abstract class HardDecRender {
    protected String mCrashTsFirst;
    protected String mCrashTsSecond;
    protected MediaCodec mDecoder;
    final Object mForceFlushLock;
    protected MediaFormat mFormat;
    protected int mHeight;
    protected MediaCodec.BufferInfo mInfo;
    protected boolean mInitialized;
    protected ByteBuffer[] mInputBuffers;
    protected boolean mIsExceptionOccured;
    protected boolean mNeedConfig;
    protected int mNoFrameCnt;
    protected AtomicBoolean mSecondTsWriten;
    protected long mStreamId;
    protected Surface mSurface;
    protected int mWidth;

    protected HardDecRender() {
        this.mNeedConfig = true;
        this.mWidth = 720;
        this.mHeight = 1280;
        this.mForceFlushLock = new Object();
    }

    static /* synthetic */ void access$000(HardDecRender r0) {
        r0.touchCrashTsSecondInstant();
    }

    protected static String findCodecName(String r7, String[] r8, String[] r9, boolean r10) {
        c.l("HardDecRender", "[Decoder]HardDecRender findCodecName mime " + r7 + " supportedPrefixes " + Arrays.toString(r8) + " unSupportedPrefixes " + Arrays.toString(r9) + " isIgnoreCodecWhiteList " + r10);
        ArrayList r0 = new ArrayList();
        int r2 = MediaCodecList.getCodecCount() + (-1);
    L3:
        if (r2 < 0) goto L15;
        MediaCodecInfo r3 = MediaCodecList.getCodecInfoAt(r2);
        if (r3.isEncoder() == true) goto L14;
        if (isSupportMime(r3, r7) == false) goto L14;
        if (isDisabledCodec(r3.getName()) == true) goto L14;
        r0.add(r3.getName());
    L14:
        r2 = r2 - 1;
        goto L3
    L15:
        Iterator r11 = r0.iterator();
    L17:
        if (r11.hasNext() == false) goto L36;
        String r4 = (String) r11.next();
        int r5 = 0;
        int r6 = 0;
    L20:
        if (r6 >= r9.length) goto L26;
        if (r4.startsWith(r9[r6]) == true) goto L26;
        r6 = r6 + 1;
    L26:
        if (r6 < r9.length) goto L17;
        int r12 = r8.length;
    L29:
        if (r5 >= r12) goto L17;
        if (r4.startsWith(r8[r5]) == true) goto L32;
        r5 = r5 + 1;
        goto L29
    L32:
        c.l("HardDecRender", "[Decoder]HardDecRender findCodecName codecName=" + r4);
        return r4;
    L36:
        if (r10 == true) goto L39;
        return null;
    L39:
        if (r0.size() != 0) goto L42;
        c.e("HardDecRender", "[Decoder]HardDecRender findCodecName failed!! codecNames empty!");
        return null;
    L42:
        String r13 = (String) r0.get(r0.size() - 1);
        c.l("HardDecRender", "[Decoder]HardDecRender findCodecName codecName=" + r13);
        return r13;
    }

    protected static boolean isAvailable(String r0) {
        if (r0 == null) goto L4;
        return true;
    L4:
        return false;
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

    private void touchCrashTsFirst() {
        c.j(this, "[Decoder]HardDecRender touchCrashTsFirst " + this.mCrashTsFirst);     // Catch: Exception -> L4
        this.mSecondTsWriten.set(false);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        c.e(this, "[Decoder]HardDecRender touchCrashTsFirst exception " + e.getMessage());
    }

    private void touchCrashTsSecond(boolean r4) {
        if (r4 == true) goto L4;
        f.h(new f(new AnonymousClass1(this), "\u200bcom.ycloud.mediacodec.videocodec.HardDecRender", "com.ycloud.mediacodec.videocodec.HardDecRender#touchCrashTsSecond"), "\u200bcom.ycloud.mediacodec.videocodec.HardDecRender").start();
        return;
    L4:
        touchCrashTsSecondInstant();
    }

    private void touchCrashTsSecondInstant() {
        c.j(this, "[Decoder]HardDecRender touchCrashTsSecondInstant " + this.mCrashTsSecond);     // Catch: Exception -> L4
        this.mSecondTsWriten.set(true);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        c.e(this, "[Decoder]HardDecRender touchCrashTsSecondInstant exception " + e.getMessage());
    }

    private void unBlockingForceFlush() {
        f r0 = new f(new AnonymousClass2(this), "\u200bcom.ycloud.mediacodec.videocodec.HardDecRender", "com.ycloud.mediacodec.videocodec.HardDecRender#unBlockingForceFlush");
        Object r1 = this.mForceFlushLock;     // Catch: Throwable -> L11
        monitor-enter(r1);     // Catch: Throwable -> L11
        f.h(r0, "\u200bcom.ycloud.mediacodec.videocodec.HardDecRender").start();     // Catch: Throwable -> L8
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
        c.e(this, "[Decoder]HardDecRender UnBlockingForceFlush thread start throwable" + th.getMessage());
    }

    public void configDone() {
        monitor-enter(this);
        this.mNeedConfig = false;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void endofStream() {
        this.mNoFrameCnt = 0;
    }

    public boolean getAndClearExceptionFlag() {
        boolean r0 = this.mIsExceptionOccured;
        this.mIsExceptionOccured = false;
        return r0;
    }

    public boolean isNeedConfig() {
        return this.mNeedConfig;
    }

    @TargetApi(16)
    protected long pushFrame(Surface r21, String r22, String r23, byte[] r24, long r25, boolean r27) {
        monitor-enter(this);
        long r8 = 0;
        if (this.mNeedConfig == false) goto L10;
        if (r27 == true) goto L10;
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L40
        monitor-exit(this);     // Catch: Throwable -> L40
        return 0;
    L10:
        this.mSurface = r21;     // Catch: Throwable -> L40
        if (this.mInitialized == true) goto L44;
        reset(r21, r22, r23, this.mWidth, this.mHeight);     // Catch: Throwable -> L40
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L40
    L44:
        int r1 = this.mDecoder.dequeueOutputBuffer(this.mInfo, 0);     // Catch: Exception -> L36 Throwable -> L40
        if (r1 >= 0) goto L15;
        if (r1 != (-3)) goto L21;
        String r2 = "[Decoder]HardDecRender PushFrame INFO_OUTPUT_BUFFERS_CHANGED";
    L19:
        c.b(this, r2);     // Catch: Exception -> L36 Throwable -> L40
        goto L44
    L21:
        if (r1 != (-2)) goto L24;
        MediaFormat r3 = this.mDecoder.getOutputFormat();     // Catch: Exception -> L36 Throwable -> L40
        this.mFormat = r3;     // Catch: Exception -> L36 Throwable -> L40
        this.mWidth = r3.getInteger("width");     // Catch: Exception -> L36 Throwable -> L40
        this.mHeight = this.mFormat.getInteger("height");     // Catch: Exception -> L36 Throwable -> L40
        r2 = "[Decoder]HardDecRender PushFrame INFO_OUTPUT_FORMAT_CHANGED format " + this.mDecoder.getOutputFormat() + " width " + this.mWidth + " height " + this.mHeight;     // Catch: Exception -> L36 Throwable -> L40
        goto L19
    L24:
        if (r1 != (-1)) goto L29;
        int r4 = this.mNoFrameCnt + 1;     // Catch: Exception -> L36 Throwable -> L40
        this.mNoFrameCnt = r4;     // Catch: Exception -> L36 Throwable -> L40
        if ((r4 % 150) != 0) goto L28;
        c.e(this, "[Decoder]HardDecRender PushFrame noFrameCnt " + this.mNoFrameCnt);     // Catch: Exception -> L36 Throwable -> L40
        reset(this.mSurface, r22, r23, this.mWidth, this.mHeight);     // Catch: Exception -> L36 Throwable -> L40
        this.mIsExceptionOccured = true;     // Catch: Exception -> L36 Throwable -> L40
    L28:
        c.b(this, "[Decoder]HardDecRender PushFrame INFO_TRY_AGAIN_LATER, no frame count:" + this.mNoFrameCnt);     // Catch: Exception -> L36 Throwable -> L40
    L29:
        int r14 = this.mDecoder.dequeueInputBuffer(200000);     // Catch: Exception -> L36 Throwable -> L40
        if (r14 < 0) goto L29;
        ByteBuffer r5 = this.mInputBuffers[r14];     // Catch: Exception -> L36 Throwable -> L40
        r5.clear();     // Catch: Exception -> L36 Throwable -> L40
        r5.put(r24);     // Catch: Exception -> L36 Throwable -> L40
        if (r27 == false) goto L34;
        c.j(this, "[Decoder]HardDecRender PushFrame config video");     // Catch: Exception -> L36 Throwable -> L40
        this.mDecoder.queueInputBuffer(r14, 0, r24.length, r25 * 1000, 2);     // Catch: Exception -> L36 Throwable -> L40
    L38:
        monitor-exit(this);     // Catch: Throwable -> L40
        return r8;
    L34:
        this.mDecoder.queueInputBuffer(r14, 0, r24.length, r25 * 1000, 0);     // Catch: Exception -> L36 Throwable -> L40
        goto L38
    L15:
        this.mDecoder.releaseOutputBuffer(r1, true);     // Catch: Exception -> L36 Throwable -> L40
        r8 = this.mInfo.presentationTimeUs / 1000;     // Catch: Exception -> L36 Throwable -> L40
    L36:
        e = move-exception;
        this.mNoFrameCnt++;     // Catch: Throwable -> L40
        this.mIsExceptionOccured = true;     // Catch: Throwable -> L40
        c.e(this, "[Decoder]HardDecRender PushFrame exception " + e.getMessage());     // Catch: Throwable -> L40
        reset(this.mSurface, r22, r23, this.mWidth, this.mHeight);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        throw th;
    }

    public abstract long pushFrame(Surface r1, byte[] r2, long r3, boolean r5);

    public void release() {
        monitor-enter(this);
        MediaCodec r2 = this.mDecoder;     // Catch: Throwable -> L17
        if (r2 == null) goto L7;
        this.mInitialized = false;     // Catch: Throwable -> L17
        r2.stop();     // Catch: Throwable -> L17
        this.mInputBuffers = null;     // Catch: Throwable -> L17
    L7:
        MediaCodec r3 = this.mDecoder;     // Catch: Throwable -> L15
        if (r3 != null) goto L43;
    L13:
        touchCrashTsSecond(true);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L43:
        r3.release();     // Catch: Exception -> L11 Throwable -> L15
        this.mDecoder = null;     // Catch: Exception -> L11 Throwable -> L15
    L11:
        e = move-exception;
        c.e(this, "[Decoder]HardDecRender decoder release exception " + e.getMessage());     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L17:
        th = move-exception;
        c.e(this, "[Decoder]HardDecRender decoder stop throwable " + th.getMessage());     // Catch: Throwable -> L27
        MediaCodec r4 = this.mDecoder;     // Catch: Throwable -> L15
        if (r4 == null) goto L13;
        r4.release();     // Catch: Throwable -> L15 Exception -> L23
        this.mDecoder = null;     // Catch: Throwable -> L15 Exception -> L23
    L23:
        e = move-exception;
        c.e(this, "[Decoder]HardDecRender decoder release exception " + e.getMessage());     // Catch: Throwable -> L15
        goto L13
    L27:
        th = move-exception;
        MediaCodec r5 = this.mDecoder;     // Catch: Throwable -> L15
        if (r5 != null) goto L46;
    L34:
        touchCrashTsSecond(true);     // Catch: Throwable -> L15
        throw th;     // Catch: Throwable -> L15
    L46:
        r5.release();     // Catch: Throwable -> L15 Exception -> L32
        this.mDecoder = null;     // Catch: Throwable -> L15 Exception -> L32
    L32:
        e = move-exception;
        c.e(this, "[Decoder]HardDecRender decoder release exception " + e.getMessage());     // Catch: Throwable -> L15
        goto L34
    }

    public abstract int reset();

    public abstract int reset(Surface r1, int r2, int r3);

    public abstract int reset(Surface r1, MediaFormat r2);

    protected int reset(Surface r5, String r6, MediaFormat r7) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L13:
        e = move-exception;
        c.e(this, "[Decoder]HardDecRender reset codec " + r6 + " exception " + e.getMessage());     // Catch: Throwable -> L11
    L15:
        touchCrashTsSecond(false);     // Catch: Throwable -> L11
        if (this.mInitialized == true) goto L19;
        monitor-exit(this);     // Catch: Throwable -> L11
        return -1;
    L19:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L5:
        if (isAvailable(r6) == true) goto L9;
        c.e(this, "[Decoder]HardDecRender reset codecName" + r6 + " hardware decoder is not available");     // Catch: Throwable -> L11 Exception -> L13
        monitor-exit(this);     // Catch: Throwable -> L11
        return -1;
    L9:
        release();     // Catch: Throwable -> L11 Exception -> L13
        c.j(this, "[Decoder]HardDecRender reset");     // Catch: Throwable -> L11 Exception -> L13
        touchCrashTsFirst();     // Catch: Throwable -> L11 Exception -> L13
        this.mSurface = r5;     // Catch: Throwable -> L11 Exception -> L13
        this.mFormat = r7;     // Catch: Throwable -> L11 Exception -> L13
        MediaCodec r8 = MediaCodec.createByCodecName(r6);     // Catch: Throwable -> L11 Exception -> L13
        this.mDecoder = r8;     // Catch: Throwable -> L11 Exception -> L13
        r8.configure(this.mFormat, this.mSurface, null, 0);     // Catch: Throwable -> L11 Exception -> L13
        this.mDecoder.start();     // Catch: Throwable -> L11 Exception -> L13
        this.mInputBuffers = this.mDecoder.getInputBuffers();     // Catch: Throwable -> L11 Exception -> L13
        this.mInfo = new MediaCodec.BufferInfo();     // Catch: Throwable -> L11 Exception -> L13
        this.mInitialized = true;     // Catch: Throwable -> L11 Exception -> L13
        this.mNeedConfig = false;     // Catch: Throwable -> L11 Exception -> L13
        c.j(this, "[Decoder]HardDecRender reset create codec=" + r6 + " start success.");     // Catch: Throwable -> L11 Exception -> L13
        goto L15
    }

    protected int reset(Surface r4, String r5, String r6, int r7, int r8) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L13:
        e = move-exception;
        c.e(this, "[Decoder]HardDecRender reset codec " + r5 + " exception " + e.getMessage());     // Catch: Throwable -> L11
    L15:
        touchCrashTsSecond(false);     // Catch: Throwable -> L11
        if (this.mInitialized == true) goto L19;
        monitor-exit(this);     // Catch: Throwable -> L11
        return -1;
    L19:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L5:
        if (isAvailable(r5) == true) goto L9;
        c.e(this, "[Decoder]HardDecRender reset codecType " + r6 + "codecName" + r5 + " hardware decoder is not available");     // Catch: Throwable -> L11 Exception -> L13
        monitor-exit(this);     // Catch: Throwable -> L11
        return -1;
    L9:
        release();     // Catch: Throwable -> L11 Exception -> L13
        c.j(this, "[Decoder]HardDecRender reset");     // Catch: Throwable -> L11 Exception -> L13
        touchCrashTsFirst();     // Catch: Throwable -> L11 Exception -> L13
        this.mWidth = r7;     // Catch: Throwable -> L11 Exception -> L13
        this.mHeight = r8;     // Catch: Throwable -> L11 Exception -> L13
        this.mSurface = r4;     // Catch: Throwable -> L11 Exception -> L13
        this.mFormat = MediaFormat.createVideoFormat(r6, r7, r8);     // Catch: Throwable -> L11 Exception -> L13
        MediaCodec r9 = MediaCodec.createByCodecName(r5);     // Catch: Throwable -> L11 Exception -> L13
        this.mDecoder = r9;     // Catch: Throwable -> L11 Exception -> L13
        r9.configure(this.mFormat, this.mSurface, null, 0);     // Catch: Throwable -> L11 Exception -> L13
        this.mDecoder.start();     // Catch: Throwable -> L11 Exception -> L13
        this.mInputBuffers = this.mDecoder.getInputBuffers();     // Catch: Throwable -> L11 Exception -> L13
        this.mInfo = new MediaCodec.BufferInfo();     // Catch: Throwable -> L11 Exception -> L13
        this.mInitialized = true;     // Catch: Throwable -> L11 Exception -> L13
        this.mNeedConfig = true;     // Catch: Throwable -> L11 Exception -> L13
        c.j(this, "[Decoder]HardDecRender reset create codec=" + r5 + " start success.");     // Catch: Throwable -> L11 Exception -> L13
        goto L15
    }

    public void setStreamId(long r1) {
        this.mStreamId = r1;
    }
}
