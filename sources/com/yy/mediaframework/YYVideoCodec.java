package com.yy.mediaframework;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.view.Surface;
import com.yy.mediaframework.utils.YMFLog;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public class YYVideoCodec {
    private static AtomicReference<String> mCurrentEncodeName = null;
    private static String mEncoderH264Name = "";
    private static String mEncoderH265Name = "";
    private static String mEncoderName;
    private static Object mLock;
    private static AtomicReference<Integer> mSupportH264;
    private static AtomicReference<Integer> mSupportH265;

    public static class EncodeSupport {
        public EncodeSupport() {
        }
    }

    static {
        mLock = new Object();
        mSupportH264 = new AtomicReference(-1);
        mSupportH265 = new AtomicReference(-1);
        mCurrentEncodeName = new AtomicReference("noEncoder");
    }

    public YYVideoCodec() {
    }

    public static String getCurrentEncodeName() {
        return mCurrentEncodeName.get();
    }

    public static String getH264EncodeName() {
        return mEncoderH264Name;
    }

    public static String getH265EncodeName() {
        return mEncoderH265Name;
    }

    public static int getSupportH264() {
        return mSupportH264.get().intValue();
    }

    public static int getSupportH265() {
        if (mSupportH265.get().intValue() != (-1)) goto L6;
        testSupportH265Encode();
    L6:
        return mSupportH265.get().intValue();
    }

    public static int getSupportH265Property() {
        return mSupportH265.get().intValue();
    }

    public static boolean isH264EncoderSupport() {
        int r0 = MediaCodecList.getCodecCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L14;
        MediaCodecInfo r3 = MediaCodecList.getCodecInfoAt(r2);
        String r4 = r3.getName();
        boolean r5 = r3.isEncoder();
        if (r4 == null) goto L13;
        if (r5 == false) goto L13;
        if (r4.contains("avc") == false) goto L13;
        if (isSWCodec(r4) == true) goto L13;
        return true;
    L13:
        r2 = r2 + 1;
        goto L3
    L14:
        return false;
    }

    public static boolean isH265EncoderSupport() {
        int r0 = MediaCodecList.getCodecCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L14;
        MediaCodecInfo r3 = MediaCodecList.getCodecInfoAt(r2);
        String r4 = r3.getName();
        boolean r5 = r3.isEncoder();
        if (r4 == null) goto L13;
        if (r5 == false) goto L13;
        if (r4.contains("hevc") == false) goto L13;
        if (isSWCodec(r4) == true) goto L13;
        return true;
    L13:
        r2 = r2 + 1;
        goto L3
    L14:
        return false;
    }

    public static boolean isSWCodec(String r2) {
        if (r2.startsWith("OMX.google.") == false) goto L6;
        return true;
    L6:
        if (r2.startsWith("OMX.") == false) goto L9;
        return false;
    L9:
        return true;
    }

    public static void resetCurrentEncodeName() {
        mCurrentEncodeName.set("noEncoder");
    }

    public static void setCurrentEncodeName(String r1) {
        mCurrentEncodeName.set(r1);
    }

    public static void testSupportH264Encode() {
        Object r0 = mLock;
        monitor-enter(r0);
        boolean r1 = isH264EncoderSupport();     // Catch: Throwable -> L12
        boolean r2 = testVideoEncoderCrash("video/avc");     // Catch: Throwable -> L12
        if (r1 == false) goto L9;
        if (r2 == true) goto L9;
        mSupportH264.set(1);     // Catch: Throwable -> L12
        String r3 = "YYVideoCodec";
        String r4 = "[Encoder ]";
        String r5 = "testVideoEncoderSupport h264 isSupportH264:" + r1 + " isSupportH264 " + r2 + " mSupportH264 " + mSupportH264.get();     // Catch: Throwable -> L12
    L8:
        YMFLog.info(r3, r4, r5);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L9:
        mSupportH264.set(0);     // Catch: Throwable -> L12
        r3 = "YYVideoCodec";
        r4 = "[Encoder ]";
        r5 = "testVideoEncoderSupport h264 isSupportH264:" + r1 + " h264Crashed " + r2 + " mSupportH264 " + mSupportH264.get();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public static void testSupportH265Encode() {
        Object r0 = mLock;
        monitor-enter(r0);
        boolean r1 = isH265EncoderSupport();     // Catch: Throwable -> L14
        boolean r2 = testVideoEncoderCrash("video/hevc");     // Catch: Throwable -> L14
        if (r1 == false) goto L9;
        if (r2 == true) goto L9;
        mSupportH265.set(1);     // Catch: Throwable -> L14
        String r3 = "YYVideoCodec";
        String r4 = "[Encoder ]";
        String r5 = "testVideoEncoderSupport h265 isSupportH265:" + r1 + " h265Crashed " + r2 + " mSupportH265 " + mSupportH265.get();     // Catch: Throwable -> L14
    L8:
        YMFLog.info(r3, r4, r5);     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L9:
        mSupportH265.set(0);     // Catch: Throwable -> L14
        r3 = "YYVideoCodec";
        r4 = "[Encoder ]";
        r5 = "testVideoEncoderSupport h265 isSupportH265:" + r1 + " h265Crashed " + r2 + " mSupportH265 " + mSupportH265.get();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @TargetApi(18)
    private static boolean testVideoEncoderCrash(String r11) {
        MediaFormat r4 = MediaFormat.createVideoFormat(r11, 720, 1280);     // Catch: Throwable -> L23
        r4.setInteger("color-format", 2130708361);     // Catch: Throwable -> L23
        r4.setInteger("bitrate", 2000000);     // Catch: Throwable -> L23
        r4.setInteger("frame-rate", 30);     // Catch: Throwable -> L23
        r4.setInteger("i-frame-interval", 3);     // Catch: Throwable -> L23
        r4.setInteger("bitrate-mode", 2);     // Catch: Throwable -> L23
        YMFLog.info(null, "[Encoder ]", "testVideoEncoder mime:" + r11 + ", MediaCodec format:" + r4);     // Catch: Throwable -> L23
        MediaCodec r5 = MediaCodec.createEncoderByType(r11);     // Catch: Throwable -> L23
        String r8 = r5.getName();     // Catch: Throwable -> L21
        if (r11.equals("video/avc") == false) goto L8;
        mEncoderH264Name = r8;     // Catch: Throwable -> L21
    L10:
        YMFLog.info(null, "[Encoder ]", "testVideoEncoder mime:" + r11 + ", MediaCodec encoder:" + r8);     // Catch: Throwable -> L21
        r5.configure(r4, null, null, 1);     // Catch: Throwable -> L21
        Surface r0 = r5.createInputSurface();     // Catch: Throwable -> L21
        r5.start();     // Catch: Throwable -> L19
        if (r0 != null) goto L51;
    L14:
        r5.stop();     // Catch: Throwable -> L16
        r5.release();     // Catch: Throwable -> L16
    L18:
        return false;
    L16:
        th = move-exception;
        YMFLog.error(null, "[Encoder ]", "release test encoder error! mime:" + r11 + ", reason:" + th);
        goto L18
    L51:
        r0.release();     // Catch: Throwable -> L16
    L19:
        th = move-exception;
        Surface r6 = r0;
        th = th;
    L45:
        YMFLog.error(null, "[Encoder ]", "testVideoEncoderCrash, mime:" + r11 + ", reason:" + th);     // Catch: Throwable -> L34
        if (r5 == null) goto L58;
        if (r6 != null) goto L49;
    L29:
        r5.stop();     // Catch: Throwable -> L31
        r5.release();     // Catch: Throwable -> L31
        return true;
    L31:
        th = move-exception;
        YMFLog.error(null, "[Encoder ]", "release test encoder error! mime:" + r11 + ", reason:" + th);
        return true;
    L49:
        r6.release();     // Catch: Throwable -> L31
        goto L29
    L58:
        return true;
    L34:
        th = move-exception;
        if (r5 == null) goto L42;
        if (r6 != null) goto L43;
    L38:
        r5.stop();     // Catch: Throwable -> L40
        r5.release();     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        YMFLog.error(null, "[Encoder ]", "release test encoder error! mime:" + r11 + ", reason:" + th);
        goto L42
    L43:
        r6.release();     // Catch: Throwable -> L40
    L42:
        throw th;
    L8:
        if (r11.equals("video/hevc") == false) goto L10;
        mEncoderH265Name = r8;     // Catch: Throwable -> L21
    L21:
        th = th;
        r6 = null;
    L23:
        th = th;
        r6 = null;
        r5 = null;
        goto L45
    }
}
