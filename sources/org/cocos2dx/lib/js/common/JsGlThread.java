package org.cocos2dx.lib.js.common;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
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
import org.cocos2dx.lib.common.widget.ISurfaceProvider;

/* JADX INFO: loaded from: classes12.dex */
public class JsGlThread extends Thread implements IJsGlThread, OnSwapBufferListener {
    private EglHelper mEglHelper;
    private final IEglProvider mEglProvider;
    private final ArrayList<Runnable> mEventQueue;
    private final ArrayList<Runnable> mEventQueueWhenNoSurface;
    private boolean mExited;
    private boolean mFinishedCreatingEglSurface;
    private Runnable[] mGLThreadExitCallback;
    private final WeakReference<ISurfaceProvider> mGlSurfaceProvider;
    private boolean mHasSurface;
    private boolean mHaveEglContext;
    private boolean mHaveEglSurface;
    private int mHeight;
    private boolean mIsEglContextLost;
    private boolean mIsSeparateThread;
    private boolean mIsWaitInWorkThread;
    private boolean mPaused;
    private IJsRender mRender;
    private boolean mRenderComplete;
    private int mRenderMode;
    private boolean mRequestPaused;
    private boolean mRequestRender;
    private boolean mShouldExit;
    private boolean mShouldReleaseEglContext;
    private boolean mSizeChanged;
    private boolean mSurfaceIsBad;
    private boolean mWaitingForSurface;
    private boolean mWantRenderNotification;
    private int mWidth;
    private final MyGLThreadHelper myGLThreadHelper;

    /* JADX INFO: renamed from: org.cocos2dx.lib.js.common.JsGlThread$1, reason: invalid class name */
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
            if (r0 == null) goto L10;
            EGLSurface r1 = EGL10.EGL_NO_SURFACE;
            if (r0 == r1) goto L10;
            this.mEgl.eglMakeCurrent(this.mEglDisplay, r1, r1, EGL10.EGL_NO_CONTEXT);
            IEglProvider r2 = this.mIEglProvider;
            if (r2 == null) goto L9;
            r2.getEglWindowSurfaceFactory().destroySurface(this.mEgl, this.mEglDisplay, this.mEglSurface);
        L9:
            this.mEglSurface = null;
            return;
        L10:
            Log.i("JsGlThread", "EglHelper.destroySurfaceImp() mEglSurface isn't valid!");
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
            Utils.logEglErrorAsWarning("JsGlThread", "EGLHelper.eglMakeCurrent", this.mEgl.eglGetError());
            return false;
        L22:
            return true;
        L25:
            if (this.mEgl.eglGetError() != 12299) goto L27;
            Log.e("JsGlThread", "EGLHelper.createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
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

        public boolean hasSurface() {
            if (this.mEglSurface == null) goto L5;
            return true;
        L5:
            return false;
        }

        public void start() {
            EGL10 r0 = (EGL10) EGLContext.getEGL();
            this.mEgl = r0;
            EGLDisplay r1 = r0.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.mEglDisplay = r1;
            if (r1 == EGL10.EGL_NO_DISPLAY) goto L34;
            if (this.mEgl.eglInitialize(r1, new int[2]) == false) goto L32;
            IEglProvider r2 = this.mIEglProvider;
            if (r2 != null) goto L9;
            this.mEglConfig = null;
            this.mEglContext = null;
        L10:
            EGLContext r3 = this.mEglContext;
            if (r3 != null) goto L13;
        L14:
            this.mEglContext = null;
            IEglProvider r4 = this.mIEglProvider;
            if (r4 != null) goto L17;
        L19:
            EGLContext r5 = this.mEglContext;
            if (r5 != null) goto L22;
        L23:
            this.mEglContext = null;
            Utils.throwEglException("createContext", this.mEgl.eglGetError());
        L24:
            EGLContext r6 = this.mEglContext;
            if (r6 != null) goto L27;
        L29:
            this.mEglSurface = null;
            return;
        L27:
            if (r6 == EGL10.EGL_NO_CONTEXT) goto L29;
            Log.w("JsGlThread", "onCreateContextSucceed: " + this.mIEglProvider.getEglContextClientVersion());
            goto L29
        L22:
            if (r5 != EGL10.EGL_NO_CONTEXT) goto L24;
        L17:
            if (r4.getEglContextClientVersion() != 3) goto L19;
            Log.e("JsGlThread", Utils.formatEglError("eglCreateContext", this.mEgl.eglGetError()));
            Log.w("JsGlThread", "Fallback to eglContextClientVersion 2");
            this.mIEglProvider.setEGLContextClientVersion(2);
            this.mEglConfig = this.mIEglProvider.getEglConfigChooser().chooseConfig(this.mEgl, this.mEglDisplay, 2);
            this.mEglContext = this.mIEglProvider.getEglContextFactory().createContext(this.mEgl, this.mEglDisplay, this.mEglConfig);
            goto L19
        L13:
            if (r3 != EGL10.EGL_NO_CONTEXT) goto L24;
        L9:
            this.mEglConfig = r2.getEglConfigChooser().chooseConfig(this.mEgl, this.mEglDisplay, this.mIEglProvider.getEglContextClientVersion());
            this.mEglContext = this.mIEglProvider.getEglContextFactory().createContext(this.mEgl, this.mEglDisplay, this.mEglConfig);
            goto L10
        L32:
            throw new RuntimeException("eglInitialize failed");
        L34:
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
        private static String TAG = "GLThreadManager";

        static {
        }

        private MyGLThreadHelper() {
        }

        public /* synthetic */ MyGLThreadHelper(AnonymousClass1 r1) {
            this();
        }

        public void releaseEglContextLocked(JsGlThread r1) {
            notifyAll();
        }

        public synchronized void threadExiting(JsGlThread r2) {
            monitor-enter(this);
            JsGlThread.access$102(r2, true);     // Catch: Throwable -> L7
            notifyAll();     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    public JsGlThread(IEglProvider r3, WeakReference<ISurfaceProvider> r4) {
        super("\u200borg.cocos2dx.lib.js.common.JsGlThread");
        this.mEventQueue = new ArrayList();
        this.mEventQueueWhenNoSurface = new ArrayList();
        this.mSizeChanged = true;
        this.mGLThreadExitCallback = new Runnable[1];
        this.myGLThreadHelper = new MyGLThreadHelper(null);
        this.mIsEglContextLost = false;
        this.mIsSeparateThread = false;
        this.mIsWaitInWorkThread = false;
        this.mEglProvider = r3;
        this.mGlSurfaceProvider = r4;
        init();
    }

    public static /* synthetic */ void a(JsGlThread r0) {
        r0.lambda$onSurfaceDestroy$2();
    }

    public static /* synthetic */ boolean access$102(JsGlThread r0, boolean r1) {
        r0.mExited = r1;
        return r1;
    }

    public static /* synthetic */ void b(JsGlThread r0) {
        r0.lambda$onSurfaceCreate$1();
    }

    public static /* synthetic */ void c(JsGlThread r0) {
        r0.lambda$requestExitAndWait$5();
    }

    public static /* synthetic */ void d(JsGlThread r0, int r1, int r2) {
        r0.lambda$onSurfaceChange$4(r1, r2);
    }

    public static /* synthetic */ void e(JsGlThread r0) {
        r0.lambda$requestRenderAndWait$0();
    }

    public static /* synthetic */ void f(JsGlThread r0) {
        r0.lambda$onResume$3();
    }

    private void guardedRun() throws InterruptedException {
        this.mEglHelper = new EglHelper(this.mEglProvider, this.mGlSurfaceProvider);
        this.mHaveEglContext = false;
        this.mHaveEglSurface = false;
        this.mWantRenderNotification = false;
        this.mIsEglContextLost = false;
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
    L188:
        MyGLThreadHelper r15 = this.myGLThreadHelper;     // Catch: Throwable -> L167
        monitor-enter(r15);     // Catch: Throwable -> L167
    L185:
    L164:
        th = move-exception;
        throw th;     // Catch: Throwable -> L167
    L7:
        if (this.mShouldExit == true) goto L8;
        if (this.mEventQueue.isEmpty() == true) goto L26;
        IJsRender r2 = this.mRender;     // Catch: Throwable -> L164
        if (r2 == null) goto L26;
        if (r2.canHandleEvent() == false) goto L26;
        r14 = this.mEventQueue.remove(0);     // Catch: Throwable -> L164
    L95:
        monitor-exit(r15);     // Catch: Throwable -> L164
        boolean r3 = this.mEglHelper.hasSurface();     // Catch: Throwable -> L167
        if (r14 != null) goto L98;
        if (r3 == false) goto L122;
        if (this.mEventQueueWhenNoSurface.isEmpty() == true) goto L122;
        IJsRender r16 = this.mRender;     // Catch: Throwable -> L167
        if (r16 == null) goto L122;
        if (r16.canHandleEvent() == false) goto L122;
        Log.i("JsGlThread", "GLThread, event == null, handle mEventQueueWhenNoSurface, size=" + this.mEventQueueWhenNoSurface.size());     // Catch: Throwable -> L167
        Iterator<Runnable> r17 = this.mEventQueueWhenNoSurface.iterator();     // Catch: Throwable -> L167
    L119:
        if (r17.hasNext() == false) goto L121;
        r17.next().run();     // Catch: Throwable -> L167
        goto L119
    L121:
        this.mEventQueueWhenNoSurface.clear();     // Catch: Throwable -> L167
    L122:
        if (r8 == false) goto L144;
        if (this.mEglHelper.createSurface() == true) goto L125;
        MyGLThreadHelper r18 = this.myGLThreadHelper;     // Catch: Throwable -> L167
        monitor-enter(r18);     // Catch: Throwable -> L167
        this.mFinishedCreatingEglSurface = true;     // Catch: Throwable -> L140
        this.mSurfaceIsBad = true;     // Catch: Throwable -> L140
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L140
        monitor-exit(r18);     // Catch: Throwable -> L140
    L140:
        th = move-exception;
        throw th;     // Catch: Throwable -> L167
    L125:
        MyGLThreadHelper r19 = this.myGLThreadHelper;     // Catch: Throwable -> L167
        monitor-enter(r19);     // Catch: Throwable -> L167
        this.mFinishedCreatingEglSurface = true;     // Catch: Throwable -> L131
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L131
        monitor-exit(r19);     // Catch: Throwable -> L131
        r8 = false;
        goto L144
    L131:
        th = move-exception;
        throw th;     // Catch: Throwable -> L167
    L144:
        if (r9 == false) goto L146;
        r6 = (GL10) this.mEglHelper.createGL();     // Catch: Throwable -> L167
        r9 = false;
    L146:
        if (r7 == false) goto L151;
        IJsRender r20 = this.mRender;     // Catch: Throwable -> L167
        if (r20 == null) goto L150;
        r20.onSurfaceCreated(r6, this.mEglHelper.mEglConfig);     // Catch: Throwable -> L167
    L150:
        r7 = false;
    L151:
        if (r10 == false) goto L156;
        IJsRender r21 = this.mRender;     // Catch: Throwable -> L167
        if (r21 == null) goto L155;
        r21.onSurfaceChanged(r6, r12, r13);     // Catch: Throwable -> L167
    L155:
        r10 = false;
    L156:
        IJsRender r22 = this.mRender;     // Catch: Throwable -> L167
        if (r22 == null) goto L159;
        r22.onDrawFrame(r6, this);     // Catch: Throwable -> L167
    L159:
        if (r11 == false) goto L188;
        Log.w("JsGlThread", "GLThread, doRenderNotification: true");     // Catch: Throwable -> L167
        r4 = true;
        r11 = false;
        goto L188
    L98:
        if (r3 == true) goto L100;
        this.mEventQueueWhenNoSurface.add(r14);     // Catch: Throwable -> L167
        goto L3
    L100:
        if (this.mEventQueueWhenNoSurface.isEmpty() == false) goto L102;
    L107:
        r14.run();     // Catch: Throwable -> L167
        goto L3
    L102:
        Log.i("JsGlThread", "GLThread, event != null, handle mEventQueueWhenNoSurface, size=" + this.mEventQueueWhenNoSurface.size());     // Catch: Throwable -> L167
        Iterator<Runnable> r23 = this.mEventQueueWhenNoSurface.iterator();     // Catch: Throwable -> L167
    L104:
        if (r23.hasNext() == false) goto L106;
        r23.next().run();     // Catch: Throwable -> L167
        goto L104
    L106:
        this.mEventQueueWhenNoSurface.clear();     // Catch: Throwable -> L167
    L26:
        if (this.mEventQueueWhenNoSurface.isEmpty() == false) goto L28;
    L30:
        boolean r24 = this.mPaused;     // Catch: Throwable -> L164
        boolean r25 = this.mRequestPaused;     // Catch: Throwable -> L164
        if (r24 == r25) goto L33;
        this.mPaused = r25;     // Catch: Throwable -> L164
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L164
    L35:
        if (this.mShouldReleaseEglContext == false) goto L38;
        stopEglSurfaceLocked();     // Catch: Throwable -> L164
        stopEglContextLocked();     // Catch: Throwable -> L164
        this.mShouldReleaseEglContext = false;     // Catch: Throwable -> L164
        r5 = true;
    L38:
        if (this.mIsEglContextLost == false) goto L40;
        stopEglSurfaceLocked();     // Catch: Throwable -> L164
        stopEglContextLocked();     // Catch: Throwable -> L164
        this.mIsEglContextLost = false;     // Catch: Throwable -> L164
    L40:
        if (r25 == true) goto L42;
    L44:
        if (r25 == false) goto L56;
        if (this.mHaveEglContext == false) goto L56;
        IEglProvider r26 = this.mEglProvider;     // Catch: Throwable -> L164
        if (r26 != null) goto L50;
    L52:
        boolean r27 = false;
    L53:
        if (r27 == true) goto L56;
        stopEglContextLocked();     // Catch: Throwable -> L164
        goto L56
    L50:
        if (r26.getPreserveEGLContextOnPause() == false) goto L52;
        r27 = true;
    L56:
        if (this.mHasSurface == true) goto L64;
        if (this.mWaitingForSurface == true) goto L64;
        if (this.mHaveEglSurface == false) goto L62;
        stopEglSurfaceLocked();     // Catch: Throwable -> L164
    L62:
        this.mWaitingForSurface = true;     // Catch: Throwable -> L164
        this.mSurfaceIsBad = false;     // Catch: Throwable -> L164
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L164
    L64:
        if (this.mHasSurface == true) goto L66;
    L68:
        if (r4 == false) goto L71;
        this.mWantRenderNotification = false;     // Catch: Throwable -> L164
        this.mRenderComplete = true;     // Catch: Throwable -> L164
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L164
        r4 = false;
    L71:
        if (readyToDraw() == false) goto L163;
        if (this.mHaveEglContext == true) goto L83;
        if (r5 == false) goto L186;
        r5 = false;
        goto L83
    L186:
        this.mEglHelper.start();     // Catch: RuntimeException -> L79 Throwable -> L164
    L78:
        this.mHaveEglContext = true;     // Catch: Throwable -> L164
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L164
        r7 = true;
    L79:
        e = move-exception;
        this.myGLThreadHelper.releaseEglContextLocked(this);     // Catch: Throwable -> L164
        throw e;     // Catch: Throwable -> L164
    L83:
        if (this.mHaveEglContext == false) goto L88;
        if (this.mHaveEglSurface == true) goto L88;
        this.mHaveEglSurface = true;     // Catch: Throwable -> L164
        r8 = true;
        r9 = true;
        r10 = true;
    L88:
        if (this.mHaveEglSurface == false) goto L163;
        if (this.mSizeChanged == false) goto L92;
        int r28 = this.mWidth;     // Catch: Throwable -> L164
        int r29 = this.mHeight;     // Catch: Throwable -> L164
        this.mWantRenderNotification = true;     // Catch: Throwable -> L164
        this.mSizeChanged = false;     // Catch: Throwable -> L164
        r12 = r28;
        r13 = r29;
        r8 = true;
        r10 = true;
    L92:
        this.mRequestRender = false;     // Catch: Throwable -> L164
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L164
        if (this.mWantRenderNotification == false) goto L95;
        r11 = true;
    L163:
        this.myGLThreadHelper.wait();     // Catch: Throwable -> L164
        goto L185
    L66:
        if (this.mWaitingForSurface == false) goto L68;
        this.mWaitingForSurface = false;     // Catch: Throwable -> L164
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L164
        goto L68
    L42:
        if (this.mHaveEglSurface == false) goto L44;
        stopEglSurfaceLocked();     // Catch: Throwable -> L164
        goto L44
    L33:
        r25 = false;
        goto L35
    L28:
        if (this.mEglHelper.hasSurface() == false) goto L30;
    L8:
        monitor-exit(r15);     // Catch: Throwable -> L164
        MyGLThreadHelper r30 = this.myGLThreadHelper;
        monitor-enter(r30);
        Log.w("JsGlThread", "guardedRun finally...");     // Catch: Throwable -> L15
        stopEglSurfaceLocked();     // Catch: Throwable -> L15
        stopEglContextLocked();     // Catch: Throwable -> L15
        monitor-exit(r30);     // Catch: Throwable -> L15
        this.mEventQueueWhenNoSurface.clear();
        return;
    L15:
        th = move-exception;
        throw th;
    L167:
        th = move-exception;
        monitor-enter(this.myGLThreadHelper);
        Log.w("JsGlThread", "guardedRun finally...");     // Catch: Throwable -> L174
        stopEglSurfaceLocked();     // Catch: Throwable -> L174
        stopEglContextLocked();     // Catch: Throwable -> L174
        this.mEventQueueWhenNoSurface.clear();
        throw th;
    L174:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$onResume$3() {
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        this.mRequestPaused = false;     // Catch: Throwable -> L17
        this.mRequestRender = true;     // Catch: Throwable -> L17
        this.mRenderComplete = false;     // Catch: Throwable -> L17
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L17
    L7:
        if (this.mExited == true) goto L15;
        if (this.mPaused == false) goto L15;
        if (this.mRenderComplete == true) goto L15;
        this.myGLThreadHelper.wait();     // Catch: InterruptedException -> L14 Throwable -> L17
    L14:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$onSurfaceChange$4(int r3, int r4) {
        Log.i("JsGlThread", "MainThread, onWindowResize: (" + r3 + ", " + r4 + ")");
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        this.mWidth = r3;     // Catch: Throwable -> L23
        this.mHeight = r4;     // Catch: Throwable -> L23
        this.mSizeChanged = true;     // Catch: Throwable -> L23
        this.mRequestRender = true;     // Catch: Throwable -> L23
        this.mRenderComplete = false;     // Catch: Throwable -> L23
        if (Thread.currentThread() != this) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L8:
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L23
    L10:
        if (this.mExited == true) goto L20;
        if (this.mPaused == true) goto L20;
        if (this.mRenderComplete == true) goto L20;
        if (ableToDraw() == false) goto L20;
        this.myGLThreadHelper.wait();     // Catch: InterruptedException -> L19 Throwable -> L23
    L19:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L23
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L23
        Log.i("JsGlThread", "MainThread, onWindowResize end");
        return;
    L23:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$onSurfaceCreate$1() {
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        this.mHasSurface = true;     // Catch: Throwable -> L17
        this.mFinishedCreatingEglSurface = false;     // Catch: Throwable -> L17
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L17
    L7:
        if (this.mWaitingForSurface == false) goto L15;
        if (this.mFinishedCreatingEglSurface == true) goto L15;
        if (this.mExited == true) goto L15;
        this.myGLThreadHelper.wait();     // Catch: InterruptedException -> L14 Throwable -> L17
    L14:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$onSurfaceDestroy$2() {
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        this.mHasSurface = false;     // Catch: Throwable -> L15
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L15
    L7:
        if (this.mWaitingForSurface == true) goto L13;
        if (this.mExited == true) goto L13;
        this.myGLThreadHelper.wait();     // Catch: InterruptedException -> L12 Throwable -> L15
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
        Log.i("JsGlThread", "MainThread, requestExitAndWait begin ...");
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        this.mShouldExit = true;     // Catch: Throwable -> L14
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L14
    L7:
        if (this.mExited == true) goto L11;
        this.myGLThreadHelper.wait();     // Catch: InterruptedException -> L10 Throwable -> L14
    L10:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L14
        goto L7
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L14
        Log.i("JsGlThread", "MainThread, requestExitAndWait end ...");
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void lambda$requestRenderAndWait$0() {
        MyGLThreadHelper r0 = this.myGLThreadHelper;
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
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L22
    L10:
        if (this.mExited == true) goto L20;
        if (this.mPaused == true) goto L20;
        if (this.mRenderComplete == true) goto L20;
        if (ableToDraw() == false) goto L20;
        this.myGLThreadHelper.wait();     // Catch: InterruptedException -> L19 Throwable -> L22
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
        Log.i("JsGlThread", "GLThread, stopEglContextLocked: mHaveEglContext=" + this.mHaveEglContext);
        if (this.mHaveEglContext == false) goto L6;
        this.mEglHelper.finish();
        this.mHaveEglContext = false;
        this.myGLThreadHelper.releaseEglContextLocked(this);
        return;
    }

    private void stopEglSurfaceLocked() {
        Log.i("JsGlThread", "GLThread, stopEglSurfaceLocked: mHaveEglSurface=" + this.mHaveEglSurface);
        if (this.mHaveEglSurface == false) goto L6;
        this.mHaveEglSurface = false;
        this.mEglHelper.destroySurface();
        return;
    }

    public boolean ableToDraw() {
        if (this.mHaveEglContext == true) goto L5;
    L9:
        return false;
    L5:
        if (this.mHaveEglSurface == false) goto L9;
        if (readyToDraw() == false) goto L9;
        return true;
    }

    public void dumpQueueEvent() {
        Log.w("js-GLThread", "mEventQueue=" + this.mEventQueue.size());
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public int getRenderMode() {
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        int r1 = this.mRenderMode;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public void init() {
        this.mWidth = 0;
        this.mHeight = 0;
        this.mRequestRender = true;
        this.mRenderMode = 1;
        this.mWantRenderNotification = false;
        this.mShouldExit = false;
        this.mExited = false;
        this.mRequestPaused = false;
        this.mPaused = false;
        this.mHasSurface = false;
        this.mSurfaceIsBad = false;
        this.mWaitingForSurface = false;
        this.mHaveEglContext = false;
        this.mHaveEglSurface = false;
        this.mFinishedCreatingEglSurface = false;
        this.mShouldReleaseEglContext = false;
        this.mRenderComplete = false;
        Log.i("JsGlThread", "Clear GL event queue, size: " + this.mEventQueue.size());
        this.mEventQueue.clear();
        this.mEventQueueWhenNoSurface.clear();
        this.mSizeChanged = true;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onDestroy() {
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onPause() {
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        this.mRequestPaused = true;     // Catch: Throwable -> L15
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L15
    L7:
        if (this.mExited == true) goto L13;
        if (this.mPaused == true) goto L13;
        this.myGLThreadHelper.wait();     // Catch: InterruptedException -> L12 Throwable -> L15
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
        postToWork(new f(this));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onSurfaceChange(final int r2, final int r3) {
        postToWork(new c(this, r2, r3));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onSurfaceCreate() {
        postToWork(new e(this));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void onSurfaceDestroy() {
        postToWork(new d(this));
    }

    @Override // org.cocos2dx.lib.js.common.OnSwapBufferListener
    public int onSwapBuffer() {
        int r0 = this.mEglHelper.swap();
        if (r0 != 12288) goto L5;
    L15:
        return r0;
    L5:
        if (r0 == 12302) goto L14;
        Utils.logEglErrorAsWarning("GLThread", "eglSwapBuffers", r0);
        MyGLThreadHelper r1 = this.myGLThreadHelper;
        monitor-enter(r1);
        this.mSurfaceIsBad = true;     // Catch: Throwable -> L11
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    L14:
        this.mIsEglContextLost = true;
        goto L15
    }

    @Override // org.cocos2dx.lib.js.common.OnSwapBufferListener
    public void onYieldOrSleep() {
    L7:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (this.mIsSeparateThread == false) goto L5;
        Thread.yield();     // Catch: InterruptedException -> L7
    L10:
        return;
    L5:
        Thread.sleep(16);     // Catch: InterruptedException -> L7
        goto L10
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void postToEventQueue(Runnable r3) {
        if (r3 == null) goto L12;
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        this.mEventQueue.add(r3);     // Catch: Throwable -> L8
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    L12:
        throw new IllegalArgumentException("r must not be null");
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void requestExitAndWait() {
        postToWork(new a(this));
    }

    public void requestReleaseEglContextLocked() {
        this.mShouldReleaseEglContext = true;
        this.myGLThreadHelper.notifyAll();
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void requestRender() {
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        this.mRequestRender = true;     // Catch: Throwable -> L8
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void requestRenderAndWait() {
        postToWork(new b(this));
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName(com.yy.base.taskexecutor.hook.f.f("JsGLThread " + getId(), "\u200borg.cocos2dx.lib.js.common.JsGlThread"));
        guardedRun();     // Catch: Throwable -> L7 InterruptedException -> L13
        Runnable r2 = this.mGLThreadExitCallback[0];
        if (r2 == null) goto L16;
        r2.run();
        this.mGLThreadExitCallback[0] = null;
    L16:
        this.mEglHelper = null;
        this.myGLThreadHelper.threadExiting(this);
        Log.i("JsGlThread", "GL Thread: " + getId() + " exited!");
        return;
    L7:
        th = move-exception;
        if (this.mGLThreadExitCallback[0] == null) goto L11;
        this.mGLThreadExitCallback[0].run();
        this.mGLThreadExitCallback[0] = null;
    L11:
        this.mEglHelper = null;
        this.myGLThreadHelper.threadExiting(this);
        throw th;
    L14:
        if (this.mGLThreadExitCallback[0] == null) goto L16;
        this.mGLThreadExitCallback[0].run();
        this.mGLThreadExitCallback[0] = null;
        goto L16
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void setGLThreadExitCallback(Runnable r3) {
        this.mGLThreadExitCallback[0] = r3;
    }

    public void setIsSeparateThread(boolean r1) {
        this.mIsSeparateThread = r1;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void setIsWaitInWordThread(boolean r1) {
        this.mIsWaitInWorkThread = r1;
    }

    @Override // org.cocos2dx.lib.js.common.IJsGlThread
    public void setRender(IJsRender r1) {
        this.mRender = r1;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void setRenderMode(int r2) {
        if (r2 < 0) goto L14;
        if (r2 > 1) goto L14;
        MyGLThreadHelper r0 = this.myGLThreadHelper;
        monitor-enter(r0);
        this.mRenderMode = r2;     // Catch: Throwable -> L10
        this.myGLThreadHelper.notifyAll();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    L14:
        throw new IllegalArgumentException("renderMode");
    }

    @Override // org.cocos2dx.lib.common.gl.IGlThread
    public void startGlThread() {
        com.yy.base.taskexecutor.hook.f.h(this, "\u200borg.cocos2dx.lib.js.common.JsGlThread").start();
    }
}
