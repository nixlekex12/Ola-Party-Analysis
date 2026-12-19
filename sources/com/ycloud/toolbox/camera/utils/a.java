package com.ycloud.toolbox.camera.utils;

import android.annotation.TargetApi;
import android.hardware.Camera;
import android.util.Log;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.api.videorecord.CameraDataUtils;
import com.ycloud.toolbox.log.c;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.ycloud.toolbox.camera.utils.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0715a {
    }

    private static class b implements Comparator<Camera.Size> {
        private b() {
        }

        /* synthetic */ b(C0715a r1) {
            this();
        }

        public int a(Camera.Size r2, Camera.Size r3) {
            int r0 = r2.width * r2.height;
            int r4 = r3.width * r3.height;
            if (r0 >= r4) goto L6;
            return -1;
        L6:
            if (r0 <= r4) goto L9;
            return 1;
        L9:
            return 0;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Camera.Size r1, Camera.Size r2) {
            return a(r1, r2);
        }
    }

    public static void a(int r10, int r11, int r12, Camera.Parameters r13, double r14, CameraDataUtils.CameraResolutionMode r16) {
        Camera.Size r7 = r13.getPreferredPreviewSizeForVideo();
        int r8 = 720;
        if (r16 != CameraDataUtils.CameraResolutionMode.CAMERA_RESOLUTION_RANGE_MODE) goto L14;
        float r2 = (r11 * 1.0f) / r12;
        if (r11 <= r12) goto L11;
        if (Math.abs(r2 - 1.7777778f) <= Math.abs(r2 - 1.3333334f)) goto L9;
        r8 = 640;
        int r9 = 480;
    L15:
        Camera.Size r0 = d(r10, r8, r9, r13, r14);
        if (r0 == null) goto L19;
        c.i("Camera1Utils", "prefer " + r8 + "x" + r9 + ", choose " + r0.width + "x" + r0.height);
        r13.setPreviewSize(r0.width, r0.height);
        return;
    L19:
        Log.w("Camera1Utils", "Unable to set preview size to " + r8 + "x" + r9);
        if (r7 == null) goto L23;
        r13.setPreviewSize(r7.width, r7.height);
        return;
    L23:
        return;
    L9:
        r8 = 1280;
        r9 = 720;
        goto L15
    L11:
        if (Math.abs(r2 - 0.5625f) <= Math.abs(r2 - 0.75f)) goto L13;
        r8 = 480;
        r9 = 640;
        goto L15
    L13:
        r9 = 1280;
        goto L15
    L14:
        r8 = r11;
        r9 = r12;
        goto L15
    }

    public static int b(boolean r2, Camera.Size r3, Camera.Size r4) {
        if (r3 == null) goto L10;
        if (r4 == null) goto L10;
        int r1 = ((r3.width + r3.height) - r4.width) - r4.height;
        if (r2 == true) goto L9;
        return r1;
    L9:
        return r1 * (-1);
    L10:
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Camera.Size c(int r19, int r20, int r21, Camera.Parameters r22, double r23, boolean r25, boolean r26) {
        String r5 = "Camera1Utils";
        c.l("Camera1Utils", "getBestAspectPictureSize, width=" + r20 + " height = " + r21 + " floorPrior = " + r26);
        double r6 = (double) r21;
        double r8 = (double) r20;
        double r10 = r6 / r8;
        if (r19 == 90) goto L5;
        if (r19 == 270) goto L5;
    L6:
        List<Camera.Size> r7 = r22.getSupportedPictureSizes();
        if (r25 == false) goto L9;
        r7 = r22.getSupportedJpegThumbnailSizes();
    L9:
        Camera.Size r9 = null;
        Object[] r11 = 0;
        if (r7 != null) goto L12;
        return null;
    L12:
        Collections.sort(r7, Collections.reverseOrder(new b(r11 == true ? 1 : 0)));
        Iterator<Camera.Size> r12 = r7.iterator();
        double r13 = Double.MAX_VALUE;
        int r14 = Integer.MAX_VALUE;
    L14:
        if (r12.hasNext() == false) goto L39;
        Camera.Size r15 = r12.next();
        int r24 = r14;
        String r16 = r5;
        double r17 = ((double) r15.width) / ((double) r15.height);
        StringBuilder r4 = new StringBuilder();
        if (r25 == false) goto L18;
        String r18 = "getSupportedThumbnailSizes ";
    L19:
        r4.append(r18);
        r4.append(r15.width);
        r4.append("x");
        r4.append(r15.height);
        r4.append(", ratio:");
        r4.append(r17);
        r5 = r16;
        c.l(r5, r4.toString());
        if (r19 != 90) goto L22;
    L25:
        int r27 = Math.abs(r15.width - r20);
        int r110 = r15.height - r21;
    L26:
        int r28 = r27 + Math.abs(r110);
        double r111 = r17 - r10;
        if (Math.abs(r111) >= r13) goto L29;
        r13 = Math.abs(r111);
        int r112 = r28;
        r9 = r15;
    L31:
        if (Math.abs(Math.abs(r111) - r13) > r23) goto L37;
        if (r28 < r112) goto L36;
        if (r28 != r112) goto L37;
        if (b(r26, r15, r9) <= 0) goto L37;
    L36:
        r14 = r28;
        r13 = Math.abs(r111);
        r9 = r15;
    L37:
        r14 = r112;
        goto L14
    L29:
        r112 = r24;
        goto L31
    L22:
        if (r19 == 270) goto L25;
        r27 = Math.abs(r15.width - r21);
        r110 = r15.height - r20;
        goto L26
    L18:
        r18 = "getSupportedPictureSizes ";
        goto L19
    L39:
        return r9;
    L5:
        r10 = r8 / r6;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Camera.Size d(int r18, int r19, int r20, Camera.Parameters r21, double r22) {
        double r3 = r20;
        double r5 = r19;
        double r7 = r3 / r5;
        if (r18 == 90) goto L5;
        if (r18 == 270) goto L5;
    L6:
        List<Camera.Size> r4 = r21.getSupportedPreviewSizes();
        Camera.Size r6 = null;
        Object[] r8 = 0;
        if (r4 != null) goto L9;
        return null;
    L9:
        Collections.sort(r4, Collections.reverseOrder(new b(r8 == true ? 1 : 0)));
        Iterator<Camera.Size> r9 = r4.iterator();
        double r10 = Double.MAX_VALUE;
        int r11 = Integer.MAX_VALUE;
    L11:
        if (r9.hasNext() == false) goto L26;
        Camera.Size r12 = r9.next();
        double r13 = ((double) r12.width) / ((double) r12.height);
        c.i("Camera1Utils", "getSupportedPreviewSizes " + r12.width + "x" + r12.height + ", ratio:" + r13);
        if (r18 == 90) goto L17;
        if (r18 == 270) goto L17;
        int r15 = Math.abs(r12.width - r20) + Math.abs(r12.height - r19);
    L18:
        double r14 = r13 - r7;
        if (Math.abs(r14) >= r10) goto L22;
        r10 = Math.abs(r14);
        r6 = r12;
        r11 = r15;
    L22:
        if (Math.abs(Math.abs(r14) - r10) > r22) goto L11;
        if (r15 >= r11) goto L11;
        r10 = Math.abs(r14);
        r6 = r12;
        r11 = r15;
    L17:
        r15 = Math.abs(r12.height - r20) + Math.abs(r12.width - r19);
        goto L18
    L26:
        return r6;
    L5:
        r7 = r5 / r3;
        goto L6
    }

    public static CameraDataUtils.b e(String r5, Camera.Size r6, boolean r7) {
        if ("MI 4LTE".equalsIgnoreCase(r5) == false) goto L12;
        if (r6 != null) goto L6;
    L35:
        CameraDataUtils.b r8 = null;
    L36:
        if (r8 == null) goto L38;
        c.i("Camera1Utils", "getSpecialCameraPreviewSizeWithModel size " + r8 + ", model " + r5 + ", facefront:" + r7);
    L38:
        return r8;
    L6:
        if (r6.width == 1280) goto L35;
        if (r6.height == 720) goto L35;
        if (r7 == true) goto L35;
        r8 = new CameraDataUtils.b(1280, 720);
        goto L36
    L12:
        if ("HM NOTE 1W".equalsIgnoreCase(r5) == false) goto L20;
        if (r6 == null) goto L35;
        if (r6.width == 1280) goto L35;
        if (r6.height == 720) goto L35;
        r8 = new CameraDataUtils.b(1280, 720);
        goto L36
    L20:
        if ("2013023".equalsIgnoreCase(r5) == false) goto L28;
        if (r6 == null) goto L35;
        if (r6.width != 960) goto L35;
        if (r6.height != 540) goto L35;
        r8 = new CameraDataUtils.b(1280, 720);
        goto L36
    L28:
        if ("vivo X5L".equalsIgnoreCase(r5) == false) goto L35;
        if (r6 == null) goto L35;
        if (r6.width != 960) goto L35;
        if (r6.height != 540) goto L35;
        r8 = new CameraDataUtils.b(1280, 720);
        goto L36
    }

    public static Camera.Size f(Camera.Parameters r7, AspectRatioType r8, double r9) {
        List<Camera.Size> r10 = r7.getSupportedPictureSizes();
        C0715a r0 = null;
        if (r10 != null) goto L5;
        return null;
    L5:
        double r1 = 1.3333333333333333d;
        if (r8 != AspectRatioType.ASPECT_RATIO_16_9) goto L8;
        r1 = 1.7777777777777777d;
    L8:
        Collections.sort(r10, Collections.reverseOrder(new b(r0)));
        Iterator<Camera.Size> r11 = r10.iterator();
    L10:
        if (r11.hasNext() == false) goto L12;
        Camera.Size r2 = r11.next();
        c.l("Camera1Utils", " getSupportedPictureSizes " + r2.width + "x" + r2.height + " ratio :" + (r2.width / r2.height));
        goto L10
    L12:
        Iterator<Camera.Size> r12 = r10.iterator();
    L14:
        if (r12.hasNext() == false) goto L19;
        Camera.Size r3 = r12.next();
        if (Math.abs(r1 - (((double) r3.width) / ((double) r3.height))) >= r9) goto L14;
        return r3;
    L19:
        return r10.get(0);
    }

    @TargetApi(14)
    public static boolean g(Camera.Parameters r1) {
        if (r1.getMaxNumFocusAreas() > 0) goto L5;
    L7:
        return false;
    L5:
        if (i("auto", r1.getSupportedFocusModes()) == false) goto L7;
        return true;
    }

    @TargetApi(14)
    public static boolean h(Camera.Parameters r0) {
        if (r0.getMaxNumMeteringAreas() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean i(String r1, List<String> r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.indexOf(r1) < 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static Camera j(int r0) {
        return Camera.open(r0);
    }

    public static int k(int r3, Camera r4, Camera.CameraInfo r5) {
        if (r4 != null) goto L5;
        return -1;
    L5:
        int r0 = 90;
        if (r5 == null) goto L11;
        int r1 = r5.facing;
        int r6 = r5.orientation;
        if (r1 != 1) goto L10;
        r0 = (360 - ((r6 + r3) % 360)) % 360;
    L12:
        c.l("Camera1Utils", "setCameraDisplayOrientation " + r0);
        r4.setDisplayOrientation(r0);
        return r0;
    L10:
        r0 = ((r6 - r3) + 360) % 360;
        goto L12
    L11:
        c.e("Camera1Utils", "setCameraDisplayOrientation cameraInfo null");
        goto L12
    }
}
