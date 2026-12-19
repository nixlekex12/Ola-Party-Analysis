package org.twebrtc;

import android.hardware.Camera;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class Camera1Enumerator implements CameraEnumerator {
    public static List<List<CameraEnumerationAndroid.CaptureFormat>> cachedSupportedFormats;
    public final boolean captureToTexture;

    public Camera1Enumerator() {
        this(true);
    }

    public Camera1Enumerator(boolean r1) {
        this.captureToTexture = r1;
    }

    public static List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> convertFramerates(List<int[]> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<int[]> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        int[] r1 = r6.next();
        r0.add(new CameraEnumerationAndroid.CaptureFormat.FramerateRange(r1[0], r1[1]));
        goto L4
    L6:
        return r0;
    }

    public static List<Size> convertSizes(List<Camera.Size> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<Camera.Size> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Camera.Size r1 = r5.next();
        r0.add(new Size(r1.width, r1.height));
        goto L4
    L6:
        return r0;
    }

    public static List<CameraEnumerationAndroid.CaptureFormat> enumerateFormats(int r11) {
        Logging.d("Camera1Enumerator", "Get supported formats for camera index " + r11 + ".");
        long r3 = SystemClock.elapsedRealtime();
        Camera r0 = null;
        Logging.d("Camera1Enumerator", "Opening camera with index " + r11);     // Catch: Throwable -> L18 RuntimeException -> L20
        r0 = Camera.open(r11);     // Catch: Throwable -> L18 RuntimeException -> L20
        Camera.Parameters r5 = r0.getParameters();     // Catch: Throwable -> L18 RuntimeException -> L20
        r0.release();
        ArrayList r1 = new ArrayList();
        List<int[]> r6 = r5.getSupportedPreviewFpsRange();     // Catch: Exception -> L14
        int r7 = 0;
        if (r6 == null) goto L8;
        int[] r8 = r6.get(r6.size() - 1);     // Catch: Exception -> L14
        r7 = r8[0];     // Catch: Exception -> L14
        int r9 = r8[1];     // Catch: Exception -> L14
    L9:
        Iterator<Camera.Size> r10 = r5.getSupportedPreviewSizes().iterator();     // Catch: Exception -> L14
    L10:
        if (r10.hasNext() == false) goto L16;
        Camera.Size r12 = r10.next();     // Catch: Exception -> L14
        r1.add(new CameraEnumerationAndroid.CaptureFormat(r12.width, r12.height, r7, r9));     // Catch: Exception -> L14
    L16:
        Logging.d("Camera1Enumerator", "Get supported formats for camera index " + r11 + " done. Time spent: " + (SystemClock.elapsedRealtime() - r3) + " ms.");
        return r1;
    L8:
        r9 = 0;
    L14:
        e = move-exception;
        Logging.e("Camera1Enumerator", "getSupportedFormats() failed on camera index " + r11, e);
        goto L16
    L18:
        th = move-exception;
        if (r0 == null) goto L27;
        r0.release();
    L27:
        throw th;
    L20:
        e = move-exception;
        Logging.e("Camera1Enumerator", "Open camera failed on camera index " + r11, e);     // Catch: Throwable -> L18
        ArrayList r13 = new ArrayList();     // Catch: Throwable -> L18
        if (r0 == null) goto L24;
        r0.release();
    L24:
        return r13;
    }

    public static int getCameraIndex(String r3) {
        Logging.d("Camera1Enumerator", "getCameraIndex: " + r3);
        int r0 = 0;
    L4:
        if (r0 >= Camera.getNumberOfCameras()) goto L10;
        if (r3.equals(getDeviceName(r0)) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L10:
        throw new IllegalArgumentException("No such camera: " + r3);
    }

    @Nullable
    public static Camera.CameraInfo getCameraInfo(int r3) {
        Camera.CameraInfo r0 = new Camera.CameraInfo();
        Camera.getCameraInfo(r3, r0);     // Catch: Exception -> L5
        return r0;
    L5:
        e = move-exception;
        Logging.e("Camera1Enumerator", "getCameraInfo failed on index " + r3, e);
        return null;
    }

    @Nullable
    public static String getDeviceName(int r4) {
        Camera.CameraInfo r0 = getCameraInfo(r4);
        if (r0 != null) goto L7;
        return null;
    L7:
        if (r0.facing != 1) goto L9;
        String r1 = "front";
    L11:
        return "Camera " + r4 + ", Facing " + r1 + ", Orientation " + r0.orientation;
    L9:
        r1 = "back";
        goto L11
    }

    public static synchronized List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(int r4) {
        monitor-enter(Camera1Enumerator.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (cachedSupportedFormats != null) goto L10;
        cachedSupportedFormats = new ArrayList();     // Catch: Throwable -> L13
        int r1 = 0;
    L8:
        if (r1 >= Camera.getNumberOfCameras()) goto L10;
        cachedSupportedFormats.add(enumerateFormats(r1));     // Catch: Throwable -> L13
        r1 = r1 + 1;     // Catch: Throwable -> L13
    L10:
        List<CameraEnumerationAndroid.CaptureFormat> r5 = cachedSupportedFormats.get(r4);     // Catch: Throwable -> L13
        monitor-exit(Camera1Enumerator.class);
        return r5;
    }

    @Override // org.twebrtc.CameraEnumerator
    public CameraVideoCapturer createCapturer(String r3, CameraVideoCapturer.CameraEventsHandler r4) {
        return new Camera1Capturer(r3, r4, this.captureToTexture);
    }

    @Override // org.twebrtc.CameraEnumerator
    public String[] getDeviceNames() {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= Camera.getNumberOfCameras()) goto L11;
        String r2 = getDeviceName(r1);
        if (r2 == null) goto L8;
        r0.add(r2);
        Logging.d("Camera1Enumerator", "Index: " + r1 + ". " + r2);
    L9:
        r1 = r1 + 1;
        goto L4
    L8:
        Logging.e("Camera1Enumerator", "Index: " + r1 + ". Failed to query camera name.");
        goto L9
    L11:
        return (String[]) r0.toArray(new String[r0.size()]);
    }

    @Override // org.twebrtc.CameraEnumerator
    public List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(String r1) {
        return getSupportedFormats(getCameraIndex(r1));
    }

    @Override // org.twebrtc.CameraEnumerator
    public boolean isBackFacing(String r1) {
        Camera.CameraInfo r2 = getCameraInfo(getCameraIndex(r1));
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.facing != 0) goto L7;
        return true;
    }

    @Override // org.twebrtc.CameraEnumerator
    public boolean isFrontFacing(String r2) {
        Camera.CameraInfo r3 = getCameraInfo(getCameraIndex(r2));
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (r3.facing != 1) goto L7;
        return true;
    }
}
