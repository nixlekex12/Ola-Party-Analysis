package com.yy.transvod.player.opengles;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.view.Surface;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import com.yy.transvod.player.log.TLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class EglOffScreenSurface {
    private final EglOffScreenSurfaceCallback mCallback;
    private IEglCore mEglCore;
    private final AtomicBoolean mEndLock;
    private Handler mGlThreadHandle;
    private boolean mIsEglCoreSetup;
    private Surface mOffScreenSurface;
    private SurfaceTexture mOffScreenSurfaceTexture;
    private final AtomicBoolean mStartLock;
    private final AtomicBoolean mSurfaceLock;
    private int mTextureId;

    public interface EglOffScreenSurfaceCallback {
        void onEglCoreSetupError();

        void onEglShareContext(Object r1);

        void onFrameAvailable(SurfaceTexture r1, int r2);
    }

    public EglOffScreenSurface(EglOffScreenSurfaceCallback r4) {
        this.mTextureId = -1;
        this.mStartLock = new AtomicBoolean(false);
        this.mEndLock = new AtomicBoolean(false);
        this.mSurfaceLock = new AtomicBoolean(false);
        TLog.info(this, "EglOffScreenSurface ++ : USE_SUB_THREAD true");
        this.mCallback = r4;
        b r5 = new b(EglOffScreenSurface.class.getSimpleName(), "\u200bcom.yy.transvod.player.opengles.EglOffScreenSurface", "com.yy.transvod.player.opengles.EglOffScreenSurface#<init>");
        f.h(r5, "\u200bcom.yy.transvod.player.opengles.EglOffScreenSurface").start();
        this.mGlThreadHandle = new Handler(r5.getLooper());
        initEgl();
    }

    static /* synthetic */ void access$000(EglOffScreenSurface r0) {
        r0.onCreateSurface();
    }

    static /* synthetic */ AtomicBoolean access$100(EglOffScreenSurface r0) {
        return r0.mSurfaceLock;
    }

    static /* synthetic */ void access$200(EglOffScreenSurface r0) {
        r0.onNotifyShareContext();
    }

    static /* synthetic */ void access$300(EglOffScreenSurface r0) {
        r0.onRelease();
    }

    static /* synthetic */ AtomicBoolean access$400(EglOffScreenSurface r0) {
        return r0.mEndLock;
    }

    static /* synthetic */ void access$500(EglOffScreenSurface r0) {
        r0.onInitEGL();
    }

    static /* synthetic */ AtomicBoolean access$600(EglOffScreenSurface r0) {
        return r0.mStartLock;
    }

    static /* synthetic */ EglOffScreenSurfaceCallback access$700(EglOffScreenSurface r0) {
        return r0.mCallback;
    }

    static /* synthetic */ int access$800(EglOffScreenSurface r0) {
        return r0.mTextureId;
    }

    private boolean initEgl() {
        this.mGlThreadHandle.post(new AnonymousClass4(this));
        AtomicBoolean r0 = this.mStartLock;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.mStartLock.get() == false) goto L18;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return this.mIsEglCoreSetup;
    L18:
        this.mStartLock.wait();     // Catch: InterruptedException -> L8 Throwable -> L13
    L8:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L13
        goto L10
    }

    private void onCreateSurface() {
        this.mTextureId = OpenGLUtils.createTexture();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.mTextureId);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
        GLES20.glBindTexture(36197, 0);
        this.mOffScreenSurfaceTexture = new SurfaceTexture(this.mTextureId);
        this.mOffScreenSurface = new Surface(this.mOffScreenSurfaceTexture);
        this.mOffScreenSurfaceTexture.setOnFrameAvailableListener(new AnonymousClass5(this));
        OpenGLUtils.checkGlError("EglOffScreenSurface :onCreateSurface()");
    }

    private void onDestroySurface() {
        Surface r0 = this.mOffScreenSurface;
        if (r0 == null) goto L5;
        r0.release();
        this.mOffScreenSurface = null;
    L5:
        SurfaceTexture r1 = this.mOffScreenSurfaceTexture;
        if (r1 == null) goto L9;
        r1.release();
        this.mOffScreenSurfaceTexture = null;
        return;
    }

    private void onInitEGL() {
        EglCore r0 = new EglCore();
        this.mEglCore = r0;
        r0.setup(null);
        if (this.mEglCore.createSurface(null) == false) goto L5;
        this.mIsEglCoreSetup = true;
        OpenGLUtils.checkGlError("EglOffScreenSurface :initEgl()");
        return;
    L5:
        if (this.mCallback == null) goto L10;
        TLog.error(this, "EglOffScreenSurface : initEGL error");
        this.mCallback.onEglCoreSetupError();
        return;
    }

    private void onNotifyShareContext() {
        Object r0 = this.mEglCore.getEglContext();
        EglOffScreenSurfaceCallback r1 = this.mCallback;
        if (r1 == null) goto L6;
        r1.onEglShareContext(r0);
        return;
    }

    private void onRelease() {
        IEglCore r0 = this.mEglCore;
        if (r0 == null) goto L5;
        r0.release();
        this.mEglCore = null;
    L5:
        onDestroySurface();
        this.mIsEglCoreSetup = false;
    }

    public Surface getSurface() {
        TLog.info(this, "EglOffScreenSurface : getSurface");
        if (this.mIsEglCoreSetup == true) goto L6;
        return null;
    L6:
        Surface r0 = this.mOffScreenSurface;
        if (r0 == null) goto L9;
        return r0;
    L9:
        this.mGlThreadHandle.post(new AnonymousClass1(this));
        AtomicBoolean r1 = this.mSurfaceLock;
        monitor-enter(r1);
    L20:
        th = move-exception;
        throw th;
    L12:
        if (this.mSurfaceLock.get() == false) goto L25;
    L17:
        monitor-exit(r1);     // Catch: Throwable -> L20
        return this.mOffScreenSurface;
    L25:
        this.mSurfaceLock.wait();     // Catch: InterruptedException -> L15 Throwable -> L20
    L15:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L20
        goto L17
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.mOffScreenSurfaceTexture;
    }

    public void notifyShareContextOnGlThread() {
        TLog.info(this, "EglOffScreenSurface : notifyShareContextOnGlThread");
        if (this.mIsEglCoreSetup == true) goto L5;
    L9:
        TLog.info(this, "EglOffScreenSurface : notifyShareContextOnGlThread error :  mIsEglCoreSetup = " + this.mIsEglCoreSetup + " mOffScreenSurface = " + this.mOffScreenSurface);
        return;
    L5:
        if (this.mOffScreenSurface == null) goto L9;
        this.mGlThreadHandle.post(new AnonymousClass2(this));
    }

    public void release() {
        TLog.info(this, "EglOffScreenSurface : release");
        this.mGlThreadHandle.post(new AnonymousClass3(this));
        AtomicBoolean r0 = this.mEndLock;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mEndLock.get() == false) goto L15;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L15:
        this.mEndLock.wait();     // Catch: InterruptedException -> L8 Throwable -> L12
    L8:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L12
        goto L10
    }
}
