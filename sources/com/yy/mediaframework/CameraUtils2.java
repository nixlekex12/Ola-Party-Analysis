package com.yy.mediaframework;

import android.hardware.Camera;
import com.yy.mediaframework.utils.YMFLog;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class CameraUtils2 {

    static class SizeComparator implements Comparator<Camera.Size> {
        SizeComparator() {
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(Camera.Size r2, Camera.Size r3) {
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
            return compare2(r1, r2);
        }
    }

    public CameraUtils2() {
    }

    public static void chooseBestAspectPreviewSize(int r13, int r14, int r15, Camera.Parameters r16, double r17, CameraInterface.CameraResolutionMode r19) {
        YMFLog.info(null, "[CCapture]", "chooseBestAspectPreviewSize width:" + r14 + "  height:" + r15);
        Camera.Size r9 = r16.getPreferredPreviewSizeForVideo();
        if (r9 == null) goto L5;
        YMFLog.info(null, "[CCapture]", "Camera preferred preview size:" + r9.width + "x" + r9.height);
    L5:
        int r11 = 720;
        if (r19 != CameraInterface.CameraResolutionMode.CAMERA_RESOLUTION_RANGE_MODE) goto L17;
        float r2 = (r14 * 1.0f) / r15;
        if (r14 <= r15) goto L14;
        if (Math.abs(r2 - 1.7777778f) <= Math.abs(r2 - 1.3333334f)) goto L12;
        r11 = 640;
        int r12 = 480;
    L18:
        YMFLog.info(null, "[CCapture]", "chooseBestAspectPreviewSize secondly width:" + r11 + ", height:" + r12 + " , displayOrientation:" + r13);
        Camera.Size r0 = getBestAspectPreviewSize(r13, r11, r12, r16, r17);
        if (r0 == null) goto L22;
        YMFLog.info(null, "[CCapture]", "prefer preview size secondly size:" + r11 + "x" + r12 + ", choose " + r0.width + "x" + r0.height);
        r16.setPreviewSize(r0.width, r0.height);
        return;
    L22:
        YMFLog.warn(null, "[CCapture]", "Unable to set preview size:" + r11 + "x" + r12);
        if (r9 == null) goto L26;
        r16.setPreviewSize(r9.width, r9.height);
        return;
    L26:
        return;
    L12:
        r11 = 1280;
        r12 = 720;
        goto L18
    L14:
        if (Math.abs(r2 - 0.5625f) <= Math.abs(r2 - 0.75f)) goto L16;
        r11 = 480;
        r12 = 640;
        goto L18
    L16:
        r12 = 1280;
        goto L18
    L17:
        r11 = r14;
        r12 = r15;
        goto L18
    }

    public static Camera.Size getBestAspectPreviewSize(int r6, int r7, int r8, Camera.Parameters r9) {
        return getBestAspectPreviewSize(r6, r7, r8, r9, 0.0d);
    }

    public static Camera.Size getBestAspectPreviewSize(int r18, int r19, int r20, Camera.Parameters r21, double r22) {
        double r3 = r20;
        double r5 = r19;
        double r7 = r3 / r5;
        if (r18 == 90) goto L5;
        if (r18 == 270) goto L5;
    L7:
        List<Camera.Size> r4 = r21.getSupportedPreviewSizes();
        Object r6 = null;
        if (r4 != null) goto L10;
        return null;
    L10:
        Collections.sort(r4, Collections.reverseOrder(new SizeComparator()));
        Iterator<Camera.Size> r8 = r4.iterator();
        double r9 = Double.MAX_VALUE;
        int r11 = Integer.MAX_VALUE;
        Camera.Size r12 = null;
    L12:
        if (r8.hasNext() == false) goto L49;
        Camera.Size r13 = r8.next();
        int r23 = r11;
        double r14 = ((double) r13.width) / ((double) r13.height);
        YMFLog.info(r6, "[CCapture]", "getSupportedPreviewSizes:" + r13.width + "x" + r13.height + ", ratio:" + r14);
        if (r18 != 90) goto L16;
    L19:
        int r10 = Math.abs(r13.width - r19);
        int r15 = r13.height - r20;
    L20:
        int r16 = r10 + Math.abs(r15);
        double r17 = r14 - r7;
        if (Math.abs(r17) < r9) goto L23;
    L33:
        r11 = r23;
    L35:
        if (Math.abs(Math.abs(r17) - r9) > r22) goto L48;
        if (r18 == 90) goto L41;
        if (r18 == 270) goto L41;
    L42:
        if (r18 == 0) goto L45;
        if (r18 != 180) goto L48;
    L45:
        if (r13.height < r19) goto L48;
    L46:
        if (r16 >= r11) goto L48;
        r9 = Math.abs(r17);
        r11 = r16;
        r12 = r13;
    L41:
        if (r13.width >= r19) goto L46;
    L48:
        r6 = null;
        goto L12
    L23:
        if (r18 == 90) goto L27;
        if (r18 == 270) goto L27;
    L28:
        if (r18 == 0) goto L31;
        if (r18 != 180) goto L33;
    L31:
        if (r13.height < r19) goto L33;
    L32:
        r9 = Math.abs(r17);
        r11 = r16;
        r12 = r13;
    L27:
        if (r13.width >= r19) goto L32;
    L16:
        if (r18 == 270) goto L19;
        r10 = Math.abs(r13.width - r20);
        r15 = r13.height - r19;
        goto L20
    L49:
        return r12;
    L5:
        if (r19 <= r20) goto L7;
        r7 = r5 / r3;
        goto L7
    }
}
