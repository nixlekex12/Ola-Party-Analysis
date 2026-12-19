package org.twebrtc;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class EglRenderer implements VideoSink {
    public final GlTextureFrameBuffer bitmapTextureFramebuffer;
    public final GlTextureFrameBuffer bitmapTextureFramebuffer2;
    public final Matrix drawMatrix;

    @Nullable
    public RendererCommon.GlDrawer drawer;

    @Nullable
    public EglBase eglBase;
    public final EglSurfaceCreation eglSurfaceCreationRunnable;
    public volatile ErrorCallback errorCallback;
    public final Object fpsReductionLock;
    public final VideoFrameDrawer frameDrawer;
    public final ArrayList<FrameListenerAndParams> frameListeners;
    public final Object frameLock;
    public int framesDropped;
    public int framesReceived;
    public int framesRendered;
    public float[] glClearColorValue;
    public final Object handlerLock;
    public float layoutAspectRatio;
    public final Object layoutLock;
    public Bitmap mBitmap;
    public ByteBuffer mBitmapByteBuffer;
    public int mDegree;
    public FrameListener mFrameListener;
    public float mScale;
    public ScaleType mScaleType;
    public long minRenderPeriodNs;
    public boolean mirrorHorizontally;
    public boolean mirrorVertically;
    public final String name;
    public long nextFrameTimeNs;

    @Nullable
    public VideoFrame pendingFrame;
    public long renderSwapBufferTimeNs;

    @Nullable
    public Handler renderThreadHandler;
    public long renderTimeNs;
    public final Object statisticsLock;
    public final Runnable statisticsRunnable;
    public long statisticsStartTimeNs;
    public int totalFramesDropped;
    public int totalFramesReceived;
    public boolean usePresentationTimeStamp;
    public final int[] viewPoints;

    public class EglSurfaceCreation implements Runnable {
        public Object surface;
        public final /* synthetic */ EglRenderer this$0;

        public EglSurfaceCreation(EglRenderer r1) {
            this.this$0 = r1;
        }

        public /* synthetic */ EglSurfaceCreation(EglRenderer r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            monitor-enter(this);
        L20:
            th = move-exception;
            throw th;
        L4:
            if (this.surface != null) goto L6;
        L18:
            monitor-exit(this);
            return;
        L6:
            if (EglRenderer.access$000(this.this$0) == null) goto L18;
            if (EglRenderer.access$000(this.this$0).hasSurface() == true) goto L18;
            Object r0 = this.surface;     // Catch: Throwable -> L20
            if ((r0 instanceof Surface) == false) goto L13;
            EglRenderer.access$000(this.this$0).createSurface((Surface) this.surface);     // Catch: Throwable -> L20
        L15:
            EglRenderer.access$000(this.this$0).makeCurrent();     // Catch: Throwable -> L20
            GLES20.glPixelStorei(3317, 1);     // Catch: Throwable -> L20
            goto L18
        L13:
            if ((r0 instanceof SurfaceTexture) == false) goto L16;
            EglRenderer.access$000(this.this$0).createSurface((SurfaceTexture) this.surface);     // Catch: Throwable -> L20
            goto L15
        L16:
            StringBuilder r1 = com.android.tools.r8.a.a("Invalid surface: ");     // Catch: Throwable -> L20
            r1.append(this.surface);     // Catch: Throwable -> L20
            throw new IllegalStateException(r1.toString());     // Catch: Throwable -> L20
        }

        public synchronized void setSurface(Object r1) {
            monitor-enter(this);
            this.surface = r1;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    public interface ErrorCallback {
        void onGlOutOfMemory();
    }

    public interface FrameListener {
        void onFrame(Bitmap r1);
    }

    public static class FrameListenerAndParams {
        public final boolean applyFpsReduction;
        public final RendererCommon.GlDrawer drawer;
        public final FrameListener listener;
        public final float scale;

        public FrameListenerAndParams(FrameListener r1, float r2, RendererCommon.GlDrawer r3, boolean r4) {
            this.listener = r1;
            this.scale = r2;
            this.drawer = r3;
            this.applyFpsReduction = r4;
        }
    }

    public static class HandlerWithExceptionCallback extends Handler {
        public final Runnable exceptionCallback;

        public HandlerWithExceptionCallback(Looper r1, Runnable r2) {
            super(r1);
            this.exceptionCallback = r2;
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message r3) {
            super.dispatchMessage(r3);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            Logging.e("EglRenderer", "Exception on EglRenderer thread", e);
            this.exceptionCallback.run();
            throw e;
        }
    }

    public static final enum ScaleType extends Enum<ScaleType> {
        public static final /* synthetic */ ScaleType[] $VALUES = null;
        public static final ScaleType SCALE_CROP = null;
        public static final ScaleType SCALE_FILL = null;
        public static final ScaleType SCALE_FIT = null;

        static {
            ScaleType r0 = new ScaleType("SCALE_FIT", 0);
            SCALE_FIT = r0;
            ScaleType r1 = new ScaleType("SCALE_FILL", 1);
            SCALE_FILL = r1;
            ScaleType r3 = new ScaleType("SCALE_CROP", 2);
            SCALE_CROP = r3;
            $VALUES = new ScaleType[]{r0, r1, r3};
        }

        public ScaleType(String r1, int r2) {
            super(r1, r2);
        }

        public static ScaleType valueOf(String r1) {
            return (ScaleType) Enum.valueOf(ScaleType.class, r1);
        }

        public static ScaleType[] values() {
            return (ScaleType[]) $VALUES.clone();
        }
    }

    public EglRenderer(String r2) {
        this(r2, new VideoFrameDrawer());
    }

    public EglRenderer(String r3, VideoFrameDrawer r4) {
        this.mScaleType = ScaleType.SCALE_FIT;
        this.handlerLock = new Object();
        this.frameListeners = new ArrayList();
        this.fpsReductionLock = new Object();
        this.drawMatrix = new Matrix();
        this.viewPoints = new int[]{0, 0, 0, 0};
        this.frameLock = new Object();
        this.layoutLock = new Object();
        this.statisticsLock = new Object();
        this.glClearColorValue = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.bitmapTextureFramebuffer = new GlTextureFrameBuffer(6408);
        this.bitmapTextureFramebuffer2 = new GlTextureFrameBuffer(6408);
        this.statisticsRunnable = new AnonymousClass1(this);
        this.eglSurfaceCreationRunnable = new EglSurfaceCreation(this, null);
        this.name = r3;
        this.frameDrawer = r4;
    }

    public static /* synthetic */ EglBase access$000(EglRenderer r0) {
        return r0.eglBase;
    }

    public static /* synthetic */ EglBase access$002(EglRenderer r0, EglBase r1) {
        r0.eglBase = r1;
        return r1;
    }

    public static /* synthetic */ void access$100(EglRenderer r0) {
        r0.statistics();
    }

    public static /* synthetic */ RendererCommon.GlDrawer access$1000(EglRenderer r0) {
        return r0.drawer;
    }

    public static /* synthetic */ RendererCommon.GlDrawer access$1002(EglRenderer r0, RendererCommon.GlDrawer r1) {
        r0.drawer = r1;
        return r1;
    }

    public static /* synthetic */ VideoFrameDrawer access$1100(EglRenderer r0) {
        return r0.frameDrawer;
    }

    public static /* synthetic */ GlTextureFrameBuffer access$1200(EglRenderer r0) {
        return r0.bitmapTextureFramebuffer;
    }

    public static /* synthetic */ GlTextureFrameBuffer access$1300(EglRenderer r0) {
        return r0.bitmapTextureFramebuffer2;
    }

    public static /* synthetic */ ArrayList access$1400(EglRenderer r0) {
        return r0.frameListeners;
    }

    public static /* synthetic */ float access$1502(EglRenderer r0, float r1) {
        r0.mScale = r1;
        return r1;
    }

    public static /* synthetic */ void access$1600(EglRenderer r0) {
        r0.renderFrameOnRenderThread();
    }

    public static /* synthetic */ void access$1700(EglRenderer r0, float r1, float r2, float r3, float r4) {
        r0.clearSurfaceOnRenderThread(r1, r2, r3, r4);
    }

    public static /* synthetic */ Object access$200(EglRenderer r0) {
        return r0.handlerLock;
    }

    public static /* synthetic */ Handler access$300(EglRenderer r0) {
        return r0.renderThreadHandler;
    }

    public static /* synthetic */ Handler access$302(EglRenderer r0, Handler r1) {
        r0.renderThreadHandler = r1;
        return r1;
    }

    public static /* synthetic */ Runnable access$400(EglRenderer r0) {
        return r0.statisticsRunnable;
    }

    public static /* synthetic */ void access$600(EglRenderer r0, String r1) {
        r0.logD(r1);
    }

    public static /* synthetic */ FrameListener access$700(EglRenderer r0) {
        return r0.mFrameListener;
    }

    public static /* synthetic */ FrameListener access$702(EglRenderer r0, FrameListener r1) {
        r0.mFrameListener = r1;
        return r1;
    }

    public static /* synthetic */ Bitmap access$800(EglRenderer r0) {
        return r0.mBitmap;
    }

    public static /* synthetic */ ByteBuffer access$900(EglRenderer r0) {
        return r0.mBitmapByteBuffer;
    }

    public static /* synthetic */ ByteBuffer access$902(EglRenderer r0, ByteBuffer r1) {
        r0.mBitmapByteBuffer = r1;
        return r1;
    }

    private String averageTimeAsString(long r5, int r7) {
        if (r7 > 0) goto L5;
        return "NA";
    L5:
        return TimeUnit.NANOSECONDS.toMicros(r5 / ((long) r7)) + " us";
    }

    private void clearSurfaceOnRenderThread(float r2, float r3, float r4, float r5) {
        EglBase r0 = this.eglBase;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.hasSurface() == false) goto L9;
        logD("clearSurface");
        GLES20.glClearColor(r2, r3, r4, r5);
        GLES20.glClear(16384);
        this.eglBase.swapBuffers();
        return;
    }

    private void createEglSurfaceInternal(Object r2) {
        this.eglSurfaceCreationRunnable.setSurface(r2);
        postToRenderThread(this.eglSurfaceCreationRunnable);
    }

    private void logD(String r3) {
        Logging.d("EglRenderer", this.name + ": " + r3);
    }

    private void logE(String r3, Throwable r4) {
        Logging.e("EglRenderer", this.name + ": " + r3, r4);
    }

    private void logW(String r3) {
        Logging.w("EglRenderer", this.name + ": " + r3);
    }

    private void notifyCallbacks(VideoFrame r16, boolean r17) {
        if (this.frameListeners.isEmpty() == false) goto L5;
        return;
    L5:
        this.drawMatrix.reset();
        this.drawMatrix.preTranslate(0.5f, 0.5f);
        Matrix r1 = this.drawMatrix;
        if (this.mirrorHorizontally == false) goto L8;
        float r2 = -1.0f;
    L10:
        if (this.mirrorVertically == false) goto L12;
        float r5 = -1.0f;
    L13:
        r1.preScale(r2, r5);
        this.drawMatrix.preScale(1.0f, -1.0f);
        this.drawMatrix.preTranslate(-0.5f, -0.5f);
        Iterator<FrameListenerAndParams> r3 = this.frameListeners.iterator();
    L15:
        if (r3.hasNext() == false) goto L28;
        FrameListenerAndParams r4 = r3.next();
        if (r17 == true) goto L21;
        if (r4.applyFpsReduction == true) goto L15;
    L21:
        r3.remove();
        int r6 = (int) (r4.scale * r16.getRotatedWidth());
        int r12 = (int) (r4.scale * r16.getRotatedHeight());
        if (r6 == 0) goto L26;
        if (r12 == 0) goto L26;
        this.bitmapTextureFramebuffer.setSize(r6, r12);
        GLES20.glBindFramebuffer(36160, this.bitmapTextureFramebuffer.getFrameBufferId());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.bitmapTextureFramebuffer.getTextureId(), 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        this.frameDrawer.drawFrame(r16, r4.drawer, this.drawMatrix, 0, 0, r6, r12);
        ByteBuffer r11 = ByteBuffer.allocateDirect((r6 * r12) * 4);
        GLES20.glViewport(0, 0, r6, r12);
        GLES20.glReadPixels(0, 0, r6, r12, 6408, 5121, r11);
        GLES20.glBindFramebuffer(36160, 0);
        GlUtil.checkNoGLES2Error("EglRenderer.notifyCallbacks");
        Bitmap r7 = Bitmap.createBitmap(r6, r12, Bitmap.Config.ARGB_8888);
        r7.copyPixelsFromBuffer(r11);
        FrameListener r8 = r4.listener;
    L27:
        r8.onFrame(r7);
    L26:
        r8 = r4.listener;
        r7 = null;
        goto L27
    L28:
        return;
    L12:
        r5 = 1.0f;
        goto L13
    L8:
        r2 = 1.0f;
        goto L10
    }

    private void notifyOnFrame(VideoFrame r12, boolean r13) {
        if (this.mFrameListener != null) goto L5;
        return;
    L5:
        if (r13 == true) goto L7;
        return;
    L7:
        this.drawMatrix.reset();
        this.drawMatrix.preTranslate(0.5f, 0.5f);
        Matrix r14 = this.drawMatrix;
        if (this.mirrorHorizontally == false) goto L10;
        float r0 = -1.0f;
    L12:
        if (this.mirrorVertically == false) goto L14;
        float r3 = -1.0f;
    L15:
        r14.preScale(r0, r3);
        this.drawMatrix.preScale(1.0f, -1.0f);
        this.drawMatrix.preTranslate(-0.5f, -0.5f);
        int r15 = (int) (this.mScale * r12.getRotatedWidth());
        int r8 = (int) (this.mScale * r12.getRotatedHeight());
        if (r15 == 0) goto L28;
        if (r8 == 0) goto L28;
        this.bitmapTextureFramebuffer2.setSize(r15, r8);
        GLES20.glBindFramebuffer(36160, this.bitmapTextureFramebuffer2.getFrameBufferId());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.bitmapTextureFramebuffer2.getTextureId(), 0);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        this.frameDrawer.drawFrame(r12, this.drawer, this.drawMatrix, 0, 0, r15, r8);
        if (this.mBitmapByteBuffer != null) goto L22;
        this.mBitmapByteBuffer = ByteBuffer.allocateDirect((r15 * r8) * 4);
    L22:
        this.mBitmapByteBuffer.rewind();
        GLES20.glViewport(0, 0, r15, r8);
        GLES20.glReadPixels(0, 0, r15, r8, 6408, 5121, this.mBitmapByteBuffer);
        GLES20.glBindFramebuffer(36160, 0);
        GlUtil.checkNoGLES2Error("EglRenderer.notifyOnFrame");
        if (this.mBitmap != null) goto L25;
        this.mBitmap = Bitmap.createBitmap(r15, r8, Bitmap.Config.ARGB_8888);
    L25:
        this.mBitmap.copyPixelsFromBuffer(this.mBitmapByteBuffer);
        FrameListener r16 = this.mFrameListener;
        Bitmap r17 = this.mBitmap;
    L26:
        r16.onFrame(r17);
        return;
    L28:
        r16 = this.mFrameListener;
        r17 = null;
        goto L26
    L14:
        r3 = 1.0f;
        goto L15
    L10:
        r0 = 1.0f;
        goto L12
    }

    private void postToRenderThread(Runnable r3) {
        Object r0 = this.handlerLock;
        monitor-enter(r0);
        Handler r1 = this.renderThreadHandler;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.post(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private void renderFrameOnRenderThread() {
        Object r0 = this.frameLock;
        monitor-enter(r0);
        VideoFrame r9 = this.pendingFrame;     // Catch: Throwable -> L62
        if (r9 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L62
        return;
    L8:
        this.pendingFrame = null;     // Catch: Throwable -> L62
        monitor-exit(r0);     // Catch: Throwable -> L62
        EglBase r1 = this.eglBase;
        if (r1 != null) goto L13;
    L60:
        logD("Dropping frame - No surface");
        r9.release();
        return;
    L13:
        if (r1.hasSurface() == false) goto L60;
        Object r2 = this.fpsReductionLock;
        monitor-enter(r2);
        long r3 = this.minRenderPeriodNs;     // Catch: Throwable -> L57
        if (r3 != Long.MAX_VALUE) goto L21;
    L26:
        boolean r11 = false;
    L29:
        monitor-exit(r2);     // Catch: Throwable -> L57
        long r12 = System.nanoTime();
        setupScaleAndViewpoint(r9.getRotatedWidth(), r9.getRotatedHeight());
        if (r11 == true) goto L66;
    L44:
        notifyCallbacks(r9, r11);     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        notifyOnFrame(r9, r11);     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
    L53:
        r9.release();
        return;
    L66:
        float[] r4 = this.glClearColorValue;     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        GLES20.glClearColor(r4[0], r4[1], r4[2], r4[3]);     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        GLES20.glClear(16384);     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        VideoFrameDrawer r5 = this.frameDrawer;     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        RendererCommon.GlDrawer r6 = this.drawer;     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        Matrix r7 = this.drawMatrix;     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        int[] r8 = this.viewPoints;     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        r5.drawFrame(r9, r6, r7, r8[0], r8[1], r8[2], r8[3]);     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        long r10 = System.nanoTime();     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        if (this.usePresentationTimeStamp == false) goto L35;
        this.eglBase.swapBuffers(r9.getTimestampNs());     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
    L36:
        long r13 = System.nanoTime();     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        Object r14 = this.statisticsLock;     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        monitor-enter(r14);     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
        this.framesRendered++;     // Catch: Throwable -> L41
        this.renderTimeNs = (r13 - r12) + this.renderTimeNs;     // Catch: Throwable -> L41
        this.renderSwapBufferTimeNs = (r13 - r10) + this.renderSwapBufferTimeNs;     // Catch: Throwable -> L41
        monitor-exit(r14);     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        throw th;     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
    L35:
        this.eglBase.swapBuffers();     // Catch: Throwable -> L46 GlUtil.GlOutOfMemoryException -> L48
    L48:
        e = move-exception;
        logE("Error while drawing frame", e);     // Catch: Throwable -> L46
        ErrorCallback r15 = this.errorCallback;     // Catch: Throwable -> L46
        if (r15 == null) goto L52;
        r15.onGlOutOfMemory();     // Catch: Throwable -> L46
    L52:
        this.drawer.release();     // Catch: Throwable -> L46
        this.frameDrawer.release();     // Catch: Throwable -> L46
        this.bitmapTextureFramebuffer.release();     // Catch: Throwable -> L46
    L46:
        th = move-exception;
        r9.release();
        throw th;
    L21:
        if (r3 <= 0) goto L28;
        long r16 = System.nanoTime();     // Catch: Throwable -> L57
        long r17 = this.nextFrameTimeNs;     // Catch: Throwable -> L57
        if (r16 >= r17) goto L27;
        logD("Skipping frame rendering - fps reduction is active.");     // Catch: Throwable -> L57
        goto L26
    L27:
        long r18 = r17 + this.minRenderPeriodNs;     // Catch: Throwable -> L57
        this.nextFrameTimeNs = r18;     // Catch: Throwable -> L57
        this.nextFrameTimeNs = Math.max(r18, r16);     // Catch: Throwable -> L57
    L28:
        r11 = true;
    L57:
        th = move-exception;
        throw th;
    L62:
        th = move-exception;
        throw th;
    }

    private void resetStatistics(long r2) {
        Object r0 = this.statisticsLock;
        monitor-enter(r0);
        this.statisticsStartTimeNs = r2;     // Catch: Throwable -> L7
        this.framesReceived = 0;     // Catch: Throwable -> L7
        this.framesDropped = 0;     // Catch: Throwable -> L7
        this.framesRendered = 0;     // Catch: Throwable -> L7
        this.renderTimeNs = 0;     // Catch: Throwable -> L7
        this.renderSwapBufferTimeNs = 0;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void setupScaleAndViewpoint(int r11, int r12) {
        float r13 = r11 / r12;
        float r14 = this.layoutAspectRatio;
        if (r14 != 0.0f) goto L6;
        r14 = r13;
    L6:
        Object r0 = this.layoutLock;
        monitor-enter(r0);
        ScaleType r1 = this.mScaleType;     // Catch: Throwable -> L49
        monitor-exit(r0);     // Catch: Throwable -> L49
        float r3 = -1.0f;
        if (r1 != ScaleType.SCALE_FIT) goto L24;
        if (r13 <= r14) goto L15;
        float r15 = r14 / r13;
        float r16 = 1.0f;
    L16:
        this.drawMatrix.reset();
        this.drawMatrix.preTranslate(0.5f, 0.5f);
        this.drawMatrix.preScale(r16, r15);
        this.drawMatrix.preTranslate(-0.5f, -0.5f);
        float[] r17 = {0.0f, 0.0f, 1.0f, 1.0f};
        this.drawMatrix.mapPoints(r17, new float[]{0.0f, 0.0f, 1.0f, 1.0f});
        this.viewPoints[0] = (int) (r17[0] * this.eglBase.surfaceWidth());
        this.viewPoints[1] = (int) (r17[1] * this.eglBase.surfaceHeight());
        int[] r18 = this.viewPoints;
        int r19 = this.eglBase.surfaceWidth();
        int[] r2 = this.viewPoints;
        r18[2] = r19 - (r2[0] * 2);
        r2[3] = this.eglBase.surfaceHeight() - (this.viewPoints[1] * 2);
        this.drawMatrix.reset();
        this.drawMatrix.preTranslate(0.5f, 0.5f);
        Matrix r110 = this.drawMatrix;
        if (this.mirrorHorizontally == false) goto L19;
        float r111 = -1.0f;
    L21:
        if (this.mirrorVertically == true) goto L33;
    L32:
        r3 = 1.0f;
    L33:
        r110.preScale(r111, r3);
    L34:
        this.drawMatrix.preTranslate(-0.5f, -0.5f);
        return;
    L19:
        r111 = 1.0f;
        goto L21
    L15:
        r16 = r13 / r14;
        r15 = 1.0f;
        goto L16
    L24:
        if (r1 != ScaleType.SCALE_FILL) goto L36;
        int[] r112 = this.viewPoints;
        r112[0] = 0;
        r112[1] = 0;
        r112[2] = this.eglBase.surfaceWidth();
        this.viewPoints[3] = this.eglBase.surfaceHeight();
        this.drawMatrix.reset();
        this.drawMatrix.preTranslate(0.5f, 0.5f);
        r110 = this.drawMatrix;
        if (this.mirrorHorizontally == false) goto L28;
        r111 = -1.0f;
    L30:
        if (this.mirrorVertically == false) goto L32;
    L28:
        r111 = 1.0f;
        goto L30
    L36:
        if (r13 <= r14) goto L38;
        float r113 = r14 / r13;
        float r114 = 1.0f;
    L39:
        int[] r4 = this.viewPoints;
        r4[0] = 0;
        r4[1] = 0;
        r4[2] = this.eglBase.surfaceWidth();
        this.viewPoints[3] = this.eglBase.surfaceHeight();
        this.drawMatrix.reset();
        this.drawMatrix.preTranslate(0.5f, 0.5f);
        Matrix r5 = this.drawMatrix;
        if (this.mirrorHorizontally == false) goto L42;
        float r6 = -1.0f;
    L44:
        if (this.mirrorVertically == true) goto L47;
        r3 = 1.0f;
    L47:
        r5.preScale(r6, r3);
        this.drawMatrix.preScale(r113, r114);
        goto L34
    L42:
        r6 = 1.0f;
        goto L44
    L38:
        r114 = r13 / r14;
        r113 = 1.0f;
    L49:
        th = move-exception;
        throw th;
    }

    private void statistics() {
        new DecimalFormat("#.0");
        long r0 = System.nanoTime();
        Object r2 = this.statisticsLock;
        monitor-enter(r2);
        long r3 = r0 - this.statisticsStartTimeNs;     // Catch: Throwable -> L17
        if (r3 > 0) goto L7;
    L15:
        monitor-exit(r2);     // Catch: Throwable -> L17
        return;
    L7:
        if (this.minRenderPeriodNs == Long.MAX_VALUE) goto L9;
    L11:
        float r9 = (((long) this.framesRendered) * TimeUnit.SECONDS.toNanos(1)) / r3;     // Catch: Throwable -> L17
        int r7 = this.framesReceived;     // Catch: Throwable -> L17
        int r8 = this.framesDropped;     // Catch: Throwable -> L17
        this.totalFramesReceived += r7;     // Catch: Throwable -> L17
        this.totalFramesDropped += r8;     // Catch: Throwable -> L17
        resetStatistics(r0);     // Catch: Throwable -> L17
        monitor-exit(r2);     // Catch: Throwable -> L17
        onRenderStats(r7, r8, r9, this.totalFramesReceived, this.totalFramesDropped);
        return;
    L9:
        if (this.framesReceived != 0) goto L11;
    L17:
        th = move-exception;
        throw th;
    }

    public void addFrameListener(FrameListener r3, float r4) {
        addFrameListener(r3, r4, null, false);
    }

    public void addFrameListener(FrameListener r2, float r3, RendererCommon.GlDrawer r4) {
        addFrameListener(r2, r3, r4, false);
    }

    public void addFrameListener(final FrameListener r8, final float r9, @Nullable final RendererCommon.GlDrawer r10, final boolean r11) {
        postToRenderThread(new AnonymousClass6(this, r10, r8, r9, r11));
    }

    public void clearImage() {
        clearImage(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void clearImage(final float r10, final float r11, final float r12, final float r13) {
        Object r0 = this.handlerLock;
        monitor-enter(r0);
        Handler r1 = this.renderThreadHandler;     // Catch: Throwable -> L11
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        r1.postAtFrontOfQueue(new AnonymousClass11(this, r10, r11, r12, r13));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void createEglSurface(SurfaceTexture r1) {
        createEglSurfaceInternal(r1);
    }

    public void createEglSurface(Surface r1) {
        createEglSurfaceInternal(r1);
    }

    public void disableFpsReduction() {
        setFpsReduction(Float.POSITIVE_INFINITY);
    }

    public void init(@Nullable EglBase.Context r2, int[] r3, RendererCommon.GlDrawer r4) {
        init(r2, r3, r4, false);
    }

    public void init(@Nullable final EglBase.Context r4, final int[] r5, RendererCommon.GlDrawer r6, boolean r7) {
        Object r0 = this.handlerLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.renderThreadHandler != null) goto L10;
        logD("Initializing EglRenderer");     // Catch: Throwable -> L11
        this.drawer = r6;     // Catch: Throwable -> L11
        this.usePresentationTimeStamp = r7;     // Catch: Throwable -> L11
        com.yy.base.taskexecutor.hook.b r8 = new com.yy.base.taskexecutor.hook.b(this.name + "EglRenderer", "\u200borg.twebrtc.EglRenderer", "org.twebrtc.EglRenderer#init");     // Catch: Throwable -> L11
        com.yy.base.taskexecutor.hook.f.h(r8, "\u200borg.twebrtc.EglRenderer").start();     // Catch: Throwable -> L11
        HandlerWithExceptionCallback r9 = new HandlerWithExceptionCallback(r8.getLooper(), new AnonymousClass2(this));     // Catch: Throwable -> L11
        this.renderThreadHandler = r9;     // Catch: Throwable -> L11
        ThreadUtils.invokeAtFrontUninterruptibly(r9, new AnonymousClass3(this, r4, r5));     // Catch: Throwable -> L11
        this.renderThreadHandler.post(this.eglSurfaceCreationRunnable);     // Catch: Throwable -> L11
        resetStatistics(System.nanoTime());     // Catch: Throwable -> L11
        this.renderThreadHandler.postDelayed(this.statisticsRunnable, TimeUnit.SECONDS.toMillis(1));     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L10:
        throw new IllegalStateException(this.name + "Already initialized");     // Catch: Throwable -> L11
    }

    @Override // org.twebrtc.VideoSink
    public void onFrame(VideoFrame r6) {
        Object r0 = this.statisticsLock;
        monitor-enter(r0);
        this.framesReceived++;     // Catch: Throwable -> L40
        monitor-exit(r0);     // Catch: Throwable -> L40
        Object r1 = this.handlerLock;
        monitor-enter(r1);
    L37:
        th = move-exception;
        throw th;
    L9:
        if (this.renderThreadHandler != null) goto L13;
        logD("Dropping frame - Not initialized or already released.");     // Catch: Throwable -> L37
        monitor-exit(r1);     // Catch: Throwable -> L37
        return;
    L13:
        Object r2 = this.frameLock;     // Catch: Throwable -> L37
        monitor-enter(r2);     // Catch: Throwable -> L37
        VideoFrame r3 = this.pendingFrame;     // Catch: Throwable -> L34
        if (r3 == null) goto L18;
        boolean r4 = true;
    L19:
        if (r4 == false) goto L21;
        r3.release();     // Catch: Throwable -> L34
    L21:
        this.pendingFrame = r6;     // Catch: Throwable -> L34
        r6.retain();     // Catch: Throwable -> L34
        this.renderThreadHandler.post(new AnonymousClass9(this));     // Catch: Throwable -> L34
        monitor-exit(r2);     // Catch: Throwable -> L34
        monitor-exit(r1);     // Catch: Throwable -> L37
        if (r4 == false) goto L33;
        Object r7 = this.statisticsLock;
        monitor-enter(r7);
        this.framesDropped++;     // Catch: Throwable -> L30
        monitor-exit(r7);     // Catch: Throwable -> L30
        return;
    L30:
        th = move-exception;
        throw th;
    L33:
        return;
    L18:
        r4 = false;
    L34:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L40:
        th = move-exception;
        throw th;
    }

    public void onRenderStats(int r1, int r2, float r3, long r4, long r6) {
    }

    public void pauseVideo() {
        setFpsReduction(0.0f);
    }

    public void printStackTrace() {
        Object r0 = this.handlerLock;
        monitor-enter(r0);
        Handler r1 = this.renderThreadHandler;     // Catch: Throwable -> L16
        if (r1 != null) goto L7;
        Thread r2 = null;
    L8:
        if (r2 == null) goto L14;
        StackTraceElement[] r3 = r2.getStackTrace();     // Catch: Throwable -> L16
        if (r3.length <= 0) goto L14;
        logW("EglRenderer stack trace:");     // Catch: Throwable -> L16
        int r4 = r3.length;     // Catch: Throwable -> L16
        int r5 = 0;
    L12:
        if (r5 >= r4) goto L14;
        logW(r3[r5].toString());     // Catch: Throwable -> L16
        r5 = r5 + 1;     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L7:
        r2 = r1.getLooper().getThread();     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public void release() {
        final CountDownLatch r0 = new CountDownLatch(1);
        Object r1 = this.handlerLock;
        monitor-enter(r1);
        Handler r2 = this.renderThreadHandler;     // Catch: Throwable -> L22
        if (r2 == null) goto L7;
        r2.removeCallbacks(this.statisticsRunnable);     // Catch: Throwable -> L22
        this.renderThreadHandler.postAtFrontOfQueue(new AnonymousClass4(this, r0));     // Catch: Throwable -> L22
        final Looper r3 = this.renderThreadHandler.getLooper();     // Catch: Throwable -> L22
        this.renderThreadHandler.post(new AnonymousClass5(this, r3));     // Catch: Throwable -> L22
        this.renderThreadHandler = null;     // Catch: Throwable -> L22
        monitor-exit(r1);     // Catch: Throwable -> L22
        ThreadUtils.awaitUninterruptibly(r0);
        Object r4 = this.frameLock;
        monitor-enter(r4);
        VideoFrame r5 = this.pendingFrame;     // Catch: Throwable -> L19
        if (r5 == null) goto L17;
        r5.release();     // Catch: Throwable -> L19
        this.pendingFrame = null;     // Catch: Throwable -> L19
    L17:
        monitor-exit(r4);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    L7:
        Log.d("EglRenderer", this.name + ": Already released");     // Catch: Throwable -> L22
        monitor-exit(r1);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    }

    public void releaseEglSurface(final Runnable r4) {
        this.eglSurfaceCreationRunnable.setSurface(null);
        Object r0 = this.handlerLock;
        monitor-enter(r0);
        Handler r1 = this.renderThreadHandler;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        r1.removeCallbacks(this.eglSurfaceCreationRunnable);     // Catch: Throwable -> L12
        this.renderThreadHandler.postAtFrontOfQueue(new AnonymousClass10(this, r4));     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        r4.run();
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public void removeFrameListener(final FrameListener r5) {
        final CountDownLatch r0 = new CountDownLatch(1);
        Object r1 = this.handlerLock;
        monitor-enter(r1);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.renderThreadHandler != null) goto L9;
        monitor-exit(r1);     // Catch: Throwable -> L16
        return;
    L9:
        if (Thread.currentThread() == this.renderThreadHandler.getLooper().getThread()) goto L15;
        postToRenderThread(new AnonymousClass7(this, r0, r5));     // Catch: Throwable -> L16
        monitor-exit(r1);     // Catch: Throwable -> L16
        ThreadUtils.awaitUninterruptibly(r0);
        return;
    L15:
        throw new RuntimeException("removeFrameListener must not be called on the render thread.");     // Catch: Throwable -> L16
    }

    public void setDegree(int r2) {
        if ((r2 % 90) != 0) goto L7;
        this.mDegree = r2;
        return;
    L7:
        throw new IllegalArgumentException("degree must be a multiple of 90");
    }

    public void setErrorCallback(ErrorCallback r1) {
        this.errorCallback = r1;
    }

    public void setFpsReduction(float r7) {
        logD("setFpsReduction: " + r7);
        Object r0 = this.fpsReductionLock;
        monitor-enter(r0);
        long r1 = this.minRenderPeriodNs;     // Catch: Throwable -> L13
        if (r7 > 0.0f) goto L7;
        this.minRenderPeriodNs = Long.MAX_VALUE;     // Catch: Throwable -> L13
    L9:
        if (this.minRenderPeriodNs == r1) goto L11;
        this.nextFrameTimeNs = System.nanoTime();     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L7:
        this.minRenderPeriodNs = (long) (TimeUnit.SECONDS.toNanos(1) / r7);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public void setFrameListener(final FrameListener r2, final float r3) {
        postToRenderThread(new AnonymousClass8(this, r2, r3));
    }

    public void setGlClearColorValue(float r3, float r4, float r5, float r6) {
        float[] r0 = this.glClearColorValue;
        r0[0] = r3;
        r0[1] = r4;
        r0[2] = r5;
        r0[3] = r6;
    }

    public void setLayoutAspectRatio(float r3) {
        logD("setLayoutAspectRatio: " + r3);
        Object r0 = this.layoutLock;
        monitor-enter(r0);
        this.layoutAspectRatio = r3;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setMirror(boolean r3) {
        logD("setMirrorHorizontally: " + r3);
        Object r0 = this.layoutLock;
        monitor-enter(r0);
        this.mirrorHorizontally = r3;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setMirrorVertically(boolean r3) {
        logD("setMirrorVertically: " + r3);
        Object r0 = this.layoutLock;
        monitor-enter(r0);
        this.mirrorVertically = r3;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setScaleType(ScaleType r1) {
        this.mScaleType = r1;
    }
}
