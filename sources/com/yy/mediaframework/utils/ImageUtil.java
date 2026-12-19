package com.yy.mediaframework.utils;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.Environment;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.gpuimage.util.OpenGlUtils;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes9.dex */
public class ImageUtil {
    public static int mFileIndex = 1;

    static {
    }

    public ImageUtil() {
    }

    public static native int ABGRScaleClip(byte[] r0, int r1, int r2, byte[] r3, int r4, int r5, int r6, int r7, int r8, int r9, byte[] r10, int r11, int r12, boolean r13);

    public static native int ABGRToI420(byte[] r0, int r1, int r2, byte[] r3, int r4, boolean r5);

    public static native int ARGBRatation(byte[] r0, int r1, int r2, byte[] r3, int r4);

    public static native int ARGBToABGR(byte[] r0, int r1, byte[] r2, int r3, int r4, int r5);

    public static native int ConvertToI420(byte[] r0, int r1, int r2, byte[] r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10);

    public static native int ConvertToI420Ex(byte[] r0, int r1, int r2, byte[] r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12);

    public static native int I420Scale(byte[] r0, int r1, int r2, int r3, byte[] r4, int r5, int r6, int r7, boolean r8);

    public static native int I420ToABGR(byte[] r0, int r1, int r2, byte[] r3, int r4, boolean r5);

    public static native int I420ToNV12(byte[] r0, int r1, int r2, int r3, byte[] r4, boolean r5);

    public static native int I420ToNV21(byte[] r0, byte[] r1, int r2, int r3, boolean r4);

    public static void LogImage2Files(final byte[] r3, final String r4) {
        f.h(new f(new AnonymousClass1(r4, r3), "YY_yyvideolib_LogImage2Files_Thread", "\u200bcom.yy.mediaframework.utils.ImageUtil", "com.yy.mediaframework.utils.ImageUtil#LogImage2Files"), "\u200bcom.yy.mediaframework.utils.ImageUtil").start();
    }

    public static native int NV21ToARGB(byte[] r0, int r1, int r2, byte[] r3);

    public static native void RBGAtoYUV(byte[] r0, int r1, int r2, byte[] r3);

    public static void SaveEGLSurfaceToJpeg(int r8, int r9) {
        OpenGlUtils.checkGlError("SaveEGLSurfaceToJpeg  enter... ");
        GLES20.glBindFramebuffer(36160, 0);
        ByteBuffer r0 = ByteBuffer.allocateDirect((r8 * r9) * 4);
        r0.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, r8, r9, 6408, 5121, r0);
        OpenGlUtils.checkGlError("glReadPixels ");
        Bitmap r10 = Bitmap.createBitmap(r8, r9, Bitmap.Config.ARGB_8888);
        if (r10 == null) goto L5;
        r10.copyPixelsFromBuffer(r0);
        saveToFile(r10, true);
    L5:
        OpenGlUtils.checkGlError("SaveEGLSurfaceToJpeg  out... ");
    }

    public static Bitmap createImgae(byte[] r1, int r2, int r3) {
        Bitmap r4 = Bitmap.createBitmap(r2, r3, Bitmap.Config.ARGB_8888);
        r4.copyPixelsFromBuffer(ByteBuffer.wrap(r1));
        return r4;
    }

    public static String getImageFormatName(int r1) {
        if (r1 != 0) goto L4;
        return "NV21";
    L4:
        if (r1 != 1) goto L6;
        return "NV12";
    L6:
        if (r1 != 2) goto L8;
        return "I420";
    L8:
        if (r1 != 3) goto L10;
        return "YV12";
    L10:
        if (r1 == 36) goto L13;
        return "";
    L13:
        return "RGBA";
    }

    public static String getLogFileName() {
        String r0 = Environment.getExternalStorageDirectory().toString();
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        String r2 = File.separator;
        r1.append(r2);
        r1.append("YYImage");
        String r3 = r1.toString();
        File r4 = new File(r3);
        if (r4.exists() == false) goto L5;
    L7:
        StringBuilder r5 = new StringBuilder();
        r5.append(r3);
        r5.append(r2);
        r5.append("Image-");
        r5.append(Thread.currentThread().getId());
        int r6 = mFileIndex;
        mFileIndex = r6 + 1;
        r5.append(r6);
        return r5.toString();
    L5:
        if (r4.isDirectory() == true) goto L7;
        r4.mkdir();
        goto L7
    }

    public static native int nv21TransTo(byte[] r0, int r1, int r2, int r3, boolean r4, byte[] r5);

    public static native int nv21TransToNV12(byte[] r0, int r1, int r2, int r3, boolean r4, byte[] r5);

    public static native double psnrCoefRGBA2I420(byte[] r0, byte[] r1, byte[] r2, int r3, int r4);

    public static native double psnrCoefRGBA2NV12(byte[] r0, byte[] r1, byte[] r2, int r3, int r4);

    public static void save2DTextureToJPEG(int r12, int r13, int r14) {
        int[] r1 = new int[1];
        GLES20.glGenFramebuffers(1, r1, 0);
        GLES20.glBindFramebuffer(36160, r1[0]);
        if (r1[0] == 0) goto L10;
        if (r12 == 0) goto L10;
        if (r13 <= 0) goto L10;
        if (r14 <= 0) goto L10;
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r12, 0);
        ByteBuffer r15 = ByteBuffer.allocateDirect((r13 * r14) * 4);
        r15.order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, r13, r14, 6408, 5121, r15);
        Bitmap r16 = Bitmap.createBitmap(r13, r14, Bitmap.Config.ARGB_8888);
        if (r16 == null) goto L10;
        r16.copyPixelsFromBuffer(r15);
        saveToFile(r16, true);
    L10:
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteFramebuffers(1, r1, 0);
    }

    public static void saveRGBAToFile(byte[] r1, int r2, int r3) {
        Bitmap r4 = Bitmap.createBitmap(r2, r3, Bitmap.Config.ARGB_8888);
        if (r4 == null) goto L6;
        r4.copyPixelsFromBuffer(ByteBuffer.wrap(r1));
        saveToFile(r4, true);
        return;
    }

    public static void saveToFile(final Bitmap r3, final boolean r4) {
        f.h(new f(new AnonymousClass5(r3, r4), "YY_yyvideolib_saveToFile_Thread", "\u200bcom.yy.mediaframework.utils.ImageUtil", "com.yy.mediaframework.utils.ImageUtil#saveToFile"), "\u200bcom.yy.mediaframework.utils.ImageUtil").start();
    }

    public static void saveYUV2File(final byte[] r2, int r3, int r4) {
        f.h(new f(new AnonymousClass2(r2), "YY_yyvideolib_saveYUV2JPEG_Thread", "\u200bcom.yy.mediaframework.utils.ImageUtil", "com.yy.mediaframework.utils.ImageUtil#saveYUV2File"), "\u200bcom.yy.mediaframework.utils.ImageUtil").start();
    }

    public static void saveYUV2FileWithName(final ByteBuffer r2, final String r3, final int r4, final int r5) {
        f.h(new f(new AnonymousClass3(r3, r4, r5, r2), "YY_yyvideolib_saveYUV2JPEG_Thread", "\u200bcom.yy.mediaframework.utils.ImageUtil", "com.yy.mediaframework.utils.ImageUtil#saveYUV2FileWithName"), "\u200bcom.yy.mediaframework.utils.ImageUtil").start();
    }

    public static void saveYUV2JPEG(final byte[] r2, final int r3, final int r4) {
        f.h(new f(new AnonymousClass4(r2, r3, r4), "YY_yyvideolib_saveYUV2JPEG_Thread", "\u200bcom.yy.mediaframework.utils.ImageUtil", "com.yy.mediaframework.utils.ImageUtil#saveYUV2JPEG"), "\u200bcom.yy.mediaframework.utils.ImageUtil").start();
    }
}
