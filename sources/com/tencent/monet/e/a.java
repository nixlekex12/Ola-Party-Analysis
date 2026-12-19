package com.tencent.monet.e;

import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes4.dex */
public class a extends Handler {
    private final Semaphore a;

    /* JADX INFO: renamed from: com.tencent.monet.e.a$a, reason: collision with other inner class name */
    class RunnableC0617a implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ a b;

        RunnableC0617a(a r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
            a.a(this.b).release();
        }
    }

    public class b {
        private float[] a;
        private float[] b;
        private float[] c;
        private float[] d;
        private float[] e;
        private C0618a f;
        private int g;
        private float h;
        private float i;
        private float j;
        private float k;
        private float l;
        private float m;
        private float n;
        private float o;
        private boolean p;
        private boolean q;

        /* JADX INFO: renamed from: com.tencent.monet.e.a$b$a, reason: collision with other inner class name */
        public class C0618a {
            public float[] a;
            public float[] b;
            final /* synthetic */ b c;

            public C0618a(b r1) {
                this.c = r1;
            }
        }

        public b() {
            this.a = new float[16];
            this.b = new float[16];
            this.c = new float[16];
            this.d = new float[16];
            this.e = new float[16];
            this.f = new C0618a(this);
            this.g = 1;
            this.h = 0.7f;
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            this.n = 1.5f;
            this.o = 1.0f;
            this.p = true;
            this.q = false;
            h();
        }

        private void h() {
            C0618a r0 = this.f;
            r0.a = new float[16];
            r0.b = new float[16];
            Matrix.setIdentityM(this.a, 0);
            Matrix.setIdentityM(this.c, 0);
            Matrix.setIdentityM(this.b, 0);
            Matrix.setIdentityM(this.f.a, 0);
            Matrix.setIdentityM(this.f.b, 0);
            com.tencent.monet.e.b.f("Monet[MonetVRCamera.java]", "initMatrix, set matrix to the identity matrix");
        }

        private void i() {
            float r2 = this.i;
            float r3 = this.j;
            float r4 = this.k;
            float r5 = this.l;
            float r6 = this.m;
            Matrix.setIdentityM(this.d, 0);
            Matrix.setLookAtM(this.d, 0, r2, r3, r4, r5, r6, -1.0f, 0.0f, 1.0f, 0.0f);
            float[] r7 = new float[16];
            Matrix.setIdentityM(r7, 0);
            Matrix.multiplyMM(r7, 0, this.a, 0, this.b, 0);
            Matrix.multiplyMM(r7, 0, this.c, 0, r7, 0);
            Matrix.multiplyMM(r7, 0, this.d, 0, r7, 0);
            System.arraycopy(r7, 0, this.d, 0, 16);
            this.p = false;
        }

        protected float a() {
            return this.o * this.h;
        }

        public C0618a b(@NonNull float[] r8) {
            if (r8.length == 16) goto L7;
            com.tencent.monet.e.b.c("Monet[MonetVRCamera.java]", "the length of modelPosition is wrong.");
            return null;
        L7:
            if (this.p == false) goto L10;
            i();
        L10:
            if (this.q == true) goto L12;
            f();
        L12:
            Matrix.multiplyMM(this.f.a, 0, this.d, 0, r8, 0);
            C0618a r9 = this.f;
            Matrix.multiplyMM(r9.b, 0, this.e, 0, r9.a, 0);
            return this.f;
        }

        public void c(int r1) {
            this.g = r1;
        }

        public void d(int r9, float r10) {
            if (r9 != 1) goto L5;
            Matrix.setIdentityM(this.c, 0);
            Matrix.rotateM(this.c, 0, r10, 1.0f, 0.0f, 0.0f);
        L6:
            this.p = true;
            return;
        L5:
            Matrix.setIdentityM(this.b, 0);
            Matrix.rotateM(this.b, 0, -r10, 0.0f, 0.0f, 1.0f);
            goto L6
        }

        public void e(int r2, int r3) {
            if (r3 <= 0) goto L7;
            if (r2 <= 0) goto L8;
            this.n = (r2 * 1.0f) / r3;
            f();
            return;
        L8:
            return;
        }

        protected void f() {
            if (this.g != 1) goto L5;
            float r1 = this.n;
            float[] r5 = this.e;
            Matrix.frustumM(r5, 0, (-r1) / 2.0f, r1 / 2.0f, -0.5f, 0.5f, a(), 500.0f);
        L6:
            this.q = true;
            return;
        L5:
            Matrix.orthoM(this.e, 0, -1.0f, 1.0f, -1.0f, 1.0f, a(), 500.0f);
            goto L6
        }

        public void g(@NonNull float[] r4) {
            if (r4.length == 16) goto L5;
            return;
        L5:
            System.arraycopy(r4, 0, this.a, 0, 16);
            this.p = true;
        }
    }

    public a(Looper r3) {
        super(r3);
        this.a = new Semaphore(0);
        com.tencent.monet.e.b.f("MonetHandler", "MonetHandler, looper=" + r3);
    }

    static /* synthetic */ Semaphore a(a r0) {
        return r0.a;
    }

    public synchronized void b(@NonNull Runnable r2) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (post(new RunnableC0617a(this, r2)) == true) goto L16;
        com.tencent.monet.e.b.c("MonetHandler", "post runnable failed!");     // Catch: Throwable -> L12
        throw new IllegalStateException("postSync failed!");     // Catch: Throwable -> L12
    L16:
        this.a.acquire();     // Catch: Exception -> L7 Throwable -> L12
    L8:
        monitor-exit(this);
        return;
    L7:
        com.tencent.monet.e.b.c("MonetHandler", "post runnable failed!");     // Catch: Throwable -> L12
        goto L8
    }
}
