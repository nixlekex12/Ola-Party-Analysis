package com.yy.mediaframework;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import android.view.WindowManager;
import com.yy.mediaframework.utils.YMFLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class CameraUtils {
    public static ArrayList<Long> mCameraBufferHashCode;

    public static final enum CameraFacing extends Enum<CameraFacing> {
        private static final /* synthetic */ CameraFacing[] $VALUES = null;
        public static final CameraFacing FacingBack = null;
        public static final CameraFacing FacingFront = null;
        public static final CameraFacing NONE = null;

        static {
            CameraFacing r0 = new CameraFacing("FacingFront", 0);
            FacingFront = r0;
            CameraFacing r1 = new CameraFacing("FacingBack", 1);
            FacingBack = r1;
            CameraFacing r3 = new CameraFacing("NONE", 2);
            NONE = r3;
            $VALUES = new CameraFacing[]{r0, r1, r3};
        }

        private CameraFacing(String r1, int r2) {
            super(r1, r2);
        }

        public static CameraFacing valueOf(String r1) {
            return (CameraFacing) Enum.valueOf(CameraFacing.class, r1);
        }

        public static CameraFacing[] values() {
            return (CameraFacing[]) $VALUES.clone();
        }
    }

    public static class PreviewSize {
        public int height;
        public int width;

        public PreviewSize(int r1, int r2) {
            this.width = r1;
            this.height = r2;
        }

        public String toString() {
            return "" + this.width + "x" + this.height;
        }
    }

    static {
        mCameraBufferHashCode = new ArrayList();
    }

    public CameraUtils() {
    }

    public static int chooseFixedPreviewFps(Camera.Parameters r8, int r9) {
        Iterator<int[]> r0 = r8.getSupportedPreviewFpsRange().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        int[] r1 = r0.next();
        YMFLog.info(null, "[CCapture]", "getSupportedPreviewFpsRange entry:" + r1[0] + " - " + r1[1]);
        int r2 = r1[0];
        int r3 = r1[1];
        if (r2 != r3) goto L4;
        if (r2 != r9) goto L4;
        r8.setPreviewFpsRange(r2, r3);
        return r1[0];
    L10:
        int[] r4 = new int[2];
        r8.getPreviewFpsRange(r4);
        int r10 = r4[0];
        int r5 = r4[1];
        if (r10 == r5) goto L14;
        r10 = r5 / 2;
    L14:
        YMFLog.info(null, "[CCapture]", "Couldn't find match for " + r9 + ", using " + r10);
        return r10;
    }

    public static void choosePreviewSize(Camera.Parameters r11, int r12, int r13) {
        Camera.Size r0 = r11.getPreferredPreviewSizeForVideo();
        if (r0 == null) goto L5;
        YMFLog.info(null, "[CCapture]", "Camera preferred preview size for video is:" + r0.width + "x" + r0.height);
    L5:
        Iterator<Camera.Size> r4 = r11.getSupportedPreviewSizes().iterator();
        int r6 = Integer.MAX_VALUE;
        int r7 = Integer.MAX_VALUE;
    L7:
        if (r4.hasNext() == false) goto L15;
        Camera.Size r8 = r4.next();
        YMFLog.info(null, "[CCapture]", " supported size:" + r8.width + "x" + r8.height);
        int r9 = r8.width;
        if (r9 < r12) goto L7;
        int r10 = r8.height;
        if (r10 < r13) goto L7;
        if (r9 > r6) goto L7;
        if (r10 > r7) goto L7;
        r7 = r10;
        r6 = r9;
        goto L7
    L15:
        if (r6 == Integer.MAX_VALUE) goto L19;
        if (r7 == Integer.MAX_VALUE) goto L19;
        YMFLog.info(null, "[CCapture]", "prefer size:" + r12 + "x" + r13 + ", choose " + r6 + "x" + r7);
        r11.setPreviewSize(r6, r7);
        return;
    L19:
        if (r0 == null) goto L33;
        r11.setPreviewSize(r0.width, r0.height);
        return;
    }

    public static int clamp(int r0, int r1, int r2) {
        if (r0 <= r2) goto L4;
        return r2;
    L4:
        if (r0 >= r1) goto L6;
        return r1;
    L6:
        return r0;
    }

    public static int[] getMaxFrameRateRange(Camera.Parameters r4) {
        Iterator<int[]> r5 = r4.getSupportedPreviewFpsRange().iterator();
        int[] r0 = null;
    L4:
        if (r5.hasNext() == false) goto L15;
        int[] r1 = r5.next();
        if (r0 == null) goto L14;
        int r3 = r1[1];
        int r2 = r0[1];
        if (r3 > r2) goto L14;
        if (r3 != r2) goto L4;
        if (r1[0] >= r0[0]) goto L4;
    L14:
        r0 = r1;
        goto L4
    L15:
        return r0;
    }

    public static PreviewSize getSpecialCameraPreviewSizeWithModel(String r6, Camera.Size r7, CameraFacing r8) {
        if ("MI 4LTE".equalsIgnoreCase(r6) == false) goto L13;
        if (r7 != null) goto L6;
    L36:
        PreviewSize r9 = null;
    L37:
        if (r9 == null) goto L39;
        YMFLog.info(null, "[CCapture]", "getSpecialCameraPreviewSizeWithModel size:" + r9 + ", model:" + r6 + ", " + r8);
    L39:
        return r9;
    L6:
        if (r7.width == 1280) goto L36;
        if (r7.height == 720) goto L36;
        if (r8 != CameraFacing.FacingBack) goto L36;
        r9 = new PreviewSize(1280, 720);
        goto L37
    L13:
        if ("HM NOTE 1W".equalsIgnoreCase(r6) == false) goto L21;
        if (r7 == null) goto L36;
        if (r7.width == 1280) goto L36;
        if (r7.height == 720) goto L36;
        r9 = new PreviewSize(1280, 720);
        goto L37
    L21:
        if ("2013023".equalsIgnoreCase(r6) == false) goto L29;
        if (r7 == null) goto L36;
        if (r7.width != 960) goto L36;
        if (r7.height != 540) goto L36;
        r9 = new PreviewSize(1280, 720);
        goto L37
    L29:
        if ("vivo X5L".equalsIgnoreCase(r6) == false) goto L36;
        if (r7 == null) goto L36;
        if (r7.width != 960) goto L36;
        if (r7.height != 540) goto L36;
        r9 = new PreviewSize(1280, 720);
        goto L37
    }

    public static boolean isCameraAvailable(int r7) {
        int r0 = Camera.getNumberOfCameras();
        Camera.CameraInfo r1 = new Camera.CameraInfo();
        int r3 = 0;
    L4:
        if (r3 >= r0) goto L10;
        Camera.getCameraInfo(r3, r1);
        if (r7 == r1.facing) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        YMFLog.info(null, "[CCapture]", "isCameraAvailable true:" + r7);
        return true;
    L10:
        YMFLog.info(null, "[CCapture]", "isCameraAvailable false:" + r7);
        return false;
    }

    @TargetApi(14)
    public static boolean isFaceDetectionSupported(Camera.Parameters r0) {
        if (r0.getMaxNumDetectedFaces() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @TargetApi(14)
    public static boolean isFocusAreaSupported(Camera.Parameters r1) {
        if (r1.getMaxNumFocusAreas() > 0) goto L5;
    L7:
        return false;
    L5:
        if (isSupported("auto", r1.getSupportedFocusModes()) == false) goto L7;
        return true;
    }

    @TargetApi(14)
    public static boolean isMeteringAreaSupported(Camera.Parameters r0) {
        if (r0.getMaxNumMeteringAreas() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isSupported(String r1, List<String> r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.indexOf(r1) < 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean isTorchSupported(Camera.Parameters r2) {
        if (r2 == null) goto L12;
        List<String> r3 = r2.getSupportedFlashModes();
        if (r3 != null) goto L7;
        return false;
    L7:
        if (r3.contains("off") == true) goto L9;
        return false;
    L9:
        if (r3.contains("torch") == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public static Camera openCamera(CameraFacing r1) {
        return openCamera(r1, null);
    }

    public static Camera openCamera(CameraFacing r6, Camera.CameraInfo r7) {
        if (r7 != null) goto L28;
        r7 = new Camera.CameraInfo();
    L28:
        int r1 = Camera.getNumberOfCameras();     // Catch: Throwable -> L22
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L16;
        Camera.getCameraInfo(r2, r7);     // Catch: Throwable -> L22
        if (r6 != CameraFacing.FacingFront) goto L13;
        if (r7.facing != 1) goto L15;
    L11:
        Camera r8 = Camera.open(r2);     // Catch: Throwable -> L22
    L17:
        if (r8 != null) goto L35;
        return Camera.open();
    L20:
        th = move-exception;
        Camera r9 = r8;
        th = th;
    L24:
        YMFLog.error(null, "[CCapture]", "openCamera exception:" + th);
        return r9;
    L35:
        return r8;
    L15:
        r2 = r2 + 1;
        goto L6
    L13:
        if (r7.facing != 0) goto L15;
    L16:
        r8 = null;
    L22:
        th = th;
        r9 = null;
        goto L24
    }

    public static void prepareMatrix(Matrix r1, boolean r2, int r3, int r4, int r5) {
        if (r2 == false) goto L5;
        float r6 = -1.0f;
    L6:
        r1.setScale(r6, 1.0f);
        r1.postRotate(r3);
        float r7 = r4;
        float r8 = r5;
        r1.postScale(r7 / 2000.0f, r8 / 2000.0f);
        r1.postTranslate(r7 / 2.0f, r8 / 2.0f);
        return;
    L5:
        r6 = 1.0f;
        goto L6
    }

    public static boolean queryCameraBufferHashCode(long r2) {
        ArrayList<Long> r0 = mCameraBufferHashCode;
        monitor-enter(r0);
        boolean r3 = mCameraBufferHashCode.contains(Long.valueOf(r2));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static void rectFToRect(RectF r1, Rect r2) {
        r2.left = Math.round(r1.left);
        r2.top = Math.round(r1.top);
        r2.right = Math.round(r1.right);
        r2.bottom = Math.round(r1.bottom);
    }

    public static Camera.Size selectPreferredSize(Camera.Parameters r8, int r9, int r10) {
        List<Camera.Size> r0 = r8.getSupportedPreviewSizes();
        int r1 = r0.size();
        int r2 = 0;
    L3:
        Camera.Size r3 = null;
        if (r2 >= r1) goto L6;
        Camera.Size r4 = r0.get(r2);
        YMFLog.info(null, "[CCapture]", "camera preview size:" + r4.width + "x" + r4.height);
        r2 = r2 + 1;
        goto L3
    L6:
        Iterator<Camera.Size> r5 = r0.iterator();
    L8:
        if (r5.hasNext() == false) goto L14;
        Camera.Size r6 = r5.next();
        if (r6.width != r9) goto L8;
        if (r6.height != r10) goto L8;
        r3 = r6;
    L14:
        int r7 = Integer.MAX_VALUE;
        if (r3 != null) goto L26;
        Iterator<Camera.Size> r11 = r0.iterator();
        int r12 = Integer.MAX_VALUE;
    L18:
        if (r11.hasNext() == false) goto L26;
        Camera.Size r13 = r11.next();
        int r14 = r13.width;
        if (r14 < r9) goto L18;
        int r15 = r13.height;
        if (r15 < r10) goto L18;
        int r16 = ((r14 - r9) + r15) - r10;
        if (r16 >= r12) goto L18;
        r3 = r13;
        r12 = r16;
    L26:
        if (r3 != null) goto L33;
        Iterator<Camera.Size> r17 = r0.iterator();
    L29:
        if (r17.hasNext() == false) goto L33;
        Camera.Size r18 = r17.next();
        int r19 = Math.abs(r18.width - r9) + Math.abs(r18.height - r10);
        if (r19 >= r7) goto L29;
        r3 = r18;
        r7 = r19;
    L33:
        if (r3 == null) goto L35;
        r8.setPreviewSize(r3.width, r3.height);
    L35:
        return r3;
    }

    public static void setCameraBufferHashCode(long r4) {
        ArrayList<Long> r0 = mCameraBufferHashCode;
        monitor-enter(r0);
        if (r4 == 0) goto L13;
    L7:
        mCameraBufferHashCode.add(Long.valueOf(r4));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L13:
        mCameraBufferHashCode.clear();     // Catch: Throwable -> L10
        goto L7
    }

    public static void setCameraDisplayOrientation(int r4, Camera r5, Camera.CameraInfo r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r0 = 90;
        if (r6 == null) goto L11;
        int r1 = r6.facing;
        int r7 = r6.orientation;
        if (r1 != 1) goto L9;
        int r8 = 360 - ((r7 + r4) % 360);
    L10:
        r0 = r8 % 360;
    L12:
        YMFLog.info(null, "[CCapture]", "setCameraDisplayOrientation:" + r0 + " ,displayRotation:" + r4);
        r5.setDisplayOrientation(r0);
        CameraInterface.getInstance().setRotation(r0);
        return;
    L9:
        r8 = (r7 - r4) + 360;
        goto L10
    L11:
        YMFLog.error(null, "[CCapture]", "setCameraDisplayOrientation cameraInfo null");
        goto L12
    }

    public static void setCameraDisplayOrientation(Context r5, Camera r6, Camera.CameraInfo r7) {
        if (r5 == null) goto L18;
        if (r6 == null) goto L19;
        int r8 = ((WindowManager) r5.getSystemService("window")).getDefaultDisplay().getRotation();
        int r2 = 0;
        if (r8 != 0) goto L7;
    L16:
        YMFLog.info(null, "[CCapture]", "setCameraDisplayOrientation degrees:" + r2);
        setCameraDisplayOrientation(r2, r6, r7);
        return;
    L7:
        if (r8 != 1) goto L9;
        r2 = 90;
        goto L16
    L9:
        if (r8 != 2) goto L11;
        r2 = 180;
        goto L16
    L11:
        if (r8 == 3) goto L13;
        YMFLog.error(null, "[CCapture]", "invalid rotation:" + r8);
        goto L16
    L13:
        r2 = 270;
        goto L16
    L19:
        return;
    }

    public static int toAndroidCameraFacing(CameraFacing r1) {
        if (r1 != CameraFacing.FacingFront) goto L6;
        return 1;
    L6:
        return 0;
    }
}
