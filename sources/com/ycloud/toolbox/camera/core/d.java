package com.ycloud.toolbox.camera.core;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Build;
import com.ycloud.api.config.TakePictureConfig;
import com.ycloud.api.config.TakePictureParam;
import com.ycloud.api.videorecord.CameraDataUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class d extends com.ycloud.toolbox.camera.core.b implements Camera.PreviewCallback, Camera.AutoFocusCallback {
    c A;
    private CameraDataUtils.a B;
    private long C;
    private Camera.ShutterCallback D;
    private Camera.PictureCallback E;
    private Camera t;
    private AtomicBoolean u;
    private Matrix v;
    private Matrix w;
    public boolean x;
    private List<Camera.Area> y;
    private List<Camera.Area> z;

    class a implements Camera.ShutterCallback {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.hardware.Camera.ShutterCallback
        public void onShutter() {
        }
    }

    class b implements Camera.PictureCallback {
        final /* synthetic */ d a;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ b b;

            a(b r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.a.p(this.a);
            }
        }

        b(d r1) {
            this.a = r1;
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] r5, Camera r6) {
            c r0 = this.a.A;
            if (r0 == null) goto L6;
            r0.a();
            this.a.A = null;
        L6:
            if (d.z(this.a) == null) goto L23;
            if (r5 == null) goto L23;
            if (r6 == null) goto L23;
            Camera.Parameters r7 = d.A(this.a);
            if (r7 != null) goto L13;
            return;
        L13:
            Camera.Size r1 = r7.getPictureSize();
            com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "jpgCB onPictureTaken size : " + r1.width + " x " + r1.height);
            String r2 = this.a.n.b;
            if (r7.getPictureFormat() == 256) goto L16;
            return;
        L16:
            if (com.ycloud.toolbox.file.a.p(r2, r5) == 0) goto L19;
            this.a.l(-1, r2, false);
            return;
        L19:
            ExecutorService r8 = this.a.p;
            if (r8 == null) goto L26;
            r8.execute(new a(this, r2));
            return;
        L26:
            return;
        L23:
            com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "onPictureTaken camera released ! return.");
        }
    }

    class c {
        Camera.Size a;
        int b;
        int c;
        int d;
        Camera.Size e;
        int f;
        String g;
        final /* synthetic */ d h;

        public c(d r3) {
            this.h = r3;
            this.b = -1;
            this.c = -1;
            this.d = -1;
            this.f = -1;
            if (d.z(r3) == null) goto L13;
            Camera.Parameters r0 = d.A(r3);
            if (r0 != null) goto L8;
            com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "takePicture camera parameters is null");
            return;
        L8:
            r3.q = true;
            this.a = r0.getPictureSize();
            g r4 = r3.b;
            if (r4 == null) goto L11;
            this.b = r4.m;
        L11:
            this.c = r0.getPictureFormat();
            this.d = r0.getJpegQuality();
            this.e = r0.getJpegThumbnailSize();
            this.f = r0.getJpegThumbnailQuality();
            this.g = r0.getFocusMode();
            return;
        }

        public void a() {
            Camera.Parameters r0 = d.A(this.h);
            if (r0 != null) goto L6;
            com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "takePicture camera parameters is null");
            return;
        L6:
            Camera.Size r1 = this.a;
            if (r1 == null) goto L9;
            r0.setPictureSize(r1.width, r1.height);
        L9:
            int r2 = this.b;
            if (r2 == (-1)) goto L12;
            r0.setRotation(r2);
        L12:
            int r3 = this.c;
            if (r3 == (-1)) goto L15;
            r0.setPictureFormat(r3);
        L15:
            Camera.Size r4 = this.e;
            if (r4 == null) goto L18;
            r0.setJpegThumbnailSize(r4.width, r4.height);
        L18:
            int r5 = this.d;
            if (r5 == (-1)) goto L21;
            r0.setJpegQuality(r5);
        L21:
            int r6 = this.f;
            if (r6 == (-1)) goto L24;
            r0.setJpegThumbnailQuality(r6);
        L24:
            String r7 = this.g;
            if (r7 == null) goto L28;
            r0.setFocusMode(r7);
            return;
        }
    }

    public d(Context r1, CameraDataUtils.CameraFacing r2, j r3) {
        super(r1, r2, r3);
        this.u = new AtomicBoolean(false);
        this.v = new Matrix();
        this.w = new Matrix();
        this.x = false;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = 0;
        this.D = new a(this);
        this.E = new b(this);
    }

    static /* synthetic */ Camera.Parameters A(d r0) {
        return r0.P();
    }

    private void B(byte[] r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Object r0 = this.c;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L7:
        if (this.t != null) goto L9;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L9:
        if (r5.length != 0) goto L11;
    L13:
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "addCallbackBuffer error :  callbackBuffer.length = " + r5.length + " mCameraInfo.mPreviewWidth = " + this.b.d + " mCameraInfo.mPreviewHeight = " + this.b.e);     // Catch: Throwable -> L16
        goto L14
    L11:
        if (r5.length != O()) goto L13;
        this.t.addCallbackBuffer(r5);     // Catch: Throwable -> L16
        goto L14
    }

    private void C() {
        Object r0 = this.c;
        monitor-enter(r0);
        Camera r1 = this.t;     // Catch: Throwable -> L11
        if (r1 != null) goto L16;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L16:
        r1.autoFocus(this);     // Catch: Exception -> L8 Throwable -> L11
    L8:
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "auto focus error!");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private void D(int r4, int r5) {
        this.v.reset();
        boolean r0 = this.b.j;
        Matrix r1 = this.v;
        if (r0 == false) goto L5;
        float r2 = -1.0f;
    L6:
        r1.setScale(r2, 1.0f);
        this.v.postRotate(this.b.l);
        float r6 = r4;
        float r7 = r5;
        this.v.postScale(r6 / 2000.0f, r7 / 2000.0f);
        this.v.postTranslate(r6 / 2.0f, r7 / 2.0f);
        return;
    L5:
        r2 = 1.0f;
        goto L6
    }

    private void E(int r1, int r2) {
        D(r1, r2);
        if (this.v.invert(this.w) == true) goto L6;
        com.ycloud.toolbox.log.c.d("Camera1ObjectImpl", "calculatePreviewToCameraMatrix failed to invert matrix!?");
        return;
    }

    private void G(Camera.Parameters r5) {
        List<String> r0 = r5.getSupportedFocusModes();
        int r1 = 0;
    L4:
        if (r1 >= r0.size()) goto L7;
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "focuse mode " + r0.get(r1));
        r1 = r1 + 1;
        goto L4
    L7:
        if (this.q == false) goto L11;
        String r2 = "continuous-picture";
        if (r0.contains("continuous-picture") == true) goto L13;
        return;
    L13:
        r5.setFocusMode(r2);
        return;
    L11:
        r2 = "continuous-video";
        if (r0.contains("continuous-video") == true) goto L13;
        r2 = "auto";
        if (r0.contains("auto") == true) goto L13;
    }

    private void H(Camera.Parameters r4) {
        CameraDataUtils.a r0 = this.B;
        if (r0 == null) goto L5;
        int r1 = r0.e;
    L6:
        int r2 = ((Integer) Collections.max(r4.getSupportedPreviewFrameRates())).intValue();
        if (r1 <= r2) goto L9;
        com.ycloud.toolbox.log.c.v("Camera1ObjectImpl", "support max frame rate is:" + r2);
        r1 = r2;
    L9:
        r4.setPreviewFrameRate(r1);
        return;
    L5:
        r1 = 30;
        goto L6
    }

    private void I(Camera.Parameters r2) {
        r2.setPreviewFormat(17);
    }

    private void J(Camera.Parameters r8) {
        com.ycloud.toolbox.camera.utils.a.a(this.f, this.d, this.e, r8, 0.05d, this.g);
        CameraDataUtils.b r0 = com.ycloud.toolbox.camera.utils.a.e(Build.MODEL, r8.getPreviewSize(), this.b.j);
        if (r0 == null) goto L6;
        r8.setPreviewSize(r0.a, r0.b);
        return;
    }

    private void K(Camera.Parameters r2) {
        if (r2.isVideoStabilizationSupported() == true) goto L5;
        return;
    L5:
        if (com.ycloud.api.config.i.d().h() == true) goto L9;
        r2.setVideoStabilization(true);
        return;
    }

    private void L(Camera.Parameters r12) {
        TakePictureConfig r0 = this.o;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.b != TakePictureConfig.ResolutionSetType.SET_RESOLUTION) goto L7;
        Camera.Size r1 = com.ycloud.toolbox.camera.utils.a.c(this.f, r0.d, r0.e, r12, 0.05d, false, r0.f);
    L8:
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "setPictureSize " + r1.width + "x" + r1.height);
        r12.setPictureSize(r1.width, r1.height);
        r12.setPictureFormat(256);
        if (this.b.d() != CameraDataUtils.CameraFacing.FacingFront) goto L13;
        int r2 = 270;
    L11:
        r12.setRotation(r2);
    L15:
        r12.setJpegQuality(100);
        int r3 = this.f;
        TakePictureConfig r4 = this.o;
        Camera.Size r5 = com.ycloud.toolbox.camera.utils.a.c(r3, r4.d, r4.e, r12, 0.05d, true, r4.f);
        if (r5 == null) goto L18;
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "setJpegThumbnailSize width " + r5.width + " height " + r5.height);
        r12.setJpegThumbnailSize(r5.width, r5.height);
    L18:
        r12.setJpegThumbnailQuality(100);
        return;
    L13:
        if (this.b.d() != CameraDataUtils.CameraFacing.FacingBack) goto L15;
        r2 = 90;
        goto L11
    L7:
        r1 = com.ycloud.toolbox.camera.utils.a.f(r12, r0.c, 0.05d);
        goto L8
    }

    private void M(Camera.Parameters r2) {
        r2.setWhiteBalance("auto");
    }

    private ArrayList<Camera.Area> N(float r6, float r7, int r8, int r9) {
        float[] r1 = {r6, r7};
        E(r8, r9);
        this.w.mapPoints(r1);
        float r10 = r1[0];
        float r11 = r1[1];
        Rect r12 = new Rect();
        int r13 = (int) r10;
        int r14 = this.l;
        int r2 = r13 - r14;
        r12.left = r2;
        int r15 = r13 + r14;
        r12.right = r15;
        int r16 = (int) r11;
        int r3 = r16 - r14;
        r12.top = r3;
        int r17 = r16 + r14;
        r12.bottom = r17;
        if (r2 >= (-1000)) goto L5;
        r12.left = -1000;
        r12.right = (r14 * 2) - 1000;
    L7:
        if (r3 >= (-1000)) goto L9;
        r12.top = -1000;
        r12.bottom = (-1000) + (r14 * 2);
    L11:
        ArrayList<Camera.Area> r18 = new ArrayList();
        r18.add(new Camera.Area(r12, 1000));
        return r18;
    L9:
        if (r17 <= 1000) goto L11;
        r12.bottom = 1000;
        r12.top = 1000 - (r14 * 2);
        goto L11
    L5:
        if (r15 <= 1000) goto L7;
        r12.right = 1000;
        r12.left = 1000 - (r14 * 2);
        goto L7
    }

    private int O() {
        Object r0 = this.c;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.t == null) goto L9;
        g r1 = this.b;     // Catch: Throwable -> L12
        int r2 = ((r1.d * r1.e) * ImageFormat.getBitsPerPixel(17)) / 8;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return 0;
    }

    private Camera.Parameters P() {
        Camera r0 = this.t;
        if (r0 != null) goto L10;
        return null;
    L10:
        return r0.getParameters();
    L7:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "camera1ObjectImpl getParameters fail: " + e.toString());
        return null;
    }

    private void Q(boolean r2, boolean r3, Camera.Parameters r4) {
        this.y = null;
        this.z = null;
        if (r2 == false) goto L5;
        r4.setFocusAreas(null);
    L5:
        if (r3 == false) goto L8;
        r4.setMeteringAreas(this.z);
        return;
    }

    private boolean R(Camera.Parameters r6) {
        Object r0 = this.c;
        monitor-enter(r0);
        Camera r1 = this.t;     // Catch: Throwable -> L17
        if (r1 != null) goto L20;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "set Parameters fail, camera is not open");     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return false;
    L20:
        r1.setParameters(r6);     // Catch: RuntimeException -> L13 Throwable -> L17
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "set Parameters success");     // Catch: RuntimeException -> L13 Throwable -> L17
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return true;
    L13:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "failed to set parameters:" + e.getMessage());     // Catch: Throwable -> L17
        return false;
    L17:
        th = move-exception;
        throw th;
    }

    private void S(Camera.Parameters r6) {
        Camera.CameraInfo r0 = new Camera.CameraInfo();
        Camera.getCameraInfo(this.b.d().getValue(), r0);
        int r1 = com.ycloud.toolbox.camera.utils.a.k(this.f, this.t, r0);
        if (r1 == (-1)) goto L5;
        this.b.l = r1;
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "[Camera] mDisplayOrientation=" + this.b.l);
    L5:
        this.b.b(r6);
        this.b.m = r0.orientation;
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "openCamera width:" + this.b.d + ", height:" + this.b.e + ", displayRotation:" + this.f);
        int r7 = this.f;
        if (r7 != 0) goto L8;
    L9:
        g r8 = this.b;
        int r3 = r8.d;
        int r4 = r8.e;
        if (r3 <= r4) goto L12;
        r8.d = r4;
        r8.e = r3;
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "landscape view, so switch width with width:" + this.b.d + ", height:" + this.b.e + ", displayRotation:" + this.f);
    L12:
        g r9 = this.b;
        r9.k = this.f;
        r9.n = this.g;
        r9.i(com.ycloud.toolbox.camera.core.b.s.addAndGet(1));
        return;
    L8:
        if (r7 != 180) goto L12;
        goto L9
    }

    static /* synthetic */ Camera z(d r0) {
        return r0.t;
    }

    public void F() {
        Object r0 = this.c;
        monitor-enter(r0);
        Camera r1 = this.t;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.cancelAutoFocus();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void a(h r1) {
        super.a(r1);
        C();
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void b() {
        this.x = false;
        this.u.set(false);
        F();
        Object r1 = this.c;
        monitor-enter(r1);
    L30:
        th = move-exception;
        throw th;
    L5:
        if (this.t != null) goto L8;
        monitor-exit(r1);     // Catch: Throwable -> L30
        return;
    L8:
        Camera.Parameters r2 = P();     // Catch: Throwable -> L30
        monitor-exit(r1);     // Catch: Throwable -> L30
        if (r2 != null) goto L13;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "get camera param return null, just return!!!");
        return;
    L13:
        List<String> r3 = r2.getSupportedFocusModes();
        if (r3.contains("continuous-video") == false) goto L18;
        String r4 = "continuous-video";
    L16:
        r2.setFocusMode(r4);
    L20:
        ArrayList r5 = new ArrayList();
        r5.add(new Camera.Area(new Rect(0, 0, 0, 0), 0));
        if (r2.getMaxNumFocusAreas() == 0) goto L26;
        r2.setFocusAreas(r5);
        if (r2.getMaxNumMeteringAreas() != 0) goto L27;
    L28:
        R(r2);
        return;
    L27:
        r2.setMeteringAreas(r5);
        goto L28
    L26:
        if (r2.getMaxNumMeteringAreas() == 0) goto L28;
    L18:
        if (r3.contains("auto") == false) goto L20;
        r4 = "auto";
        goto L16
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void c() {
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "CameraObject.release. cameraFacing=" + this.b.d() + " mCamera = " + this.t);
        Object r0 = this.c;
        monitor-enter(r0);
        Camera r1 = this.t;     // Catch: Throwable -> L19
        if (r1 != null) goto L24;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L19
        j r2 = this.i.get();
        if (r2 == null) goto L26;
        r2.onCameraRelease(this.b.d());
        return;
    L26:
        return;
    L24:
        r1.setPreviewCallback(null);     // Catch: Throwable -> L12
        this.t.stopPreview();     // Catch: Throwable -> L12
        this.t.release();     // Catch: Throwable -> L12
        this.t = null;     // Catch: Throwable -> L12
        g r3 = this.b;     // Catch: Throwable -> L12
        r3.c = CameraDataUtils.CameraState.CameraStateClosed;     // Catch: Throwable -> L12
        r3.g();     // Catch: Throwable -> L12
        ExecutorService r4 = this.p;     // Catch: Throwable -> L12
        if (r4 == null) goto L10;
        r4.shutdown();     // Catch: Throwable -> L12
        this.p = null;     // Catch: Throwable -> L12
    L10:
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "releaseCamera -- done");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "releaseCamera error! " + th);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void d(float r4, float r5, int r6, int r7, boolean r8) {
        ArrayList<Camera.Area> r9 = N(r4, r5, r6, r7);
        if (this.u.get() == false) goto L6;
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "focusAndMetering last focus not finish yet ~!");
        return;
    L6:
        this.u.set(true);
        this.x = r8;
        Object r10 = this.c;
        monitor-enter(r10);
    L39:
        th = move-exception;
        throw th;
    L9:
        if (this.t != null) goto L12;
        monitor-exit(r10);     // Catch: Throwable -> L39
        return;
    L12:
        Camera.Parameters r11 = P();     // Catch: Throwable -> L39
        monitor-exit(r10);     // Catch: Throwable -> L39
        if (r11 != null) goto L17;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "focusAndMetering params == null !");
        return;
    L17:
        boolean r12 = com.ycloud.toolbox.camera.utils.a.g(r11);
        boolean r13 = com.ycloud.toolbox.camera.utils.a.h(r11);
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", " focusAreaSupported " + r12 + " meteringAreaSupported " + r13);
        if (this.y == null) goto L20;
    L21:
        Q(r12, r13, r11);
        R(r11);
    L22:
        F();
        if (r12 == false) goto L25;
        r11.setFocusAreas(r9);
        this.y = r9;
    L26:
        if (r13 == true) goto L28;
        com.ycloud.toolbox.log.c.v("Camera1ObjectImpl", "metering areas not supported !");
    L31:
        if (r8 == false) goto L33;
    L35:
        R(r11);
        if (r12 == false) goto L43;
        C();
        return;
    L43:
        return;
    L33:
        if (r11.getSupportedFocusModes().contains("auto") == false) goto L35;
        r11.setFocusMode("auto");
        goto L35
    L28:
        if (this.z != null) goto L31;
        r11.setMeteringAreas(r9);
        this.z = r9;
        goto L31
    L25:
        com.ycloud.toolbox.log.c.v("Camera1ObjectImpl", "focus areas not supported !");
        this.u.set(false);
        goto L26
    L20:
        if (this.z == null) goto L22;
        goto L21
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public int e() {
        return Camera.getNumberOfCameras();
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public int g() {
        Object r0 = this.c;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.t == null) goto L16;
        Camera.Parameters r1 = P();     // Catch: Throwable -> L18
        if (r1 != null) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return 0;
    L11:
        if (r1.isZoomSupported() == false) goto L15;
        int r2 = r1.getMaxZoom();     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r2;
    L15:
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "camera zoom not Supported");     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return 0;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public int h() {
        Object r0 = this.c;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.t == null) goto L16;
        Camera.Parameters r1 = P();     // Catch: Throwable -> L18
        if (r1 != null) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L18
        return 0;
    L11:
        if (r1.isZoomSupported() == false) goto L15;
        int r2 = r1.getZoom();     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r2;
    L15:
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "camera zoom not Supported");     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return 0;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public boolean i() {
        if (this.t == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void j(boolean r4) {
        Object r0 = this.c;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.t != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L8:
        Camera.Parameters r1 = P();     // Catch: Throwable -> L17
        if (r1 != null) goto L13;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L13:
        if (r1.isAutoWhiteBalanceLockSupported() == false) goto L15;
        r1.setAutoWhiteBalanceLock(r4);     // Catch: Throwable -> L17
        R(r1);     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void k(boolean r4) {
        Object r0 = this.c;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.t != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L8:
        Camera.Parameters r1 = P();     // Catch: Throwable -> L17
        if (r1 != null) goto L13;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L13:
        if (r1.isAutoExposureLockSupported() == false) goto L15;
        r1.setAutoExposureLock(r4);     // Catch: Throwable -> L17
        R(r1);     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public long m(CameraDataUtils.a r8) {
        com.ycloud.toolbox.statistics.d r0 = new com.ycloud.toolbox.statistics.d();
        this.B = r8;
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "[Camera] open camera, expectWidth=" + r8.b + " expectHeight=" + r8.c + ", displayRotation=" + r8.a + ", resolutionMode=" + r8.d);
        Object r1 = this.c;
        monitor-enter(r1);
    L40:
        th = move-exception;
        throw th;
    L5:
        if (this.t == null) goto L11;
        c();     // Catch: Throwable -> L40
        if (this.t == null) goto L11;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "camera already initialized, should release first!");     // Catch: Throwable -> L40
        monitor-exit(r1);     // Catch: Throwable -> L40
        return -1;
    L11:
        this.u.set(false);     // Catch: Throwable -> L40
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "cameraInfo:" + this.b.toString());     // Catch: Throwable -> L34
        Camera r2 = com.ycloud.toolbox.camera.utils.a.j(this.b.d().getValue());     // Catch: Throwable -> L34
        this.t = r2;     // Catch: Throwable -> L34
        if (r2 != null) goto L19;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "Unable to open camera");     // Catch: Throwable -> L34
        j r9 = this.i.get();     // Catch: Throwable -> L34
        if (r9 == null) goto L17;
        r9.onCameraOpenFail(this.b.d(), "Unable to open camera");     // Catch: Throwable -> L34
    L17:
        monitor-exit(r1);     // Catch: Throwable -> L40
        return -1;
    L19:
        Camera.Parameters r3 = P();     // Catch: Throwable -> L34
        if (r3 != null) goto L24;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "camera parameters is null");     // Catch: Throwable -> L34
        monitor-exit(r1);     // Catch: Throwable -> L40
        return -1;
    L24:
        this.d = r8.b;     // Catch: Throwable -> L34
        this.e = r8.c;     // Catch: Throwable -> L34
        this.f = r8.a;     // Catch: Throwable -> L34
        this.g = r8.d;     // Catch: Throwable -> L34
        this.h = r3.getFocusMode();     // Catch: Throwable -> L34
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "mDefaultMasterFocusMode: " + this.h);     // Catch: Throwable -> L34
        J(r3);     // Catch: Throwable -> L34
        L(r3);     // Catch: Throwable -> L34
        G(r3);     // Catch: Throwable -> L34
        K(r3);     // Catch: Throwable -> L34
        M(r3);     // Catch: Throwable -> L34
        H(r3);     // Catch: Throwable -> L34
        I(r3);     // Catch: Throwable -> L34
        this.t.setParameters(r3);     // Catch: Throwable -> L34
        S(r3);     // Catch: Throwable -> L34
        this.b.c = CameraDataUtils.CameraState.CameraStateOpen;     // Catch: Throwable -> L34
        j r10 = this.i.get();     // Catch: Throwable -> L34
        if (r10 == null) goto L27;
        r10.onCameraOpenSuccess(this.b.d());     // Catch: Throwable -> L34
    L27:
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "openCamera success!!!, " + this.b.toString());     // Catch: Throwable -> L34
        monitor-exit(r1);     // Catch: Throwable -> L40
        com.ycloud.toolbox.log.c.j(this, "[camera] open camera cost: " + r0.a());
        j r11 = this.i.get();
        if (r11 == null) goto L33;
        r11.onCameraPreviewParameter(this.b.d(), this.b);
    L33:
        return this.b.e();
    L34:
        th = move-exception;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "[exception] openCamera error! " + th);     // Catch: Throwable -> L40
        this.t = null;     // Catch: Throwable -> L40
        this.b.c = CameraDataUtils.CameraState.CameraStateClosed;     // Catch: Throwable -> L40
        j r12 = this.i.get();     // Catch: Throwable -> L40
        if (r12 == null) goto L39;
        r12.onCameraOpenFail(this.b.d(), "Unable to open camera");     // Catch: Throwable -> L40
    L39:
        return -1;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean r3, Camera r4) {
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", " onAutoFocus focused " + r3);
        this.u.set(false);
        if (this.x == false) goto L5;
        r4.cancelAutoFocus();
    L5:
        if (r3 == false) goto L10;
        h r5 = this.k.get();
        if (r5 == null) goto L11;
        r5.a(r3);
        return;
    L11:
        return;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] r7, Camera r8) {
        long r0 = this.C + 1;
        this.C = r0;
        if ((r0 % 300) != 0) goto L8;
        int r1 = 0;
        if (r7 == null) goto L7;
        r1 = r7.length;
    L7:
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "onPreviewFrame : dataLen = " + r1 + " camera = " + r8 + " mCamera = " + this.t + " mCameraDataCallbackRef = " + this.j.get());
    L8:
        if (r7 == null) goto L16;
        if (r8 == null) goto L16;
        i r9 = this.j.get();
        if (r9 == null) goto L14;
        r9.onCameraData(r7, CameraDataUtils.CameraDataFormat.CameraDataNV21);
    L14:
        B(r7);
        return;
    L16:
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "onPreviewFrame data=null || camera=null");
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void r(i r7) {
        super.r(r7);
        Object r8 = this.c;
        monitor-enter(r8);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.t == null) goto L11;
        g r0 = this.b;     // Catch: Throwable -> L13
        int r1 = r0.d;     // Catch: Throwable -> L13
        int r2 = r0.e;     // Catch: Throwable -> L13
        int r3 = ((r1 * r2) * ImageFormat.getBitsPerPixel(17)) / 8;     // Catch: Throwable -> L13
        int r4 = 0;
    L8:
        if (r4 >= 3) goto L10;
        this.t.addCallbackBuffer(new byte[r3]);     // Catch: Throwable -> L13
        r4 = r4 + 1;     // Catch: Throwable -> L13
        goto L8
    L10:
        this.t.setPreviewCallbackWithBuffer(this);     // Catch: Throwable -> L13
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "setPreviewCallbackWithBuffer : mCamera = " + this.t + " width = " + r1 + " height = " + r2);     // Catch: Throwable -> L13
    L11:
        monitor-exit(r8);     // Catch: Throwable -> L13
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void s(int r3) {
        Object r0 = this.c;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (this.t != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L8:
        Camera.Parameters r1 = P();     // Catch: Throwable -> L15
        if (r1 != null) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L12:
        r1.setExposureCompensation(r3);     // Catch: Throwable -> L15
        R(r1);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public boolean t(CameraDataUtils.FlashMode r6) {
        Object r0 = this.c;
        monitor-enter(r0);
    L27:
        th = move-exception;
        throw th;
    L5:
        if (this.t != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L27
        return false;
    L8:
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "setFlashMode flashMode:" + r6.getValue());     // Catch: Throwable -> L27
        Camera.Parameters r1 = P();     // Catch: Throwable -> L27
        if (r1 != null) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L27
        return false;
    L12:
        String r3 = CameraDataUtils.a.get(r6);     // Catch: Throwable -> L27
        List<String> r4 = r1.getSupportedFlashModes();     // Catch: Throwable -> L27
        if (r3 == null) goto L24;
        if (r4 == null) goto L24;
        if (r4.contains(r3) == false) goto L21;
        r1.setFlashMode(r3);     // Catch: Throwable -> L27
        R(r1);     // Catch: Throwable -> L27
        this.m = r6;     // Catch: Throwable -> L27
        monitor-exit(r0);     // Catch: Throwable -> L27
        return true;
    L21:
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "mode not supported: " + r3);     // Catch: Throwable -> L27
        monitor-exit(r0);     // Catch: Throwable -> L27
        return false;
    L24:
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "setFlashMode is null");     // Catch: Throwable -> L27
        monitor-exit(r0);     // Catch: Throwable -> L27
        return false;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void w(int r5) {
        com.ycloud.toolbox.log.c.j(this, "[camera] setZoom: " + r5);
        Object r0 = this.c;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (this.t == null) goto L20;
        Camera.Parameters r1 = P();     // Catch: Throwable -> L22
        if (r1 != null) goto L26;
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L26:
    L18:
        e = move-exception;
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "[camera] setZoom exception: " + e.toString());     // Catch: Throwable -> L22
        goto L20
    L11:
        if (r5 <= r1.getMaxZoom()) goto L14;
        r5 = r1.getMaxZoom();     // Catch: RuntimeException -> L18 Throwable -> L22
    L14:
        if (r1.isZoomSupported() == false) goto L16;
        r1.setZoom(r5);     // Catch: RuntimeException -> L18 Throwable -> L22
        this.t.setParameters(r1);     // Catch: RuntimeException -> L18 Throwable -> L22
        goto L20
    L16:
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "camera zoom not Supported");     // Catch: RuntimeException -> L18 Throwable -> L22
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L22
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void x(SurfaceTexture r5) {
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "startPreviewWithSurfaceTexture : mCamera = " + this.t + " surfaceTexture = " + r5);
        Object r0 = this.c;
        monitor-enter(r0);
        Camera r1 = this.t;     // Catch: Throwable -> L15
        if (r1 != null) goto L19;
        com.ycloud.toolbox.log.c.l("Camera1ObjectImpl", "startPreview, mCamera == null, should openCamera first!");     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L19:
        r1.setPreviewTexture(r5);     // Catch: Throwable -> L11
        this.t.startPreview();     // Catch: Throwable -> L11
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L11:
        th = move-exception;
        com.ycloud.toolbox.log.c.e("Camera1ObjectImpl", "startPreviewWithSurfaceTexture error! " + th);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void y(TakePictureParam r6) {
        Object r0 = this.c;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (this.t == null) goto L18;
        this.A = new c(this);     // Catch: Throwable -> L23
        boolean r1 = this.q;     // Catch: Throwable -> L23
        Camera.Parameters r2 = P();     // Catch: Throwable -> L23
        if (r2 != null) goto L10;
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L10:
        L(r2);     // Catch: Throwable -> L23
        if (this.p != null) goto L13;
        this.p = com.yy.base.taskexecutor.hook.a.h("\u200bcom.ycloud.toolbox.camera.core.Camera1ObjectImpl", "com.ycloud.toolbox.camera.core.Camera1ObjectImpl#takePicture");     // Catch: Throwable -> L23
    L13:
        G(r2);     // Catch: Throwable -> L23
        this.n = r6;     // Catch: Throwable -> L23
        if (this.o.g == false) goto L16;
        this.t.takePicture(this.D, null, this.E);     // Catch: Throwable -> L23
    L17:
        this.q = r1;     // Catch: Throwable -> L23
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L16:
        this.t.takePicture(null, null, this.E);     // Catch: Throwable -> L23
        goto L17
    L18:
        com.ycloud.api.videorecord.g r3 = this.r;     // Catch: Throwable -> L23
        if (r3 == null) goto L21;
        r3.onTakenPicture(-1, r6.b);     // Catch: Throwable -> L23
        goto L21
    }
}
