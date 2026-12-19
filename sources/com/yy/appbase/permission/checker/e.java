package com.yy.appbase.permission.checker;

import android.content.Context;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes5.dex */
class e implements k {
    private static volatile a a;

    private static class a implements k, com.yy.framework.core.t {
        private static final Camera.PreviewCallback d = null;
        private static final SurfaceHolder.Callback f = null;
        private volatile SurfaceHolder a;
        private volatile boolean b;
        private volatile boolean c;

        /* JADX INFO: renamed from: com.yy.appbase.permission.checker.e$a$a, reason: collision with other inner class name */
        class C0751a implements Camera.PreviewCallback {
            C0751a() {
            }

            @Override // android.hardware.Camera.PreviewCallback
            public void onPreviewFrame(byte[] r1, Camera r2) {
            }
        }

        class b implements SurfaceHolder.Callback {
            b() {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder r1, int r2, int r3, int r4) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder r1) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder r1) {
            }
        }

        static {
            d = new C0751a();
            f = new b();
        }

        a(Context r3) {
            this.b = true;
            z.i().p(com.yy.framework.core.e.e, this);
            this.a = new SurfaceView(r3).getHolder();
            this.a.addCallback(f);
        }

        @Override // com.yy.appbase.permission.checker.k
        public synchronized boolean a() throws Throwable {
            monitor-enter(this);
        L27:
            th = move-exception;
            throw th;
        L4:
            if (this.c == false) goto L42;
            boolean r0 = this.b;     // Catch: Throwable -> L27
            monitor-exit(this);
            return r0;
        L42:
            Camera r2 = Camera.open();     // Catch: Throwable -> L14
            r2.setParameters(r2.getParameters());     // Catch: Throwable -> L31
            r2.setPreviewDisplay(this.a);     // Catch: Throwable -> L31
            r2.setPreviewCallback(d);     // Catch: Throwable -> L31
            r2.startPreview();     // Catch: Throwable -> L31
            this.b = true;     // Catch: Throwable -> L31
            r2.stopPreview();     // Catch: Throwable -> L30
            r2.setPreviewDisplay(null);     // Catch: Throwable -> L30
        L12:
            r2.setPreviewCallback(null);     // Catch: Throwable -> L30
            r2.release();     // Catch: Throwable -> L30
        L39:
            this.b = false;     // Catch: Throwable -> L23
            if (r2 == null) goto L20;
            r2.stopPreview();     // Catch: Throwable -> L30
            r2.setPreviewDisplay(null);     // Catch: Throwable -> L30
            goto L12
        L23:
            th = move-exception;
            if (r2 != null) goto L37;
        L26:
            throw th;     // Catch: Throwable -> L27
        L37:
            r2.stopPreview();     // Catch: Throwable -> L32
            r2.setPreviewDisplay(null);     // Catch: Throwable -> L32
            r2.setPreviewCallback(null);     // Catch: Throwable -> L32
            r2.release();     // Catch: Throwable -> L32
        L14:
            r2 = null;
        L20:
            this.c = true;     // Catch: Throwable -> L27
            boolean r1 = this.b;     // Catch: Throwable -> L27
            monitor-exit(this);
            return r1;
        }

        @Override // com.yy.framework.core.t
        public void notify(y r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.a != com.yy.framework.core.e.e) goto L15;
            Object r4 = r3.b;
            if ((r4 instanceof Boolean) == true) goto L9;
            return;
        L9:
            if (((Boolean) r4).booleanValue() == true) goto L14;
            this.c = false;
            return;
        L14:
            return;
        }
    }

    e(Context r2) {
        if (a != null) goto L6;
        a = new a(r2);
        return;
    }

    @Override // com.yy.appbase.permission.checker.k
    public boolean a() throws Throwable {
        return a.a();
    }
}
