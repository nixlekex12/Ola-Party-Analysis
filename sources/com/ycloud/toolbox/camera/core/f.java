package com.ycloud.toolbox.camera.core;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.ycloud.api.config.TakePictureConfig;
import com.ycloud.api.config.TakePictureParam;
import com.ycloud.api.videorecord.CameraDataUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(21)
public class f extends com.ycloud.toolbox.camera.core.b {
    private static final HashMap<CameraDataUtils.CameraFacing, Integer> O = null;
    private WeakReference<SurfaceTexture> A;
    private ImageReader B;
    private byte[] C;
    private final ImageReader.OnImageAvailableListener D;
    private ArrayList<CameraDataUtils.b> E;
    private ArrayList<CameraDataUtils.b> F;
    private CameraDataUtils.b G;
    private CameraDataUtils.b H;
    private Range<Integer> I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final CameraCaptureSession.StateCallback f867J;
    private final CameraDevice.StateCallback K;
    private AtomicBoolean L;
    private int M;
    private int N;
    private CameraManager t;
    private CameraDevice u;
    private CameraCaptureSession v;
    private CaptureRequest.Builder w;
    private String x;
    private CameraCharacteristics y;
    private Surface z;

    class a implements ImageReader.OnImageAvailableListener {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader r4) {
            Image r5 = r4.acquireNextImage();
            if (r5 != null) goto L5;
            return;
        L5:
            CameraDataUtils.CameraDataFormat r0 = CameraDataUtils.CameraDataFormat.CameraDataYUV_888_Skip1;
            if (com.ycloud.facedetection.a.m(this.a.a).o() == false) goto L8;
            r0 = CameraDataUtils.CameraDataFormat.CameraDataNV21;
        L8:
            f r1 = this.a;
            f.A(r1, com.ycloud.toolbox.camera.utils.b.h(r5, f.z(r1), r0));
            i r2 = this.a.j.get();
            if (r2 == null) goto L11;
            r2.onCameraData(f.z(this.a), r0);
        L11:
            r5.close();
        }
    }

    class b extends CameraCaptureSession.StateCallback {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession r3) {
            com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "Camera2.CameraCaptureSession closed");
            Object r0 = this.a.c;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L5:
            if (f.D(this.a) != null) goto L7;
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return;
        L7:
            if (f.D(this.a).equals(r3) == false) goto L9;
            f.E(this.a, null);     // Catch: Throwable -> L11
            goto L9
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession r2) {
            com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "Failed to configure capture session.");
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession r6) {
            Object r0 = this.a.c;
            monitor-enter(r0);
        L22:
            th = move-exception;
            throw th;
        L5:
            if (f.B(this.a) != null) goto L9;
            com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "Camera2 configured, but camera is closed");     // Catch: Throwable -> L22
            monitor-exit(r0);     // Catch: Throwable -> L22
            return;
        L9:
            com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "Camera2.CameraCaptureSession configured");     // Catch: Throwable -> L22
            f.E(this.a, r6);     // Catch: Throwable -> L22
            if (f.F(this.a) == null) goto L12;
            f.G(this.a).set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, f.F(this.a));     // Catch: Throwable -> L22
        L12:
            f.H(this.a);     // Catch: Throwable -> L22
            f r7 = this.a;     // Catch: Throwable -> L22
            r7.t(r7.m);     // Catch: Throwable -> L22
            f.D(this.a).setRepeatingRequest(f.G(this.a).build(), null, null);     // Catch: IllegalStateException -> L16 CameraAccessException -> L18 Throwable -> L22
        L20:
            monitor-exit(r0);     // Catch: Throwable -> L22
            return;
        L18:
            e = move-exception;
            com.ycloud.toolbox.log.c.f("Camera2ObjectImpl", "Failed to start camera preview because it couldn't access camera", new Object[]{e});     // Catch: Throwable -> L22
        L16:
            e = move-exception;
            com.ycloud.toolbox.log.c.f("Camera2ObjectImpl", "Failed to start camera preview.", new Object[]{e});     // Catch: Throwable -> L22
            goto L20
        }
    }

    class c extends CameraDevice.StateCallback {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice r3) {
            StringBuilder r0 = new StringBuilder();
            r0.append("Camera2 close:");
            if (r3 == null) goto L5;
            Object r4 = r3.getId();
        L6:
            r0.append(r4);
            com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", r0.toString());
            j r5 = this.a.i.get();
            if (r5 == null) goto L10;
            r5.onCameraRelease(this.a.b.d());
            return;
        L10:
            return;
        L5:
            r4 = 0;
            goto L6
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice r3) {
            com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "Camera2 disconnect");
            Object r4 = this.a.c;
            monitor-enter(r4);
            f.C(this.a, null);     // Catch: Throwable -> L7
            monitor-exit(r4);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice r5, int r6) {
            com.ycloud.toolbox.statistics.b.b().c(0, System.currentTimeMillis());
            StringBuilder r1 = new StringBuilder();
            r1.append("Camera2 error:");
            if (r5 == null) goto L5;
            Object r7 = r5.getId();
        L6:
            r1.append(r7);
            r1.append(", errorCode:");
            r1.append(r6);
            com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", r1.toString());
            Object r8 = this.a.c;
            monitor-enter(r8);
            f.C(this.a, null);     // Catch: Throwable -> L14
            monitor-exit(r8);     // Catch: Throwable -> L14
            j r9 = this.a.i.get();
            if (r9 == null) goto L19;
            r9.onCameraOpenFail(this.a.b.d(), "errorCode:" + r6);
            return;
        L19:
            return;
        L14:
            th = move-exception;
            throw th;
        L5:
            r7 = 0;
            goto L6
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice r5) {
            com.ycloud.toolbox.statistics.b.b().c(0, System.currentTimeMillis());
            com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "Camera2 open:" + r5.getId());
            Object r0 = this.a.c;
            monitor-enter(r0);
            f.C(this.a, r5);     // Catch: Throwable -> L10
            f r6 = this.a;     // Catch: Throwable -> L10
            r6.b.c = CameraDataUtils.CameraState.CameraStateOpen;     // Catch: Throwable -> L10
            f.I(r6);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            j r7 = this.a.i.get();
            if (r7 == null) goto L15;
            r7.onCameraOpenSuccess(this.a.b.d());
            return;
        L15:
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CameraDataUtils.FlashMode.values().length];
            a = r0;
            r0[CameraDataUtils.FlashMode.FlashOff.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            a[CameraDataUtils.FlashMode.FlashOn.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            a[CameraDataUtils.FlashMode.FlashTorch.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            a[CameraDataUtils.FlashMode.FlashAuto.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            a[CameraDataUtils.FlashMode.FlashRedEye.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    static {
        HashMap<CameraDataUtils.CameraFacing, Integer> r0 = new HashMap();
        O = r0;
        r0.put(CameraDataUtils.CameraFacing.FacingBack, 1);
        r0.put(CameraDataUtils.CameraFacing.FacingFront, 0);
    }

    public f(Context r1, CameraDataUtils.CameraFacing r2, j r3, int r4) {
        super(r1, r2, r3);
        this.A = new WeakReference(null);
        this.B = null;
        this.C = null;
        this.D = new a(this);
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = null;
        this.H = null;
        this.I = null;
        this.f867J = new b(this);
        this.K = new c(this);
        this.L = new AtomicBoolean(false);
        this.M = 0;
        this.t = (CameraManager) r1.getSystemService("camera");
        this.N = r4;
    }

    static /* synthetic */ byte[] A(f r0, byte[] r1) {
        r0.C = r1;
        return r1;
    }

    static /* synthetic */ CameraDevice B(f r0) {
        return r0.u;
    }

    static /* synthetic */ CameraDevice C(f r0, CameraDevice r1) {
        r0.u = r1;
        return r1;
    }

    static /* synthetic */ CameraCaptureSession D(f r0) {
        return r0.v;
    }

    static /* synthetic */ CameraCaptureSession E(f r0, CameraCaptureSession r1) {
        r0.v = r1;
        return r1;
    }

    static /* synthetic */ Range F(f r0) {
        return r0.I;
    }

    static /* synthetic */ CaptureRequest.Builder G(f r0) {
        return r0.w;
    }

    static /* synthetic */ void H(f r0) {
        r0.J();
    }

    static /* synthetic */ void I(f r0) {
        r0.W();
    }

    private void J() {
        Object r0 = this.c;
        monitor-enter(r0);
    L26:
        th = move-exception;
        throw th;
    L5:
        if (this.w != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L26
        return;
    L8:
        int[] r1 = (int[]) this.y.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);     // Catch: Throwable -> L26
        if (r1 != null) goto L11;
    L22:
        this.w.set(CaptureRequest.CONTROL_AF_MODE, 0);     // Catch: Throwable -> L26
    L23:
        R();     // Catch: Throwable -> L26
        monitor-exit(r0);     // Catch: Throwable -> L26
        return;
    L11:
        if (r1.length == 0) goto L22;
        if (r1.length != 1) goto L18;
        if (r1[0] == 0) goto L22;
    L18:
        if (this.q == false) goto L21;
        CaptureRequest.Builder r2 = this.w;     // Catch: Throwable -> L26
        CaptureRequest.Key r3 = CaptureRequest.CONTROL_AF_MODE;     // Catch: Throwable -> L26
        int r4 = 4;     // Catch: Throwable -> L26
    L20:
        r2.set(r3, r4);     // Catch: Throwable -> L26
        goto L23
    L21:
        r2 = this.w;     // Catch: Throwable -> L26
        r3 = CaptureRequest.CONTROL_AF_MODE;     // Catch: Throwable -> L26
        r4 = 3;     // Catch: Throwable -> L26
        goto L20
    }

    private boolean K() {
        int r2 = O.get(this.b.d()).intValue();     // Catch: CameraAccessException -> L39
        String[] r3 = this.t.getCameraIdList();     // Catch: CameraAccessException -> L39
        if (r3.length != 0) goto L7;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "No camera available");     // Catch: CameraAccessException -> L39
        return false;
    L7:
        int r4 = r3.length;     // Catch: CameraAccessException -> L39
        int r5 = 0;
    L10:
        if (r5 >= r4) goto L23;
        String r8 = r3[r5];     // Catch: CameraAccessException -> L39
        CameraCharacteristics r9 = this.t.getCameraCharacteristics(r8);     // Catch: CameraAccessException -> L39
        if (com.ycloud.toolbox.camera.utils.b.i(r9, this.N) == false) goto L22;
        Integer r10 = (Integer) r9.get(CameraCharacteristics.LENS_FACING);     // Catch: CameraAccessException -> L39
        if (r10 == null) goto L16;
        if (r10.intValue() != r2) goto L22;
        this.x = r8;     // Catch: CameraAccessException -> L39
        this.y = r9;     // Catch: CameraAccessException -> L39
        return true;
    L16:
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "Unexpected state: LENS_FACING null");     // Catch: CameraAccessException -> L39
        return false;
    L22:
        r5 = r5 + 1;     // Catch: CameraAccessException -> L39
        goto L10
    L23:
        String r6 = r3[0];     // Catch: CameraAccessException -> L39
        this.x = r6;     // Catch: CameraAccessException -> L39
        CameraCharacteristics r7 = this.t.getCameraCharacteristics(r6);     // Catch: CameraAccessException -> L39
        this.y = r7;     // Catch: CameraAccessException -> L39
        if (com.ycloud.toolbox.camera.utils.b.i(r7, this.N) == true) goto L26;
        return false;
    L26:
        Integer r11 = (Integer) this.y.get(CameraCharacteristics.LENS_FACING);     // Catch: CameraAccessException -> L39
        if (r11 != null) goto L30;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "Unexpected state: LENS_FACING null");     // Catch: CameraAccessException -> L39
        return false;
    L30:
        Iterator<Map.Entry<CameraDataUtils.CameraFacing, Integer>> r12 = O.entrySet().iterator();     // Catch: CameraAccessException -> L39
    L32:
        if (r12.hasNext() == false) goto L37;
        Map.Entry<CameraDataUtils.CameraFacing, Integer> r13 = r12.next();     // Catch: CameraAccessException -> L39
        if (r13.getValue() != r11) goto L32;
        this.b.h(r13.getKey());     // Catch: CameraAccessException -> L39
        return true;
    L37:
        this.b.h(CameraDataUtils.CameraFacing.FacingBack);     // Catch: CameraAccessException -> L39
        return true;
    L39:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "Failed to get a list of camera devices ex:" + e.getMessage());
        return false;
    }

    private void N() {
        Range[] r0 = (Range[]) this.y.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        if (r0.length <= 0) goto L6;
        this.b.i[0] = ((Integer) r0[r0.length - 1].getLower()).intValue();
        this.b.i[1] = ((Integer) r0[r0.length - 1].getUpper()).intValue();
        this.I = new Range(Integer.valueOf(this.b.i[0]), Integer.valueOf(this.b.i[1]));
        return;
    }

    private void O() {
        ImageReader r0 = this.B;
        if (r0 == null) goto L5;
        r0.close();
        this.B = null;
    L5:
        CameraDataUtils.b r1 = this.G;
        ImageReader r2 = ImageReader.newInstance(r1.a, r1.b, 35, 3);
        this.B = r2;
        r2.setOnImageAvailableListener(this.D, null);
    }

    private boolean P(StreamConfigurationMap r8) {
        M(r8);
        this.G = new CameraDataUtils.b(com.ycloud.toolbox.camera.utils.b.a(this.f, this.d, this.e, 0.05d, this.E, this.g));
        return true;
    }

    private boolean Q(StreamConfigurationMap r10) {
        L(r10);
        if (this.q == false) goto L13;
        TakePictureConfig r11 = this.o;
        if (r11 != null) goto L7;
        return true;
    L7:
        if (r11.b != TakePictureConfig.ResolutionSetType.SET_RESOLUTION) goto L9;
        CameraDataUtils.b r12 = com.ycloud.toolbox.camera.utils.b.c(this.f, r11.d, r11.e, this.F, 0.05d, false);
    L10:
        this.H = new CameraDataUtils.b(r12);
        com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "setPictureSize " + r12.a + "x" + r12.b);
        this.p = com.yy.base.taskexecutor.hook.a.h("\u200bcom.ycloud.toolbox.camera.core.Camera2ObjectImpl", "com.ycloud.toolbox.camera.core.Camera2ObjectImpl#configTakePicture");
        return true;
    L9:
        r12 = com.ycloud.toolbox.camera.utils.b.f(this.F, r11.c, 0.05d);
        goto L10
    L13:
        return true;
    }

    private void R() {
        CameraCaptureSession r0 = this.v;     // Catch: CameraAccessException -> L7
        if (r0 != null) goto L5;
        return;
    L5:
        r0.stopRepeating();     // Catch: CameraAccessException -> L7
        this.v.setRepeatingRequest(this.w.build(), null, null);     // Catch: CameraAccessException -> L7
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
    }

    private boolean S(CameraDataUtils.FlashMode r6, CaptureRequest.Builder r7) {
        Object r0 = this.c;
        monitor-enter(r0);
        if (r7 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L26
        return false;
    L8:
        int r8 = d.a[r6.ordinal()];     // Catch: Throwable -> L26
        if (r8 != 1) goto L11;
        r7.set(CaptureRequest.CONTROL_AE_MODE, 1);     // Catch: Throwable -> L26
        CaptureRequest.Key r9 = CaptureRequest.FLASH_MODE;     // Catch: Throwable -> L26
        int r1 = 0;     // Catch: Throwable -> L26
    L19:
        r7.set(r9, r1);     // Catch: Throwable -> L26
    L24:
        monitor-exit(r0);     // Catch: Throwable -> L26
        return true;
    L11:
        if (r8 == 2) goto L22;
        if (r8 != 3) goto L14;
        r7.set(CaptureRequest.CONTROL_AE_MODE, 1);     // Catch: Throwable -> L26
        r9 = CaptureRequest.FLASH_MODE;     // Catch: Throwable -> L26
        r1 = 2;     // Catch: Throwable -> L26
        goto L19
    L14:
        if (r8 != 4) goto L16;
        r7.set(CaptureRequest.CONTROL_AE_MODE, 2);     // Catch: Throwable -> L26
        r9 = CaptureRequest.FLASH_MODE;     // Catch: Throwable -> L26
        r1 = 0;     // Catch: Throwable -> L26
        goto L19
    L16:
        if (r8 != 5) goto L24;
        r7.set(CaptureRequest.CONTROL_AE_MODE, 4);     // Catch: Throwable -> L26
        r9 = CaptureRequest.FLASH_MODE;     // Catch: Throwable -> L26
        r1 = 0;     // Catch: Throwable -> L26
        goto L19
    L22:
        r7.set(CaptureRequest.CONTROL_AE_MODE, 3);     // Catch: Throwable -> L26
        r9 = CaptureRequest.FLASH_MODE;     // Catch: Throwable -> L26
        r1 = 0;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    private boolean T() {
        Integer r0 = (Integer) this.y.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.intValue() < 1) goto L9;
        return true;
    L9:
        return false;
    }

    private boolean U() {
        Integer r0 = (Integer) this.y.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.intValue() < 1) goto L9;
        return true;
    L9:
        return false;
    }

    private boolean V() {
        this.t.openCamera(this.x, this.K, null);     // Catch: CameraAccessException -> L5
        return true;
    L5:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "Failed to open camera:" + this.x + ", ex:" + e.getMessage());
        return false;
    }

    private void W() {
        if (i() == true) goto L5;
        return;
    L5:
        if (this.z != null) goto L7;
        return;
    L7:
        if (this.B == null) goto L27;
        SurfaceTexture r2 = this.A.get();
        if (r2 == null) goto L26;
        CameraDataUtils.b r3 = this.G;
        r2.setDefaultBufferSize(r3.a, r3.b);
        CaptureRequest.Builder r4 = this.u.createCaptureRequest(1);     // Catch: Exception -> L14 IllegalArgumentException -> L16 CameraAccessException -> L18
        this.w = r4;     // Catch: Exception -> L14 IllegalArgumentException -> L16 CameraAccessException -> L18
        r4.addTarget(this.z);     // Catch: Exception -> L14 IllegalArgumentException -> L16 CameraAccessException -> L18
        this.w.addTarget(this.B.getSurface());     // Catch: Exception -> L14 IllegalArgumentException -> L16 CameraAccessException -> L18
        this.u.createCaptureSession(Arrays.asList(new Surface[]{this.z, this.B.getSurface()}), this.f867J, null);     // Catch: Exception -> L14 IllegalArgumentException -> L16 CameraAccessException -> L18
    L28:
        return;
    L18:
        e = e;
        StringBuilder r5 = new StringBuilder();
    L20:
        r5.append("Failed to start camera session:");
        r5.append(e.getMessage());
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", r5.toString());
        return;
    L16:
        e = e;
        r5 = new StringBuilder();
    L14:
        e = e;
        r5 = new StringBuilder();
        goto L20
    L26:
        return;
    }

    private void X() {
        CameraCaptureSession r0 = this.v;
        if (r0 == null) goto L6;
        r0.close();
        this.v = null;
        return;
    }

    private void Y() {
        this.b.m = ((Integer) this.y.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        int r0 = com.ycloud.toolbox.camera.utils.b.e(this.f, this.b);
        if (r0 == (-1)) goto L5;
        this.b.l = r0;
        com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "[Camera] mDisplayOrientation=" + this.b.l);
    L5:
        g r1 = this.b;
        CameraDataUtils.b r2 = this.G;
        r1.d = r2.a;
        r1.e = r2.b;
        com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "openCamera width:" + this.b.d + ", height:" + this.b.e + ", displayRotation:" + this.f);
        int r3 = this.f;
        if (r3 != 0) goto L8;
    L9:
        g r4 = this.b;
        int r5 = r4.d;
        int r6 = r4.e;
        if (r5 <= r6) goto L12;
        r4.d = r6;
        r4.e = r5;
        com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "landscape view, so switch width with width:" + this.b.d + ", height:" + this.b.e + ", displayRotation:" + this.f);
    L12:
        g r7 = this.b;
        r7.k = this.f;
        r7.n = this.g;
        r7.i(com.ycloud.toolbox.camera.core.b.s.addAndGet(1));
        return;
    L8:
        if (r3 != 180) goto L12;
        goto L9
    }

    static /* synthetic */ byte[] z(f r0) {
        return r0.C;
    }

    protected void L(StreamConfigurationMap r7) {
        this.F.clear();
        Size[] r8 = r7.getOutputSizes(256);
        int r0 = r8.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        Size r2 = r8[r1];
        this.F.add(new CameraDataUtils.b(r2.getWidth(), r2.getHeight()));
        r1 = r1 + 1;
        goto L3
    }

    protected void M(StreamConfigurationMap r7) {
        this.E.clear();
        Size[] r8 = r7.getOutputSizes(SurfaceTexture.class);
        int r0 = r8.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        Size r2 = r8[r1];
        this.E.add(new CameraDataUtils.b(r2.getWidth(), r2.getHeight()));
        r1 = r1 + 1;
        goto L3
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void a(h r1) {
        super.a(r1);
        J();
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void b() {
        J();
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void c() {
        com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "CameraObject.release. cameraFacing=" + this.b.d());
        Object r0 = this.c;
        monitor-enter(r0);
        X();     // Catch: Throwable -> L17
        CameraDevice r1 = this.u;     // Catch: Throwable -> L17
        if (r1 == null) goto L7;
        r1.close();     // Catch: Throwable -> L17
        this.u = null;     // Catch: Throwable -> L17
    L7:
        ImageReader r2 = this.B;     // Catch: Throwable -> L17
        if (r2 == null) goto L10;
        r2.close();     // Catch: Throwable -> L17
        this.B = null;     // Catch: Throwable -> L17
    L10:
        this.b.g();     // Catch: Throwable -> L17
        if (this.q == false) goto L15;
        ExecutorService r3 = this.p;     // Catch: Throwable -> L17
        if (r3 == null) goto L15;
        r3.shutdown();     // Catch: Throwable -> L17
    L15:
        com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "releaseCamera -- done");     // Catch: Throwable -> L17
    L19:
        monitor-exit(r0);     // Catch: Throwable -> L24
        j r4 = this.i.get();
        if (r4 == null) goto L30;
        r4.onCameraRelease(this.b.d());
        return;
    L30:
        return;
    L24:
        th = move-exception;
        throw th;
    L17:
        th = move-exception;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "releaseCamera error! " + th);     // Catch: Throwable -> L24
        goto L19
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void d(float r7, float r8, int r9, int r10, boolean r11) {
        Rect r12 = (Rect) this.y.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        int r13 = (int) ((r7 / r9) * r12.height());
        int r14 = (int) ((r8 / r10) * r12.width());
        int r15 = this.l;
        MeteringRectangle r16 = new MeteringRectangle(Math.max(r14 - r15, 0), Math.max(r13 - r15, 0), r15 * 2, r15 * 2, 999);
        if (U() == false) goto L6;
        this.w.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{r16});
        this.w.set(CaptureRequest.CONTROL_MODE, 1);
        this.w.set(CaptureRequest.CONTROL_AF_MODE, 1);
        this.w.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
    L6:
        if (T() == false) goto L8;
        this.w.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{r16});
        this.w.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
    L8:
        R();
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public int e() {
        Object r0 = this.c;
        monitor-enter(r0);
        String[] r1 = this.t.getCameraIdList();     // Catch: Throwable -> L9 CameraAccessException -> L11
        if (r1 == null) goto L13;
        int r2 = r1.length;     // Catch: Throwable -> L9 CameraAccessException -> L11
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r2;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return 0;
    L11:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "getCameraCount error:" + e.getMessage());     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public int g() {
        Object r0 = this.c;
        monitor-enter(r0);
        CameraCharacteristics r1 = this.y;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        int r2 = (int) (((Float) r1.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue() * 10.0f);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return 0;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public int h() {
        Object r0 = this.c;
        monitor-enter(r0);
        int r1 = this.M;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public boolean i() {
        if (this.u == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void j(boolean r4) {
        Object r0 = this.c;
        monitor-enter(r0);
        CaptureRequest.Builder r1 = this.w;     // Catch: Throwable -> L15
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L8:
        if (r4 == false) goto L11;
        CaptureRequest.Key r5 = CaptureRequest.CONTROL_AWB_MODE;     // Catch: Throwable -> L15
        int r2 = 1;     // Catch: Throwable -> L15
    L10:
        r1.set(r5, r2);     // Catch: Throwable -> L15
        R();     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L11:
        r5 = CaptureRequest.CONTROL_AWB_MODE;     // Catch: Throwable -> L15
        r2 = 0;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void k(boolean r1) {
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public long m(CameraDataUtils.a r7) {
        com.ycloud.toolbox.statistics.d r0 = new com.ycloud.toolbox.statistics.d();
        com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "[Camera] open camera, expectWidth=" + r7.b + " expectHeight=" + r7.c + ", displayRotation=" + r7.a + ", resolutionMode=" + r7.d);
        Object r1 = this.c;
        monitor-enter(r1);
    L57:
        th = move-exception;
        throw th;
    L5:
        if (this.v == null) goto L7;
    L10:
        c();     // Catch: Throwable -> L57
        if (this.v == null) goto L13;
    L54:
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "camera already initialized, should release first!");     // Catch: Throwable -> L57
        monitor-exit(r1);     // Catch: Throwable -> L57
        return -1;
    L13:
        if (this.u != null) goto L54;
        if (this.B != null) goto L54;
    L17:
        this.M = 0;     // Catch: Throwable -> L57
        this.L.set(false);     // Catch: Throwable -> L57
    L48:
        th = move-exception;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "[exception] openCamera error! " + th);     // Catch: Throwable -> L57
        this.u = null;     // Catch: Throwable -> L57
        this.b.c = CameraDataUtils.CameraState.CameraStateClosed;     // Catch: Throwable -> L57
        j r8 = this.i.get();     // Catch: Throwable -> L57
        if (r8 == null) goto L53;
        r8.onCameraOpenFail(this.b.d(), "Unable to open camera");     // Catch: Throwable -> L57
    L53:
        return -1;
    L19:
        if (K() == true) goto L23;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "can not choose camera by facing!");     // Catch: Throwable -> L48
        monitor-exit(r1);     // Catch: Throwable -> L57
        return -1;
    L23:
        this.d = r7.b;     // Catch: Throwable -> L48
        this.e = r7.c;     // Catch: Throwable -> L48
        this.f = r7.a;     // Catch: Throwable -> L48
        this.g = r7.d;     // Catch: Throwable -> L48
        StreamConfigurationMap r9 = (StreamConfigurationMap) this.y.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);     // Catch: Throwable -> L48
        if (r9 != null) goto L28;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "Failed to get configuration map: " + this.x);     // Catch: Throwable -> L48
        monitor-exit(r1);     // Catch: Throwable -> L57
        return -1;
    L28:
        P(r9);     // Catch: Throwable -> L48
        CameraDataUtils.b r2 = this.G;     // Catch: Throwable -> L48
        if (r2.a != 0) goto L31;
    L45:
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "No preview size for facing:" + this.b.d());     // Catch: Throwable -> L48
        monitor-exit(r1);     // Catch: Throwable -> L57
        return -1;
    L31:
        if (r2.b == 0) goto L45;
        Q(r9);     // Catch: Throwable -> L48
        O();     // Catch: Throwable -> L48
        N();     // Catch: Throwable -> L48
        if (V() == true) goto L38;
        com.ycloud.toolbox.log.c.e("Camera2ObjectImpl", "open camera failed for facing:" + this.b.d());     // Catch: Throwable -> L48
        monitor-exit(r1);     // Catch: Throwable -> L57
        return -1;
    L38:
        Y();     // Catch: Throwable -> L48
        com.ycloud.toolbox.log.c.l("Camera2ObjectImpl", "openCamera success!!!, " + this.b.toString());     // Catch: Throwable -> L48
        monitor-exit(r1);     // Catch: Throwable -> L57
        com.ycloud.toolbox.log.c.j(this, "[camera] open camera2 cost:  " + r0.a());
        j r10 = this.i.get();
        if (r10 == null) goto L44;
        r10.onCameraPreviewParameter(this.b.d(), this.b);
    L44:
        return this.b.e();
    L7:
        if (this.u != null) goto L10;
        if (this.B == null) goto L17;
        goto L10
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void s(int r1) {
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public boolean t(CameraDataUtils.FlashMode r2) {
        return S(r2, this.w);
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void w(int r7) {
        Object r0 = this.c;
        monitor-enter(r0);
        CameraCharacteristics r1 = this.y;     // Catch: Throwable -> L14
        if (r1 == null) goto L12;
        Rect r2 = (Rect) r1.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);     // Catch: Throwable -> L14
        int r3 = ((Float) this.y.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).intValue() * 10;     // Catch: Throwable -> L14
        if (r7 <= r3) goto L9;
        r7 = r3;
    L11:
        int r4 = r2.width() / r3;     // Catch: Throwable -> L14
        int r5 = r2.height() / r3;     // Catch: Throwable -> L14
        int r6 = r2.width() - r4;     // Catch: Throwable -> L14
        int r8 = (r6 / 100) * r7;     // Catch: Throwable -> L14
        int r9 = ((r2.height() - r5) / 100) * r7;     // Catch: Throwable -> L14
        Rect r10 = new Rect(r8, r9, r2.width() - r8, r2.height() - r9);     // Catch: Throwable -> L14
        this.w.set(CaptureRequest.SCALER_CROP_REGION, r10);     // Catch: Throwable -> L14
        this.M = r7;     // Catch: Throwable -> L14
        R();     // Catch: Throwable -> L14
        goto L12
    L9:
        if (r7 >= 0) goto L11;
        r7 = 0;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void x(SurfaceTexture r3) {
        Object r0 = this.c;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.A.get() != r3) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        Surface r1 = this.z;     // Catch: Throwable -> L14
        if (r1 == null) goto L11;
        r1.release();     // Catch: Throwable -> L14
        this.z = null;     // Catch: Throwable -> L14
    L11:
        this.A = new WeakReference(r3);     // Catch: Throwable -> L14
        this.z = new Surface(r3);     // Catch: Throwable -> L14
        W();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    @Override // com.ycloud.toolbox.camera.core.b
    public void y(TakePictureParam r1) {
    }
}
