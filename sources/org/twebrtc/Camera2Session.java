package org.twebrtc;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Range;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.huawei.hms.android.HwBuildEx;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class Camera2Session implements CameraSession {
    public static final Histogram camera2ResolutionHistogram = null;
    public static final Histogram camera2StartTimeMsHistogram = null;
    public static final Histogram camera2StopTimeMsHistogram = null;
    public final Context applicationContext;
    public final CameraSession.CreateSessionCallback callback;
    public CameraCharacteristics cameraCharacteristics;

    @Nullable
    public CameraDevice cameraDevice;
    public final String cameraId;
    public final CameraManager cameraManager;
    public int cameraOrientation;
    public final Handler cameraThreadHandler;
    public CameraEnumerationAndroid.CaptureFormat captureFormat;

    @Nullable
    public CameraCaptureSession captureSession;
    public final long constructionTimeNs;
    public final CameraSession.Events events;
    public boolean firstFrameReported;
    public int fpsUnitFactor;
    public final int framerate;
    public final int height;
    public boolean isCameraFrontFacing;
    public SessionState state;

    @Nullable
    public Surface surface;
    public final SurfaceTextureHelper surfaceTextureHelper;
    public final int width;

    /* JADX INFO: renamed from: org.twebrtc.Camera2Session$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class CameraCaptureCallback extends CameraCaptureSession.CaptureCallback {
        public CameraCaptureCallback() {
        }

        public /* synthetic */ CameraCaptureCallback(AnonymousClass1 r1) {
            this();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession r1, CaptureRequest r2, CaptureFailure r3) {
            Logging.d("Camera2Session", "Capture failed: " + r3);
        }
    }

    public class CameraStateCallback extends CameraDevice.StateCallback {
        public final /* synthetic */ Camera2Session this$0;

        public CameraStateCallback(Camera2Session r1) {
            this.this$0 = r1;
        }

        public /* synthetic */ CameraStateCallback(Camera2Session r1, AnonymousClass1 r2) {
            this(r1);
        }

        private String getErrorDescription(int r3) {
            if (r3 != 1) goto L5;
            return "Camera device is in use already.";
        L5:
            if (r3 != 2) goto L7;
            return "Camera device could not be opened because there are too many other open camera devices.";
        L7:
            if (r3 != 3) goto L9;
            return "Camera device could not be opened due to a device policy.";
        L9:
            if (r3 != 4) goto L11;
            return "Camera device has encountered a fatal error.";
        L11:
            if (r3 != 5) goto L13;
            return "Camera service has encountered a fatal error.";
        L13:
            return "Unknown camera error: " + r3;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice r2) {
            Camera2Session.access$000(this.this$0);
            Logging.d("Camera2Session", "Camera device closed.");
            Camera2Session.access$500(this.this$0).onCameraClosed(this.this$0);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice r3) {
            Camera2Session.access$000(this.this$0);
            if (Camera2Session.access$100(this.this$0) == null) goto L5;
        L7:
            boolean r4 = false;
        L8:
            Camera2Session.access$202(this.this$0, SessionState.STOPPED);
            Camera2Session.access$300(this.this$0);
            if (r4 == false) goto L11;
            Camera2Session.access$400(this.this$0).onFailure(CameraSession.FailureType.DISCONNECTED, "Camera disconnected / evicted.");
            return;
        L11:
            Camera2Session.access$500(this.this$0).onCameraDisconnected(this.this$0);
            return;
        L5:
            if (Camera2Session.access$200(this.this$0) == SessionState.STOPPED) goto L7;
            r4 = true;
            goto L8
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice r1, int r2) {
            Camera2Session.access$000(this.this$0);
            Camera2Session.access$600(this.this$0, getErrorDescription(r2));
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice r5) {
            Camera2Session.access$000(this.this$0);
            Logging.d("Camera2Session", "Camera opened.");
            Camera2Session.access$702(this.this$0, r5);
            Camera2Session.access$900(this.this$0).setTextureSize(Camera2Session.access$800(this.this$0).width, Camera2Session.access$800(this.this$0).height);
            Camera2Session r0 = this.this$0;
            Camera2Session.access$1002(r0, new Surface(Camera2Session.access$900(r0).getSurfaceTexture()));
            r5.createCaptureSession(Arrays.asList(new Surface[]{Camera2Session.access$1000(this.this$0)}), new CaptureSessionCallback(this.this$0, null), Camera2Session.access$1200(this.this$0));     // Catch: CameraAccessException -> L5
            return;
        L5:
            e = move-exception;
            Camera2Session.access$600(this.this$0, "Failed to create capture session. " + e);
        }
    }

    public class CaptureSessionCallback extends CameraCaptureSession.StateCallback {
        public final /* synthetic */ Camera2Session this$0;

        public CaptureSessionCallback(Camera2Session r1) {
            this.this$0 = r1;
        }

        public /* synthetic */ CaptureSessionCallback(Camera2Session r1, AnonymousClass1 r2) {
            this(r1);
        }

        public static /* synthetic */ void a(CaptureSessionCallback r0, VideoFrame r1) {
            r0.a(r1);
        }

        private /* synthetic */ void a(VideoFrame r6) {
            Camera2Session.access$000(this.this$0);
            if (Camera2Session.access$200(this.this$0) == SessionState.RUNNING) goto L7;
            Logging.d("Camera2Session", "Texture frame captured but camera is no longer running.");
            return;
        L7:
            if (Camera2Session.access$1600(this.this$0) == true) goto L9;
            Camera2Session.access$1602(this.this$0, true);
            int r1 = (int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - Camera2Session.access$1700(this.this$0));
            Camera2Session.access$1800().addSample(r1);
        L9:
            VideoFrame r0 = new VideoFrame(e.a((TextureBufferImpl) r6.getBuffer(), Camera2Session.access$1900(this.this$0), -Camera2Session.access$2000(this.this$0)), Camera2Session.access$2100(this.this$0), r6.getTimestampNs());
            Camera2Session.access$500(this.this$0).onFrameCaptured(this.this$0, r0);
            r0.release();
        }

        private void chooseFocusMode(CaptureRequest.Builder r7) {
            int[] r0 = (int[]) Camera2Session.access$1500(this.this$0).get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
            int r1 = r0.length;
            int r2 = 0;
        L4:
            if (r2 >= r1) goto L11;
            if (r0[r2] == 3) goto L7;
            r2 = r2 + 1;
            goto L4
        L7:
            r7.set(CaptureRequest.CONTROL_AF_MODE, 3);
            String r8 = "Using continuous video auto-focus.";
        L8:
            Logging.d("Camera2Session", r8);
            return;
        L11:
            r8 = "Auto-focus is not available.";
            goto L8
        }

        private void chooseStabilizationMode(CaptureRequest.Builder r10) {
            int[] r0 = (int[]) Camera2Session.access$1500(this.this$0).get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
            int r2 = 0;
            if (r0 == null) goto L12;
            int r6 = r0.length;
            int r7 = 0;
        L5:
            if (r7 >= r6) goto L12;
            if (r0[r7] == 1) goto L8;
            r7 = r7 + 1;
            goto L5
        L8:
            r10.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
            r10.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
            String r11 = "Using optical stabilization.";
        L9:
            Logging.d("Camera2Session", r11);
            return;
        L12:
            int[] r1 = (int[]) Camera2Session.access$1500(this.this$0).get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
            if (r1 == null) goto L20;
            int r8 = r1.length;
        L15:
            if (r2 >= r8) goto L20;
            if (r1[r2] == 1) goto L18;
            r2 = r2 + 1;
            goto L15
        L18:
            r10.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
            r10.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
            r11 = "Using video stabilization.";
        L20:
            r11 = "Stabilization not available.";
            goto L9
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession r2) {
            Camera2Session.access$000(this.this$0);
            r2.close();
            Camera2Session.access$600(this.this$0, "Failed to configure capture session.");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession r8) {
            Camera2Session.access$000(this.this$0);
            Logging.d("Camera2Session", "Camera capture session configured.");
            Camera2Session.access$102(this.this$0, r8);
            CaptureRequest.Builder r1 = Camera2Session.access$700(this.this$0).createCaptureRequest(3);     // Catch: CameraAccessException -> L6
            r1.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, new Range(Integer.valueOf(Camera2Session.access$800(this.this$0).framerate.min / Camera2Session.access$1300(this.this$0)), Integer.valueOf(Camera2Session.access$800(this.this$0).framerate.max / Camera2Session.access$1300(this.this$0))));     // Catch: CameraAccessException -> L6
            r1.set(CaptureRequest.CONTROL_AE_MODE, 1);     // Catch: CameraAccessException -> L6
            r1.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);     // Catch: CameraAccessException -> L6
            chooseStabilizationMode(r1);     // Catch: CameraAccessException -> L6
            chooseFocusMode(r1);     // Catch: CameraAccessException -> L6
            r1.addTarget(Camera2Session.access$1000(this.this$0));     // Catch: CameraAccessException -> L6
            r8.setRepeatingRequest(r1.build(), new CameraCaptureCallback(null), Camera2Session.access$1200(this.this$0));     // Catch: CameraAccessException -> L6
            Camera2Session.access$900(this.this$0).startListening(new d(this));
            Logging.d("Camera2Session", "Camera device successfully started.");
            Camera2Session.access$400(this.this$0).onDone(this.this$0);
            return;
        L6:
            e = move-exception;
            Camera2Session.access$600(this.this$0, "Failed to start capture request. " + e);
        }
    }

    public static final enum SessionState extends Enum<SessionState> {
        public static final /* synthetic */ SessionState[] $VALUES = null;
        public static final SessionState RUNNING = null;
        public static final SessionState STOPPED = null;

        static {
            SessionState r0 = new SessionState("RUNNING", 0);
            RUNNING = r0;
            SessionState r1 = new SessionState("STOPPED", 1);
            STOPPED = r1;
            $VALUES = new SessionState[]{r0, r1};
        }

        public SessionState(String r1, int r2) {
            super(r1, r2);
        }

        public static SessionState valueOf(String r1) {
            return (SessionState) Enum.valueOf(SessionState.class, r1);
        }

        public static SessionState[] values() {
            return (SessionState[]) $VALUES.clone();
        }
    }

    static {
        camera2StartTimeMsHistogram = Histogram.createCounts("WebRTC.Android.Camera2.StartTimeMs", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 50);
        camera2StopTimeMsHistogram = Histogram.createCounts("WebRTC.Android.Camera2.StopTimeMs", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 50);
        camera2ResolutionHistogram = Histogram.createEnumeration("WebRTC.Android.Camera2.Resolution", CameraEnumerationAndroid.COMMON_RESOLUTIONS.size());
    }

    public Camera2Session(CameraSession.CreateSessionCallback r3, CameraSession.Events r4, Context r5, CameraManager r6, SurfaceTextureHelper r7, String r8, int r9, int r10, int r11) {
        this.state = SessionState.RUNNING;
        Logging.d("Camera2Session", "Create new camera2 session on camera " + r8);
        this.constructionTimeNs = System.nanoTime();
        this.cameraThreadHandler = new Handler();
        this.callback = r3;
        this.events = r4;
        this.applicationContext = r5;
        this.cameraManager = r6;
        this.surfaceTextureHelper = r7;
        this.cameraId = r8;
        this.width = r9;
        this.height = r10;
        this.framerate = r11;
        start();
    }

    public static /* synthetic */ void access$000(Camera2Session r0) {
        r0.checkIsOnCameraThread();
    }

    public static /* synthetic */ CameraCaptureSession access$100(Camera2Session r0) {
        return r0.captureSession;
    }

    public static /* synthetic */ Surface access$1000(Camera2Session r0) {
        return r0.surface;
    }

    public static /* synthetic */ Surface access$1002(Camera2Session r0, Surface r1) {
        r0.surface = r1;
        return r1;
    }

    public static /* synthetic */ CameraCaptureSession access$102(Camera2Session r0, CameraCaptureSession r1) {
        r0.captureSession = r1;
        return r1;
    }

    public static /* synthetic */ Handler access$1200(Camera2Session r0) {
        return r0.cameraThreadHandler;
    }

    public static /* synthetic */ int access$1300(Camera2Session r0) {
        return r0.fpsUnitFactor;
    }

    public static /* synthetic */ CameraCharacteristics access$1500(Camera2Session r0) {
        return r0.cameraCharacteristics;
    }

    public static /* synthetic */ boolean access$1600(Camera2Session r0) {
        return r0.firstFrameReported;
    }

    public static /* synthetic */ boolean access$1602(Camera2Session r0, boolean r1) {
        r0.firstFrameReported = r1;
        return r1;
    }

    public static /* synthetic */ long access$1700(Camera2Session r2) {
        return r2.constructionTimeNs;
    }

    public static /* synthetic */ Histogram access$1800() {
        return camera2StartTimeMsHistogram;
    }

    public static /* synthetic */ boolean access$1900(Camera2Session r0) {
        return r0.isCameraFrontFacing;
    }

    public static /* synthetic */ SessionState access$200(Camera2Session r0) {
        return r0.state;
    }

    public static /* synthetic */ int access$2000(Camera2Session r0) {
        return r0.cameraOrientation;
    }

    public static /* synthetic */ SessionState access$202(Camera2Session r0, SessionState r1) {
        r0.state = r1;
        return r1;
    }

    public static /* synthetic */ int access$2100(Camera2Session r0) {
        return r0.getFrameOrientation();
    }

    public static /* synthetic */ void access$300(Camera2Session r0) {
        r0.stopInternal();
    }

    public static /* synthetic */ CameraSession.CreateSessionCallback access$400(Camera2Session r0) {
        return r0.callback;
    }

    public static /* synthetic */ CameraSession.Events access$500(Camera2Session r0) {
        return r0.events;
    }

    public static /* synthetic */ void access$600(Camera2Session r0, String r1) {
        r0.reportError(r1);
    }

    public static /* synthetic */ CameraDevice access$700(Camera2Session r0) {
        return r0.cameraDevice;
    }

    public static /* synthetic */ CameraDevice access$702(Camera2Session r0, CameraDevice r1) {
        r0.cameraDevice = r1;
        return r1;
    }

    public static /* synthetic */ CameraEnumerationAndroid.CaptureFormat access$800(Camera2Session r0) {
        return r0.captureFormat;
    }

    public static /* synthetic */ SurfaceTextureHelper access$900(Camera2Session r0) {
        return r0.surfaceTextureHelper;
    }

    private void checkIsOnCameraThread() {
        if (Thread.currentThread() != this.cameraThreadHandler.getLooper().getThread()) goto L6;
        return;
    L6:
        throw new IllegalStateException("Wrong thread");
    }

    public static void create(CameraSession.CreateSessionCallback r10, CameraSession.Events r11, Context r12, CameraManager r13, SurfaceTextureHelper r14, String r15, int r16, int r17, int r18) {
        new Camera2Session(r10, r11, r12, r13, r14, r15, r16, r17, r18);
    }

    private void findCaptureFormat() {
        checkIsOnCameraThread();
        Range[] r0 = (Range[]) this.cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        int r1 = Camera2Enumerator.getFpsUnitFactor(r0);
        this.fpsUnitFactor = r1;
        List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> r2 = Camera2Enumerator.convertFramerates(r0, r1);
        List<Size> r3 = Camera2Enumerator.getSupportedSizes(this.cameraCharacteristics);
        Logging.d("Camera2Session", "Available preview sizes: " + r3);
        Logging.d("Camera2Session", "Available fps ranges: " + r2);
        if (r2.isEmpty() == false) goto L5;
    L9:
        reportError("No supported capture formats.");
        return;
    L5:
        if (r3.isEmpty() == true) goto L9;
        CameraEnumerationAndroid.CaptureFormat.FramerateRange r4 = CameraEnumerationAndroid.getClosestSupportedFramerateRange(r2, this.framerate);
        Size r5 = CameraEnumerationAndroid.getClosestSupportedSize(r3, this.width, this.height);
        CameraEnumerationAndroid.reportCameraResolution(camera2ResolutionHistogram, r5);
        this.captureFormat = new CameraEnumerationAndroid.CaptureFormat(r5.width, r5.height, r4);
        StringBuilder r6 = com.android.tools.r8.a.a("Using capture format: ");
        r6.append(this.captureFormat);
        Logging.d("Camera2Session", r6.toString());
    }

    private int getFrameOrientation() {
        int r0 = e.b(this.applicationContext);
        if (this.isCameraFrontFacing == true) goto L6;
        r0 = 360 - r0;
    L6:
        return (this.cameraOrientation + r0) % 360;
    }

    private void openCamera() {
        checkIsOnCameraThread();
        StringBuilder r0 = com.android.tools.r8.a.a("Opening camera ");
        r0.append(this.cameraId);
        Logging.d("Camera2Session", r0.toString());
        this.events.onCameraOpening();
        this.cameraManager.openCamera(this.cameraId, new CameraStateCallback(this, null), this.cameraThreadHandler);     // Catch: Throwable -> L5 IllegalArgumentException -> L7 CameraAccessException -> L9
        return;
    L5:
        e = move-exception;
        reportError("Failed to open camera: " + e);
    }

    private void reportError(String r3) {
        checkIsOnCameraThread();
        Logging.e("Camera2Session", "Error: " + r3);
        if (this.captureSession == null) goto L5;
    L7:
        boolean r0 = false;
    L8:
        this.state = SessionState.STOPPED;
        stopInternal();
        if (r0 == false) goto L11;
        this.callback.onFailure(CameraSession.FailureType.ERROR, r3);
        return;
    L11:
        this.events.onCameraError(this, r3);
        return;
    L5:
        if (this.state == SessionState.STOPPED) goto L7;
        r0 = true;
        goto L8
    }

    private void start() {
        checkIsOnCameraThread();
        Logging.d("Camera2Session", "start");
        CameraCharacteristics r0 = this.cameraManager.getCameraCharacteristics(this.cameraId);     // Catch: Throwable -> L13 CameraAccessException -> L15
        this.cameraCharacteristics = r0;     // Catch: Throwable -> L13 CameraAccessException -> L15
        this.cameraOrientation = ((Integer) r0.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        if (((Integer) this.cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() != 0) goto L7;
        boolean r1 = true;
    L8:
        this.isCameraFrontFacing = r1;
        findCaptureFormat();
        if (this.captureFormat != null) goto L11;
        return;
    L11:
        openCamera();
        return;
    L7:
        r1 = false;
    L13:
        e = move-exception;
        StringBuilder r2 = com.android.tools.r8.a.a("getCameraCharacteristics(): ");
        r2.append(e.getMessage());
        reportError(r2.toString());
    }

    private void stopInternal() {
        Logging.d("Camera2Session", "Stop internal");
        checkIsOnCameraThread();
        this.surfaceTextureHelper.stopListening();
        CameraCaptureSession r1 = this.captureSession;
        if (r1 == null) goto L5;
        r1.close();
        this.captureSession = null;
    L5:
        Surface r2 = this.surface;
        if (r2 == null) goto L8;
        r2.release();
        this.surface = null;
    L8:
        CameraDevice r3 = this.cameraDevice;
        if (r3 == null) goto L11;
        r3.close();
        this.cameraDevice = null;
    L11:
        Logging.d("Camera2Session", "Stop done");
    }

    @Override // org.twebrtc.CameraSession
    public void stop() {
        StringBuilder r0 = com.android.tools.r8.a.a("Stop camera2 session on camera ");
        r0.append(this.cameraId);
        Logging.d("Camera2Session", r0.toString());
        checkIsOnCameraThread();
        SessionState r1 = this.state;
        SessionState r2 = SessionState.STOPPED;
        if (r1 == r2) goto L6;
        long r3 = System.nanoTime();
        this.state = r2;
        stopInternal();
        int r4 = (int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - r3);
        camera2StopTimeMsHistogram.addSample(r4);
        return;
    }
}
