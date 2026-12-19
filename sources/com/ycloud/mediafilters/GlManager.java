package com.ycloud.mediafilters;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ycloud.toolbox.gles.a;
import com.ycloud.toolbox.gles.core.b;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"NewApi"})
public class GlManager implements Runnable {
    private int mBitFlag;
    private ArrayList<AbstractYYMediaFilter> mFilterArray;
    public GlHandler mGlHandler;
    public Thread mLooperThread;
    private IMediaSession mMediaSession;
    private a mOffscreenSurface;
    private Object mSharedContext;
    private AtomicBoolean mStartLock;

    private static class GlHandler extends Handler {
        private WeakReference<GlManager> mWeakGLManager;

        GlHandler(GlManager r2) {
            this.mWeakGLManager = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r2) {
            if (this.mWeakGLManager.get() != null) goto L6;
            c.v("GlManager", "GLHandler.handleMessage: GlManager is null");
            return;
        }
    }

    static {
        com.yy.hiyo.aab.aop.a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L4
        return;
    L4:
        e = move-exception;
        c.e("GlManager", "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
    }

    public GlManager(Object r7) {
        this.mStartLock = new AtomicBoolean(false);
        this.mMediaSession = null;
        this.mBitFlag = 1;
        this.mFilterArray = new ArrayList();
        if (r7 == null) goto L5;
        c.l("GlManager", "GLManager use sharedContext");
        this.mSharedContext = r7;
    L5:
        long r1 = System.currentTimeMillis();
        f r8 = new f(this, "ymrsdk_GlManager", "\u200bcom.ycloud.mediafilters.GlManager", "com.ycloud.mediafilters.GlManager#<init>");
        this.mLooperThread = r8;
        r8.setPriority(9);
        f.h(this.mLooperThread, "\u200bcom.ycloud.mediafilters.GlManager").start();
        c.l("GlManager", "[procedure] GlManager constructor cost:" + (System.currentTimeMillis() - r1));
    }

    private void deInitEGL() {
        a r0 = this.mOffscreenSurface;
        if (r0 == null) goto L6;
        r0.release();
        this.mOffscreenSurface = null;
        return;
    }

    private void initEGL() {
        com.ycloud.toolbox.gles.c r0 = new com.ycloud.toolbox.gles.c(this.mSharedContext, this.mBitFlag);
        this.mOffscreenSurface = r0;
        r0.makeCurrent();
        c.l("GlManager", "[procedure] Texture created thread id:" + Thread.currentThread().getId());
    }

    private void releaseFilters() {
        ArrayList<AbstractYYMediaFilter> r0 = this.mFilterArray;
        monitor-enter(r0);
        Iterator<AbstractYYMediaFilter> r1 = this.mFilterArray.iterator();     // Catch: Throwable -> L13
    L6:
        if (r1.hasNext() == false) goto L10;
        AbstractYYMediaFilter r2 = r1.next();     // Catch: Throwable -> L13
        if (r2 == null) goto L6;
        r2.deInit();     // Catch: Throwable -> L13
        goto L6
    L10:
        this.mFilterArray.clear();     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private void setBitFlag(int r1) {
        this.mBitFlag = r1;
    }

    public boolean checkSameThread() {
        if (Thread.currentThread().getId() != getThreadId()) goto L5;
        return true;
    L5:
        return false;
    }

    public Object getEglContext() {
        return this.mOffscreenSurface.a().getEglContext();
    }

    public com.ycloud.toolbox.gles.core.f getEglCore() {
        return this.mOffscreenSurface.a();
    }

    public Handler getHandler() {
        return this.mGlHandler;
    }

    public Looper getLooper() {
        return this.mGlHandler.getLooper();
    }

    public long getThreadId() {
        return this.mLooperThread.getId();
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public boolean post(Runnable r3) {
        return this.mGlHandler.post(r3);
    L4:
        th = move-exception;
        c.e(this, "[exception] GlManager PostRunnable exeception:" + th.toString());
        return false;
    }

    public void quit() {
        c.j(this, "[tracer] quit GlManager thread.");
        this.mGlHandler.post(new AnonymousClass1(this));
    }

    public void registerFilter(AbstractYYMediaFilter r3) {
        ArrayList<AbstractYYMediaFilter> r0 = this.mFilterArray;
        monitor-enter(r0);
        this.mFilterArray.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void resetContext() {
        this.mOffscreenSurface.makeCurrent();
    }

    @Override // java.lang.Runnable
    public void run() {
        c.l("GlManager", "[procedure] glManager thread begin!!!!!");
        Looper.prepare();     // Catch: Throwable -> L27
        this.mGlHandler = new GlHandler(this);     // Catch: Throwable -> L27
        initEGL();     // Catch: Throwable -> L27
        onStart();     // Catch: Throwable -> L27
        AtomicBoolean r2 = this.mStartLock;     // Catch: Throwable -> L27
        monitor-enter(r2);     // Catch: Throwable -> L27
        this.mStartLock.set(true);     // Catch: Throwable -> L24
        this.mStartLock.notifyAll();     // Catch: Throwable -> L24
        monitor-exit(r2);     // Catch: Throwable -> L24
        Looper.loop();     // Catch: Throwable -> L27
        releaseFilters();
        deInitEGL();     // Catch: Throwable -> L11
    L13:
        onStop();
        IMediaSession r0 = this.mMediaSession;
        if (r0 == null) goto L16;
        r0.glMgrCleanup();
        this.mMediaSession = null;
    L16:
        AtomicBoolean r3 = this.mStartLock;
        monitor-enter(r3);
        this.mStartLock.notifyAll();     // Catch: Throwable -> L21
        monitor-exit(r3);     // Catch: Throwable -> L21
    L45:
        c.l("[ymrsdk]", "[procedure] glManager thread exit!!!!!");
        return;
    L21:
        th = move-exception;
        throw th;
    L11:
        th = move-exception;
        c.e("GlManager", "[exception]deInitEGL exception occur, " + th.toString());
        goto L13
    L24:
        th = move-exception;
        throw th;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        c.e("GlManager", "[exception] exception occur, " + th.toString());     // Catch: Throwable -> L53
        setBitFlag(0);     // Catch: Throwable -> L53
        b.e(true);     // Catch: Throwable -> L53
        initEGL();     // Catch: Throwable -> L53
        onStart();     // Catch: Throwable -> L53
        monitor-enter(this.mStartLock);     // Catch: Throwable -> L53
        this.mStartLock.set(true);     // Catch: Throwable -> L50
        this.mStartLock.notifyAll();     // Catch: Throwable -> L50
        Looper.loop();     // Catch: Throwable -> L53
        releaseFilters();
        deInitEGL();     // Catch: Throwable -> L36
    L38:
        onStop();
        IMediaSession r1 = this.mMediaSession;
        if (r1 == null) goto L42;
        r1.glMgrCleanup();
        this.mMediaSession = null;
    L42:
        monitor-enter(this.mStartLock);
        this.mStartLock.notifyAll();     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        throw th;
    L36:
        th = move-exception;
        c.e("GlManager", "[exception]deInitEGL exception occur, " + th.toString());
        goto L38
    L50:
        th = move-exception;
        throw th;     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        releaseFilters();
        deInitEGL();     // Catch: Throwable -> L57
    L59:
        onStop();
        IMediaSession r4 = this.mMediaSession;
        if (r4 == null) goto L63;
        r4.glMgrCleanup();
        this.mMediaSession = null;
    L63:
        monitor-enter(this.mStartLock);
        this.mStartLock.notifyAll();     // Catch: Throwable -> L67
        throw th;
    L67:
        th = move-exception;
        throw th;
    L57:
        th = move-exception;
        c.e("GlManager", "[exception]deInitEGL exception occur, " + th.toString());
        goto L59
    }

    public void setMediaSession(IMediaSession r1) {
        this.mMediaSession = r1;
    }

    public void waitUntilRun() {
        AtomicBoolean r0 = this.mStartLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mStartLock.get() == false) goto L15;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L15:
        this.mStartLock.wait();     // Catch: InterruptedException -> L8 Throwable -> L12
    L8:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L12
        goto L10
    }
}
