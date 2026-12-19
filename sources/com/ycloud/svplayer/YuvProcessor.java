package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;
import android.util.Log;
import com.huawei.hms.api.ConnectionResult;
import com.ycloud.api.common.g;
import com.ycloud.toolbox.log.c;
import com.yy.hiyo.aab.aop.a;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class YuvProcessor {
    private static final String TAG = "YuvProcessor";
    private static int mFramenum;
    private static int mLastHeight;
    private static int mLastWidth;
    private static byte[] mYuvBytes;

    static {
        g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
        a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        nativeClassInit();     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        c.e(TAG, "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        if (e.getMessage() != null) goto L9;
        return;
    L9:
        if (e.getMessage().isEmpty() == false) goto L11;
        return;
    L11:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L18;
        g.e(true);
        return;
    }

    public YuvProcessor() {
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    private static void dumpYuvBytes(Image r8) {
        if (mFramenum < 25) goto L16;
        return;
    L16:
        FileOutputStream r2 = new FileOutputStream("/sdcard/yyres/nv21." + mFramenum + ".yuv");     // Catch: IOException -> L7
        r2.write(mYuvBytes);     // Catch: IOException -> L7
        r2.flush();     // Catch: IOException -> L7
        r2.close();     // Catch: IOException -> L7
    L9:
        String r0 = "/sdcard/yyres/nv21." + mFramenum + ".jpg";
        YuvImage r7 = new YuvImage(mYuvBytes, 17, r8.getWidth(), r8.getHeight(), null);
        FileOutputStream r1 = new FileOutputStream(r0);     // Catch: IOException -> L12
        r7.compressToJpeg(new Rect(0, 0, r8.getWidth(), r8.getHeight()), 70, r1);     // Catch: IOException -> L12
        r1.flush();     // Catch: IOException -> L12
        r1.close();     // Catch: IOException -> L12
    L14:
        mFramenum++;
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static byte[] getDataFromImage(Image r17, int r18) {
        Image.Plane[] r0 = r17.getPlanes();
        int r10 = r17.getWidth();
        int r11 = r17.getHeight();
        if (r10 != mLastWidth) goto L5;
    L7:
        int r1 = 0;
        ByteBuffer r2 = r0[0].getBuffer();
        ByteBuffer r4 = r0[1].getBuffer();
        ByteBuffer r6 = r0[2].getBuffer();
        int r7 = r0[0].getPixelStride();
        int r8 = r0[0].getRowStride();
        int r9 = r0[1].getPixelStride();
        int r12 = r0[1].getRowStride();
        int r13 = r0[2].getPixelStride();
        int r3 = r0[2].getRowStride();
        long r14 = System.currentTimeMillis();
        if (r18 != 2) goto L10;
        r1 = yuv420pToNV21(r2, r4, r6, r7, r8, r9, r12, r13, r3, r10, r11, mYuvBytes);
    L10:
        long r5 = System.currentTimeMillis() - r14;
        Log.e(TAG, "i420 to nv21 cost: " + r5);
        if (r1 != (-1)) goto L14;
        return null;
    L14:
        return mYuvBytes;
    L5:
        if (r11 == mLastHeight) goto L7;
        mYuvBytes = new byte[((r10 * r11) * ImageFormat.getBitsPerPixel(35)) / 8];
        mLastWidth = r10;
        mLastHeight = r11;
        goto L7
    }

    public static native void nativeClassInit();

    public static native int yuv420pToNV21(ByteBuffer r0, ByteBuffer r1, ByteBuffer r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, byte[] r11);

    public static native int yuv420pToNV21(byte[] r0, byte[] r1, int r2, int r3);

    public static native int yuv420pToNV21(byte[] r0, byte[] r1, byte[] r2, int r3, int r4, byte[] r5);
}
