package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class VideoSource extends MediaSource {
    public final CapturerObserver capturerObserver;
    public boolean isCapturerRunning;
    public final NativeAndroidVideoTrackSource nativeAndroidVideoTrackSource;

    @Nullable
    public VideoProcessor videoProcessor;
    public final Object videoProcessorLock;

    public static class AspectRatio {
        public static final AspectRatio UNDEFINED = null;
        public final int height;
        public final int width;

        static {
            UNDEFINED = new AspectRatio(0, 0);
        }

        public AspectRatio(int r1, int r2) {
            this.width = r1;
            this.height = r2;
        }
    }

    public VideoSource(long r2) {
        super(r2);
        this.videoProcessorLock = new Object();
        this.capturerObserver = new AnonymousClass1(this);
        this.nativeAndroidVideoTrackSource = new NativeAndroidVideoTrackSource(r2);
    }

    private /* synthetic */ void a(VideoFrame r2) {
        this.nativeAndroidVideoTrackSource.onFrameCaptured(r2);
    }

    public static /* synthetic */ void a(VideoSource r0, VideoFrame r1) {
        r0.a(r1);
    }

    public static /* synthetic */ NativeAndroidVideoTrackSource access$000(VideoSource r0) {
        return r0.nativeAndroidVideoTrackSource;
    }

    public static /* synthetic */ Object access$100(VideoSource r0) {
        return r0.videoProcessorLock;
    }

    public static /* synthetic */ boolean access$202(VideoSource r0, boolean r1) {
        r0.isCapturerRunning = r1;
        return r1;
    }

    public static /* synthetic */ VideoProcessor access$300(VideoSource r0) {
        return r0.videoProcessor;
    }

    private /* synthetic */ void b(final VideoFrame r2) {
        runWithReference(new k0(this, r2));
    }

    public static /* synthetic */ void b(VideoSource r0, VideoFrame r1) {
        r0.b(r1);
    }

    public void adaptOutputFormat(int r7, int r8, int r9) {
        int r4 = Math.max(r7, r8);
        int r3 = Math.min(r7, r8);
        adaptOutputFormat(r4, r3, r3, r4, r9);
    }

    public void adaptOutputFormat(int r7, int r8, int r9, int r10, int r11) {
        adaptOutputFormat(new AspectRatio(r7, r8), Integer.valueOf(r7 * r8), new AspectRatio(r9, r10), Integer.valueOf(r9 * r10), Integer.valueOf(r11));
    }

    public void adaptOutputFormat(AspectRatio r7, @Nullable Integer r8, AspectRatio r9, @Nullable Integer r10, @Nullable Integer r11) {
        this.nativeAndroidVideoTrackSource.adaptOutputFormat(r7, r8, r9, r10, r11);
    }

    @Override // org.twebrtc.MediaSource
    public void dispose() {
        setVideoProcessor(null);
        super.dispose();
    }

    public CapturerObserver getCapturerObserver() {
        return this.capturerObserver;
    }

    public long getNativeVideoTrackSource() {
        return getNativeMediaSource();
    }

    public void setIsScreencast(boolean r2) {
        this.nativeAndroidVideoTrackSource.setIsScreencast(r2);
    }

    public void setVideoProcessor(@Nullable VideoProcessor r4) {
        Object r0 = this.videoProcessorLock;
        monitor-enter(r0);
        VideoProcessor r1 = this.videoProcessor;     // Catch: Throwable -> L16
        if (r1 == null) goto L9;
        r1.setSink(null);     // Catch: Throwable -> L16
        if (this.isCapturerRunning == false) goto L9;
        this.videoProcessor.onCapturerStopped();     // Catch: Throwable -> L16
    L9:
        this.videoProcessor = r4;     // Catch: Throwable -> L16
        if (r4 == null) goto L14;
        r4.setSink(new l0(this));     // Catch: Throwable -> L16
        if (this.isCapturerRunning == false) goto L14;
        r4.onCapturerStarted(true);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
