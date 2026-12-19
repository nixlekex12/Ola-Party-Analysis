package com.ycloud.svplayer.surface;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import com.ycloud.api.common.g;
import com.ycloud.api.process.c;
import com.ycloud.facedetection.b;
import com.ycloud.gpuimagefilter.filter.h;
import com.ycloud.gpuimagefilter.filter.k;
import com.ycloud.gpuimagefilter.filter.n;
import com.ycloud.toolbox.gles.a;
import com.ycloud.toolbox.gles.d;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class ImgProGLManager {
    public static final String TAG = "ImgProGLManager";
    private Context mContext;
    private b mFaceDetectingListener;
    private k mFilterSession;
    private int mFilterSessionId;
    private ImgGLThread mGlThread;
    private n mImageProcessFilterGroup;
    private c mImageProcessListener;
    private int mImageRotationAngle;
    private ImgProCallBack mImgProCallBack;
    private Object mInitReady;
    private AtomicBoolean mInited;
    private boolean mIsReleased;
    private a mOffsreenSurface;
    private int mOutputHeight;
    private Surface mOutputSurface;
    private int mOutputWidth;
    private Object mReleaseSyncLock;
    private boolean mViewMode;
    private com.ycloud.toolbox.gles.b mWindowSurface;

    private class ImgGLThread extends HandlerThread implements Handler.Callback {
        private Handler mHandler;
        final /* synthetic */ ImgProGLManager this$0;

        ImgGLThread(ImgProGLManager r1, String r2) {
            this.this$0 = r1;
            super(f.f(r2, "\u200bcom.ycloud.svplayer.surface.ImgProGLManager$ImgGLThread"));
        }

        public void clearTaskQueue() {
            Handler r0 = this.mHandler;
            if (r0 == null) goto L6;
            r0.removeMessages(4);
            return;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r5) {
            int r0 = r5.what;
            if (r0 == 1) goto L23;
            if (r0 != 2) goto L7;
            interrupt();
            quit();
            if (g.c() == true) goto L19;
        L21:
            this.this$0.unInitInternal();
        L28:
            return false;
        L19:
            if (ImgProGLManager.access$000(this.this$0) == false) goto L21;
            ImgProGLManager.access$300(this.this$0);
            goto L28
        L7:
            if (r0 != 3) goto L9;
            Bundle r6 = r5.getData();
            String r1 = r6.getString("imageBasePath");
            int r7 = r6.getInt("imageRate");
            ImgProGLManager.access$400(this.this$0, r1, r7);
            goto L28
        L9:
            if (r0 != 4) goto L11;
            Bundle r8 = r5.getData();
            String r2 = r8.getString("imageBasePath");
            int r3 = r8.getInt("imageHash", 0);
            boolean r9 = r8.getBoolean("imagePreMultiplyAlpha");
            ImgProGLManager.access$500(this.this$0, r2, r3, r9);
            goto L28
        L11:
            if (r0 != 5) goto L28;
            ImgProGLManager.access$600(this.this$0, (Surface) r5.obj);
            goto L28
        L23:
            if (g.c() == true) goto L25;
        L27:
            ImgProGLManager.access$200(this.this$0);
            goto L28
        L25:
            if (ImgProGLManager.access$000(this.this$0) == false) goto L27;
            ImgProGLManager.access$100(this.this$0);
            goto L28
        }

        public void init() {
            Message r0 = Message.obtain();
            r0.what = 1;
            this.mHandler.sendMessage(r0);
        }

        public void processImage(String r4, int r5, boolean r6) {
            Message r0 = Message.obtain();
            r0.what = 4;
            Bundle r1 = new Bundle();
            r1.putString("imageBasePath", r4);
            r1.putInt("imageHash", r5);
            r1.putBoolean("imagePreMultiplyAlpha", r6);
            r0.setData(r1);
            this.mHandler.sendMessage(r0);
        }

        public void processImages(String r4, int r5) {
            Message r0 = Message.obtain();
            r0.what = 3;
            Bundle r1 = new Bundle();
            r1.putString("imageBasePath", r4);
            r1.putInt("imageRate", r5);
            r0.setData(r1);
            this.mHandler.sendMessage(r0);
        }

        public void processUpdateSurface(Surface r3) {
            Message r0 = Message.obtain();
            r0.what = 5;
            r0.obj = r3;
            this.mHandler.sendMessage(r0);
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            monitor-enter(this);
            super.start();     // Catch: Throwable -> L6
            this.mHandler = new Handler(getLooper(), this);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        public void unInit() {
            this.mHandler.sendEmptyMessage(2);
        }
    }

    static {
    }

    public ImgProGLManager() {
        this.mInitReady = new Object();
        this.mReleaseSyncLock = new Object();
        this.mIsReleased = false;
        this.mFilterSessionId = -1;
        this.mFaceDetectingListener = null;
        this.mInited = new AtomicBoolean(false);
        this.mContext = null;
        this.mImageProcessListener = null;
        this.mViewMode = false;
        this.mWindowSurface = null;
        this.mOffsreenSurface = null;
        this.mOutputSurface = null;
        this.mImageRotationAngle = 0;
    }

    static /* synthetic */ boolean access$000(ImgProGLManager r0) {
        return r0.mViewMode;
    }

    static /* synthetic */ void access$100(ImgProGLManager r0) {
        r0.initInternalEx();
    }

    static /* synthetic */ void access$200(ImgProGLManager r0) {
        r0.initInternal();
    }

    static /* synthetic */ void access$300(ImgProGLManager r0) {
        r0.unInitInternalEx();
    }

    static /* synthetic */ void access$400(ImgProGLManager r0, String r1, int r2) {
        r0.processImagesInternal(r1, r2);
    }

    static /* synthetic */ void access$500(ImgProGLManager r0, String r1, int r2, boolean r3) {
        r0.processImageInternal(r1, r2, r3);
    }

    static /* synthetic */ void access$600(ImgProGLManager r0, Surface r1) {
        r0.processUpdateSurfaceInternal(r1);
    }

    private void eglSetup() {
        d r0 = new d(this.mOutputSurface);
        this.mWindowSurface = r0;
        r0.makeCurrent();
    }

    private void initInternal() {
        com.ycloud.toolbox.gles.utils.d.a("initInternal begin");
        com.ycloud.toolbox.log.c.l(TAG, "initInternal");
        com.ycloud.toolbox.gles.c r0 = new com.ycloud.toolbox.gles.c();
        this.mOffsreenSurface = r0;
        r0.makeCurrent();
        this.mImageProcessFilterGroup.init(this.mOutputWidth, this.mOutputHeight);
        this.mImageProcessFilterGroup.Q();
        Object r1 = this.mInitReady;
        monitor-enter(r1);
        this.mInitReady.notify();     // Catch: Throwable -> L8
        monitor-exit(r1);     // Catch: Throwable -> L8
        com.ycloud.toolbox.gles.utils.d.a("initInternal end");
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void initInternalEx() {
        com.ycloud.toolbox.gles.utils.d.a("initInternalEx begin");
        com.ycloud.toolbox.log.c.l(TAG, "initInternalEx");
        eglSetup();
        this.mImageProcessFilterGroup.init(this.mOutputWidth, this.mOutputHeight);
        this.mImageProcessFilterGroup.Q();
        Object r0 = this.mInitReady;
        monitor-enter(r0);
        this.mInitReady.notify();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        com.ycloud.toolbox.gles.utils.d.a("initInternal end");
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void processImageInternal(String r3, int r4, boolean r5) {
        this.mImageProcessFilterGroup.U(r3, r4, r5, this.mImageRotationAngle);
        if (this.mViewMode == false) goto L8;
        com.ycloud.toolbox.gles.b r6 = this.mWindowSurface;
        if (r6 == null) goto L9;
        r6.swapBuffers();
        return;
    L9:
        return;
    }

    private void processImagesInternal(String r2, int r3) {
        com.ycloud.toolbox.gles.utils.d.a("processImagesInternal begin");
        this.mImageProcessFilterGroup.V(r2, r3);
        this.mImgProCallBack.onImgProCallBack();
        com.ycloud.toolbox.gles.utils.d.a("processImagesInternal end");
    }

    private void processUpdateSurfaceInternal(Surface r2) {
        if (this.mViewMode == false) goto L8;
        com.ycloud.toolbox.gles.b r0 = this.mWindowSurface;
        if (r0 == null) goto L9;
        r0.d(r2);
        return;
    L9:
        return;
    }

    private void unInitInternalEx() {
        n r0 = this.mImageProcessFilterGroup;
        if (r0 == null) goto L5;
        r0.destroy();
        h.r().H(this.mImageProcessFilterGroup, this.mFilterSession.i());
        this.mImageProcessFilterGroup = null;
    L5:
        this.mFilterSession = null;
        this.mWindowSurface.c(false);
        String r1 = TAG;
        com.ycloud.toolbox.log.c.l(r1, "releaseInternal mEglHelper destroySurface and finish");
        this.mOutputSurface = null;
        Object r2 = this.mReleaseSyncLock;
        if (r2 == null) goto L16;
        monitor-enter(r2);
        Object r3 = this.mReleaseSyncLock;     // Catch: Throwable -> L13
        if (r3 == null) goto L11;
        r3.notify();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r2);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L16:
        this.mIsReleased = true;
        this.mInited.set(false);
        com.ycloud.toolbox.log.c.l(r1, "unInitInternalEx");
    }

    public void clearTaskQueue() {
        ImgGLThread r0 = this.mGlThread;
        if (r0 == null) goto L6;
        r0.clearTaskQueue();
        return;
    }

    public k getFilterSession() {
        return this.mFilterSession;
    }

    public void init(int r5, int r6, Context r7) {
        if (this.mInited.get() == false) goto L5;
        return;
    L5:
        this.mOutputWidth = r5;
        this.mOutputHeight = r6;
        ImgGLThread r0 = new ImgGLThread(this, TAG);
        this.mGlThread = r0;
        f.h(r0, "\u200bcom.ycloud.svplayer.surface.ImgProGLManager").start();
        if (g.c() == false) goto L8;
        k r1 = h.r().j(this.mFilterSessionId);
    L9:
        this.mFilterSession = r1;
        n r2 = new n(r7, this.mFilterSession.i(), this.mGlThread.getLooper(), this.mViewMode);
        this.mImageProcessFilterGroup = r2;
        r2.X(this.mFaceDetectingListener);
        this.mImageProcessFilterGroup.Y(this.mImageProcessListener);
        this.mGlThread.init();
        Object r8 = this.mInitReady;
        monitor-enter(r8);
        this.mInitReady.wait();     // Catch: Throwable -> L13 InterruptedException -> L15
    L17:
        monitor-exit(r8);     // Catch: Throwable -> L13
        this.mInited.set(true);
        Log.i(TAG, "ImgProGLManager ready outputWidth " + r5 + " outputHeight " + r6);
        return;
    L13:
        th = move-exception;
        throw th;
    L15:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L13
        goto L17
    L8:
        r1 = h.r().i();
        goto L9
    }

    public boolean inited() {
        return this.mInited.get();
    }

    public boolean isReleased() {
        return this.mIsReleased;
    }

    public void processImage(String r7, int r8, boolean r9) {
        if (g.c() == true) goto L5;
    L12:
        ImgGLThread r0 = this.mGlThread;
        if (r0 == null) goto L16;
        r0.processImage(r7, r8, r9);
        return;
    L16:
        return;
    L5:
        if (this.mInited.get() == true) goto L12;
        BitmapFactory.Options r1 = new BitmapFactory.Options();
        r1.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(r7, r1);
        int r2 = r1.outWidth;
        int r3 = r1.outHeight;
        Log.i(TAG, "ImgProGLManager processImage width " + r2 + " height " + r3 + " path " + r7 + " mImageRotationAngle " + this.mImageRotationAngle);
        int r4 = this.mImageRotationAngle;
        if (r4 != 90) goto L9;
    L10:
        r2 = r1.outHeight;
        r3 = r1.outWidth;
    L11:
        init(r2, r3, this.mContext);
        goto L12
    L9:
        if (r4 != 270) goto L11;
        goto L10
    }

    public void processImages(String r1, int r2, ImgProCallBack r3) {
        this.mImgProCallBack = r3;
        this.mGlThread.processImages(r1, r2);
    }

    public void setContext(Context r1) {
        this.mContext = r1;
    }

    public void setFaceDetectionListener(b r1) {
        this.mFaceDetectingListener = r1;
    }

    public void setFilterSessionId(int r1) {
        this.mFilterSessionId = r1;
    }

    public void setImageProcessListener(c r1) {
        this.mImageProcessListener = r1;
    }

    public void setImageRotationAngle(int r1) {
        this.mImageRotationAngle = r1;
    }

    public void setOutputSurface(Surface r2) {
        this.mOutputSurface = r2;
        ImgGLThread r0 = this.mGlThread;
        if (r0 == null) goto L6;
        r0.processUpdateSurface(r2);
        return;
    }

    public void setViewMode(boolean r1) {
        this.mViewMode = r1;
    }

    public void unInit() {
        if (this.mGlThread == null) goto L16;
        Object r0 = this.mReleaseSyncLock;
        monitor-enter(r0);
        ImgGLThread r1 = this.mGlThread;     // Catch: Throwable -> L10 InterruptedException -> L18
        if (r1 == null) goto L12;
        r1.unInit();     // Catch: Throwable -> L10 InterruptedException -> L18
        this.mGlThread = null;     // Catch: Throwable -> L10 InterruptedException -> L18
        this.mReleaseSyncLock.wait();     // Catch: Throwable -> L10 InterruptedException -> L18
    L10:
        th = move-exception;
        throw th;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L10
    L16:
        this.mInited.set(false);
    }

    public void unInitInternal() {
        n r0 = this.mImageProcessFilterGroup;
        if (r0 == null) goto L5;
        r0.destroy();
        h.r().H(this.mImageProcessFilterGroup, this.mFilterSession.i());
        this.mImageProcessFilterGroup = null;
    L5:
        this.mFilterSession = null;
        a r1 = this.mOffsreenSurface;
        if (r1 == null) goto L8;
        r1.release();
        this.mOffsreenSurface = null;
    L8:
        Object r2 = this.mReleaseSyncLock;
        if (r2 == null) goto L19;
        monitor-enter(r2);
        Object r3 = this.mReleaseSyncLock;     // Catch: Throwable -> L16
        if (r3 == null) goto L14;
        r3.notify();     // Catch: Throwable -> L16
    L14:
        monitor-exit(r2);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    L19:
        this.mIsReleased = true;
        this.mInited.set(false);
        com.ycloud.toolbox.log.c.l(TAG, "unInitInternal");
    }
}
