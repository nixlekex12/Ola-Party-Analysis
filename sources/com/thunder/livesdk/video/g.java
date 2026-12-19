package com.thunder.livesdk.video;

import android.hardware.Camera;
import com.yy.mediaframework.extra.YYSeiData;
import com.yy.mediaframework.facedetection.PreviewFrameCallback;

/* JADX INFO: loaded from: classes4.dex */
public class g implements PreviewFrameCallback {
    private static volatile g c;
    private static Object d;
    private IVideoCaptureObserver a;
    private IVideoCaptureFrameObserver b;

    static {
        d = new Object();
    }

    private g() {
    }

    public static g c() {
        if (c != null) goto L15;
        Object r0 = d;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new g();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public int a(IVideoCaptureFrameObserver r2) {
        if (this.a == null) goto L6;
        return -9001;
    L6:
        if (r2 == null) goto L8;
        this.b = r2;
        com.thunder.livesdk.b.c().a(this);
        return 0;
    L8:
        com.thunder.livesdk.b.c().f(this);
        this.b = null;
        return 0;
    }

    public int b(IVideoCaptureObserver r2) {
        if (this.b == null) goto L6;
        return -9001;
    L6:
        if (r2 == null) goto L8;
        this.a = r2;
        com.thunder.livesdk.b.c().a(this);
        return 0;
    L8:
        com.thunder.livesdk.b.c().f(this);
        this.a = null;
        return 0;
    }

    @Override // com.yy.mediaframework.facedetection.PreviewFrameCallback
    public void onPreviewFrameAvailable(int r8, byte[] r9, int r10, int r11, Camera r12, YYSeiData r13) {
        IVideoCaptureObserver r0 = this.a;
        if (r0 == null) goto L6;
        r0.onCaptureVideoFrame(r10, r11, r9, r9.length, r8);
        return;
    L6:
        if (this.b == null) goto L12;
        VideoFrame r14 = new VideoFrame(r10, r11, r9, r8, null, r13.cameraRotation);
        this.b.onCaptureVideoFrame(r14);
        byte[] r15 = r14.seiData;
        if (r15 == null) goto L13;
        r13.data = r15;
        return;
    L13:
        return;
    }
}
