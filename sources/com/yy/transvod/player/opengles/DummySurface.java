package com.yy.transvod.player.opengles;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yy.base.taskexecutor.hook.f;
import com.yy.transvod.player.log.TLog;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
final class DummySurface extends Surface {
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean secure;
    private final DummySurfaceThread thread;
    private boolean threadReleased;

    /* JADX INFO: renamed from: com.yy.transvod.player.opengles.DummySurface$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class DummySurfaceThread extends HandlerThread implements Handler.Callback {

        @NonNull
        private EGLSurfaceTexture eglSurfaceTexture;

        @NonNull
        private Handler handler;

        @Nullable
        private Error initError;

        @Nullable
        private RuntimeException initException;

        @Nullable
        private DummySurface surface;

        public DummySurfaceThread() {
            super(f.f("ExoPlayer:DummySurface", "\u200bcom.yy.transvod.player.opengles.DummySurface$DummySurfaceThread"));
        }

        private void initInternal(int r4) {
            this.eglSurfaceTexture.init(r4);
            SurfaceTexture r1 = this.eglSurfaceTexture.getSurfaceTexture();
            if (r4 == 0) goto L5;
            boolean r5 = true;
        L6:
            this.surface = new DummySurface(this, r1, r5, null);
            return;
        L5:
            r5 = false;
            goto L6
        }

        private void releaseInternal() {
            this.eglSurfaceTexture.release();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r5) {
            int r0 = r5.what;
            if (r0 != 1) goto L5;
            initInternal(r5.arg1);     // Catch: Throwable -> L24 Error -> L26 RuntimeException -> L35
            monitor-enter(this);
            notify();     // Catch: Throwable -> L21
            monitor-exit(this);     // Catch: Throwable -> L21
        L51:
            return true;
        L21:
            th = move-exception;
            throw th;
        L35:
            e = move-exception;
            TLog.error("DummySurface", "Failed to initialize dummy surface\n" + e.getMessage());     // Catch: Throwable -> L24
            this.initException = e;     // Catch: Throwable -> L24
            monitor-enter(this);
            notify();     // Catch: Throwable -> L41
        L41:
            th = move-exception;
            throw th;
        L26:
            e = move-exception;
            TLog.error("DummySurface", "Failed to initialize dummy surface\n" + e.getMessage());     // Catch: Throwable -> L24
            this.initError = e;     // Catch: Throwable -> L24
            monitor-enter(this);
            notify();     // Catch: Throwable -> L32
        L32:
            th = move-exception;
            throw th;
        L5:
            if (r0 == 2) goto L54;
            return true;
        L54:
            releaseInternal();     // Catch: Throwable -> L9
        L8:
            quit();
            return true;
        L9:
            th = move-exception;
            TLog.error("DummySurface", "Failed to release dummy surface\n" + th.getMessage());     // Catch: Throwable -> L13
        L13:
            th = move-exception;
            quit();
            throw th;
        L24:
            th = move-exception;
            monitor-enter(this);
            notify();     // Catch: Throwable -> L48
            throw th;
        L48:
            th = move-exception;
            throw th;
        }

        public DummySurface init(int r4) {
            f.h(this, "\u200bcom.yy.transvod.player.opengles.DummySurface$DummySurfaceThread").start();
            this.handler = new Handler(getLooper(), this);
            this.eglSurfaceTexture = new EGLSurfaceTexture(this.handler);
            monitor-enter(this);
            boolean r2 = false;
            this.handler.obtainMessage(1, r4, 0).sendToTarget();     // Catch: Throwable -> L25
        L6:
            if (this.surface != null) goto L14;
            if (this.initException != null) goto L14;
            if (this.initError != null) goto L14;
            wait();     // Catch: InterruptedException -> L13 Throwable -> L25
        L13:
            r2 = true;
        L14:
            monitor-exit(this);     // Catch: Throwable -> L25
            if (r2 == false) goto L17;
            Thread.currentThread().interrupt();
        L17:
            RuntimeException r5 = this.initException;
            if (r5 != null) goto L24;
            Error r6 = this.initError;
            if (r6 == null) goto L22;
            throw r6;
        L22:
            return this.surface;
        L24:
            throw r5;
        L25:
            th = move-exception;
            throw th;
        }

        public void release() {
            this.handler.sendEmptyMessage(2);
        }
    }

    private DummySurface(DummySurfaceThread r1, SurfaceTexture r2, boolean r3) {
        super(r2);
        this.thread = r1;
        this.secure = r3;
    }

    /* synthetic */ DummySurface(DummySurfaceThread r1, SurfaceTexture r2, boolean r3, AnonymousClass1 r4) {
        this(r1, r2, r3);
    }

    private static int getSecureMode(Context r0) {
        if (GlUtil.isProtectedContentExtensionSupported(r0) == true) goto L5;
        return 0;
    L5:
        if (GlUtil.isSurfacelessContextExtensionSupported() == false) goto L8;
        return 1;
    L8:
        return 2;
    }

    public static synchronized boolean isSecureSupported(Context r3) {
        monitor-enter(DummySurface.class);
        boolean r2 = true;
        if (secureModeInitialized == true) goto L7;
        secureMode = getSecureMode(r3);     // Catch: Throwable -> L13
        secureModeInitialized = true;     // Catch: Throwable -> L13
    L7:
        if (secureMode != 0) goto L11;
        r2 = false;
    L11:
        monitor-exit(DummySurface.class);
        return r2;
    L13:
        th = move-exception;
        throw th;
    }

    public static DummySurface newInstanceV17(Context r0, boolean r1) {
        DummySurfaceThread r2 = new DummySurfaceThread();
        if (r1 == false) goto L5;
        int r3 = secureMode;
    L7:
        return r2.init(r3);
    L5:
        r3 = 0;
        goto L7
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        DummySurfaceThread r0 = this.thread;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.threadReleased == true) goto L7;
        this.thread.release();     // Catch: Throwable -> L9
        this.threadReleased = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }
}
