package org.twebrtc;

import android.media.MediaRecorder;

/* JADX INFO: loaded from: classes12.dex */
public interface CameraVideoCapturer extends VideoCapturer {

    public interface CameraEventsHandler {
        void onCameraClosed();

        void onCameraDisconnected();

        void onCameraError(String r1);

        void onCameraFreezed(String r1);

        void onCameraOpening(String r1);

        void onFirstFrameAvailable();
    }

    public static class CameraStatistics {
        public final Runnable cameraObserver;
        public final CameraEventsHandler eventsHandler;
        public int frameCount;
        public int freezePeriodCount;
        public final SurfaceTextureHelper surfaceTextureHelper;

        public CameraStatistics(SurfaceTextureHelper r4, CameraEventsHandler r5) {
            Runnable r0 = new AnonymousClass1(this);
            this.cameraObserver = r0;
            if (r4 == null) goto L7;
            this.surfaceTextureHelper = r4;
            this.eventsHandler = r5;
            this.frameCount = 0;
            this.freezePeriodCount = 0;
            r4.getHandler().postDelayed(r0, 2000);
            return;
        L7:
            throw new IllegalArgumentException("SurfaceTextureHelper is null");
        }

        public static /* synthetic */ int access$000(CameraStatistics r0) {
            return r0.frameCount;
        }

        public static /* synthetic */ int access$002(CameraStatistics r0, int r1) {
            r0.frameCount = r1;
            return r1;
        }

        public static /* synthetic */ int access$100(CameraStatistics r0) {
            return r0.freezePeriodCount;
        }

        public static /* synthetic */ int access$102(CameraStatistics r0, int r1) {
            r0.freezePeriodCount = r1;
            return r1;
        }

        public static /* synthetic */ int access$104(CameraStatistics r1) {
            int r0 = r1.freezePeriodCount + 1;
            r1.freezePeriodCount = r0;
            return r0;
        }

        public static /* synthetic */ CameraEventsHandler access$200(CameraStatistics r0) {
            return r0.eventsHandler;
        }

        public static /* synthetic */ SurfaceTextureHelper access$300(CameraStatistics r0) {
            return r0.surfaceTextureHelper;
        }

        private void checkThread() {
            if (Thread.currentThread() != this.surfaceTextureHelper.getHandler().getLooper().getThread()) goto L6;
            return;
        L6:
            throw new IllegalStateException("Wrong thread");
        }

        public void addFrame() {
            checkThread();
            this.frameCount++;
        }

        public void release() {
            this.surfaceTextureHelper.getHandler().removeCallbacks(this.cameraObserver);
        }
    }

    public interface CameraSwitchHandler {
        void onCameraSwitchDone(boolean r1);

        void onCameraSwitchError(String r1);
    }

    @Deprecated
    public interface MediaRecorderHandler {
        void onMediaRecorderError(String r1);

        void onMediaRecorderSuccess();
    }

    @Deprecated
    void addMediaRecorderToCamera(MediaRecorder r1, MediaRecorderHandler r2);

    @Deprecated
    void removeMediaRecorderFromCamera(MediaRecorderHandler r1);

    void switchCamera(CameraSwitchHandler r1);

    void switchCamera(CameraSwitchHandler r1, String r2);
}
