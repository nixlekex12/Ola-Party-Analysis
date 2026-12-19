package com.yy.mediaframework;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.filters.AbstractYYMediaFilter;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gles.EglFactory;
import com.yy.mediaframework.gles.IEglCore;
import com.yy.mediaframework.gles.IEglSurfaceBase;
import com.yy.mediaframework.stat.UploadStatManager;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.mediaframework.utils.YMFLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"NewApi"})
public class GlManager implements Runnable {
    private int mDefaultHeight;
    private int mDefaultWidth;
    private IEglCore mEglCore;
    private IEglSurfaceBase mEnvSurface;
    private ArrayList<AbstractYYMediaFilter> mFilterArray;
    public GlHandler mGlHandler;
    public YMFGlManagerTest mGlManagerTest;
    private boolean mIsInitException;
    private AtomicBoolean mIsQuit;
    public Thread mLooperThread;
    private Object mSharedContext;
    private AtomicBoolean mStartLock;
    private int mType;
    private VideoLiveFilterContext mVideoLiveFilterContext;

    private static class GlHandler extends Handler {
        private WeakReference<GlManager> mWeakGLManager;

        public GlHandler(GlManager r2) {
            this.mWeakGLManager = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r2) {
            int r3 = r2.what;
            if (this.mWeakGLManager.get() != null) goto L6;
            YMFLog.warn(this, "[Procedur]", "handleMessage: GlManager is null");
            return;
        }
    }

    public GlManager(int r6, Object r7) {
        this.mStartLock = new AtomicBoolean(false);
        this.mDefaultWidth = 10;
        this.mDefaultHeight = 10;
        this.mFilterArray = new ArrayList();
        this.mIsQuit = new AtomicBoolean(false);
        this.mType = r6;
        this.mSharedContext = r7;
        long r8 = System.currentTimeMillis();
        f r0 = new f(this, "YY_yyvideolib_GlManager_Thread", "\u200bcom.yy.mediaframework.GlManager", "com.yy.mediaframework.GlManager#<init>");
        this.mLooperThread = r0;
        f.h(r0, "\u200bcom.yy.mediaframework.GlManager").start();
        AtomicBoolean r1 = this.mStartLock;
        monitor-enter(r1);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.mStartLock.get() == false) goto L18;
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L13
        YMFLog.info(this, "[Procedur]", "GlManager constructor cost:" + (System.currentTimeMillis() - r8));
        return;
    L18:
        this.mStartLock.wait();     // Catch: InterruptedException -> L8 Throwable -> L13
    L8:
        e = move-exception;
        YMFLog.error(this, "[Procedur]", "GlManager construct exeception:" + e.getMessage());     // Catch: Throwable -> L13
        goto L10
    }

    private void InitEGL() {
        this.mIsInitException = true;
        String r1 = Build.MODEL;
        if (r1.equalsIgnoreCase("M355") == true) goto L8;
        if (r1.equalsIgnoreCase("M351") == true) goto L8;
        r1.equalsIgnoreCase("GT-I9500");
    L8:
        if (r1.equalsIgnoreCase("vivo X3t") == false) goto L10;
    L15:
        IEglCore r0 = EglFactory.createEGL(this.mSharedContext, 0);
    L16:
        this.mEglCore = r0;
        IEglSurfaceBase r2 = this.mEglCore.createSurfaceBase();
        this.mEnvSurface = r2;
        r2.createOffscreenSurface(this.mDefaultWidth, this.mDefaultHeight);
        this.mEglCore.makeCurrent(this.mEnvSurface);
        YMFLog.info(this, "[Procedur]", "Texture created thread id:" + Thread.currentThread().getId());
        this.mIsInitException = false;
        return;
    L10:
        if (r1.equalsIgnoreCase("2013023") == true) goto L15;
        if (r1.equalsIgnoreCase("Lenovo K900") == true) goto L15;
        r0 = EglFactory.createEGL(this.mSharedContext, 1);
        goto L16
    }

    private void deInitEGL() {
        if (this.mEnvSurface == null) goto L5;
        this.mEglCore.makeNothingCurrent();
        this.mEnvSurface.releaseEglSurface();
        this.mEnvSurface = null;
    L5:
        IEglCore r0 = this.mEglCore;
        if (r0 == null) goto L9;
        r0.release();
        this.mEglCore = null;
        return;
    }

    private void releaseFilters() {
        YMFLog.info(this, "[Procedur]", "releaseFilters");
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

    public boolean checkSameThread() {
        if (Thread.currentThread().getId() != getThreadId()) goto L5;
        return true;
    L5:
        return false;
    }

    public IEglCore getEglCore() {
        return this.mEglCore;
    }

    public Handler getHandler() {
        return this.mGlHandler;
    }

    public long getThreadId() {
        return this.mLooperThread.getId();
    }

    public boolean post(Runnable r4) {
        if (this.mIsQuit.get() == false) goto L12;
        return false;
    L12:
    L9:
        th = move-exception;
        YMFLog.error(this, "[Procedur]", "GlManager PostRunnable exeception:" + th.toString());
        return false;
    L6:
        if (this.mGlHandler.getLooper() == null) goto L14;
        return this.mGlHandler.post(r4);
    L14:
        return false;
    }

    public boolean postDelayed(Runnable r5, int r6) {
    L7:
        th = move-exception;
        YMFLog.error(this, "[Procedur]", "GlManager PostRunnable exeception:" + th.toString());
        return false;
    L4:
        if (this.mGlHandler.getLooper() == null) goto L12;
        return this.mGlHandler.postDelayed(r5, r6);
    L12:
        return false;
    }

    public void quit() {
        this.mIsQuit.set(true);
        YMFLog.info(this, "[Procedur]", "quit GlManager thread, quitSafely...");
        this.mGlManagerTest.quit();
        Looper r0 = Looper.myLooper();
        if (r0 == null) goto L6;
        r0.quitSafely();
        return;
    }

    public void registerFilter(AbstractYYMediaFilter r3) {
        YMFLog.info(this, "[Procedur]", "registerFilter");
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
        this.mEglCore.makeCurrent(this.mEnvSurface);
    }

    @Override // java.lang.Runnable
    public void run() {
        YMFLog.info(this, "[Procedur]", "glManager thread begin!!!!!");
        YMFLiveUsrBehaviorStat.getInstance().notifyVideoGlManagerState(this.mType, true);
        Looper.prepare();     // Catch: Throwable -> L17
        this.mGlHandler = new GlHandler(this);     // Catch: Throwable -> L17
        this.mGlManagerTest = new YMFGlManagerTest(this);     // Catch: Throwable -> L17
        AtomicBoolean r0 = this.mStartLock;     // Catch: Throwable -> L17
        monitor-enter(r0);     // Catch: Throwable -> L17
        this.mStartLock.set(true);     // Catch: Throwable -> L14
        this.mStartLock.notifyAll();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        InitEGL();     // Catch: Throwable -> L17
        Looper.loop();     // Catch: Throwable -> L17
        YMFLog.info(this, "[Procedur]", "glManager releaseFilters");
        releaseFilters();
        deInitEGL();     // Catch: Throwable -> L11
    L29:
        YMFLiveUsrBehaviorStat.getInstance().notifyVideoGlManagerState(this.mType, false);
        YMFLog.info(this, "[Procedur]", "glManager thread exit!!!!!");
        return;
    L11:
        th = th;
        UploadStatManager.getInstance().reportException("2", "103", th.getMessage());
        String r1 = "[Procedur]";
        StringBuilder r2 = new StringBuilder();
    L13:
        r2.append("deInitEGL exception:");
        r2.append(th.getMessage());
        YMFLog.error(this, r1, r2.toString());
        goto L29
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
    L31:
        th = move-exception;
        YMFLog.info(this, "[Procedur]", "glManager releaseFilters");
        releaseFilters();
        deInitEGL();     // Catch: Throwable -> L35
    L37:
        throw th;
    L35:
        th = move-exception;
        UploadStatManager.getInstance().reportException("2", "103", th.getMessage());
        YMFLog.error(this, "[Procedur]", "deInitEGL exception:" + th.getMessage());
        goto L37
    L19:
        if (this.mIsInitException == false) goto L22;
        UploadStatManager r3 = UploadStatManager.getInstance();     // Catch: Throwable -> L31
        String r4 = "2";
        String r5 = "101";
        String r6 = th.getMessage();     // Catch: Throwable -> L31
    L21:
        r3.reportException(r4, r5, r6);     // Catch: Throwable -> L31
        YMFLog.error(this, "[Procedur]", "glManager run exception:" + th.getMessage());     // Catch: Throwable -> L31
        YMFLog.info(this, "[Procedur]", "glManager releaseFilters");
        releaseFilters();
        deInitEGL();     // Catch: Throwable -> L27
    L27:
        th = th;
        UploadStatManager.getInstance().reportException("2", "103", th.getMessage());
        r1 = "[Procedur]";
        r2 = new StringBuilder();
        goto L13
    L22:
        r3 = UploadStatManager.getInstance();     // Catch: Throwable -> L31
        r4 = "2";
        r5 = "102";
        r6 = th.getMessage();     // Catch: Throwable -> L31
        goto L21
    }

    public void setVideoLiveFilterContext(VideoLiveFilterContext r1) {
        this.mVideoLiveFilterContext = r1;
    }
}
