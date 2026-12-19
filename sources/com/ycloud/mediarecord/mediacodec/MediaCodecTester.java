package com.ycloud.mediarecord.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class MediaCodecTester {
    public static AtomicBoolean mHard264Enable;
    public static AtomicBoolean mHard264TestOnce;
    public static long sMaxWaitTimeMs;
    public static AtomicBoolean sTestReady;

    static {
        mHard264Enable = new AtomicBoolean(false);
        mHard264TestOnce = new AtomicBoolean(false);
        sTestReady = new AtomicBoolean(false);
        sMaxWaitTimeMs = 2000;
    }

    public MediaCodecTester() {
    }

    static /* synthetic */ boolean access$000() {
        return testVideoEncoderCrash();
    }

    public static boolean testHard264Enable() {
        AtomicBoolean r0 = mHard264Enable;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (mHard264TestOnce.getAndSet(true) == false) goto L9;
        boolean r1 = mHard264Enable.get();     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r1;
    L9:
        testVideoEncoderCrashSync();     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        boolean r2 = mHard264Enable.get();
        c.l("MediaCodecTester", "testHard264Enable return:  " + r2);
        return r2;
    }

    @TargetApi(18)
    private static boolean testVideoEncoderCrash() {
        c.l("MediaCodecTester", "testVideoEncoderCrash begin");
        MediaCodec r10 = null;
        Surface r11 = null;
        MediaFormat r6 = MediaFormat.createVideoFormat("video/avc", 720, 1280);     // Catch: Throwable -> L14
        r6.setInteger("color-format", 2130708361);     // Catch: Throwable -> L14
        r6.setInteger("bitrate", 2000000);     // Catch: Throwable -> L14
        r6.setInteger("frame-rate", 30);     // Catch: Throwable -> L14
        r6.setInteger("i-frame-interval", 3);     // Catch: Throwable -> L14
        r6.setInteger("bitrate-mode", 2);     // Catch: Throwable -> L14
        c.i("MediaCodecTester", "testVideoEncoder mime:video/avc, MediaCodec format:" + r6);     // Catch: Throwable -> L14
        MediaCodec r7 = MediaCodec.createEncoderByType("video/avc");     // Catch: Throwable -> L14
        c.i("MediaCodecTester", "testVideoEncoder mime:video/avc, MediaCodec encoder:" + r7.getName());     // Catch: Throwable -> L12
        r7.configure(r6, null, null, 1);     // Catch: Throwable -> L12
        r11 = r7.createInputSurface();     // Catch: Throwable -> L12
        r7.start();     // Catch: Throwable -> L12
        if (r11 != null) goto L42;
    L7:
        r7.stop();     // Catch: Throwable -> L9
        r7.release();     // Catch: Throwable -> L9
    L11:
        boolean r0 = false;
    L25:
        AtomicBoolean r1 = mHard264Enable;
        if (r0 == false) goto L28;
        r1.set(false);
    L29:
        c.l("MediaCodecTester", "testVideoEncoderCrash end");
        return r0;
    L28:
        r1.set(true);
    L9:
        th = move-exception;
        c.d("YYVideoCodec", "release test encoder error! mime:video/avc, reason:" + th);
        goto L11
    L42:
        r11.release();     // Catch: Throwable -> L9
    L12:
        th = th;
        Surface r8 = r11;
        r10 = r7;
    L46:
        mHard264Enable.set(false);     // Catch: Throwable -> L31
        c.d("MediaCodecTester", "testVideoEncoderCrash, mime:video/avc, reason:" + th);     // Catch: Throwable -> L31
        if (r10 == null) goto L24;
        if (r8 != null) goto L50;
    L20:
        r10.stop();     // Catch: Throwable -> L22
        r10.release();     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        c.d("YYVideoCodec", "release test encoder error! mime:video/avc, reason:" + th);
        goto L24
    L50:
        r8.release();     // Catch: Throwable -> L22
    L24:
        r0 = true;
    L31:
        th = move-exception;
        if (r10 == null) goto L39;
        if (r8 != null) goto L44;
    L35:
        r10.stop();     // Catch: Throwable -> L37
        r10.release();     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        c.d("YYVideoCodec", "release test encoder error! mime:video/avc, reason:" + th);
        goto L39
    L44:
        r8.release();     // Catch: Throwable -> L37
    L39:
        throw th;
    L14:
        th = th;
        r8 = null;
        goto L46
    }

    private static void testVideoEncoderCrashSync() {
        c.l("MediaCodecTester", "testVideoEncoderCrashSync begin");
        f.h(new f(new AnonymousClass1(), "\u200bcom.ycloud.mediarecord.mediacodec.MediaCodecTester", "com.ycloud.mediarecord.mediacodec.MediaCodecTester#testVideoEncoderCrashSync"), "\u200bcom.ycloud.mediarecord.mediacodec.MediaCodecTester").start();
        AtomicBoolean r0 = sTestReady;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (sTestReady.get() == false) goto L16;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        c.l("MediaCodecTester", "testVideoEncoderCrashSync end");
        return;
    L16:
        sTestReady.wait(sMaxWaitTimeMs);     // Catch: InterruptedException -> L8 Throwable -> L13
    L8:
        e = move-exception;
        c.e("MediaCodecTester", "testVideoEncoderCrashSync wait exception: " + e.toString());     // Catch: Throwable -> L13
        e.printStackTrace();     // Catch: Throwable -> L13
        goto L10
    }
}
