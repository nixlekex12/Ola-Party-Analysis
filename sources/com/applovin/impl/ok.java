package com.applovin.impl;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public final class ok extends GLSurfaceView {
    private final CopyOnWriteArrayList a;
    private final SensorManager b;
    private final Sensor c;
    private final ug d;
    private final Handler f;
    private final ko g;
    private final zi h;
    private SurfaceTexture i;
    private Surface j;
    private boolean k;
    private boolean l;
    private boolean m;

    final class a implements GLSurfaceView.Renderer, ko.a, ug.a {
        private final zi a;
        private final float[] b;
        private final float[] c;
        private final float[] d;
        private final float[] e;
        private final float[] f;
        private float g;
        private float h;
        private final float[] i;
        private final float[] j;
        final /* synthetic */ ok k;

        public a(ok r5, zi r6) {
            this.k = r5;
            this.b = new float[16];
            this.c = new float[16];
            float[] r0 = new float[16];
            this.d = r0;
            float[] r1 = new float[16];
            this.e = r1;
            float[] r2 = new float[16];
            this.f = r2;
            this.i = new float[16];
            this.j = new float[16];
            this.a = r6;
            Matrix.setIdentityM(r0, 0);
            Matrix.setIdentityM(r1, 0);
            Matrix.setIdentityM(r2, 0);
            this.h = 3.1415927f;
        }

        private float a(float r5) {
            if (r5 > 1.0f) goto L5;
            return 90.0f;
        L5:
            return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) r5))) * 2.0d);
        }

        private void a() {
            Matrix.setRotateM(this.e, 0, -this.g, (float) Math.cos(this.h), (float) Math.sin(this.h), 0.0f);
        }

        @Override // com.applovin.impl.ko.a
        public synchronized void a(PointF r8) {
            monitor-enter(this);
            this.g = r8.y;     // Catch: Throwable -> L6
            a();     // Catch: Throwable -> L6
            Matrix.setRotateM(this.f, 0, -r8.x, 0.0f, 1.0f, 0.0f);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // com.applovin.impl.ug.a
        public synchronized void a(float[] r4, float r5) {
            monitor-enter(this);
            float[] r0 = this.d;     // Catch: Throwable -> L6
            System.arraycopy(r4, 0, r0, 0, r0.length);     // Catch: Throwable -> L6
            this.h = -r5;     // Catch: Throwable -> L6
            a();     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 r13) {
            monitor-enter(this);
            Matrix.multiplyMM(this.j, 0, this.d, 0, this.f, 0);     // Catch: Throwable -> L7
            Matrix.multiplyMM(this.i, 0, this.e, 0, this.j, 0);     // Catch: Throwable -> L7
            monitor-exit(this);     // Catch: Throwable -> L7
            Matrix.multiplyMM(this.c, 0, this.b, 0, this.i, 0);
            this.a.a(this.c, false);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.applovin.impl.ko.a
        public boolean onSingleTapUp(MotionEvent r1) {
            return this.k.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 r7, int r8, int r9) {
            GLES20.glViewport(0, 0, r8, r9);
            float r3 = r8 / r9;
            Matrix.perspectiveM(this.b, 0, a(r3), r3, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 r1, EGLConfig r2) {
            monitor-enter(this);
            ok.a(this.k, this.a.b());     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    public interface b {
        void a(Surface r1);

        void b(Surface r1);
    }

    public ok(Context r2) {
        this(r2, null);
    }

    public ok(Context r6, AttributeSet r7) {
        super(r6, r7);
        this.a = new CopyOnWriteArrayList();
        this.f = new Handler(Looper.getMainLooper());
        SensorManager r8 = (SensorManager) a1.a(r6.getSystemService("sensor"));
        this.b = r8;
        if (yp.a < 18) goto L5;
        Sensor r0 = r8.getDefaultSensor(15);
    L6:
        if (r0 != null) goto L8;
        r0 = r8.getDefaultSensor(11);
    L8:
        this.c = r0;
        zi r9 = new zi();
        this.h = r9;
        a r1 = new a(this, r9);
        ko r10 = new ko(r6, r1, 25.0f);
        this.g = r10;
        this.d = new ug(((WindowManager) a1.a((WindowManager) r6.getSystemService("window"))).getDefaultDisplay(), new ug.a[]{r10, r1});
        this.k = true;
        setEGLContextClientVersion(2);
        setRenderer(r1);
        setOnTouchListener(r10);
        return;
    L5:
        r0 = null;
        goto L6
    }

    private /* synthetic */ void a() {
        Surface r0 = this.j;
        if (r0 == null) goto L8;
        Iterator r1 = this.a.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        ((b) r1.next()).a(r0);
    L8:
        a(this.i, r0);
        this.i = null;
        this.j = null;
    }

    private /* synthetic */ void a(SurfaceTexture r5) {
        SurfaceTexture r0 = this.i;
        Surface r1 = this.j;
        Surface r2 = new Surface(r5);
        this.i = r5;
        this.j = r2;
        Iterator r6 = this.a.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        ((b) r6.next()).b(r2);
        goto L4
    L6:
        a(r0, r1);
    }

    private static void a(SurfaceTexture r0, Surface r1) {
        if (r0 == null) goto L4;
        r0.release();
    L4:
        if (r1 == null) goto L7;
        r1.release();
        return;
    }

    static /* synthetic */ void a(ok r0, SurfaceTexture r1) {
        r0.b(r1);
    }

    private void b() {
        if (this.k == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        Sensor r2 = this.c;
        if (r2 != null) goto L11;
        return;
    L11:
        if (r0 == this.m) goto L19;
        if (r0 == false) goto L15;
        this.b.registerListener(this.d, r2, 0);
    L16:
        this.m = r0;
        return;
    L15:
        this.b.unregisterListener(this.d);
        goto L16
    L19:
        return;
    L5:
        if (this.l == false) goto L7;
        r0 = true;
        goto L8
    }

    private void b(final SurfaceTexture r3) {
        this.f.post(new y10(this, r3));
    }

    public static /* synthetic */ void b(ok r0, SurfaceTexture r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void c(ok r0) {
        r0.a();
    }

    public void a(b r2) {
        this.a.add(r2);
    }

    public void b(b r2) {
        this.a.remove(r2);
    }

    public t2 getCameraMotionListener() {
        return this.h;
    }

    public vq getVideoFrameMetadataListener() {
        return this.h;
    }

    @Nullable
    public Surface getVideoSurface() {
        return this.j;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.post(new z10(this));
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.l = false;
        b();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.l = true;
        b();
    }

    public void setDefaultStereoMode(int r2) {
        this.h.a(r2);
    }

    public void setUseSensorRotation(boolean r1) {
        this.k = r1;
        b();
    }
}
