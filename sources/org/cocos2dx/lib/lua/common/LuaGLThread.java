package org.cocos2dx.lib.lua.common;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.Utils;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.common.gl.GLWrapper;
import org.cocos2dx.lib.common.gl.IEglProvider;
import org.cocos2dx.lib.common.gl.ILuaRender;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;
import org.cocos2dx.lib.lua.gl.ILuaGlThread;

/* JADX INFO: loaded from: classes12.dex */
public class LuaGLThread extends Thread implements ILuaGlThread {
    private volatile boolean hasThreadRun;
    private EglHelper mEglHelper;
    private final IEglProvider mEglProvider;
    private final ArrayList<Runnable> mEndQueue;
    private final ArrayList<Runnable> mEventQueue;
    private boolean mExited;
    private boolean mFinishedCreatingEglSurface;
    private final WeakReference<ISurfaceProvider> mGlSurfaceProvider;
    private final List<Runnable> mGlThreadExitCallbacks;
    private final MyGLThreadHelper mGlThreadHelper;
    private boolean mHasSurface;
    private boolean mHaveEglContext;
    private boolean mHaveEglSurface;
    private int mHeight;
    private boolean mIsSwapEnable;
    private boolean mIsWaitInWorkThread;
    private boolean mPaused;
    private boolean mRenderComplete;
    private int mRenderMode;
    private ILuaRender mRenderer;
    private boolean mRequestPaused;
    private boolean mRequestRender;
    private boolean mShouldExit;
    private boolean mShouldReleaseEglContext;
    private boolean mSizeChanged;
    private boolean mSurfaceIsBad;
    private boolean mWaitingForSurface;
    private boolean mWantRenderNotification;
    private int mWidth;

    /* JADX INFO: renamed from: org.cocos2dx.lib.lua.common.LuaGLThread$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class EglHelper {
        public EGL10 mEgl;
        public EGLConfig mEglConfig;
        public EGLContext mEglContext;
        public EGLDisplay mEglDisplay;
        public EGLSurface mEglSurface;
        private final IEglProvider mIEglProvider;
        private final WeakReference<ISurfaceProvider> mSurfaceProvider;

        public EglHelper(IEglProvider r1, WeakReference<ISurfaceProvider> r2) {
            this.mIEglProvider = r1;
            this.mSurfaceProvider = r2;
        }

        private void destroySurfaceImp() {
            EGLSurface r0 = this.mEglSurface;
            if (r0 == null) goto L11;
            EGLSurface r1 = EGL10.EGL_NO_SURFACE;
            if (r0 == r1) goto L12;
            this.mEgl.eglMakeCurrent(this.mEglDisplay, r1, r1, EGL10.EGL_NO_CONTEXT);
            IEglProvider r2 = this.mIEglProvider;
            if (r2 == null) goto L9;
            r2.getEglWindowSurfaceFactory().destroySurface(this.mEgl, this.mEglDisplay, this.mEglSurface);
        L9:
            this.mEglSurface = null;
            return;
        L12:
            return;
        }

        private void throwEglException(String r2) {
            Utils.throwEglException(r2, this.mEgl.eglGetError());
        }

        public GL createGL() {
            GL r0 = this.mEglContext.getGL();
            IEglProvider r1 = this.mIEglProvider;
            if (r1 == null) goto L8;
            GLWrapper r2 = r1.getEglWrapper();
            if (r2 != null) goto L7;
            return r0;
        L7:
            return r2.wrap(r0);
        L8:
            return r0;
        }

        public boolean createSurface() {
            if (this.mEgl == null) goto L33;
            if (this.mEglDisplay == null) goto L31;
            if (this.mEglConfig == null) goto L29;
            destroySurfaceImp();
            ISurfaceProvider r0 = this.mSurfaceProvider.get();
            IEglProvider r1 = this.mIEglProvider;
            if (r1 == null) goto L12;
            if (r0 == null) goto L12;
            EGLSurface r2 = r1.getEglWindowSurfaceFactory().createWindowSurface(this.mEgl, this.mEglDisplay, this.mEglConfig, r0.getNativeWindow());
        L13:
            this.mEglSurface = r2;
            EGLSurface r3 = this.mEglSurface;
            if (r3 == null) goto L25;
            if (r3 == EGL10.EGL_NO_SURFACE) goto L25;
            if (this.mEgl.eglMakeCurrent(this.mEglDisplay, r3, r3, this.mEglContext) == true) goto L22;
            Utils.logEglErrorAsWarning("EglHelper", "eglMakeCurrent", this.mEgl.eglGetError());
            return false;
        L22:
            return true;
        L25:
            if (this.mEgl.eglGetError() != 12299) goto L27;
            Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
        L27:
            return false;
        L12:
            r2 = null;
            goto L13
        L29:
            throw new RuntimeException("mEglConfig not initialized");
        L31:
            throw new RuntimeException("eglDisplay not initialized");
        L33:
            throw new RuntimeException("egl not initialized");
        }

        public void destroySurface() {
            Log.w("EglHelper", "destroySurface()  tid=" + Thread.currentThread().getId());
            destroySurfaceImp();
        }

        public void finish() {
            if (this.mEglContext == null) goto L8;
            IEglProvider r0 = this.mIEglProvider;
            if (r0 == null) goto L7;
            r0.getEglContextFactory().destroyContext(this.mEgl, this.mEglDisplay, this.mEglContext);
        L7:
            this.mEglContext = null;
        L8:
            EGLDisplay r1 = this.mEglDisplay;
            if (r1 == null) goto L12;
            this.mEgl.eglTerminate(r1);
            this.mEglDisplay = null;
            return;
        }

        public void start() {
            EGL10 r0 = (EGL10) EGLContext.getEGL();
            this.mEgl = r0;
            EGLDisplay r1 = r0.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.mEglDisplay = r1;
            if (r1 == EGL10.EGL_NO_DISPLAY) goto L20;
            EGL10 r2 = this.mEgl;
            if (r2.eglInitialize(r1, new int[2]) == false) goto L18;
            IEglProvider r3 = this.mIEglProvider;
            if (r3 != null) goto L9;
            this.mEglConfig = null;
            this.mEglContext = null;
        L10:
            EGLContext r4 = this.mEglContext;
            if (r4 != null) goto L13;
        L14:
            this.mEglContext = null;
            throwEglException("createContext");
        L15:
            this.mEglSurface = null;
            return;
        L13:
            if (r4 != EGL10.EGL_NO_CONTEXT) goto L15;
        L9:
            this.mEglConfig = r3.getEglConfigChooser().chooseConfig(this.mEgl, this.mEglDisplay, this.mIEglProvider.getEglContextClientVersion());
            this.mEglContext = this.mIEglProvider.getEglContextFactory().createContext(this.mEgl, this.mEglDisplay, this.mEglConfig);
            goto L10
        L18:
            throw new RuntimeException("eglInitialize failed");
        L20:
            throw new RuntimeException("eglGetDisplay failed");
        }

        public int swap() {
            if (this.mEgl.eglSwapBuffers(this.mEglDisplay, this.mEglSurface) == false) goto L5;
            return 12288;
        L5:
            return this.mEgl.eglGetError();
        }
    }

    public static class MyGLThreadHelper {
        private MyGLThreadHelper() {
        }

        public /* synthetic */ MyGLThreadHelper(AnonymousClass1 r1) {
            this();
        }

        public void releaseEglContextLocked(LuaGLThread r1) {
            notifyAll();
        }

        public synchronized void threadExiting(LuaGLThread r2) {
            monitor-enter(this);
            LuaGLThread.access$102(r2, true);     // Catch: Throwable -> L7
            notifyAll();     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    public LuaGLThread(IEglProvider r4, WeakReference<ISurfaceProvider> r5) {
        super("\u200borg.cocos2dx.lib.lua.common.LuaGLThread");
        this.mGlThreadHelper = new MyGLThreadHelper(null);
        this.mWidth = 0;
        this.mHeight = 0;
        this.mRenderMode = 1;
        this.mRequestRender = true;
        this.mEventQueue = new ArrayList();
        this.mEndQueue = new ArrayList();
        this.mGlThreadExitCallbacks = new CopyOnWriteArrayList();
        this.mSizeChanged = true;
        this.mIsSwapEnable = true;
        this.mIsWaitInWorkThread = false;
        this.hasThreadRun = false;
        this.mEglProvider = r4;
        this.mGlSurfaceProvider = r5;
    }

    public static /* synthetic */ void a(LuaGLThread r0) {
        r0.lambda$requestRenderAndWait$0();
    }

    private boolean ableToDraw() {
        if (this.mHaveEglContext == true) goto L5;
    L9:
        return false;
    L5:
        if (this.mHaveEglSurface == false) goto L9;
        if (readyToDraw() == false) goto L9;
        return true;
    }

    public static /* synthetic */ boolean access$102(LuaGLThread r0, boolean r1) {
        r0.mExited = r1;
        return r1;
    }

    public static /* synthetic */ void b(LuaGLThread r0) {
        r0.lambda$onSurfaceCreate$1();
    }

    public static /* synthetic */ void c(LuaGLThread r0) {
        r0.lambda$onResume$4();
    }

    public static /* synthetic */ void d(LuaGLThread r0) {
        r0.lambda$onSurfaceDestroy$3();
    }

    private void doOnExit() {
        Iterator<Runnable> r0 = this.mGlThreadExitCallbacks.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().run();
        goto L4
    L6:
        this.mGlThreadExitCallbacks.clear();
        this.mGlThreadHelper.threadExiting(this);
    }

    public static /* synthetic */ void e(LuaGLThread r0, int r1, int r2) {
        r0.lambda$onSurfaceChange$2(r1, r2);
    }

    public static /* synthetic */ void f(LuaGLThread r0) {
        r0.lambda$requestExitAndWait$5();
    }

    private void guardedRun() throws InterruptedException {
        this.mEglHelper = new EglHelper(this.mEglProvider, this.mGlSurfaceProvider);
        this.mHaveEglContext = false;
        this.mHaveEglSurface = false;
        this.mWantRenderNotification = false;
        boolean r0 = false;
        boolean r4 = false;
        boolean r5 = false;
        GL10 r6 = null;
        boolean r7 = false;
        boolean r8 = false;
        boolean r9 = false;
        boolean r10 = false;
        boolean r11 = false;
        int r12 = 0;
        int r13 = 0;
    L3:
        Runnable r14 = null;
    L215:
        MyGLThreadHelper r15 = this.mGlThreadHelper;     // Catch: Throwable -> L203
        monitor-enter(r15);     // Catch: Throwable -> L203
    L212:
    L200:
        th = move-exception;
        throw th;     // Catch: Throwable -> L203
    L7:
        if (this.mShouldExit == true) goto L8;
        if (this.mEventQueue.isEmpty() == false) goto L19;
        boolean r3 = this.mPaused;     // Catch: Throwable -> L200
        boolean r2 = this.mRequestPaused;     // Catch: Throwable -> L200
        if (r3 == r2) goto L24;
        this.mPaused = r2;     // Catch: Throwable -> L200
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L200
    L26:
        if (this.mShouldReleaseEglContext == false) goto L28;
        stopEglSurfaceLocked();     // Catch: Throwable -> L200
        stopEglContextLocked();     // Catch: Throwable -> L200
        this.mShouldReleaseEglContext = false;     // Catch: Throwable -> L200
        r5 = true;
    L28:
        if (r0 == false) goto L30;
        stopEglSurfaceLocked();     // Catch: Throwable -> L200
        stopEglContextLocked();     // Catch: Throwable -> L200
        r0 = false;
    L30:
        if (r2 == true) goto L32;
    L34:
        if (r2 == false) goto L46;
        if (this.mHaveEglContext == false) goto L46;
        IEglProvider r16 = this.mEglProvider;     // Catch: Throwable -> L200
        if (r16 != null) goto L40;
    L42:
        boolean r17 = false;
    L43:
        if (r17 == true) goto L46;
        stopEglContextLocked();     // Catch: Throwable -> L200
        goto L46
    L40:
        if (r16.getPreserveEGLContextOnPause() == false) goto L42;
        r17 = true;
    L46:
        if (this.mHasSurface == true) goto L54;
        if (this.mWaitingForSurface == true) goto L54;
        if (this.mHaveEglSurface == false) goto L52;
        stopEglSurfaceLocked();     // Catch: Throwable -> L200
    L52:
        this.mWaitingForSurface = true;     // Catch: Throwable -> L200
        this.mSurfaceIsBad = false;     // Catch: Throwable -> L200
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L200
    L54:
        if (this.mHasSurface == true) goto L56;
    L58:
        if (r4 == false) goto L61;
        this.mWantRenderNotification = false;     // Catch: Throwable -> L200
        this.mRenderComplete = true;     // Catch: Throwable -> L200
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L200
        r4 = false;
    L61:
        if (readyToDraw() == false) goto L199;
        if (this.mHaveEglContext == true) goto L73;
        if (r5 == false) goto L222;
        r5 = false;
        goto L73
    L222:
        this.mEglHelper.start();     // Catch: RuntimeException -> L69 Throwable -> L200
    L68:
        this.mHaveEglContext = true;     // Catch: Throwable -> L200
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L200
        r7 = true;
    L69:
        e = move-exception;
        this.mGlThreadHelper.releaseEglContextLocked(this);     // Catch: Throwable -> L200
        throw e;     // Catch: Throwable -> L200
    L73:
        if (this.mHaveEglContext == false) goto L78;
        if (this.mHaveEglSurface == true) goto L78;
        this.mHaveEglSurface = true;     // Catch: Throwable -> L200
        r8 = true;
        r9 = true;
        r10 = true;
    L78:
        if (this.mHaveEglSurface == false) goto L199;
        if (this.mSizeChanged == false) goto L82;
        int r18 = this.mWidth;     // Catch: Throwable -> L200
        int r19 = this.mHeight;     // Catch: Throwable -> L200
        this.mWantRenderNotification = true;     // Catch: Throwable -> L200
        this.mSizeChanged = false;     // Catch: Throwable -> L200
        r12 = r18;
        r13 = r19;
        boolean r20 = false;
        r8 = true;
        r10 = true;
    L83:
        this.mRequestRender = r20;     // Catch: Throwable -> L200
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L200
        if (this.mWantRenderNotification == true) goto L85;
    L20:
        boolean r21 = r0;
    L86:
        monitor-exit(r15);     // Catch: Throwable -> L200
        if (r14 != null) goto L216;
        if (r8 == true) goto L96;
    L116:
        if (r9 == false) goto L118;
        r6 = (GL10) this.mEglHelper.createGL();     // Catch: Throwable -> L203
        r9 = false;
    L118:
        if (r7 == false) goto L123;
        ILuaRender r1 = this.mRenderer;     // Catch: Throwable -> L203
        if (r1 == null) goto L122;
        r1.onSurfaceCreated(r6, this.mEglHelper.mEglConfig);     // Catch: Throwable -> L203
    L122:
        r7 = false;
    L123:
        if (r10 == false) goto L128;
        ILuaRender r22 = this.mRenderer;     // Catch: Throwable -> L203
        if (r22 == null) goto L127;
        r22.onSurfaceChanged(r6, r12, r13);     // Catch: Throwable -> L203
    L127:
        r10 = false;
    L128:
        ILuaRender r23 = this.mRenderer;     // Catch: Throwable -> L203
        if (r23 == null) goto L140;
        r23.onDrawFrame(r6);     // Catch: Exception -> L132 InterruptedException -> L135 Throwable -> L203
    L135:
        e = move-exception;
        throw e;     // Catch: Throwable -> L203
    L132:
        e = move-exception;
        Log.w("GLThread", "onDrawFrame Failed " + e);     // Catch: Throwable -> L203
    L140:
        if (this.mIsSwapEnable == false) goto L170;
        int r24 = this.mEglHelper.swap();     // Catch: Throwable -> L203
        if (r24 == 12288) goto L170;
        if (r24 != 12291) goto L146;
        String r25 = "GLThread";
        String r26 = "EGL_BAD_ALLOC tid=" + getId();     // Catch: Throwable -> L203
    L163:
        Log.i(r25, r26);     // Catch: Throwable -> L203
    L171:
        if (r11 == false) goto L173;
        r4 = true;
        r11 = false;
    L174:
        int r27 = this.mEndQueue.size();     // Catch: Throwable -> L203
        if (ableToDraw() == false) goto L198;
        if (r27 <= 0) goto L198;
        if (r27 > 100) goto L180;
    L181:
        MyGLThreadHelper r28 = this.mGlThreadHelper;     // Catch: Throwable -> L203
        monitor-enter(r28);     // Catch: Throwable -> L203
        ArrayList r29 = (ArrayList) this.mEndQueue.clone();     // Catch: Throwable -> L195
        this.mEndQueue.clear();     // Catch: Throwable -> L195
        monitor-exit(r28);     // Catch: Throwable -> L195
    L186:
        if (r29.isEmpty() == true) goto L198;
        Runnable r30 = (Runnable) r29.remove(0);     // Catch: Throwable -> L203
        if (r30 == null) goto L186;
        r30.run();     // Catch: Exception -> L191 Throwable -> L203
    L191:
        e = move-exception;
        Log.w("GLThread", "handleEndQueue", e);     // Catch: Throwable -> L203
    L195:
        th = move-exception;
        throw th;     // Catch: Throwable -> L203
    L180:
        Log.i("GLThread", "handleEndQueue mEndQueue big size =" + this.mEndQueue.size());     // Catch: Throwable -> L203
    L198:
        r0 = r21;
        goto L215
    L173:
        r4 = r4;
        goto L174
    L146:
        if (r24 != 12299) goto L148;
        r25 = "GLThread";
        r26 = "EGL_BAD_NATIVE_WINDOW tid=" + getId();     // Catch: Throwable -> L203
        goto L163
    L148:
        if (r24 != 12301) goto L150;
        r25 = "GLThread";
        r26 = "EGL_BAD_SURFACE tid=" + getId();     // Catch: Throwable -> L203
        goto L163
    L150:
        if (r24 == 12302) goto L160;
        Utils.logEglErrorAsWarning("LuaGLThread", "eglSwapBuffers", r24);     // Catch: Throwable -> L203
        MyGLThreadHelper r31 = this.mGlThreadHelper;     // Catch: Throwable -> L203
        monitor-enter(r31);     // Catch: Throwable -> L203
        this.mSurfaceIsBad = true;     // Catch: Throwable -> L157
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L157
        monitor-exit(r31);     // Catch: Throwable -> L157
    L157:
        th = move-exception;
        throw th;     // Catch: Throwable -> L203
    L160:
        r4 = r4;
        r21 = true;
    L170:
        r4 = r4;
        goto L171
    L96:
        if (this.mEglHelper.createSurface() == false) goto L106;
        MyGLThreadHelper r32 = this.mGlThreadHelper;     // Catch: Throwable -> L203
        monitor-enter(r32);     // Catch: Throwable -> L203
        this.mFinishedCreatingEglSurface = true;     // Catch: Throwable -> L103
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L103
        monitor-exit(r32);     // Catch: Throwable -> L103
        r8 = false;
        goto L116
    L103:
        th = move-exception;
        throw th;     // Catch: Throwable -> L203
    L106:
        MyGLThreadHelper r33 = this.mGlThreadHelper;     // Catch: Throwable -> L203
        monitor-enter(r33);     // Catch: Throwable -> L203
        this.mFinishedCreatingEglSurface = true;     // Catch: Throwable -> L113
        this.mSurfaceIsBad = true;     // Catch: Throwable -> L113
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L113
        monitor-exit(r33);     // Catch: Throwable -> L113
        r0 = r21;
        goto L215
    L113:
        th = move-exception;
        throw th;     // Catch: Throwable -> L203
    L216:
        r14.run();     // Catch: Exception -> L90 Throwable -> L203
    L93:
        r0 = r21;
    L90:
        e = move-exception;
        Log.w("GLThread", "guardedRun event ex=" + e);     // Catch: Throwable -> L203
        goto L93
    L85:
        r21 = r0;
        r11 = true;
        goto L86
    L82:
        r20 = false;
    L199:
        this.mGlThreadHelper.wait();     // Catch: Throwable -> L200
        goto L212
    L56:
        if (this.mWaitingForSurface == false) goto L58;
        this.mWaitingForSurface = false;     // Catch: Throwable -> L200
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L200
        goto L58
    L32:
        if (this.mHaveEglSurface == false) goto L34;
        stopEglSurfaceLocked();     // Catch: Throwable -> L200
        goto L34
    L24:
        r2 = false;
        goto L26
    L19:
        r14 = this.mEventQueue.remove(0);     // Catch: Throwable -> L200
        goto L20
    L8:
        monitor-exit(r15);     // Catch: Throwable -> L200
        MyGLThreadHelper r34 = this.mGlThreadHelper;
        monitor-enter(r34);
        stopEglSurfaceLocked();     // Catch: Throwable -> L14
        stopEglContextLocked();     // Catch: Throwable -> L14
        monitor-exit(r34);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    L203:
        th = move-exception;
        monitor-enter(this.mGlThreadHelper);
        stopEglSurfaceLocked();     // Catch: Throwable -> L209
        stopEglContextLocked();     // Catch: Throwable -> L209
        throw th;
    L209:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$onResume$4() {
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mRequestPaused = false;     // Catch: Throwable -> L17
        this.mRequestRender = true;     // Catch: Throwable -> L17
        this.mRenderComplete = false;     // Catch: Throwable -> L17
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L17
    L7:
        if (this.mExited == true) goto L15;
        if (this.mPaused == false) goto L15;
        if (this.mRenderComplete == true) goto L15;
        this.mGlThreadHelper.wait();     // Catch: InterruptedException -> L14 Throwable -> L17
    L14:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$onSurfaceChange$2(int r2, int r3) {
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mWidth = r2;     // Catch: Throwable -> L22
        this.mHeight = r3;     // Catch: Throwable -> L22
        this.mSizeChanged = true;     // Catch: Throwable -> L22
        this.mRequestRender = true;     // Catch: Throwable -> L22
        this.mRenderComplete = false;     // Catch: Throwable -> L22
        if (Thread.currentThread() != this) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L8:
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L22
    L10:
        if (this.mExited == true) goto L20;
        if (this.mPaused == true) goto L20;
        if (this.mRenderComplete == true) goto L20;
        if (ableToDraw() == false) goto L20;
        this.mGlThreadHelper.wait();     // Catch: InterruptedException -> L19 Throwable -> L22
    L19:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L22
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$onSurfaceCreate$1() {
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mHasSurface = true;     // Catch: Throwable -> L17
        this.mFinishedCreatingEglSurface = false;     // Catch: Throwable -> L17
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L17
    L7:
        if (this.mWaitingForSurface == false) goto L15;
        if (this.mFinishedCreatingEglSurface == true) goto L15;
        if (this.mExited == true) goto L15;
        this.mGlThreadHelper.wait();     // Catch: InterruptedException -> L14 Throwable -> L17
    L14:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$onSurfaceDestroy$3() {
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mHasSurface = false;     // Catch: Throwable -> L15
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L15
    L7:
        if (this.mWaitingForSurface == true) goto L13;
        if (this.mExited == true) goto L13;
        this.mGlThreadHelper.wait();     // Catch: InterruptedException -> L12 Throwable -> L15
    L12:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$requestExitAndWait$5() {
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mShouldExit = true;     // Catch: Throwable -> L13
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L13
    L7:
        if (this.mExited == true) goto L11;
        this.mGlThreadHelper.wait();     // Catch: InterruptedException -> L10 Throwable -> L13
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

    private /* synthetic */ void lambda$requestRenderAndWait$0() {
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (Thread.currentThread() != this) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L22
        return;
    L8:
        this.mWantRenderNotification = true;     // Catch: Throwable -> L22
        this.mRequestRender = true;     // Catch: Throwable -> L22
        this.mRenderComplete = false;     // Catch: Throwable -> L22
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L22
    L10:
        if (this.mExited == true) goto L20;
        if (this.mPaused == true) goto L20;
        if (this.mRenderComplete == true) goto L20;
        if (ableToDraw() == false) goto L20;
        this.mGlThreadHelper.wait();     // Catch: InterruptedException -> L19 Throwable -> L22
    L19:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L22
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L22
    }

    private void postToWork(Runnable r2) {
        if (this.mIsWaitInWorkThread == false) goto L5;
        YYRtExecutor.postToWorkThread(r2);
        return;
    L5:
        r2.run();
    }

    private boolean readyToDraw() {
        if (this.mPaused == false) goto L5;
    L17:
        return false;
    L5:
        if (this.mHasSurface == false) goto L17;
        if (this.mSurfaceIsBad == true) goto L17;
        if (this.mWidth <= 0) goto L17;
        if (this.mHeight <= 0) goto L17;
        if (this.mRequestRender == false) goto L15;
        return true;
    L15:
        if (this.mRenderMode != 1) goto L17;
        return true;
    }

    private void stopEglContextLocked() {
        if (this.mHaveEglContext == false) goto L6;
        this.mEglHelper.finish();
        this.mHaveEglContext = false;
        this.mGlThreadHelper.releaseEglContextLocked(this);
        return;
    }

    private void stopEglSurfaceLocked() {
        if (this.mHaveEglSurface == false) goto L6;
        this.mHaveEglSurface = false;
        Log.i("LuaGLThread", "stopEglSurfaceLocked ");
        this.mEglHelper.destroySurface();
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public int getRenderMode() {
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        int r1 = this.mRenderMode;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onDestroy() {
        setRenderMode(0);
        setSwapEnable(false);
        interrupt();
        if (this.hasThreadRun == true) goto L6;
        doOnExit();
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onPause() {
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mRequestPaused = true;     // Catch: Throwable -> L15
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L15
    L7:
        if (this.mExited == true) goto L13;
        if (this.mPaused == true) goto L13;
        this.mGlThreadHelper.wait();     // Catch: InterruptedException -> L12 Throwable -> L15
    L12:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onResume() {
        postToWork(new a(this));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onSurfaceChange(final int r2, final int r3) {
        postToWork(new b(this, r2, r3));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onSurfaceCreate() {
        postToWork(new c(this));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onSurfaceDestroy() {
        postToWork(new d(this));
    }

    @Override // org.cocos2dx.lib.lua.gl.ILuaGlThread
    public void postToEndQueue(Runnable r3) {
        if (r3 == null) goto L12;
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mEndQueue.add(r3);     // Catch: Throwable -> L8
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    L12:
        throw new IllegalArgumentException("queueEventEnd: r must not be null");
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void postToEventQueue(Runnable r3) {
        if (r3 == null) goto L12;
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mEventQueue.add(r3);     // Catch: Throwable -> L8
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    L12:
        throw new IllegalArgumentException("queueEventStart: r must not be null");
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void requestExitAndWait() {
        postToWork(new f(this));
    }

    public void requestReleaseEglContextLocked() {
        this.mShouldReleaseEglContext = true;
        this.mGlThreadHelper.notifyAll();
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void requestRender() {
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mRequestRender = true;     // Catch: Throwable -> L8
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void requestRenderAndWait() {
        postToWork(new e(this));
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName(com.yy.base.taskexecutor.hook.f.f("LuaGLThread" + getId(), "\u200borg.cocos2dx.lib.lua.common.LuaGLThread"));
        this.hasThreadRun = true;
        guardedRun();     // Catch: InterruptedException -> L9 Throwable -> L5
    L5:
        th = move-exception;
        doOnExit();
        throw th;
    L4:
        doOnExit();
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void setGLThreadExitCallback(Runnable r2) {
        this.mGlThreadExitCallbacks.add(r2);
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void setIsWaitInWordThread(boolean r1) {
        this.mIsWaitInWorkThread = r1;
    }

    @Override // org.cocos2dx.lib.lua.gl.ILuaGlThread
    public void setRender(ILuaRender r1) {
        this.mRenderer = r1;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void setRenderMode(int r2) {
        if (r2 < 0) goto L14;
        if (r2 > 1) goto L14;
        MyGLThreadHelper r0 = this.mGlThreadHelper;
        monitor-enter(r0);
        this.mRenderMode = r2;     // Catch: Throwable -> L10
        this.mGlThreadHelper.notifyAll();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L14:
        throw new IllegalArgumentException("renderMode");
    }

    @Override // org.cocos2dx.lib.lua.gl.ILuaGlThread
    public void setSwapEnable(boolean r1) {
        this.mIsSwapEnable = r1;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void startGlThread() {
        com.yy.base.taskexecutor.hook.f.h(this, "\u200borg.cocos2dx.lib.lua.common.LuaGLThread").start();
    }
}
