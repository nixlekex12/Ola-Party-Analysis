package org.twebrtc;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.SystemClock;
import android.util.Range;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class Camera2Enumerator implements CameraEnumerator {
    public static final Map<String, List<CameraEnumerationAndroid.CaptureFormat>> cachedSupportedFormats = null;

    @Nullable
    public final CameraManager cameraManager;
    public final Context context;

    static {
        cachedSupportedFormats = new HashMap();
    }

    public Camera2Enumerator(Context r2) {
        this.context = r2;
        this.cameraManager = (CameraManager) r2.getSystemService("camera");
    }

    public static List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> convertFramerates(Range<Integer>[] r6, int r7) {
        ArrayList r0 = new ArrayList();
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        Range<Integer> r3 = r6[r2];
        r0.add(new CameraEnumerationAndroid.CaptureFormat.FramerateRange(((Integer) r3.getLower()).intValue() * r7, ((Integer) r3.getUpper()).intValue() * r7));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    public static List<Size> convertSizes(android.util.Size[] r6) {
        if (r6 == null) goto L11;
        if (r6.length == 0) goto L11;
        ArrayList r0 = new ArrayList(r6.length);
        int r1 = r6.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L9;
        android.util.Size r3 = r6[r2];
        r0.add(new Size(r3.getWidth(), r3.getHeight()));
        r2 = r2 + 1;
        goto L7
    L9:
        return r0;
    L11:
        return Collections.emptyList();
    }

    @Nullable
    private CameraCharacteristics getCameraCharacteristics(String r3) {
        return this.cameraManager.getCameraCharacteristics(r3);
    L4:
        e = move-exception;
        Logging.e("Camera2Enumerator", "Camera access exception", e);
        return null;
    }

    public static int getFpsUnitFactor(Range<Integer>[] r2) {
        if (r2.length != 0) goto L6;
        return 1000;
    L6:
        if (((Integer) r2[0].getUpper()).intValue() < 1000) goto L10;
        return 1;
    L10:
        return 1000;
    }

    @Nullable
    public static List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(Context r1, String r2) {
        return getSupportedFormats((CameraManager) r1.getSystemService("camera"), r2);
    }

    @Nullable
    public static List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(CameraManager r14, String r15) {
        Map<String, List<CameraEnumerationAndroid.CaptureFormat>> r0 = cachedSupportedFormats;
        monitor-enter(r0);
    L41:
        th = move-exception;
        throw th;
    L5:
        if (r0.containsKey(r15) == false) goto L10;
        List<CameraEnumerationAndroid.CaptureFormat> r16 = r0.get(r15);     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        return r16;
    L10:
        Logging.d("Camera2Enumerator", "Get supported formats for camera index " + r15 + ".");     // Catch: Throwable -> L41
        long r1 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L41
        CameraCharacteristics r17 = r14.getCameraCharacteristics(r15);     // Catch: Exception -> L37 Throwable -> L41
        StreamConfigurationMap r3 = (StreamConfigurationMap) r17.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);     // Catch: Throwable -> L41
        Range[] r4 = (Range[]) r17.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);     // Catch: Throwable -> L41
        List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> r5 = convertFramerates(r4, getFpsUnitFactor(r4));     // Catch: Throwable -> L41
        List<Size> r18 = getSupportedSizes(r17);     // Catch: Throwable -> L41
        Iterator<CameraEnumerationAndroid.CaptureFormat.FramerateRange> r6 = r5.iterator();     // Catch: Throwable -> L41
        int r7 = 0;
    L14:
        if (r6.hasNext() == false) goto L16;
        r7 = Math.max(r7, r6.next().max);     // Catch: Throwable -> L41
        goto L14
    L16:
        ArrayList r8 = new ArrayList();     // Catch: Throwable -> L41
        Iterator<Size> r19 = r18.iterator();     // Catch: Throwable -> L41
    L18:
        if (r19.hasNext() == false) goto L32;
        Size r9 = r19.next();     // Catch: Throwable -> L41
        long r10 = r3.getOutputMinFrameDuration(SurfaceTexture.class, new android.util.Size(r9.width, r9.height));     // Catch: Exception -> L23 Throwable -> L41
    L25:
        if (r10 != 0) goto L28;
        int r11 = r7;
    L29:
        r8.add(new CameraEnumerationAndroid.CaptureFormat(r9.width, r9.height, 0, r11));     // Catch: Throwable -> L41
        Logging.d("Camera2Enumerator", "Format: " + r9.width + "x" + r9.height + "@" + r11);     // Catch: Throwable -> L41
        goto L18
    L28:
        r11 = ((int) Math.round(1.0E9d / r10)) * 1000;     // Catch: Throwable -> L41
    L23:
        r10 = 0;
        goto L25
    L32:
        cachedSupportedFormats.put(r15, r8);     // Catch: Throwable -> L41
        Logging.d("Camera2Enumerator", "Get supported formats for camera index " + r15 + " done. Time spent: " + (SystemClock.elapsedRealtime() - r1) + " ms.");     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        return r8;
    L37:
        e = move-exception;
        Logging.e("Camera2Enumerator", "getCameraCharacteristics()", e);     // Catch: Throwable -> L41
        return new ArrayList();
    }

    public static List<Size> getSupportedSizes(CameraCharacteristics r6) {
        StreamConfigurationMap r0 = (StreamConfigurationMap) r6.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        int r1 = ((Integer) r6.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue();
        List<Size> r2 = convertSizes(r0.getOutputSizes(SurfaceTexture.class));
        if (Build.VERSION.SDK_INT < 22) goto L5;
    L13:
        return r2;
    L5:
        if (r1 != 2) goto L13;
        Rect r7 = (Rect) r6.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        ArrayList r3 = new ArrayList();
        Iterator<Size> r4 = r2.iterator();
    L8:
        if (r4.hasNext() == false) goto L12;
        Size r5 = r4.next();
        if ((r7.width() * r5.height) != (r7.height() * r5.width)) goto L8;
        r3.add(r5);
        goto L8
    L12:
        return r3;
    }

    public static boolean isSupported(Context r6) {
        CameraManager r7 = (CameraManager) r6.getSystemService("camera");
        String[] r1 = r7.getCameraIdList();     // Catch: RuntimeException -> L12 Throwable -> L14
        int r2 = r1.length;     // Catch: RuntimeException -> L12 Throwable -> L14
        int r3 = 0;
    L4:
        if (r3 >= r2) goto L10;
        if (((Integer) r7.getCameraCharacteristics(r1[r3]).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return false;
    L10:
        return true;
    L14:
        e = move-exception;
        Logging.e("Camera2Enumerator", "Failed to check if camera2 is supported", e);
        return false;
    }

    @Override // org.twebrtc.CameraEnumerator
    public CameraVideoCapturer createCapturer(String r3, CameraVideoCapturer.CameraEventsHandler r4) {
        return new Camera2Capturer(this.context, r3, r4);
    }

    @Override // org.twebrtc.CameraEnumerator
    public String[] getDeviceNames() {
        return this.cameraManager.getCameraIdList();
    L4:
        e = move-exception;
        Logging.e("Camera2Enumerator", "Camera access exception", e);
        return new String[0];
    }

    @Override // org.twebrtc.CameraEnumerator
    @Nullable
    public List<CameraEnumerationAndroid.CaptureFormat> getSupportedFormats(String r2) {
        return getSupportedFormats(this.context, r2);
    }

    @Override // org.twebrtc.CameraEnumerator
    public boolean isBackFacing(String r3) {
        CameraCharacteristics r4 = getCameraCharacteristics(r3);
        if (r4 != null) goto L5;
    L7:
        return false;
    L5:
        if (((Integer) r4.get(CameraCharacteristics.LENS_FACING)).intValue() != 1) goto L7;
        return true;
    }

    @Override // org.twebrtc.CameraEnumerator
    public boolean isFrontFacing(String r2) {
        CameraCharacteristics r3 = getCameraCharacteristics(r2);
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (((Integer) r3.get(CameraCharacteristics.LENS_FACING)).intValue() != 0) goto L7;
        return true;
    }
}
