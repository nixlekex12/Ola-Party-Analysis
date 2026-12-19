package com.yy.videoplayer.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes10.dex */
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener, View.OnLayoutChangeListener {
    private static final k m = null;
    private final WeakReference<GLTextureView> a;
    private j b;
    private n c;
    private boolean d;
    private f f;
    private g g;
    private h h;
    private l i;
    private int j;
    private int k;
    private boolean l;

    static /* synthetic */ class a {
    }

    private abstract class b implements f {
        protected int[] a;
        final /* synthetic */ GLTextureView b;

        public b(GLTextureView r1, int[] r2) {
            this.b = r1;
            this.a = b(r2);
        }

        private int[] b(int[] r6) {
            if (GLTextureView.c(this.b) != 2) goto L5;
        L7:
            int r0 = r6.length;
            int[] r2 = new int[r0 + 2];
            int r3 = r0 - 1;
            System.arraycopy(r6, 0, r2, 0, r3);
            r2[r3] = 12352;
            if (GLTextureView.c(this.b) != 2) goto L10;
            r2[r0] = 4;
        L11:
            r2[r0 + 1] = 12344;
            return r2;
        L10:
            r2[r0] = 64;
            goto L11
        L5:
            if (GLTextureView.c(this.b) == 3) goto L7;
            return r6;
        }

        abstract EGLConfig a(EGL10 r1, EGLDisplay r2, EGLConfig[] r3);

        @Override // com.yy.videoplayer.view.GLTextureView.f
        public EGLConfig chooseConfig(EGL10 r9, EGLDisplay r10) {
            int[] r0 = new int[1];
            if (r9.eglChooseConfig(r10, this.a, null, 0, r0) == false) goto L18;
            int r5 = r0[0];
            if (r5 <= 0) goto L16;
            EGLConfig[] r7 = new EGLConfig[r5];
            if (r9.eglChooseConfig(r10, this.a, r7, r5, r0) == false) goto L14;
            EGLConfig r11 = a(r9, r10, r7);
            if (r11 == null) goto L12;
            return r11;
        L12:
            throw new IllegalArgumentException("No config chosen");
        L14:
            throw new IllegalArgumentException("eglChooseConfig#2 failed");
        L16:
            throw new IllegalArgumentException("No configs match configSpec");
        L18:
            throw new IllegalArgumentException("eglChooseConfig failed");
        }
    }

    private class c extends b {
        private int[] c;
        protected int d;
        protected int e;
        protected int f;
        protected int g;
        protected int h;
        protected int i;
        final /* synthetic */ GLTextureView j;

        public c(GLTextureView r5, int r6, int r7, int r8, int r9, int r10, int r11) {
            this.j = r5;
            super(r5, new int[]{12324, r6, 12323, r7, 12322, r8, 12321, r9, 12325, r10, 12326, r11, 12344});
            this.c = new int[1];
            this.d = r6;
            this.e = r7;
            this.f = r8;
            this.g = r9;
            this.h = r10;
            this.i = r11;
        }

        private int c(EGL10 r2, EGLDisplay r3, EGLConfig r4, int r5, int r6) {
            if (r2.eglGetConfigAttrib(r3, r4, r5, this.c) == true) goto L5;
            return r6;
        L5:
            return this.c[0];
        }

        @Override // com.yy.videoplayer.view.GLTextureView.b
        public EGLConfig a(EGL10 r13, EGLDisplay r14, EGLConfig[] r15) {
            int r0 = r15.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L18;
            EGLConfig r8 = r15[r1];
            int r9 = c(r13, r14, r8, 12325, 0);
            int r2 = c(r13, r14, r8, 12326, 0);
            if (r9 < this.h) goto L17;
            if (r2 < this.i) goto L17;
            int r10 = c(r13, r14, r8, 12324, 0);
            int r11 = c(r13, r14, r8, 12323, 0);
            int r12 = c(r13, r14, r8, 12322, 0);
            int r3 = c(r13, r14, r8, 12321, 0);
            if (r10 != this.d) goto L17;
            if (r11 != this.e) goto L17;
            if (r12 != this.f) goto L17;
            if (r3 != this.g) goto L17;
            return r8;
        L17:
            r1 = r1 + 1;
            goto L3
        L18:
            return null;
        }
    }

    private class d implements g {
        private int a;
        final /* synthetic */ GLTextureView b;

        private d(GLTextureView r1) {
            this.b = r1;
            this.a = 12440;
        }

        /* synthetic */ d(GLTextureView r1, a r2) {
            this(r1);
        }

        @Override // com.yy.videoplayer.view.GLTextureView.g
        public EGLContext createContext(EGL10 r4, EGLDisplay r5, EGLConfig r6) {
            int[] r0 = {this.a, GLTextureView.c(this.b), 12344};
            EGLContext r1 = EGL10.EGL_NO_CONTEXT;
            if (GLTextureView.c(this.b) != 0) goto L7;
            r0 = null;
        L7:
            return r4.eglCreateContext(r5, r6, r1, r0);
        }

        @Override // com.yy.videoplayer.view.GLTextureView.g
        public void destroyContext(EGL10 r3, EGLDisplay r4, EGLContext r5) {
            if (r3.eglDestroyContext(r4, r5) == true) goto L6;
            com.yy.videoplayer.utils.n.c(this, "GLTextureView", "display:" + r4 + " context: " + r5);
            i.k("eglDestroyContex", r3.eglGetError());
            return;
        }
    }

    private static class e implements h {
        private e() {
        }

        /* synthetic */ e(a r1) {
            this();
        }

        @Override // com.yy.videoplayer.view.GLTextureView.h
        public EGLSurface createWindowSurface(EGL10 r2, EGLDisplay r3, EGLConfig r4, Object r5) {
            return r2.eglCreateWindowSurface(r3, r4, r5, null);
        L5:
            e = move-exception;
            com.yy.videoplayer.utils.n.d(this, "GLTextureView", "eglCreateWindowSurface", new Object[]{e});
            return null;
        }

        @Override // com.yy.videoplayer.view.GLTextureView.h
        public void destroySurface(EGL10 r1, EGLDisplay r2, EGLSurface r3) {
            r1.eglDestroySurface(r2, r3);
        }
    }

    public interface f {
        EGLConfig chooseConfig(EGL10 r1, EGLDisplay r2);
    }

    public interface g {
        EGLContext createContext(EGL10 r1, EGLDisplay r2, EGLConfig r3);

        void destroyContext(EGL10 r1, EGLDisplay r2, EGLContext r3);
    }

    public interface h {
        EGLSurface createWindowSurface(EGL10 r1, EGLDisplay r2, EGLConfig r3, Object r4);

        void destroySurface(EGL10 r1, EGLDisplay r2, EGLSurface r3);
    }

    private static class i {
        private WeakReference<GLTextureView> a;
        EGL10 b;
        EGLDisplay c;
        EGLSurface d;
        EGLConfig e;
        EGLContext f;

        public i(WeakReference<GLTextureView> r1) {
            this.a = r1;
        }

        private void d() {
            EGLSurface r0 = this.d;
            if (r0 == null) goto L11;
            EGLSurface r1 = EGL10.EGL_NO_SURFACE;
            if (r0 == r1) goto L12;
            this.b.eglMakeCurrent(this.c, r1, r1, EGL10.EGL_NO_CONTEXT);
            GLTextureView r2 = this.a.get();
            if (r2 == null) goto L9;
            GLTextureView.f(r2).destroySurface(this.b, this.c, this.d);
        L9:
            this.d = null;
            return;
        L12:
            return;
        }

        public static String f(String r1, int r2) {
            return r1 + " failed: " + r2;
        }

        public static void g(String r0, String r1, int r2) {
            com.yy.videoplayer.utils.n.p("GLTextureView", "GLTextureView", f(r1, r2));
        }

        private void j(String r2) {
            k(r2, this.b.eglGetError());
        }

        public static void k(String r0, int r1) {
            throw new RuntimeException(f(r0, r1));
        }

        GL a() {
            GL r0 = this.f.getGL();
            GLTextureView r1 = this.a.get();
            if (r1 != null) goto L5;
            return r0;
        L5:
            if (GLTextureView.g(r1) == null) goto L8;
            r0 = GLTextureView.g(r1).wrap(r0);
        L8:
            if ((GLTextureView.h(r1) & 3) == 0) goto L18;
            int r2 = 0;
            m r3 = null;
            if ((GLTextureView.h(r1) & 1) == 0) goto L13;
            r2 = 1;
        L13:
            if ((GLTextureView.h(r1) & 2) == 0) goto L16;
            r3 = new m();
        L16:
            return GLDebugHelper.wrap(r0, r2, r3);
        L18:
            return r0;
        }

        public boolean b() {
            com.yy.videoplayer.utils.n.p(this, "GLTextureView", "createSurface()  tid=" + Thread.currentThread().getId());
            if (this.b == null) goto L32;
            if (this.c == null) goto L30;
            if (this.e == null) goto L28;
            d();
            GLTextureView r0 = this.a.get();
            if (r0 == null) goto L11;
            EGLSurface r1 = GLTextureView.f(r0).createWindowSurface(this.b, this.c, this.e, r0.getSurfaceTexture());
        L12:
            this.d = r1;
            EGLSurface r2 = this.d;
            if (r2 == null) goto L24;
            if (r2 == EGL10.EGL_NO_SURFACE) goto L24;
            if (this.b.eglMakeCurrent(this.c, r2, r2, this.f) == true) goto L21;
            g("EGLHelper", "eglMakeCurrent", this.b.eglGetError());
            return false;
        L21:
            return true;
        L24:
            if (this.b.eglGetError() != 12299) goto L26;
            com.yy.videoplayer.utils.n.c(this, "GLTextureView", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
        L26:
            return false;
        L11:
            r1 = null;
            goto L12
        L28:
            throw new RuntimeException("mEglConfig not initialized");
        L30:
            throw new RuntimeException("eglDisplay not initialized");
        L32:
            throw new RuntimeException("egl not initialized");
        }

        public void c() {
            com.yy.videoplayer.utils.n.p(this, "GLTextureView", "destroySurface()  tid=" + Thread.currentThread().getId());
            d();
        }

        public void e() {
            com.yy.videoplayer.utils.n.p(this, "GLTextureView", "finish() tid=" + Thread.currentThread().getId());
            if (this.f == null) goto L8;
            GLTextureView r0 = this.a.get();
            if (r0 == null) goto L7;
            GLTextureView.e(r0).destroyContext(this.b, this.c, this.f);
        L7:
            this.f = null;
        L8:
            EGLDisplay r1 = this.c;
            if (r1 == null) goto L12;
            this.b.eglTerminate(r1);
            this.c = null;
            return;
        }

        public void h() {
            com.yy.videoplayer.utils.n.p(this, "GLTextureView", "start() tid=" + Thread.currentThread().getId());
            EGL10 r0 = (EGL10) EGLContext.getEGL();
            this.b = r0;
            EGLDisplay r1 = r0.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.c = r1;
            if (r1 == EGL10.EGL_NO_DISPLAY) goto L20;
            if (this.b.eglInitialize(r1, new int[2]) == false) goto L18;
            GLTextureView r2 = this.a.get();
            if (r2 != null) goto L9;
            this.e = null;
            this.f = null;
        L10:
            EGLContext r3 = this.f;
            if (r3 != null) goto L13;
        L14:
            this.f = null;
            j("createContext");
        L15:
            com.yy.videoplayer.utils.n.p(this, "GLTextureView", "createContext " + this.f + " tid=" + Thread.currentThread().getId());
            this.d = null;
            return;
        L13:
            if (r3 != EGL10.EGL_NO_CONTEXT) goto L15;
        L9:
            this.e = GLTextureView.d(r2).chooseConfig(this.b, this.c);
            this.f = GLTextureView.e(r2).createContext(this.b, this.c, this.e);
            goto L10
        L18:
            throw new RuntimeException("eglInitialize failed");
        L20:
            throw new RuntimeException("eglGetDisplay failed");
        }

        public int i() {
            if (this.b.eglSwapBuffers(this.c, this.d) == false) goto L5;
            return 12288;
        L5:
            return this.b.eglGetError();
        }
    }

    static class j extends Thread {
        private boolean a;
        private boolean b;
        private boolean c;
        private boolean d;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private boolean l;
        private int m;
        private int n;
        private int o;
        private boolean p;
        private boolean q;
        private boolean r;
        private ArrayList<Runnable> s;
        private boolean t;
        private i u;
        private WeakReference<GLTextureView> v;

        j(WeakReference<GLTextureView> r3) {
            super("\u200bcom.yy.videoplayer.view.GLTextureView$GLThread");
            this.s = new ArrayList();
            this.t = true;
            this.m = 0;
            this.n = 0;
            this.p = true;
            this.o = 1;
            this.q = false;
            this.v = r3;
        }

        static /* synthetic */ boolean b(j r0, boolean r1) {
            r0.b = r1;
            return r1;
        }

        private void d() throws InterruptedException {
            this.u = new i(this.v);
            this.i = false;
            this.j = false;
            this.q = false;
            boolean r3 = false;
            boolean r4 = false;
            boolean r5 = false;
            GL10 r6 = null;
            boolean r7 = false;
            boolean r8 = false;
            boolean r9 = false;
            boolean r10 = false;
            int r11 = 0;
            int r12 = 0;
            Runnable r13 = null;
            boolean r14 = false;
        L167:
            k r15 = GLTextureView.i();     // Catch: Throwable -> L148
            monitor-enter(r15);     // Catch: Throwable -> L148
        L166:
        L145:
            th = move-exception;
            throw th;     // Catch: Throwable -> L148
        L6:
            if (this.a == true) goto L7;
            if (this.s.isEmpty() == false) goto L21;
            boolean r2 = this.d;     // Catch: Throwable -> L145
            boolean r0 = this.c;     // Catch: Throwable -> L145
            if (r2 == r0) goto L25;
            this.d = r0;     // Catch: Throwable -> L145
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L145
            boolean r16 = r0;
            com.yy.videoplayer.utils.n.e(this, "GLTextureView", "mPaused is now " + this.d + " tid=" + getId());     // Catch: Throwable -> L145
        L27:
            if (this.l == false) goto L29;
            k();     // Catch: Throwable -> L145
            j();     // Catch: Throwable -> L145
            this.l = false;     // Catch: Throwable -> L145
            r5 = true;
        L30:
            if (r3 == false) goto L32;
            k();     // Catch: Throwable -> L145
            j();     // Catch: Throwable -> L145
            r3 = false;
        L32:
            if (r16 == true) goto L34;
        L36:
            if (r16 == false) goto L46;
            if (this.i == false) goto L46;
            GLTextureView r1 = this.v.get();     // Catch: Throwable -> L145
            if (r1 != null) goto L42;
            boolean r17 = false;
        L43:
            if (r17 == true) goto L46;
            j();     // Catch: Throwable -> L145
            goto L46
        L42:
            r17 = GLTextureView.j(r1);     // Catch: Throwable -> L145
        L46:
            if (this.f == true) goto L54;
            if (this.h == true) goto L54;
            if (this.j == false) goto L52;
            k();     // Catch: Throwable -> L145
        L52:
            this.h = true;     // Catch: Throwable -> L145
            this.g = false;     // Catch: Throwable -> L145
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L145
        L54:
            if (this.f == true) goto L56;
        L58:
            if (r4 == false) goto L61;
            this.q = false;     // Catch: Throwable -> L145
            this.r = true;     // Catch: Throwable -> L145
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L145
            r4 = false;
        L61:
            if (f() == false) goto L144;
            if (this.i == true) goto L73;
            if (r5 == false) goto L162;
            r5 = false;
            goto L73
        L162:
            this.u.h();     // Catch: RuntimeException -> L69 Throwable -> L145
        L68:
            this.i = true;     // Catch: Throwable -> L145
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L145
            r7 = true;
        L69:
            e = move-exception;
            GLTextureView.i().a(this);     // Catch: Throwable -> L145
            throw e;     // Catch: Throwable -> L145
        L73:
            if (this.i == false) goto L78;
            if (this.j == true) goto L78;
            this.j = true;     // Catch: Throwable -> L145
            r8 = true;
            r9 = true;
            r10 = true;
        L78:
            if (this.j == false) goto L144;
            if (this.t == false) goto L82;
            r11 = this.m;     // Catch: Throwable -> L145
            r12 = this.n;     // Catch: Throwable -> L145
            this.q = true;     // Catch: Throwable -> L145
            this.t = false;     // Catch: Throwable -> L145
            boolean r18 = false;
            r8 = true;
            r10 = true;
        L83:
            this.p = r18;     // Catch: Throwable -> L145
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L145
            if (this.q == false) goto L86;
            r14 = true;
        L86:
            monitor-exit(r15);     // Catch: Throwable -> L145
            if (r13 != null) goto L88;
            if (r8 == false) goto L110;
            if (this.u.b() == false) goto L101;
            k r19 = GLTextureView.i();     // Catch: Throwable -> L148
            monitor-enter(r19);     // Catch: Throwable -> L148
            this.k = true;     // Catch: Throwable -> L98
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L98
            monitor-exit(r19);     // Catch: Throwable -> L98
            r8 = false;
            goto L110
        L98:
            th = move-exception;
            throw th;     // Catch: Throwable -> L148
        L101:
            k r20 = GLTextureView.i();     // Catch: Throwable -> L148
            monitor-enter(r20);     // Catch: Throwable -> L148
            this.k = true;     // Catch: Throwable -> L107
            this.g = true;     // Catch: Throwable -> L107
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L107
            monitor-exit(r20);     // Catch: Throwable -> L107
            r6 = r6;
            goto L167
        L107:
            th = move-exception;
            throw th;     // Catch: Throwable -> L148
        L110:
            if (r9 == false) goto L112;
            r6 = (GL10) this.u.a();     // Catch: Throwable -> L148
            r9 = false;
        L113:
            if (r7 == false) goto L118;
            com.yy.videoplayer.utils.n.p(this, "GLTextureView", "onSurfaceCreated");     // Catch: Throwable -> L148
            GLTextureView r21 = this.v.get();     // Catch: Throwable -> L148
            if (r21 == null) goto L117;
            GLTextureView.b(r21).onSurfaceCreated(r6, this.u.e);     // Catch: Throwable -> L148
        L117:
            r7 = false;
        L118:
            if (r10 == false) goto L123;
            com.yy.videoplayer.utils.n.p(this, "GLTextureView", "onSurfaceChanged(" + r11 + ", " + r12 + ")");     // Catch: Throwable -> L148
            GLTextureView r22 = this.v.get();     // Catch: Throwable -> L148
            if (r22 == null) goto L122;
            GLTextureView.b(r22).onSurfaceChanged(r6, r11, r12);     // Catch: Throwable -> L148
        L122:
            r10 = false;
        L123:
            GLTextureView r23 = this.v.get();     // Catch: Throwable -> L148
            if (r23 == null) goto L126;
            GLTextureView.b(r23).onDrawFrame(r6);     // Catch: Throwable -> L148
        L126:
            int r24 = this.u.i();     // Catch: Throwable -> L148
            if (r24 == 12288) goto L141;
            if (r24 == 12302) goto L139;
            i.g("GLThread", "eglSwapBuffers", r24);     // Catch: Throwable -> L148
            k r25 = GLTextureView.i();     // Catch: Throwable -> L148
            monitor-enter(r25);     // Catch: Throwable -> L148
            this.g = true;     // Catch: Throwable -> L136
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L136
            monitor-exit(r25);     // Catch: Throwable -> L136
        L136:
            th = move-exception;
            throw th;     // Catch: Throwable -> L148
        L139:
            r3 = true;
        L141:
            if (r14 == false) goto L167;
            r4 = true;
            r14 = false;
            goto L167
        L112:
            r6 = r6;
            goto L113
        L88:
            r13.run();     // Catch: Throwable -> L148
            r6 = r6;
            r13 = null;
            goto L167
        L82:
            r18 = false;
        L144:
            GLTextureView.i().wait();     // Catch: Throwable -> L145
            r6 = r6;
            goto L166
        L56:
            if (this.h == false) goto L58;
            this.h = false;     // Catch: Throwable -> L145
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L145
            goto L58
        L34:
            if (this.j == false) goto L36;
            k();     // Catch: Throwable -> L145
            goto L36
        L29:
            r5 = r5;
            goto L30
        L25:
            r16 = false;
            goto L27
        L21:
            r13 = this.s.remove(0);     // Catch: Throwable -> L145
            r6 = r6;
            goto L86
        L7:
            monitor-exit(r15);     // Catch: Throwable -> L145
            k r26 = GLTextureView.i();
            monitor-enter(r26);
            GLTextureView r27 = this.v.get();     // Catch: Throwable -> L16
            if (r27 == null) goto L13;
            GLTextureView.b(r27).a();     // Catch: Throwable -> L16
        L13:
            k();     // Catch: Throwable -> L16
            j();     // Catch: Throwable -> L16
            com.yy.videoplayer.utils.n.c(this, "[Render  ]", "Exit....");     // Catch: Throwable -> L16
            monitor-exit(r26);     // Catch: Throwable -> L16
            return;
        L16:
            th = move-exception;
            throw th;
        L148:
            th = move-exception;
            monitor-enter(GLTextureView.i());
            GLTextureView r28 = this.v.get();     // Catch: Throwable -> L157
            if (r28 == null) goto L154;
            GLTextureView.b(r28).a();     // Catch: Throwable -> L157
        L154:
            k();     // Catch: Throwable -> L157
            j();     // Catch: Throwable -> L157
            com.yy.videoplayer.utils.n.c(this, "[Render  ]", "Exit....");     // Catch: Throwable -> L157
            throw th;
        L157:
            th = move-exception;
            throw th;
        }

        private boolean f() {
            if (this.d == false) goto L5;
        L17:
            return false;
        L5:
            if (this.f == false) goto L17;
            if (this.g == true) goto L17;
            if (this.m <= 0) goto L17;
            if (this.n <= 0) goto L17;
            if (this.p == false) goto L15;
            return true;
        L15:
            if (this.o != 1) goto L17;
            return true;
        }

        private void j() {
            if (this.i == false) goto L6;
            this.u.e();
            this.i = false;
            GLTextureView.i().a(this);
            return;
        }

        private void k() {
            if (this.j == false) goto L6;
            this.j = false;
            this.u.c();
            return;
        }

        public boolean a() {
            if (this.i == true) goto L5;
        L9:
            return false;
        L5:
            if (this.j == false) goto L9;
            if (f() == false) goto L9;
            return true;
        }

        public int c() {
            k r0 = GLTextureView.i();
            monitor-enter(r0);
            int r1 = this.o;     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public void e(int r2, int r3) {
            k r0 = GLTextureView.i();
            monitor-enter(r0);
            this.m = r2;     // Catch: Throwable -> L22
            this.n = r3;     // Catch: Throwable -> L22
            this.t = true;     // Catch: Throwable -> L22
            this.p = true;     // Catch: Throwable -> L22
            this.r = false;     // Catch: Throwable -> L22
            if (Thread.currentThread() != this) goto L8;
            monitor-exit(r0);     // Catch: Throwable -> L22
            return;
        L8:
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L22
        L10:
            if (this.b == true) goto L20;
            if (this.d == true) goto L20;
            if (this.r == true) goto L20;
            if (a() == false) goto L20;
            GLTextureView.i().wait();     // Catch: InterruptedException -> L19 Throwable -> L22
        L19:
            Thread.currentThread().interrupt();     // Catch: Throwable -> L22
        L20:
            monitor-exit(r0);     // Catch: Throwable -> L22
            return;
        L22:
            th = move-exception;
            throw th;
        }

        public void g() {
            k r0 = GLTextureView.i();
            monitor-enter(r0);
            this.a = true;     // Catch: Throwable -> L13
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L13
        L7:
            if (this.b == true) goto L11;
            GLTextureView.i().wait();     // Catch: InterruptedException -> L10 Throwable -> L13
        L10:
            Thread.currentThread().interrupt();     // Catch: Throwable -> L13
            goto L7
        L11:
            monitor-exit(r0);     // Catch: Throwable -> L13
            return;
        L13:
            th = move-exception;
            throw th;
        }

        public void h() {
            k r0 = GLTextureView.i();
            monitor-enter(r0);
            this.p = true;     // Catch: Throwable -> L8
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            throw th;
        }

        public void i(int r5) {
            if (r5 < 0) goto L14;
            if (r5 > 1) goto L14;
            k r0 = GLTextureView.i();
            monitor-enter(r0);
            com.yy.videoplayer.utils.n.e(this, "GLTextureView", "setRenderMode " + r5);     // Catch: Throwable -> L10
            this.o = r5;     // Catch: Throwable -> L10
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        L14:
            throw new IllegalArgumentException("renderMode");
        }

        public void l() {
            k r0 = GLTextureView.i();
            monitor-enter(r0);
            this.f = true;     // Catch: Throwable -> L17
            this.k = false;     // Catch: Throwable -> L17
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L17
        L7:
            if (this.h == false) goto L15;
            if (this.k == true) goto L15;
            if (this.b == true) goto L15;
            GLTextureView.i().wait();     // Catch: InterruptedException -> L14 Throwable -> L17
        L14:
            Thread.currentThread().interrupt();     // Catch: Throwable -> L17
        L15:
            monitor-exit(r0);     // Catch: Throwable -> L17
            return;
        L17:
            th = move-exception;
            throw th;
        }

        public void m() {
            k r0 = GLTextureView.i();
            monitor-enter(r0);
            this.f = false;     // Catch: Throwable -> L15
            GLTextureView.i().notifyAll();     // Catch: Throwable -> L15
        L7:
            if (this.h == true) goto L13;
            if (this.b == true) goto L13;
            GLTextureView.i().wait();     // Catch: InterruptedException -> L12 Throwable -> L15
        L12:
            Thread.currentThread().interrupt();     // Catch: Throwable -> L15
        L13:
            monitor-exit(r0);     // Catch: Throwable -> L15
            return;
        L15:
            th = move-exception;
            throw th;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName(com.yy.base.taskexecutor.hook.f.f("GLThread " + getId(), "\u200bcom.yy.videoplayer.view.GLTextureView$GLThread"));
            d();     // Catch: InterruptedException -> L9 Throwable -> L5
        L5:
            th = move-exception;
            GLTextureView.i().b(this);
            throw th;
        L4:
            GLTextureView.i().b(this);
        }
    }

    private static class k {
        static {
        }

        private k() {
        }

        /* synthetic */ k(a r1) {
            this();
        }

        public void a(j r1) {
            notifyAll();
        }

        public synchronized void b(j r2) {
            monitor-enter(this);
            j.b(r2, true);     // Catch: Throwable -> L7
            notifyAll();     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    public interface l {
        GL wrap(GL r1);
    }

    static class m extends Writer {
        private StringBuilder a;

        m() {
            this.a = new StringBuilder();
        }

        private void a() {
            if (this.a.length() <= 0) goto L6;
            com.yy.videoplayer.utils.n.a(this, "GLTextureView", this.a.toString());
            StringBuilder r0 = this.a;
            r0.delete(0, r0.length());
            return;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            a();
        }

        @Override // java.io.Writer
        public void write(char[] r4, int r5, int r6) {
            int r0 = 0;
        L3:
            if (r0 >= r6) goto L9;
            char r1 = r4[r5 + r0];
            if (r1 != '\n') goto L7;
            a();
        L8:
            r0 = r0 + 1;
            goto L3
        L7:
            this.a.append(r1);
            goto L8
        }
    }

    public interface n {
        void a();

        void onDrawFrame(GL10 r1);

        void onSurfaceChanged(GL10 r1, int r2, int r3);

        void onSurfaceCreated(GL10 r1, EGLConfig r2);
    }

    private class o extends c {
        final /* synthetic */ GLTextureView k;

        public o(GLTextureView r9, boolean r10) {
            this.k = r9;
            if (r10 == false) goto L5;
            int r6 = 16;
        L6:
            super(r9, 8, 8, 8, 0, r6, 0);
            return;
        L5:
            r6 = 0;
            goto L6
        }
    }

    static {
        m = new k(null);
    }

    public GLTextureView(Context r1) {
        super(r1);
        this.a = new WeakReference(this);
        l();
    }

    public GLTextureView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = new WeakReference(this);
        l();
    }

    static /* synthetic */ n b(GLTextureView r0) {
        return r0.c;
    }

    static /* synthetic */ int c(GLTextureView r0) {
        return r0.k;
    }

    static /* synthetic */ f d(GLTextureView r0) {
        return r0.f;
    }

    static /* synthetic */ g e(GLTextureView r0) {
        return r0.g;
    }

    static /* synthetic */ h f(GLTextureView r0) {
        return r0.h;
    }

    static /* synthetic */ l g(GLTextureView r0) {
        return r0.i;
    }

    static /* synthetic */ int h(GLTextureView r0) {
        return r0.j;
    }

    static /* synthetic */ k i() {
        return m;
    }

    static /* synthetic */ boolean j(GLTextureView r0) {
        return r0.l;
    }

    private void k() {
        if (this.b != null) goto L6;
        return;
    L6:
        throw new IllegalStateException("setRenderer has already been called for this instance.");
    }

    private void l() {
        setSurfaceTextureListener(this);
    }

    protected void finalize() throws Throwable {
        j r0 = this.b;     // Catch: Throwable -> L7
        if (r0 == null) goto L5;
        r0.g();     // Catch: Throwable -> L7
    L5:
        super.finalize();
        return;
    L7:
        th = move-exception;
        super.finalize();
        throw th;
    }

    public int getDebugFlags() {
        return this.j;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.l;
    }

    public int getRenderMode() {
        return this.b.c();
    }

    public void m() {
        this.b.h();
    }

    public void n(int r10, int r11, int r12, int r13, int r14, int r15) {
        setEGLConfigChooser(new c(this, r10, r11, r12, r13, r14, r15));
    }

    public void o(SurfaceTexture r1, int r2, int r3, int r4) {
        this.b.e(r3, r4);
    }

    @Override // android.view.TextureView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.videoplayer.utils.n.e(this, "[Render  ]", "onAttachedToWindow reattach =" + this.d);
        if (this.d == true) goto L5;
    L14:
        this.d = false;
        return;
    L5:
        if (this.c == null) goto L14;
        j r0 = this.b;
        if (r0 == null) goto L9;
        int r1 = r0.c();
    L10:
        j r2 = new j(this.a);
        this.b = r2;
        if (r1 == 1) goto L13;
        r2.i(r1);
    L13:
        com.yy.base.taskexecutor.hook.f.h(this.b, "\u200bcom.yy.videoplayer.view.GLTextureView").start();
        goto L14
    L9:
        r1 = 1;
        goto L10
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        com.yy.videoplayer.utils.n.e(this, "[Render  ]", "onDetachedFromWindow");
        j r0 = this.b;
        if (r0 == null) goto L5;
        r0.g();
    L5:
        this.d = true;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        o(getSurfaceTexture(), 0, r4 - r2, r5 - r3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r2, int r3, int r4) {
        p(r2);
        o(r2, 0, r3, r4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r1) {
        q(r1);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r2, int r3, int r4) {
        o(r2, 0, r3, r4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }

    public void p(SurfaceTexture r1) {
        this.b.l();
    }

    public void q(SurfaceTexture r1) {
        this.b.m();
    }

    public void setDebugFlags(int r1) {
        this.j = r1;
    }

    public void setEGLConfigChooser(f r1) {
        k();
        this.f = r1;
    }

    public void setEGLConfigChooser(boolean r2) {
        setEGLConfigChooser(new o(this, r2));
    }

    public void setEGLContextClientVersion(int r1) {
        k();
        this.k = r1;
    }

    public void setEGLContextFactory(g r1) {
        k();
        this.g = r1;
    }

    public void setEGLWindowSurfaceFactory(h r1) {
        k();
        this.h = r1;
    }

    public void setGLWrapper(l r1) {
        this.i = r1;
    }

    public void setPreserveEGLContextOnPause(boolean r1) {
        this.l = r1;
    }

    public void setRenderMode(int r2) {
        this.b.i(r2);
    }

    public void setRenderer(n r3) {
        k();
        if (this.f != null) goto L5;
        this.f = new o(this, true);
    L5:
        a r1 = null;
        if (this.g != null) goto L9;
        this.g = new d(this, r1);
    L9:
        if (this.h != null) goto L11;
        this.h = new e(r1);
    L11:
        this.c = r3;
        j r4 = new j(this.a);
        this.b = r4;
        com.yy.base.taskexecutor.hook.f.h(r4, "\u200bcom.yy.videoplayer.view.GLTextureView").start();
    }
}
