package org.twebrtc;

import android.content.Context;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.huawei.hms.android.HwBuildEx;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public abstract class CameraCapturer implements CameraVideoCapturer {
    public Context applicationContext;
    public final CameraEnumerator cameraEnumerator;
    public String cameraName;

    @Nullable
    public final CameraSession.Events cameraSessionEventsHandler;

    @Nullable
    public CameraVideoCapturer.CameraStatistics cameraStatistics;
    public Handler cameraThreadHandler;
    public CapturerObserver capturerObserver;

    @Nullable
    public final CameraSession.CreateSessionCallback createSessionCallback;

    @Nullable
    public CameraSession currentSession;
    public final CameraVideoCapturer.CameraEventsHandler eventsHandler;
    public boolean firstFrameObserved;
    public int framerate;
    public int height;
    public int openAttemptsRemaining;
    public final Runnable openCameraTimeoutRunnable;
    public String pendingCameraName;
    public boolean sessionOpening;
    public final Object stateLock;
    public SurfaceTextureHelper surfaceHelper;

    @Nullable
    public CameraVideoCapturer.CameraSwitchHandler switchEventsHandler;
    public SwitchState switchState;
    public final Handler uiThreadHandler;
    public int width;

    public static final enum SwitchState extends Enum<SwitchState> {
        public static final /* synthetic */ SwitchState[] $VALUES = null;
        public static final SwitchState IDLE = null;
        public static final SwitchState IN_PROGRESS = null;
        public static final SwitchState PENDING = null;

        static {
            SwitchState r0 = new SwitchState("IDLE", 0);
            IDLE = r0;
            SwitchState r1 = new SwitchState("PENDING", 1);
            PENDING = r1;
            SwitchState r3 = new SwitchState("IN_PROGRESS", 2);
            IN_PROGRESS = r3;
            $VALUES = new SwitchState[]{r0, r1, r3};
        }

        public SwitchState(String r1, int r2) {
            super(r1, r2);
        }

        public static SwitchState valueOf(String r1) {
            return (SwitchState) Enum.valueOf(SwitchState.class, r1);
        }

        public static SwitchState[] values() {
            return (SwitchState[]) $VALUES.clone();
        }
    }

    public CameraCapturer(String r2, @Nullable CameraVideoCapturer.CameraEventsHandler r3, CameraEnumerator r4) {
        this.createSessionCallback = new AnonymousClass1(this);
        this.cameraSessionEventsHandler = new AnonymousClass2(this);
        this.openCameraTimeoutRunnable = new AnonymousClass3(this);
        this.stateLock = new Object();
        this.switchState = SwitchState.IDLE;
        if (r3 != null) goto L5;
        r3 = new AnonymousClass4(this);
    L5:
        this.eventsHandler = r3;
        this.cameraEnumerator = r4;
        this.cameraName = r2;
        List r5 = Arrays.asList(r4.getDeviceNames());
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        if (r5.isEmpty() == true) goto L13;
        if (r5.contains(this.cameraName) == false) goto L10;
        return;
    L10:
        StringBuilder r6 = com.android.tools.r8.a.a("Camera name ");
        r6.append(this.cameraName);
        r6.append(" does not match any known camera device.");
        throw new IllegalArgumentException(r6.toString());
    L13:
        throw new RuntimeException("No cameras attached.");
    }

    public static /* synthetic */ void access$000(CameraCapturer r0) {
        r0.checkIsOnCameraThread();
    }

    public static /* synthetic */ SwitchState access$100(CameraCapturer r0) {
        return r0.switchState;
    }

    public static /* synthetic */ CameraVideoCapturer.CameraEventsHandler access$1000(CameraCapturer r0) {
        return r0.eventsHandler;
    }

    public static /* synthetic */ SwitchState access$102(CameraCapturer r0, SwitchState r1) {
        r0.switchState = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$1100(CameraCapturer r0) {
        return r0.firstFrameObserved;
    }

    public static /* synthetic */ boolean access$1102(CameraCapturer r0, boolean r1) {
        r0.firstFrameObserved = r1;
        return r1;
    }

    public static /* synthetic */ CameraVideoCapturer.CameraSwitchHandler access$1200(CameraCapturer r0) {
        return r0.switchEventsHandler;
    }

    public static /* synthetic */ CameraVideoCapturer.CameraSwitchHandler access$1202(CameraCapturer r0, CameraVideoCapturer.CameraSwitchHandler r1) {
        r0.switchEventsHandler = r1;
        return r1;
    }

    public static /* synthetic */ String access$1300(CameraCapturer r0) {
        return r0.cameraName;
    }

    public static /* synthetic */ CameraEnumerator access$1400(CameraCapturer r0) {
        return r0.cameraEnumerator;
    }

    public static /* synthetic */ String access$1500(CameraCapturer r0) {
        return r0.pendingCameraName;
    }

    public static /* synthetic */ String access$1502(CameraCapturer r0, String r1) {
        r0.pendingCameraName = r1;
        return r1;
    }

    public static /* synthetic */ void access$1600(CameraCapturer r0, CameraVideoCapturer.CameraSwitchHandler r1, String r2) {
        r0.switchCameraInternal(r1, r2);
    }

    public static /* synthetic */ int access$1700(CameraCapturer r0) {
        return r0.openAttemptsRemaining;
    }

    public static /* synthetic */ int access$1710(CameraCapturer r2) {
        int r0 = r2.openAttemptsRemaining;
        r2.openAttemptsRemaining = r0 - 1;
        return r0;
    }

    public static /* synthetic */ void access$1800(CameraCapturer r0, int r1) {
        r0.createSessionInternal(r1);
    }

    public static /* synthetic */ CameraSession.CreateSessionCallback access$1900(CameraCapturer r0) {
        return r0.createSessionCallback;
    }

    public static /* synthetic */ Runnable access$200(CameraCapturer r0) {
        return r0.openCameraTimeoutRunnable;
    }

    public static /* synthetic */ CameraSession.Events access$2000(CameraCapturer r0) {
        return r0.cameraSessionEventsHandler;
    }

    public static /* synthetic */ Context access$2100(CameraCapturer r0) {
        return r0.applicationContext;
    }

    public static /* synthetic */ int access$2200(CameraCapturer r0) {
        return r0.width;
    }

    public static /* synthetic */ int access$2300(CameraCapturer r0) {
        return r0.height;
    }

    public static /* synthetic */ int access$2400(CameraCapturer r0) {
        return r0.framerate;
    }

    public static /* synthetic */ void access$2500(CameraCapturer r0, String r1, CameraVideoCapturer.CameraSwitchHandler r2) {
        r0.reportCameraSwitchError(r1, r2);
    }

    public static /* synthetic */ Handler access$300(CameraCapturer r0) {
        return r0.uiThreadHandler;
    }

    public static /* synthetic */ Object access$400(CameraCapturer r0) {
        return r0.stateLock;
    }

    public static /* synthetic */ CapturerObserver access$500(CameraCapturer r0) {
        return r0.capturerObserver;
    }

    public static /* synthetic */ boolean access$602(CameraCapturer r0, boolean r1) {
        r0.sessionOpening = r1;
        return r1;
    }

    public static /* synthetic */ CameraSession access$700(CameraCapturer r0) {
        return r0.currentSession;
    }

    public static /* synthetic */ CameraSession access$702(CameraCapturer r0, CameraSession r1) {
        r0.currentSession = r1;
        return r1;
    }

    public static /* synthetic */ CameraVideoCapturer.CameraStatistics access$800(CameraCapturer r0) {
        return r0.cameraStatistics;
    }

    public static /* synthetic */ CameraVideoCapturer.CameraStatistics access$802(CameraCapturer r0, CameraVideoCapturer.CameraStatistics r1) {
        r0.cameraStatistics = r1;
        return r1;
    }

    public static /* synthetic */ SurfaceTextureHelper access$900(CameraCapturer r0) {
        return r0.surfaceHelper;
    }

    private void checkIsOnCameraThread() {
        if (Thread.currentThread() != this.cameraThreadHandler.getLooper().getThread()) goto L5;
        return;
    L5:
        Logging.e("CameraCapturer", "Check is on camera thread failed.");
        throw new RuntimeException("Not on camera thread.");
    }

    private void createSessionInternal(int r5) {
        this.uiThreadHandler.postDelayed(this.openCameraTimeoutRunnable, r5 + HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        this.cameraThreadHandler.postDelayed(new AnonymousClass5(this), r5);
    }

    private void reportCameraSwitchError(String r2, @Nullable CameraVideoCapturer.CameraSwitchHandler r3) {
        Logging.e("CameraCapturer", r2);
        if (r3 == null) goto L6;
        r3.onCameraSwitchError(r2);
        return;
    }

    private void switchCameraInternal(@Nullable CameraVideoCapturer.CameraSwitchHandler r5, String r6) {
        Logging.d("CameraCapturer", "switchCamera internal");
        if (Arrays.asList(this.cameraEnumerator.getDeviceNames()).contains(r6) == true) goto L6;
        reportCameraSwitchError("Attempted to switch to unknown camera device " + r6, r5);
        return;
    L6:
        Object r0 = this.stateLock;
        monitor-enter(r0);
    L29:
        th = move-exception;
        throw th;
    L9:
        if (this.switchState == SwitchState.IDLE) goto L13;
        reportCameraSwitchError("Camera switch already in progress.", r5);     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
        return;
    L13:
        boolean r1 = this.sessionOpening;     // Catch: Throwable -> L29
        if (r1 == false) goto L16;
    L20:
        this.switchEventsHandler = r5;     // Catch: Throwable -> L29
        if (r1 == false) goto L25;
        this.switchState = SwitchState.PENDING;     // Catch: Throwable -> L29
        this.pendingCameraName = r6;     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
        return;
    L25:
        this.switchState = SwitchState.IN_PROGRESS;     // Catch: Throwable -> L29
        Logging.d("CameraCapturer", "switchCamera: Stopping session");     // Catch: Throwable -> L29
        this.cameraStatistics.release();     // Catch: Throwable -> L29
        this.cameraStatistics = null;     // Catch: Throwable -> L29
        final CameraSession r2 = this.currentSession;     // Catch: Throwable -> L29
        this.cameraThreadHandler.post(new AnonymousClass9(this, r2));     // Catch: Throwable -> L29
        this.currentSession = null;     // Catch: Throwable -> L29
        this.cameraName = r6;     // Catch: Throwable -> L29
        this.sessionOpening = true;     // Catch: Throwable -> L29
        this.openAttemptsRemaining = 1;     // Catch: Throwable -> L29
        createSessionInternal(0);     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
        Logging.d("CameraCapturer", "switchCamera done");
        return;
    L16:
        if (this.currentSession != null) goto L20;
        reportCameraSwitchError("switchCamera: camera is not running.", r5);     // Catch: Throwable -> L29
        monitor-exit(r0);     // Catch: Throwable -> L29
    }

    @Override // org.twebrtc.CameraVideoCapturer
    public /* synthetic */ void addMediaRecorderToCamera(MediaRecorder r1, CameraVideoCapturer.MediaRecorderHandler r2) {
        f.a(this, r1, r2);
    }

    @Override // org.twebrtc.VideoCapturer
    public void changeCaptureFormat(int r3, int r4, int r5) {
        Logging.d("CameraCapturer", "changeCaptureFormat: " + r3 + "x" + r4 + "@" + r5);
        Object r0 = this.stateLock;
        monitor-enter(r0);
        stopCapture();     // Catch: Throwable -> L7
        startCapture(r3, r4, r5);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public abstract void createCameraSession(CameraSession.CreateSessionCallback r1, CameraSession.Events r2, Context r3, SurfaceTextureHelper r4, String r5, int r6, int r7, int r8);

    @Override // org.twebrtc.VideoCapturer
    public void dispose() {
        Logging.d("CameraCapturer", "dispose");
        stopCapture();
    }

    public String getCameraName() {
        Object r0 = this.stateLock;
        monitor-enter(r0);
        String r1 = this.cameraName;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.VideoCapturer
    public void initialize(SurfaceTextureHelper r1, Context r2, CapturerObserver r3) {
        this.applicationContext = r2;
        this.capturerObserver = r3;
        this.surfaceHelper = r1;
        this.cameraThreadHandler = r1.getHandler();
    }

    @Override // org.twebrtc.VideoCapturer
    public boolean isScreencast() {
        return false;
    }

    public void printStackTrace() {
        Handler r0 = this.cameraThreadHandler;
        if (r0 == null) goto L5;
        Thread r1 = r0.getLooper().getThread();
    L6:
        if (r1 == null) goto L12;
        StackTraceElement[] r2 = r1.getStackTrace();
        if (r2.length <= 0) goto L14;
        Logging.d("CameraCapturer", "CameraCapturer stack trace:");
        int r3 = r2.length;
        int r4 = 0;
    L10:
        if (r4 >= r3) goto L15;
        Logging.d("CameraCapturer", r2[r4].toString());
        r4 = r4 + 1;
        goto L10
    L15:
        return;
    L14:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // org.twebrtc.CameraVideoCapturer
    public /* synthetic */ void removeMediaRecorderFromCamera(CameraVideoCapturer.MediaRecorderHandler r1) {
        f.b(this, r1);
    }

    @Override // org.twebrtc.VideoCapturer
    public void startCapture(int r3, int r4, int r5) {
        Logging.d("CameraCapturer", "startCapture: " + r3 + "x" + r4 + "@" + r5);
        if (this.applicationContext == null) goto L21;
        Object r0 = this.stateLock;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L7:
        if (this.sessionOpening == false) goto L9;
    L14:
        Logging.w("CameraCapturer", "Session already open");     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L9:
        if (this.currentSession != null) goto L14;
        this.width = r3;     // Catch: Throwable -> L17
        this.height = r4;     // Catch: Throwable -> L17
        this.framerate = r5;     // Catch: Throwable -> L17
        this.sessionOpening = true;     // Catch: Throwable -> L17
        this.openAttemptsRemaining = 3;     // Catch: Throwable -> L17
        createSessionInternal(0);     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L21:
        throw new RuntimeException("CameraCapturer must be initialized before calling startCapture.");
    }

    @Override // org.twebrtc.VideoCapturer
    public void stopCapture() {
        Logging.d("CameraCapturer", "Stop capture");
        Object r0 = this.stateLock;
        monitor-enter(r0);
    L22:
    L19:
        th = move-exception;
        throw th;
    L5:
        if (this.sessionOpening == false) goto L13;
        Logging.d("CameraCapturer", "Stop capture: Waiting for session to open");     // Catch: Throwable -> L19
        this.stateLock.wait();     // Catch: InterruptedException -> L9 Throwable -> L19
    L9:
        Logging.w("CameraCapturer", "Stop capture interrupted while waiting for the session to open.");     // Catch: Throwable -> L19
        Thread.currentThread().interrupt();     // Catch: Throwable -> L19
        return;
    L13:
        if (this.currentSession == null) goto L15;
        Logging.d("CameraCapturer", "Stop capture: Nulling session");     // Catch: Throwable -> L19
        this.cameraStatistics.release();     // Catch: Throwable -> L19
        this.cameraStatistics = null;     // Catch: Throwable -> L19
        final CameraSession r2 = this.currentSession;     // Catch: Throwable -> L19
        this.cameraThreadHandler.post(new AnonymousClass6(this, r2));     // Catch: Throwable -> L19
        this.currentSession = null;     // Catch: Throwable -> L19
        this.capturerObserver.onCapturerStopped();     // Catch: Throwable -> L19
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L19
        Logging.d("CameraCapturer", "Stop capture done");
        return;
    L15:
        Logging.d("CameraCapturer", "Stop capture: No session open");     // Catch: Throwable -> L19
        goto L16
    }

    @Override // org.twebrtc.CameraVideoCapturer
    public void switchCamera(final CameraVideoCapturer.CameraSwitchHandler r3) {
        Logging.d("CameraCapturer", "switchCamera");
        this.cameraThreadHandler.post(new AnonymousClass7(this, r3));
    }

    @Override // org.twebrtc.CameraVideoCapturer
    public void switchCamera(final CameraVideoCapturer.CameraSwitchHandler r3, final String r4) {
        Logging.d("CameraCapturer", "switchCamera");
        this.cameraThreadHandler.post(new AnonymousClass8(this, r3, r4));
    }
}
