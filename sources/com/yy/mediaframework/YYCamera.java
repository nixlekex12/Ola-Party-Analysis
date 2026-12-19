package com.yy.mediaframework;

import android.hardware.Camera;
import android.view.MotionEvent;
import com.yy.mediaframework.utils.YMFLog;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes8.dex */
public class YYCamera {
    private static final byte[] SYNC_FLAG = null;
    private static volatile YYCamera mInstance;
    private CameraInterface mCameraInterface;
    private int mCameraState;

    static {
        SYNC_FLAG = new byte[1];
    }

    private YYCamera() {
        this.mCameraInterface = CameraInterface.getInstance();
    }

    static /* synthetic */ int access$002(YYCamera r0, int r1) {
        r0.mCameraState = r1;
        return r1;
    }

    static /* synthetic */ CameraInterface access$100(YYCamera r0) {
        return r0.mCameraInterface;
    }

    public static YYCamera getInstance() {
        if (mInstance != null) goto L15;
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new YYCamera();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    public void changePreviewParameter(final int r13, final int r14, final int r15, final CameraUtils.CameraFacing r16, final int r17, final CameraInterface.CameraResolutionMode r18) {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass3(this, r13, r14, r15, r16, r17, r18, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "changePreviewParameter exception:" + e.toString());
    }

    public void changePreviewParameter(final int r12, final int r13, final int r14, final CameraUtils.CameraFacing r15, final CameraInterface.CameraResolutionMode r16) {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass4(this, r12, r13, r14, r15, r16, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "changePreviewParameter exception:" + e.toString());
    }

    public void closeDualCamera() {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass16(this, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "closeDualCamera exception:" + e.toString());
    }

    public CameraUtils.CameraFacing getCameraFacing() {
        final CameraUtils.CameraFacing[] r1 = new CameraUtils.CameraFacing[1];
        final CountDownLatch r2 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass17(this, r1, r2));
        r2.await();     // Catch: InterruptedException -> L5
    L8:
        return r1[0];
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "getCameraFacing exception:" + e.toString());
        goto L8
    }

    public int getCameraOrientation() {
        int r0 = this.mCameraInterface.getDisplayRotation();
        if (r0 != 0) goto L5;
        return 0;
    L5:
        if (r0 != 90) goto L7;
        return 1;
    L7:
        if (r0 != 180) goto L9;
        return 2;
    L9:
        if (r0 != 270) goto L19;
        return 3;
    L19:
        return r0;
    }

    public float getMaxZoom() {
        final float[] r1 = new float[1];
        final CountDownLatch r2 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass12(this, r1, r2));
        r2.await();     // Catch: InterruptedException -> L5
    L8:
        return r1[0];
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "getMaxZoom exception:" + e.toString());
        goto L8
    }

    public Camera.Size getPreviewSize() {
        final Camera.Size[] r1 = new Camera.Size[1];
        final CountDownLatch r2 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass8(this, r1, r2));
        r2.await();     // Catch: InterruptedException -> L5
    L8:
        return r1[0];
    L5:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "getPreviewSize exception:" + e.toString());
        goto L8
    }

    public void handleFocusMetering(final MotionEvent r4) {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass10(this, r4, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "handleFocusMetering exception:" + e.toString());
    }

    public boolean isCameraAutoFocusFaceModeSupported() {
        return this.mCameraInterface.isCameraAutoFocusFaceModeSupported();
    L4:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public boolean isCameraFront() {
        final boolean[] r1 = new boolean[1];
        final CountDownLatch r2 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass11(this, r1, r2));
        r2.await();     // Catch: InterruptedException -> L5
    L8:
        return r1[0];
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "isCameraFront exception:" + e.toString());
        goto L8
    }

    public boolean isCameraManualExposurePositionSupported() {
        return this.mCameraInterface.isCameraManualExposurePositionSupported();
    L4:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public boolean isCameraManualFocusPositionSupported() {
        return this.mCameraInterface.isCameraManualFocusPositionSupported();
    L4:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public boolean isCameraOpen() {
        boolean r0 = this.mCameraInterface.isCameraOpened();
        YMFLog.info(this, "[CCapture]", "isCameraOpen:" + r0);
        return r0;
    }

    public boolean isTorchSupported() {
        return this.mCameraInterface.isTorchSupported();
    L4:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public boolean isZoomSupport() {
        final boolean[] r1 = new boolean[1];
        final CountDownLatch r2 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass13(this, r1, r2));
        r2.await();     // Catch: InterruptedException -> L5
    L8:
        return r1[0];
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "isZoomSupport exception:" + e.toString());
        goto L8
    }

    public void releaseCamera() {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass15(this, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "releaseCamera exception:" + e.toString());
    }

    public void resumeCameraAutoFocusFace(boolean r2) {
        this.mCameraInterface.resumeCameraAutoFocusFace(r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public void resumeZoomValue(float r2) {
        this.mCameraInterface.changeCurZoomValue(r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public int setCameraAutoFocusFaceModeEnabled(boolean r2) {
        return this.mCameraInterface.setCameraAutoFocusFaceModeEnabled(r2);
    L4:
        e = move-exception;
        e.printStackTrace();
        return -1;
    }

    public int setCameraExposurePosition(float r2, float r3) {
        return this.mCameraInterface.setCameraExposurePosition(r2, r3);
    L4:
        e = move-exception;
        e.printStackTrace();
        return -1;
    }

    public void setCameraFlashMode(final boolean r4) {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass9(this, r4, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "setCameraFlashMode exception:" + e.toString());
    }

    public int setCameraFocusPosition(float r2, float r3) {
        return this.mCameraInterface.setCameraFocusPosition(r2, r3);
    L4:
        e = move-exception;
        e.printStackTrace();
        return -1;
    }

    public boolean setCameraTorchOn(boolean r2) {
        return this.mCameraInterface.setCameraFlashMode(r2);
    L4:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public void setPreviewCallbackWithBuffer(final Camera.PreviewCallback r4) {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass5(this, r4, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "setPreviewCallbackWithBuffer exception:" + e.toString());
    }

    public float setZoom(final float r5) {
        final float[] r1 = new float[1];
        final CountDownLatch r2 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass14(this, r1, r5, r2));
        r2.await();     // Catch: InterruptedException -> L5
    L8:
        return r1[0];
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "setZoom exception:" + e.toString());
        goto L8
    }

    public int startDualCameraLive(final int r11, final int r12, final int r13, final PictureInPictureDisplayInfo r14) {
        final CountDownLatch r7 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass2(this, r11, r12, r13, r14, r7));
        r7.await();     // Catch: InterruptedException -> L5
        return 0;
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "startDualCameraLive exception:" + e.toString());
        return 0;
    }

    public int startPreview(final int r14, final int r15, final int r16, final CameraUtils.CameraFacing r17, final int r18, final CameraInterface.CameraResolutionMode r19) {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass1(this, r18, r14, r15, r16, r17, r19, r0));
        r0.await();     // Catch: InterruptedException -> L5
    L8:
        return this.mCameraState;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "startpreview barrier.await exception:" + e.toString());
        goto L8
    }

    public void stopPreview() {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass6(this, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "stopPreview exception:" + e.toString());
    }

    public void switchCamera() {
        final CountDownLatch r0 = new CountDownLatch(1);
        CameraInterface.getInstance().post(new AnonymousClass7(this, r0));
        r0.await();     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "switchCamera exception:" + e.toString());
    }
}
