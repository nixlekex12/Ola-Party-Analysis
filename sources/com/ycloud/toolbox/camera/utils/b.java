package com.ycloud.toolbox.camera.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.media.Image;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.api.videorecord.CameraDataUtils;
import com.ycloud.svplayer.YuvProcessor;
import com.ycloud.toolbox.camera.core.g;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.statistics.d;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(21)
public class b {

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.ycloud.toolbox.camera.utils.b$b, reason: collision with other inner class name */
    private static class C0716b implements Comparator<CameraDataUtils.b> {
        private C0716b() {
        }

        /* synthetic */ C0716b(a r1) {
            this();
        }

        public int a(CameraDataUtils.b r2, CameraDataUtils.b r3) {
            int r0 = r2.a * r2.b;
            int r4 = r3.a * r3.b;
            if (r0 >= r4) goto L6;
            return -1;
        L6:
            if (r0 <= r4) goto L9;
            return 1;
        L9:
            return 0;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(CameraDataUtils.b r1, CameraDataUtils.b r2) {
            return a(r1, r2);
        }
    }

    public static CameraDataUtils.b a(int r13, int r14, int r15, double r16, ArrayList<CameraDataUtils.b> r18, CameraDataUtils.CameraResolutionMode r19) {
        if (r19 != CameraDataUtils.CameraResolutionMode.CAMERA_RESOLUTION_RANGE_MODE) goto L14;
        float r2 = (r14 * 1.0f) / r15;
        if (r14 <= r15) goto L11;
        if (Math.abs(r2 - 1.7777778f) <= Math.abs(r2 - 1.3333334f)) goto L9;
        int r8 = 640;
        int r9 = 480;
    L16:
        return d(r13, r8, r9, r18, r16);
    L9:
        r8 = 1280;
        r9 = 720;
        goto L16
    L11:
        if (Math.abs(r2 - 0.5625f) <= Math.abs(r2 - 0.75f)) goto L13;
        r8 = 480;
        r9 = 640;
        goto L16
    L13:
        r8 = 720;
        r9 = 1280;
        goto L16
    L14:
        r8 = r14;
        r9 = r15;
        goto L16
    }

    public static boolean b(Context r10, int r11) {
        d r0 = new d();
        CameraManager r12 = (CameraManager) r10.getSystemService("camera");
        if (r12 != null) goto L27;
        return false;
    L27:
        String[] r2 = r12.getCameraIdList();     // Catch: CameraAccessException -> L24
        if (r2.length != 0) goto L10;
        c.e("Camera2Utils", "No camera available, detect cost: " + r0.a());     // Catch: CameraAccessException -> L24
        return false;
    L10:
        int r3 = r2.length;     // Catch: CameraAccessException -> L24
        int r5 = 0;
    L11:
        if (r5 >= r3) goto L21;
        CameraCharacteristics r6 = r12.getCameraCharacteristics(r2[r5]);     // Catch: CameraAccessException -> L24
        Integer r7 = (Integer) r6.get(CameraCharacteristics.LENS_FACING);     // Catch: CameraAccessException -> L24
        if (r7 == null) goto L14;
        c.l("Camera2Utils", "camera2 facing: " + j(r7.intValue()));     // Catch: CameraAccessException -> L24
        if (i(r6, r11) == false) goto L18;
        r5 = r5 + 1;     // Catch: CameraAccessException -> L24
        goto L11
    L18:
        c.e("Camera2Utils", "camera2 support detect fail, detect cost: " + r0.a());     // Catch: CameraAccessException -> L24
        return false;
    L14:
        c.e("Camera2Utils", "Unexpected state: LENS_FACING null, detect cost: " + r0.a());     // Catch: CameraAccessException -> L24
        return false;
    L21:
        c.l("Camera2Utils", "camera2 support detect success, detect cost: " + r0.a());     // Catch: CameraAccessException -> L24
        return true;
    L24:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static CameraDataUtils.b c(int r18, int r19, int r20, ArrayList<CameraDataUtils.b> r21, double r22, boolean r24) {
        double r3 = r20;
        double r5 = r19;
        double r7 = r3 / r5;
        if (r18 == 90) goto L5;
        if (r18 == 270) goto L5;
    L6:
        CameraDataUtils.b r4 = null;
        Collections.sort(r21, Collections.reverseOrder(new C0716b(0 == true ? 1 : 0)));
        Iterator<CameraDataUtils.b> r6 = r21.iterator();
        double r8 = Double.MAX_VALUE;
        int r11 = Integer.MAX_VALUE;
    L8:
        if (r6.hasNext() == false) goto L27;
        CameraDataUtils.b r12 = r6.next();
        double r13 = ((double) r12.a) / ((double) r12.b);
        StringBuilder r9 = new StringBuilder();
        if (r24 == false) goto L12;
        String r10 = "getSupportedThumbnailSizes ";
    L13:
        r9.append(r10);
        r9.append(r12.a);
        r9.append("x");
        r9.append(r12.b);
        r9.append(", ratio:");
        r9.append(r13);
        c.l("Camera2Utils", r9.toString());
        if (r18 == 90) goto L18;
        if (r18 == 270) goto L18;
        int r15 = Math.abs(r12.a - r20) + Math.abs(r12.b - r19);
    L19:
        double r14 = r13 - r7;
        if (Math.abs(r14) >= r8) goto L23;
        r8 = Math.abs(r14);
        r4 = r12;
        r11 = r15;
    L23:
        if (Math.abs(Math.abs(r14) - r8) > r22) goto L8;
        if (r15 >= r11) goto L8;
        r8 = Math.abs(r14);
        r4 = r12;
        r11 = r15;
    L18:
        r15 = Math.abs(r12.b - r20) + Math.abs(r12.a - r19);
        goto L19
    L12:
        r10 = "getSupportedPictureSizes ";
        goto L13
    L27:
        return r4;
    L5:
        r7 = r5 / r3;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static CameraDataUtils.b d(int r18, int r19, int r20, ArrayList<CameraDataUtils.b> r21, double r22) {
        double r3 = r20;
        double r5 = r19;
        double r7 = r3 / r5;
        if (r18 == 90) goto L5;
        if (r18 == 270) goto L5;
    L6:
        CameraDataUtils.b r4 = null;
        Collections.sort(r21, Collections.reverseOrder(new C0716b(0 == true ? 1 : 0)));
        Iterator<CameraDataUtils.b> r6 = r21.iterator();
        double r8 = Double.MAX_VALUE;
        int r11 = Integer.MAX_VALUE;
    L8:
        if (r6.hasNext() == false) goto L23;
        CameraDataUtils.b r12 = r6.next();
        double r13 = ((double) r12.a) / ((double) r12.b);
        c.i("Camera2Utils", "getSupportedPreviewSizes " + r12.a + "x" + r12.b + ", ratio:" + r13);
        if (r18 == 90) goto L14;
        if (r18 == 270) goto L14;
        int r15 = Math.abs(r12.a - r20) + Math.abs(r12.b - r19);
    L15:
        double r14 = r13 - r7;
        if (Math.abs(r14) >= r8) goto L19;
        r8 = Math.abs(r14);
        r4 = r12;
        r11 = r15;
    L19:
        if (Math.abs(Math.abs(r14) - r8) > r22) goto L8;
        if (r15 >= r11) goto L8;
        r8 = Math.abs(r14);
        r4 = r12;
        r11 = r15;
    L14:
        r15 = Math.abs(r12.b - r20) + Math.abs(r12.a - r19);
        goto L15
    L23:
        return r4;
    L5:
        r7 = r5 / r3;
        goto L6
    }

    public static int e(int r2, g r3) {
        if (r3 != null) goto L5;
        return -1;
    L5:
        CameraDataUtils.CameraFacing r0 = r3.a;
        CameraDataUtils.CameraFacing r1 = CameraDataUtils.CameraFacing.FacingFront;
        int r4 = r3.m;
        if (r0 != r1) goto L8;
        int r5 = (360 - ((r4 + r2) % 360)) % 360;
    L9:
        c.l("Camera2Utils", "getCameraDisplayOrientation " + r5);
        return r5;
    L8:
        r5 = ((r4 - r2) + 360) % 360;
        goto L9
    }

    public static CameraDataUtils.b f(ArrayList<CameraDataUtils.b> r7, AspectRatioType r8, double r9) {
        if (r8 != AspectRatioType.ASPECT_RATIO_16_9) goto L5;
        double r0 = 1.7777777777777777d;
    L6:
        Collections.sort(r7, Collections.reverseOrder(new C0716b(null)));
        Iterator<CameraDataUtils.b> r10 = r7.iterator();
    L8:
        if (r10.hasNext() == false) goto L13;
        CameraDataUtils.b r2 = r10.next();
        if (Math.abs(r0 - (((double) r2.a) / ((double) r2.b))) >= r9) goto L8;
        return r2;
    L13:
        return r7.get(0);
    L5:
        r0 = 1.3333333333333333d;
        goto L6
    }

    public static String g(int r1) {
        if (r1 != 2) goto L7;
        return "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
    L7:
        if (r1 != 4) goto L10;
        return "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
    L10:
        if (r1 != 0) goto L14;
        return "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
    L14:
        if (r1 != 1) goto L18;
        return "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
    L18:
        if (r1 != 3) goto L21;
        return "INFO_SUPPORTED_HARDWARE_LEVEL_3";
    L21:
        return "unknown";
    }

    public static byte[] h(Image r5, byte[] r6, CameraDataUtils.CameraDataFormat r7) {
        Image.Plane[] r0 = r5.getPlanes();
        if (r5.getFormat() != 256) goto L11;
        ByteBuffer r8 = r0[0].getBuffer();
        int r9 = r8.remaining();
        if (r6 != null) goto L7;
    L8:
        r6 = new byte[r9];
    L9:
        r8.get(r6, 0, r9);
        return r6;
    L7:
        if (r9 <= r6.length) goto L9;
    L11:
        if (r5.getFormat() == 35) goto L13;
        return r6;
    L13:
        if (r7 != CameraDataUtils.CameraDataFormat.CameraDataYUV_888_Skip1) goto L21;
        ByteBuffer r10 = r0[0].getBuffer();
        int r11 = r10.remaining();
        int r1 = r11 * 2;
        if (r6 != null) goto L17;
    L18:
        r6 = new byte[r1];
    L19:
        r10.get(r6, 0, r11);
        ByteBuffer r12 = r0[1].getBuffer();
        r12.get(r6, r11, r12.remaining());
        ByteBuffer r13 = r0[2].getBuffer();
        int r14 = r11 + (r11 / 2);
        r13.get(r6, r14, r13.remaining());
        return r6;
    L17:
        if (r1 <= r6.length) goto L19;
    L21:
        if (r7 == CameraDataUtils.CameraDataFormat.CameraDataNV21) goto L23;
        return r6;
    L23:
        return YuvProcessor.getDataFromImage(r5, 2);
    }

    public static boolean i(CameraCharacteristics r7, int r8) {
        int[] r1 = {2, 4, 0, 1, 3};
        Integer r9 = (Integer) r7.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (r9 != null) goto L6;
        c.l("[camera]", "get camera2 level fail");
        return false;
    L6:
        c.l("[camera]", "camera2 leavel : " + g(r9.intValue()));
        if (r8 != r9.intValue()) goto L9;
        return true;
    L9:
        int r2 = 0;
    L10:
        if (r2 >= 5) goto L18;
        int r5 = r1[r2];
        if (r5 == r8) goto L13;
        if (r5 == r9.intValue()) goto L16;
        r2 = r2 + 1;
        goto L10
    L16:
        return false;
    L13:
        return true;
    L18:
        return false;
    }

    public static String j(int r1) {
        if (r1 != 1) goto L6;
        return "face_back";
    L6:
        if (r1 != 0) goto L10;
        return "face_front";
    L10:
        if (r1 != 2) goto L13;
        return "face_external";
    L13:
        return "face_unknown";
    }
}
