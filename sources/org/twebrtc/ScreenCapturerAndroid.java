package org.twebrtc;

import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class ScreenCapturerAndroid implements VideoCapturer, VideoSink {

    @Nullable
    public CapturerObserver capturerObserver;
    public int height;
    public boolean isDisposed;

    @Nullable
    public MediaProjection mediaProjection;
    public final MediaProjection.Callback mediaProjectionCallback;

    @Nullable
    public MediaProjectionManager mediaProjectionManager;
    public final Intent mediaProjectionPermissionResultData;
    public long numCapturedFrames;

    @Nullable
    public SurfaceTextureHelper surfaceTextureHelper;

    @Nullable
    public VirtualDisplay virtualDisplay;
    public int width;

    public ScreenCapturerAndroid(Intent r1, MediaProjection.Callback r2) {
        this.mediaProjectionPermissionResultData = r1;
        this.mediaProjectionCallback = r2;
    }

    public static /* synthetic */ SurfaceTextureHelper access$000(ScreenCapturerAndroid r0) {
        return r0.surfaceTextureHelper;
    }

    public static /* synthetic */ CapturerObserver access$100(ScreenCapturerAndroid r0) {
        return r0.capturerObserver;
    }

    public static /* synthetic */ VirtualDisplay access$200(ScreenCapturerAndroid r0) {
        return r0.virtualDisplay;
    }

    public static /* synthetic */ VirtualDisplay access$202(ScreenCapturerAndroid r0, VirtualDisplay r1) {
        r0.virtualDisplay = r1;
        return r1;
    }

    public static /* synthetic */ MediaProjection access$300(ScreenCapturerAndroid r0) {
        return r0.mediaProjection;
    }

    public static /* synthetic */ MediaProjection access$302(ScreenCapturerAndroid r0, MediaProjection r1) {
        r0.mediaProjection = r1;
        return r1;
    }

    public static /* synthetic */ MediaProjection.Callback access$400(ScreenCapturerAndroid r0) {
        return r0.mediaProjectionCallback;
    }

    public static /* synthetic */ void access$500(ScreenCapturerAndroid r0) {
        r0.createVirtualDisplay();
    }

    private void checkNotDisposed() {
        if (this.isDisposed == true) goto L6;
        return;
    L6:
        throw new RuntimeException("capturer is disposed.");
    }

    private void createVirtualDisplay() {
        this.surfaceTextureHelper.setTextureSize(this.width, this.height);
        this.virtualDisplay = this.mediaProjection.createVirtualDisplay("WebRTC_ScreenCapture", this.width, this.height, 400, 3, new Surface(this.surfaceTextureHelper.getSurfaceTexture()), null, null);
    }

    @Override // org.twebrtc.VideoCapturer
    public synchronized void changeCaptureFormat(int r1, int r2, int r3) {
        monitor-enter(this);
        checkNotDisposed();     // Catch: Throwable -> L10
        this.width = r1;     // Catch: Throwable -> L10
        this.height = r2;     // Catch: Throwable -> L10
        if (this.virtualDisplay != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new AnonymousClass2(this));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.VideoCapturer
    public synchronized void dispose() {
        monitor-enter(this);
        this.isDisposed = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    public MediaProjection getMediaProjection() {
        return this.mediaProjection;
    }

    public long getNumCapturedFrames() {
        return this.numCapturedFrames;
    }

    @Override // org.twebrtc.VideoCapturer
    public synchronized void initialize(SurfaceTextureHelper r1, Context r2, CapturerObserver r3) {
        monitor-enter(this);
        checkNotDisposed();     // Catch: Throwable -> L14
        if (r3 == null) goto L13;
        this.capturerObserver = r3;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        this.surfaceTextureHelper = r1;     // Catch: Throwable -> L14
        this.mediaProjectionManager = (MediaProjectionManager) r2.getSystemService("media_projection");     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L11:
        throw new RuntimeException("surfaceTextureHelper not set.");     // Catch: Throwable -> L14
    L13:
        throw new RuntimeException("capturerObserver not set.");     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.VideoCapturer
    public boolean isScreencast() {
        return true;
    }

    @Override // org.twebrtc.VideoSink
    public void onFrame(VideoFrame r5) {
        this.numCapturedFrames++;
        this.capturerObserver.onFrameCaptured(r5);
    }

    @Override // org.twebrtc.VideoCapturer
    public synchronized void startCapture(int r1, int r2, int r3) {
        monitor-enter(this);
        checkNotDisposed();     // Catch: Throwable -> L6
        this.width = r1;     // Catch: Throwable -> L6
        this.height = r2;     // Catch: Throwable -> L6
        MediaProjection r4 = this.mediaProjectionManager.getMediaProjection(-1, this.mediaProjectionPermissionResultData);     // Catch: Throwable -> L6
        this.mediaProjection = r4;     // Catch: Throwable -> L6
        r4.registerCallback(this.mediaProjectionCallback, this.surfaceTextureHelper.getHandler());     // Catch: Throwable -> L6
        createVirtualDisplay();     // Catch: Throwable -> L6
        this.capturerObserver.onCapturerStarted(true);     // Catch: Throwable -> L6
        this.surfaceTextureHelper.startListening(this);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.VideoCapturer
    public synchronized void stopCapture() {
        monitor-enter(this);
        checkNotDisposed();     // Catch: Throwable -> L6
        ThreadUtils.invokeAtFrontUninterruptibly(this.surfaceTextureHelper.getHandler(), new AnonymousClass1(this));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
