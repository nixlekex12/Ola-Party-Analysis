package com.thunder.livesdk;

import android.view.MotionEvent;
import com.yy.mediaframework.YMFLiveAPI;
import com.yy.mediaframework.YYCamera;
import com.yy.mediaframework.facedetection.PreviewFrameCallback;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.thunder.livesdk.b$b, reason: collision with other inner class name */
    private static class C0630b {
        private static final b a = null;

        static {
            a = new b(null);
        }

        static /* synthetic */ b a() {
            return a;
        }
    }

    private b() {
    }

    /* synthetic */ b(a r1) {
        this();
    }

    public static b c() {
        return C0630b.a();
    }

    public void a(PreviewFrameCallback r2) {
        YMFLiveAPI.getInstance().addPreviewFrameCallback(r2);
    }

    public float b() {
        return YYCamera.getInstance().getMaxZoom();
    }

    public void d(MotionEvent r2) {
        YYCamera.getInstance().handleFocusMetering(r2);
    }

    public boolean e() {
        return YYCamera.getInstance().isZoomSupport();
    }

    public void f(PreviewFrameCallback r2) {
        YMFLiveAPI.getInstance().removePreviewFrameCallback(r2);
    }

    public float g(int r2) {
        return YYCamera.getInstance().setZoom(r2);
    }

    public void h(IGPUProcess r2) {
        YMFLiveAPI.getInstance().setGPUImageBeautyFilter(r2);
    }
}
