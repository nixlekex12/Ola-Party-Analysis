package org.twebrtc;

import android.content.Context;
import android.hardware.Camera;
import android.os.Handler;
import android.os.SystemClock;
import com.huawei.hms.android.HwBuildEx;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class Camera1Session implements CameraSession {
    public static final Histogram camera1ResolutionHistogram = null;
    public static final Histogram camera1StartTimeMsHistogram = null;
    public static final Histogram camera1StopTimeMsHistogram = null;
    public final Context applicationContext;
    public final Camera camera;
    public final int cameraId;
    public final Handler cameraThreadHandler;
    public final CameraEnumerationAndroid.CaptureFormat captureFormat;
    public final boolean captureToTexture;
    public final long constructionTimeNs;
    public final CameraSession.Events events;
    public boolean firstFrameReported;
    public final Camera.CameraInfo info;
    public SessionState state;
    public final SurfaceTextureHelper surfaceTextureHelper;

    /* JADX INFO: renamed from: org.twebrtc.Camera1Session$2, reason: invalid class name */
    public class AnonymousClass2 implements Camera.PreviewCallback {
        public final /* synthetic */ Camera1Session this$0;

        public AnonymousClass2(Camera1Session r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void a(AnonymousClass2 r0, byte[] r1) {
            r0.b(r1);
        }

        private /* synthetic */ void a(byte[] r3) {
            if (Camera1Session.access$400(this.this$0) != SessionState.RUNNING) goto L6;
            Camera1Session.access$300(this.this$0).addCallbackBuffer(r3);
            return;
        }

        public static /* synthetic */ void b(AnonymousClass2 r0, byte[] r1) {
            r0.a(r1);
        }

        private /* synthetic */ void b(final byte[] r3) {
            Camera1Session.access$1000(this.this$0).post(new c(this, r3));
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(final byte[] r7, Camera r8) {
            Camera1Session.access$200(this.this$0);
            if (r8 == Camera1Session.access$300(this.this$0)) goto L7;
            Logging.e("Camera1Session", "Callback from a different camera. This should never happen.");
            return;
        L7:
            if (Camera1Session.access$400(this.this$0) == SessionState.RUNNING) goto L10;
            Logging.d("Camera1Session", "Bytebuffer frame captured but camera is no longer running.");
            return;
        L10:
            long r0 = TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
            if (Camera1Session.access$500(this.this$0) == true) goto L13;
            int r9 = (int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - Camera1Session.access$600(this.this$0));
            Camera1Session.access$700().addSample(r9);
            Camera1Session.access$502(this.this$0, true);
        L13:
            VideoFrame r10 = new VideoFrame(new NV21Buffer(r7, Camera1Session.access$800(this.this$0).width, Camera1Session.access$800(this.this$0).height, new b(this, r7)), Camera1Session.access$900(this.this$0), r0);
            Camera1Session.access$100(this.this$0).onFrameCaptured(this.this$0, r10);
            r10.release();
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
        camera1StartTimeMsHistogram = Histogram.createCounts("WebRTC.Android.Camera1.StartTimeMs", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 50);
        camera1StopTimeMsHistogram = Histogram.createCounts("WebRTC.Android.Camera1.StopTimeMs", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 50);
        camera1ResolutionHistogram = Histogram.createEnumeration("WebRTC.Android.Camera1.Resolution", CameraEnumerationAndroid.COMMON_RESOLUTIONS.size());
    }

    public Camera1Session(CameraSession.Events r3, boolean r4, Context r5, SurfaceTextureHelper r6, int r7, Camera r8, Camera.CameraInfo r9, CameraEnumerationAndroid.CaptureFormat r10, long r11) {
        Logging.d("Camera1Session", "Create new camera1 session on camera " + r7);
        this.cameraThreadHandler = new Handler();
        this.events = r3;
        this.captureToTexture = r4;
        this.applicationContext = r5;
        this.surfaceTextureHelper = r6;
        this.cameraId = r7;
        this.camera = r8;
        this.info = r9;
        this.captureFormat = r10;
        this.constructionTimeNs = r11;
        r6.setTextureSize(r10.width, r10.height);
        startCapturing();
    }

    public static /* synthetic */ void a(Camera1Session r0, VideoFrame r1) {
        r0.a(r1);
    }

    private /* synthetic */ void a(VideoFrame r7) {
        checkIsOnCameraThread();
        if (this.state == SessionState.RUNNING) goto L6;
        Logging.d("Camera1Session", "Texture frame captured but camera is no longer running.");
        return;
    L6:
        boolean r1 = true;
        if (this.firstFrameReported == true) goto L9;
        int r0 = (int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.constructionTimeNs);
        camera1StartTimeMsHistogram.addSample(r0);
        this.firstFrameReported = true;
    L9:
        TextureBufferImpl r2 = (TextureBufferImpl) r7.getBuffer();
        if (this.info.facing == 1) goto L13;
        r1 = false;
    L13:
        VideoFrame r3 = new VideoFrame(e.a(r2, r1, 0), getFrameOrientation(), r7.getTimestampNs());
        this.events.onFrameCaptured(this, r3);
        r3.release();
    }

    public static /* synthetic */ void access$000(Camera1Session r0) {
        r0.stopInternal();
    }

    public static /* synthetic */ CameraSession.Events access$100(Camera1Session r0) {
        return r0.events;
    }

    public static /* synthetic */ Handler access$1000(Camera1Session r0) {
        return r0.cameraThreadHandler;
    }

    public static /* synthetic */ void access$200(Camera1Session r0) {
        r0.checkIsOnCameraThread();
    }

    public static /* synthetic */ Camera access$300(Camera1Session r0) {
        return r0.camera;
    }

    public static /* synthetic */ SessionState access$400(Camera1Session r0) {
        return r0.state;
    }

    public static /* synthetic */ boolean access$500(Camera1Session r0) {
        return r0.firstFrameReported;
    }

    public static /* synthetic */ boolean access$502(Camera1Session r0, boolean r1) {
        r0.firstFrameReported = r1;
        return r1;
    }

    public static /* synthetic */ long access$600(Camera1Session r2) {
        return r2.constructionTimeNs;
    }

    public static /* synthetic */ Histogram access$700() {
        return camera1StartTimeMsHistogram;
    }

    public static /* synthetic */ CameraEnumerationAndroid.CaptureFormat access$800(Camera1Session r0) {
        return r0.captureFormat;
    }

    public static /* synthetic */ int access$900(Camera1Session r0) {
        return r0.getFrameOrientation();
    }

    private void checkIsOnCameraThread() {
        if (Thread.currentThread() != this.cameraThreadHandler.getLooper().getThread()) goto L6;
        return;
    L6:
        throw new IllegalStateException("Wrong thread");
    }

    public static void create(CameraSession.CreateSessionCallback r14, CameraSession.Events r15, boolean r16, Context r17, SurfaceTextureHelper r18, String r19, int r20, int r21, int r22) {
        long r11 = System.nanoTime();
        Logging.d("Camera1Session", "Open camera " + r19);
        r15.onCameraOpening();
        int r7 = Camera1Enumerator.getCameraIndex(r19);     // Catch: IllegalArgumentException -> L34
        Camera r8 = Camera.open(r7);     // Catch: RuntimeException -> L31
        if (r8 != null) goto L45;
        r14.onFailure(CameraSession.FailureType.ERROR, "Camera.open returned null for camera id = " + r7);
        return;
    L45:
        r8.setPreviewTexture(r18.getSurfaceTexture());     // Catch: Throwable -> L26 IOException -> L28
        Camera.CameraInfo r9 = new Camera.CameraInfo();
        Camera.getCameraInfo(r7, r9);
        Camera.Parameters r4 = r8.getParameters();     // Catch: RuntimeException -> L23
        CameraEnumerationAndroid.CaptureFormat r10 = findClosestCaptureFormat(r4, r20, r21, r22);     // Catch: RuntimeException -> L23
        updateCameraParameters(r8, r4, r10, findClosestPictureSize(r4, r20, r21), r16);     // Catch: RuntimeException -> L23
        if (r16 == true) goto L39;
        int r3 = r10.frameSize();
        int r5 = 0;
    L15:
        if (r5 >= 3) goto L39;
        r8.addCallbackBuffer(ByteBuffer.allocateDirect(r3).array());
        r5 = r5 + 1;
    L39:
        r8.setDisplayOrientation(0);     // Catch: RuntimeException -> L20
        r14.onDone(new Camera1Session(r15, r16, r17, r18, r7, r8, r9, r10, r11));
        return;
    L20:
        e = move-exception;
        r8.release();
        r14.onFailure(CameraSession.FailureType.ERROR, e.getMessage());
        return;
    L23:
        e = move-exception;
        r8.release();
        r14.onFailure(CameraSession.FailureType.ERROR, e.getMessage());
        return;
    L26:
        e = move-exception;
        r8.release();
        r14.onFailure(CameraSession.FailureType.ERROR, e.getMessage());
        return;
    L31:
        e = move-exception;
        r14.onFailure(CameraSession.FailureType.ERROR, e.getMessage());
        return;
    L34:
        e = move-exception;
        r14.onFailure(CameraSession.FailureType.ERROR, e.getMessage());
    }

    public static CameraEnumerationAndroid.CaptureFormat findClosestCaptureFormat(Camera.Parameters r3, int r4, int r5, int r6) {
        List<CameraEnumerationAndroid.CaptureFormat.FramerateRange> r0 = Camera1Enumerator.convertFramerates(r3.getSupportedPreviewFpsRange());
        Logging.d("Camera1Session", "Available fps ranges: " + r0);
        CameraEnumerationAndroid.CaptureFormat.FramerateRange r7 = CameraEnumerationAndroid.getClosestSupportedFramerateRange(r0, r6);
        Size r8 = CameraEnumerationAndroid.getClosestSupportedSize(Camera1Enumerator.convertSizes(r3.getSupportedPreviewSizes()), r4, r5);
        CameraEnumerationAndroid.reportCameraResolution(camera1ResolutionHistogram, r8);
        return new CameraEnumerationAndroid.CaptureFormat(r8.width, r8.height, r7);
    }

    public static Size findClosestPictureSize(Camera.Parameters r0, int r1, int r2) {
        return CameraEnumerationAndroid.getClosestSupportedSize(Camera1Enumerator.convertSizes(r0.getSupportedPictureSizes()), r1, r2);
    }

    private int getFrameOrientation() {
        int r0 = e.b(this.applicationContext);
        Camera.CameraInfo r1 = this.info;
        if (r1.facing != 0) goto L6;
        r0 = 360 - r0;
    L6:
        return (r1.orientation + r0) % 360;
    }

    private void listenForBytebufferFrames() {
        this.camera.setPreviewCallbackWithBuffer(new AnonymousClass2(this));
    }

    private void listenForTextureFrames() {
        this.surfaceTextureHelper.startListening(new a(this));
    }

    private void startCapturing() {
        Logging.d("Camera1Session", "Start capturing");
        checkIsOnCameraThread();
        this.state = SessionState.RUNNING;
        this.camera.setErrorCallback(new AnonymousClass1(this));
        if (this.captureToTexture == false) goto L5;
        listenForTextureFrames();
    L11:
        this.camera.startPreview();     // Catch: RuntimeException -> L8
        return;
    L8:
        e = move-exception;
        stopInternal();
        this.events.onCameraError(this, e.getMessage());
        return;
    L5:
        listenForBytebufferFrames();
        goto L11
    }

    private void stopInternal() {
        Logging.d("Camera1Session", "Stop internal");
        checkIsOnCameraThread();
        SessionState r1 = this.state;
        SessionState r2 = SessionState.STOPPED;
        if (r1 != r2) goto L7;
        String r3 = "Camera is already stopped";
    L5:
        Logging.d("Camera1Session", r3);
        return;
    L7:
        this.state = r2;
        this.surfaceTextureHelper.stopListening();
        this.camera.stopPreview();
        this.camera.release();
        this.events.onCameraClosed(this);
        r3 = "Stop done";
        goto L5
    }

    public static void updateCameraParameters(Camera r3, Camera.Parameters r4, CameraEnumerationAndroid.CaptureFormat r5, Size r6, boolean r7) {
        List<String> r0 = r4.getSupportedFocusModes();
        CameraEnumerationAndroid.CaptureFormat.FramerateRange r1 = r5.framerate;
        r4.setPreviewFpsRange(r1.min, r1.max);
        r4.setPreviewSize(r5.width, r5.height);
        r4.setPictureSize(r6.width, r6.height);
        if (r7 == true) goto L6;
        r4.setPreviewFormat(17);
    L6:
        if (r4.isVideoStabilizationSupported() == false) goto L8;
        r4.setVideoStabilization(true);
    L8:
        if (r0 != null) goto L10;
    L12:
        r3.setParameters(r4);
        return;
    L10:
        if (r0.contains("continuous-video") == false) goto L12;
        r4.setFocusMode("continuous-video");
        goto L12
    }

    @Override // org.twebrtc.CameraSession
    public void stop() {
        StringBuilder r0 = com.android.tools.r8.a.a("Stop camera1 session on camera ");
        r0.append(this.cameraId);
        Logging.d("Camera1Session", r0.toString());
        checkIsOnCameraThread();
        if (this.state == SessionState.STOPPED) goto L6;
        long r1 = System.nanoTime();
        stopInternal();
        int r2 = (int) TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - r1);
        camera1StopTimeMsHistogram.addSample(r2);
        return;
    }
}
