package com.yy.transvod.player.opengles;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.yy.transvod.player.common.IYYThread;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.custom.CustomVideoSample;
import com.yy.transvod.player.custom.GLRenderInitConfig;
import com.yy.transvod.player.custom.ICustomGLRender;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.MediaUtils;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public abstract class OpenGLRender implements IVideoRender {
    protected Surface inputSurface;
    private int mAlignment;
    public float[] mClearColor;
    private ICustomGLRender mCustomGLRender;
    private AtomicBoolean mDisableGlSurface;
    protected final Object mDisableGlSurfaceLock;
    private float mDisplayAspectRatio;
    private int mDisplayMode;
    protected IEglCore mEglCore;
    private ByteBuffer[] mFrameData;
    protected IYYThread mGLThread;
    private boolean mIsCreateWindowSurface;
    private boolean mIsInitEGL;
    private boolean mIsInitOpenGlRender;
    private boolean mIsSpecialMp4WithAlpha;
    private int mLastDisplayHeight;
    private int mLastDisplayWidth;
    protected Object mLock;
    private MediaInfo mMediaInfo;
    private String mMediaSourceIdentity;
    private WeakReference<SurfaceTexture.OnFrameAvailableListener> mOnFrameAvailableListener;
    private WeakReference<OnOpenGLRenderMessageListener> mOnOpenGLRenderMessageListener;
    protected WeakReference<IViewSurface> mOnViewSurfaceListenerWeakReference;
    protected OpenGL mOpenGL;
    private int mOrientateMode;
    protected int mPlayerUID;
    protected WeakReference<QualityMonitor> mQualityMonitor;
    private AtomicBoolean mRenderAvailable;
    private int mRotateMode;
    private int mSamplerFilter;
    protected Surface mSurface;
    protected final Object mSurfaceLock;
    protected SurfaceTexture mSurfaceTexture;
    private int mSurfaceTextureTextureId;
    private final String mTag;
    private int mVideoID;
    private int mVideoRotateMode;

    public interface OnOpenGLRenderMessageListener {
        void onEglSetupFailed();

        void onFirstFramePresented(MediaSample r1, int r2, int r3);
    }

    public OpenGLRender(Context r3, int r4, int r5, QualityMonitor r6, ICustomGLRender r7) {
        this.mTag = "OpenGLRender";
        this.mLock = new Object();
        this.mDisableGlSurfaceLock = new Object();
        this.mQualityMonitor = new WeakReference(null);
        this.mSurfaceLock = new Object();
        this.mOnViewSurfaceListenerWeakReference = new WeakReference(null);
        this.mIsSpecialMp4WithAlpha = false;
        this.mIsInitEGL = false;
        this.mIsInitOpenGlRender = false;
        this.mIsCreateWindowSurface = false;
        this.mDisableGlSurface = new AtomicBoolean(false);
        this.mDisplayMode = 1;
        this.mRotateMode = 0;
        this.mVideoRotateMode = 0;
        this.mOrientateMode = 0;
        this.mAlignment = 0;
        this.mLastDisplayWidth = 1;
        this.mLastDisplayHeight = 1;
        this.mVideoID = -1;
        this.mDisplayAspectRatio = 0.0f;
        this.mClearColor = new float[]{0.0f, 0.0f, 0.0f, 1.0f};
        this.mMediaSourceIdentity = null;
        this.mRenderAvailable = new AtomicBoolean(true);
        this.mFrameData = new ByteBuffer[3];
        this.mMediaInfo = MediaInfo.alloc();
        this.mOnFrameAvailableListener = new WeakReference(null);
        this.mOnOpenGLRenderMessageListener = new WeakReference(null);
        this.inputSurface = null;
        this.mSurfaceTexture = null;
        this.mEglCore = new EglCore();
        this.mSamplerFilter = r5;
        this.mCustomGLRender = r7;
        if (r7 != null) goto L5;
        this.mOpenGL = new OpenGL(this.mSamplerFilter);
    L5:
        this.mPlayerUID = r4;
        this.mQualityMonitor = new WeakReference(r6);
    }

    static /* synthetic */ void access$000(View r0, View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10) {
        setLayoutParams(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    static /* synthetic */ ICustomGLRender access$100(OpenGLRender r0) {
        return r0.mCustomGLRender;
    }

    private boolean checkDisplaySizeChanged() {
        int r0 = this.mEglCore.getDisplayWidth();
        int r1 = this.mEglCore.getDisplayHeight();
        if (r0 == this.mLastDisplayWidth) goto L5;
    L9:
        OpenGL r2 = this.mOpenGL;
        if (r2 == null) goto L12;
        r2.updateSurfaceSize(r0, r1);
    L13:
        this.mLastDisplayWidth = r0;
        this.mLastDisplayHeight = r1;
        return true;
    L12:
        this.mCustomGLRender.glUpdateSurfaceSize(r0, r1);
        goto L13
    L5:
        if (r1 != this.mLastDisplayHeight) goto L9;
        return false;
    }

    private void createSurfaceTexture(int r2) {
        this.mSurfaceTexture = new SurfaceTexture(r2);
        this.mSurfaceTextureTextureId = r2;
        Surface r3 = this.inputSurface;
        if (r3 == null) goto L5;
        r3.release();
    L5:
        this.inputSurface = new Surface(this.mSurfaceTexture);
        TLog.info(this, "openGL surface createSurfaceTexture :" + this.mSurfaceTexture);
    }

    private boolean createWindowSurface() {
        Object r0 = this.mSurfaceLock;
        monitor-enter(r0);
        Object r1 = getWindow();     // Catch: Throwable -> L25
        if (r1 != null) goto L7;
    L22:
        TLog.info(this, "openGL surface onCreateSurface : window not valid");     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return false;
    L7:
        if (this.mEglCore.isSurfaceValid(r1) == false) goto L22;
        this.mEglCore.destroySurface();     // Catch: Throwable -> L25
        TLog.info(this, "openGL surface mEglCore.onCreateSurface");     // Catch: Throwable -> L25
        if (this.mEglCore.createSurface(r1) == true) goto L15;
        onCreateWindowSurfaceError("openGL surface createWindowSurface : mEglCore.createSurface failed");     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return false;
    L15:
        if (this.mEglCore.available() == true) goto L19;
        TLog.warn(this, "openGL surface createWindowSurface : EGL14.eglMakeCurrent() failed");     // Catch: Throwable -> L25
        this.mEglCore.destroySurface();     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
        return false;
    L19:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return true;
    L25:
        th = move-exception;
        throw th;
    }

    private void destroySurfaceTexture() {
        Surface r0 = this.inputSurface;
        if (r0 == null) goto L5;
        r0.release();
        this.inputSurface = null;
    L5:
        SurfaceTexture r1 = this.mSurfaceTexture;
        if (r1 == null) goto L9;
        r1.release();
        TLog.info(this, "mSurfaceTexture release " + this.mSurfaceTexture);
        this.mSurfaceTexture = null;
        return;
    }

    private void destroyWindowSurface() {
        if (this.mEglCore.available() == true) goto L5;
        return;
    L5:
        Object r0 = this.mSurfaceLock;
        monitor-enter(r0);
        TLog.info(this, "openGL surface mEglCore.destroySurface");     // Catch: Throwable -> L10
        this.mEglCore.destroySurface();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void internalRelease() {
        destroySurfaceTexture();
        OpenGL r0 = this.mOpenGL;
        if (r0 == null) goto L5;
        r0.release();
    L6:
        TLog.info(this, "openGL surface mOpenGL.release");
        this.mIsInitOpenGlRender = false;
        this.mIsCreateWindowSurface = false;
        TLog.info(this, "openGL surface mEglCore.release");
        this.mEglCore.release();
        this.mIsInitEGL = false;
        this.mIsCreateWindowSurface = false;
        return;
    L5:
        this.mSurfaceTextureTextureId = OpenGLUtils.safeDeleteTexture(this.mSurfaceTextureTextureId);
        this.mCustomGLRender.glRelease();
        goto L6
    }

    private void onCreateWindowSurfaceError(String r3) {
        TLog.error(this, "onCreateWindowSurfaceError " + r3);
        OnOpenGLRenderMessageListener r4 = this.mOnOpenGLRenderMessageListener.get();
        if (r4 == null) goto L6;
        r4.onEglSetupFailed();
        return;
    }

    private void processSurfaceCreate() {
    L17:
        e = move-exception;
        onCreateWindowSurfaceError("openGL surface OPENGL_RENDER_CREATE_SURFACE : error = " + e.getMessage());
        return;
    L3:
        if (this.mIsCreateWindowSurface == false) goto L5;
        return;
    L5:
        if (this.mIsInitEGL == true) goto L10;
        TLog.warn(this, "processSurfaceCreate : mEglCore not setup");     // Catch: Exception -> L17
        this.mEglCore.release();     // Catch: Exception -> L17
        if (setupEglCoreEnv() == true) goto L10;
        return;
    L10:
        if (createWindowSurface() == true) goto L13;
        return;
    L13:
        if (this.mIsInitOpenGlRender == true) goto L15;
        setupOpenGLRender();     // Catch: Exception -> L17
        this.mIsInitOpenGlRender = true;     // Catch: Exception -> L17
    L15:
        this.mIsCreateWindowSurface = true;     // Catch: Exception -> L17
    }

    private static void setLayoutParams(View r3, View r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        boolean r0 = r3 instanceof LinearLayout;
        if (r0 == true) goto L9;
        if ((r3 instanceof FrameLayout) == true) goto L9;
        TLog.error("setViewDisplayMode", "setViewDisplayMode : parentView not support!" + r3);
        return;
    L9:
        if (r9 == 1) goto L18;
        if (r9 == 2) goto L18;
        if (r0 == false) goto L16;
        ViewGroup.MarginLayoutParams r1 = new LinearLayout.LayoutParams(-1, -1);
    L22:
        r4.setLayoutParams(r1);
        TLog.info("setViewDisplayMode", "setViewDisplayMode :  displayMode = " + r9 + " pWidth = " + r12 + " pHeight = " + r13 + " renderWidth = " + r10 + " renderHeight = " + r11 + " layXPos = " + r5 + " layYPos = " + r6 + " layWidth = " + r7 + " layHeight = " + r8);
        return;
    L16:
        r1 = new FrameLayout.LayoutParams(-1, -1);
    L18:
        if (r0 == false) goto L20;
        r1 = new LinearLayout.LayoutParams(r7, r8);
    L21:
        r1.setMargins(r5, r6, 0, 0);
        goto L22
    L20:
        r1 = new FrameLayout.LayoutParams(r7, r8);
        goto L21
    }

    public static void setViewDisplayMode(final View r13, final int r14, final int r15, final int r16) {
        final View r1 = (View) r13.getParent();
        if (r1 != null) goto L6;
        TLog.warn("setViewDisplayMode", "setViewDisplayMode : parentView is null");
        return;
    L6:
        final int r10 = r1.getWidth();
        final int r11 = r1.getHeight();
        if (r16 != 1) goto L13;
        float r2 = r15;
        float r4 = r14;
        int r0 = (int) ((r10 * r2) / r4);
        if (r0 <= r11) goto L11;
    L10:
        int r3 = (int) ((r11 * r4) / r2);
        r0 = r11;
    L12:
        final int r5 = (r11 - r0) / 2;
        final int r6 = r0;
        final int r7 = (r10 - r3) / 2;
        final int r8 = r3;
    L18:
        r13.post(new AnonymousClass1(r1, r13, r7, r5, r8, r6, r16, r14, r15, r10, r11));
        return;
    L11:
        r3 = r10;
        goto L12
    L13:
        if (r16 != 2) goto L17;
        r2 = r15;
        r4 = r14;
        r0 = (int) ((r10 * r2) / r4);
        if (r0 >= r11) goto L11;
    L17:
        r7 = 0;
        r5 = 0;
        r8 = 0;
        r6 = 0;
        goto L18
    }

    private boolean setupEglCoreEnv() {
        if (this.mIsInitEGL == false) goto L6;
        TLog.warn(this, "setupEglCoreEnv : already setup");
        return true;
    L6:
        TLog.info(this, "openGL surface onGLThreadStart: setup egl core");
        this.mEglCore.setup(null);     // Catch: Exception -> L13
        OpenGL r0 = this.mOpenGL;     // Catch: Exception -> L13
        if (r0 == null) goto L10;
        r0.createOesTexture();     // Catch: Exception -> L13
        int r1 = this.mOpenGL.acquireOESTexId();     // Catch: Exception -> L13
    L11:
        createSurfaceTexture(r1);     // Catch: Exception -> L13
        this.mIsInitEGL = true;     // Catch: Exception -> L13
        return true;
    L10:
        r1 = this.mCustomGLRender.glCreateOesTexture(this.mSamplerFilter);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        TLog.error(this, "setupEglCoreEnv: setup error " + e.getMessage());
        OnOpenGLRenderMessageListener r2 = this.mOnOpenGLRenderMessageListener.get();
        if (r2 == null) goto L21;
        r2.onEglSetupFailed();
        return false;
    L21:
        return false;
    }

    private void setupOpenGLRender() {
        this.mLastDisplayWidth = this.mEglCore.getDisplayWidth();
        this.mLastDisplayHeight = this.mEglCore.getDisplayHeight();
        TLog.info(this, "openGL surface setupOpenGLRender : w = " + this.mLastDisplayWidth + " h = " + this.mLastDisplayHeight);
        int r0 = this.mLastDisplayWidth;
        if (r0 == 0) goto L15;
        int r1 = this.mLastDisplayHeight;
        if (r1 == 0) goto L17;
        OpenGL r2 = this.mOpenGL;
        if (r2 == null) goto L13;
        r2.setup(r0, r1);
        if (this.mMediaInfo.isValid() == false) goto L12;
        this.mOpenGL.updateFrameSize(this.mMediaInfo);
    L12:
        this.mOpenGL.setIsSpecialMp4WithAlpha(this.mIsSpecialMp4WithAlpha);
        this.mOpenGL.setDisplayMode(this.mDisplayMode);
        this.mOpenGL.setRotateMode(this.mRotateMode);
        this.mOpenGL.setVideoRotateMode(this.mVideoRotateMode);
        this.mOpenGL.setOrientateMode(this.mOrientateMode);
        OpenGL r3 = this.mOpenGL;
        float[] r4 = this.mClearColor;
        r3.setClearColor(r4[0], r4[1], r4[2], r4[3]);
        return;
    L13:
        GLRenderInitConfig r5 = new GLRenderInitConfig();
        r5.samplerFilter = this.mSamplerFilter;
        r5.isWithAlpha = this.mIsSpecialMp4WithAlpha;
        this.mCustomGLRender.glInit(r5);
        this.mCustomGLRender.glUpdateSurfaceSize(this.mLastDisplayWidth, this.mLastDisplayHeight);
        this.mCustomGLRender.glUpdateDisplayMode(this.mDisplayMode);
        this.mCustomGLRender.glUpdateDeviceOrientateMode(this.mOrientateMode);
        this.mCustomGLRender.glUpdateUserRotateMode(this.mRotateMode);
        ICustomGLRender r6 = this.mCustomGLRender;
        float[] r7 = this.mClearColor;
        r6.glUpdateClearColor(r7[0], r7[1], r7[2], r7[3]);
        return;
    L17:
        return;
    }

    private void splitByteBuffer(MediaInfo r9, ByteBuffer[] r10) {
        int r0 = r9.data.mark().limit();
        int r1 = r9.data.position();
        int r5 = r9.type;     // Catch: Exception -> L31
        if (r5 != 2) goto L16;
        r9.data.limit(r9.planeSize + r1);     // Catch: Exception -> L31
        ByteBuffer r6 = r10[0];     // Catch: Exception -> L31
        if (r6 != null) goto L8;
        return;
    L8:
        if (r10[1] != null) goto L10;
        return;
    L10:
        if (r10[2] == null) goto L48;
        r6.clear();     // Catch: Exception -> L31
        r10[0].put(r9.data).flip();     // Catch: Exception -> L31
        int r7 = r9.planeSize;     // Catch: Exception -> L31
        int r2 = r1 + r7;     // Catch: Exception -> L31
        r9.data.limit((r7 >> 2) + r2);     // Catch: Exception -> L31
        r10[1].clear();     // Catch: Exception -> L31
        r10[1].put(r9.data).flip();     // Catch: Exception -> L31
        int r8 = r9.planeSize;     // Catch: Exception -> L31
        r9.data.limit((r2 + (r8 >> 2)) + (r8 >> 2));     // Catch: Exception -> L31
        r10[2].clear();     // Catch: Exception -> L31
        ByteBuffer r3 = r10[2].put(r9.data);     // Catch: Exception -> L31
    L13:
        r3.flip();     // Catch: Exception -> L31
    L43:
        r9.data.reset().limit(r0);
        return;
    L48:
        return;
    L16:
        if (r5 != 3) goto L25;
        if (r10[0] != null) goto L20;
        return;
    L20:
        if (r10[1] == null) goto L49;
        r9.data.limit(r9.planeSize + r1);     // Catch: Exception -> L31
        r10[0].clear();     // Catch: Exception -> L31
        r10[0].put(r9.data).flip();     // Catch: Exception -> L31
        int r11 = r9.planeSize;     // Catch: Exception -> L31
        r9.data.limit((r1 + r11) + (r11 >> 1));     // Catch: Exception -> L31
        r10[1].clear();     // Catch: Exception -> L31
        r3 = r10[1].put(r9.data);     // Catch: Exception -> L31
        goto L13
    L49:
        return;
    L25:
        if (r5 != 4) goto L43;
        if (r10[0] != null) goto L29;
        return;
    L29:
        r9.data.limit(r1 + (r9.planeSize * 3));     // Catch: Exception -> L31
        r10[0].clear();     // Catch: Exception -> L31
        r3 = r10[0].put(r9.data);     // Catch: Exception -> L31
    L31:
        StringBuilder r4 = new StringBuilder();
        r4.append("splitByteBuffer ： src = ");
        r4.append(r9);
        r4.append(" data = (");
        r4.append(r9.data.remaining());
        r4.append(", ");
        r4.append(r9.data.capacity());
        r4.append(") buffers[0] = ");
        ByteBuffer r12 = r10[0];
        Integer r13 = null;
        if (r12 == null) goto L34;
        Integer r14 = Integer.valueOf(r12.capacity());
    L35:
        r4.append(r14);
        r4.append(" buffers[1] = ");
        ByteBuffer r15 = r10[1];
        if (r15 == null) goto L38;
        Integer r16 = Integer.valueOf(r15.capacity());
    L39:
        r4.append(r16);
        r4.append(" buffers[2] = ");
        ByteBuffer r17 = r10[2];
        if (r17 == null) goto L42;
        r13 = Integer.valueOf(r17.capacity());
    L42:
        r4.append(r13);
        TLog.error(this, r4.toString());
        goto L43
    L38:
        r16 = null;
        goto L39
    L34:
        r14 = null;
        goto L35
    }

    private void waitGLThreadStart() {
        if (this.mGLThread == null) goto L15;
        final DummyRenderPayload r0 = new DummyRenderPayload();
        if (this.mGLThread.sendMessage(new AnonymousClass10(this, r0)) == false) goto L16;
        TLog.info(this, "waitGLThreadStart : start");
        r0.blockUntilDelivered(6);     // Catch: InterruptedException -> L9
    L11:
        TLog.info(this, "waitGLThreadStart : done");
        return;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    L16:
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public boolean available() {
        OpenGL r0 = this.mOpenGL;
        if (r0 == null) goto L5;
        boolean r1 = r0.available();
    L7:
        if (this.mRenderAvailable.get() == true) goto L9;
    L14:
        return false;
    L9:
        if (this.mEglCore.available() == false) goto L14;
        if (r1 == false) goto L14;
        if (this.mGLThread.getStatus() == 4) goto L14;
        return true;
    L5:
        r1 = this.mCustomGLRender.glAvailable();
        goto L7
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void disableGlSurface(boolean r5) {
        if (this.mDisableGlSurface.get() == r5) goto L25;
        this.mGLThread.removeMessages(2410);
        if (this.mGLThread.sendMessage(Message.obtain(null, 2410, Boolean.valueOf(r5))) == true) goto L7;
        TLog.warn(this, "disableGlSurface : sendMessage fail");
        return;
    L7:
        if (this.mDisableGlSurface.get() == r5) goto L26;
        Object r6 = this.mDisableGlSurfaceLock;
        monitor-enter(r6);
        this.mDisableGlSurfaceLock.wait();     // Catch: Throwable -> L12 InterruptedException -> L14
    L16:
        monitor-exit(r6);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L14:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L12
        goto L16
    L26:
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void draw(MediaSample r7) {
        Object r0 = this.mLock;
        monitor-enter(r0);
    L41:
        th = move-exception;
        throw th;
    L5:
        if (available() == false) goto L39;
        checkDisplaySizeChanged();     // Catch: Throwable -> L41
        MediaInfo r1 = r7.info;     // Catch: Throwable -> L41
        int r2 = r1.type;     // Catch: Throwable -> L41
        if (r2 != 8) goto L14;
        OpenGL r3 = this.mOpenGL;     // Catch: Throwable -> L41
        if (r3 == null) goto L11;
        r3.draw(r7, null);     // Catch: Throwable -> L41
    L12:
        this.mEglCore.swapBuffer();     // Catch: Throwable -> L41
    L34:
        int r4 = r7.avFrame.videoID;     // Catch: Throwable -> L41
        if (r4 == this.mVideoID) goto L39;
        this.mVideoID = r4;     // Catch: Throwable -> L41
        r7.firstFrameOfStream = true;     // Catch: Throwable -> L41
        r7.keyFrame = true;     // Catch: Throwable -> L41
        OnOpenGLRenderMessageListener r5 = this.mOnOpenGLRenderMessageListener.get();     // Catch: Throwable -> L41
        if (r5 == null) goto L39;
        r7.firstVideoRenderFrame = true;     // Catch: Throwable -> L41
        MediaInfo r6 = this.mMediaInfo;     // Catch: Throwable -> L41
        r5.onFirstFramePresented(r7, r6.width, r6.height);     // Catch: Throwable -> L41
        goto L39
    L11:
        CustomVideoSample r8 = new CustomVideoSample();     // Catch: Throwable -> L41
        MediaInfo r9 = r7.info;     // Catch: Throwable -> L41
        r8.width = r9.width;     // Catch: Throwable -> L41
        r8.height = r9.height;     // Catch: Throwable -> L41
        r8.videoRotateMode = this.mVideoRotateMode;     // Catch: Throwable -> L41
        r8.videoDisplayAspectRatio = this.mDisplayAspectRatio;     // Catch: Throwable -> L41
        r8.surfaceTexture = r7.surfaceTexture;     // Catch: Throwable -> L41
        r8.surfaceTextureId = this.mSurfaceTextureTextureId;     // Catch: Throwable -> L41
        this.mCustomGLRender.glRenderVideoSample(r8);     // Catch: Throwable -> L41
        goto L12
    L14:
        if (r1.data == null) goto L33;
        MediaInfo r10 = this.mMediaInfo;     // Catch: Throwable -> L41
        int r11 = r10.type;     // Catch: Throwable -> L41
        if (r11 != 2) goto L18;
    L19:
        if (r11 == r2) goto L24;
    L20:
        TLog.error(this, "render dirty data: mMediaInfo.type: " + this.mMediaInfo.type + "  sample.info.type: " + r7.info.type);     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        return;
    L24:
        if (r10.isChanged(r1) == false) goto L28;
        TLog.warn(this, "render dirty data: {mMediaInfo: " + this.mMediaInfo.toString() + "  sample.info: " + r7.info.toString());     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        return;
    L28:
        splitByteBuffer(r7.info, this.mFrameData);     // Catch: Throwable -> L41
        r7.markInfo(this.mMediaInfo);     // Catch: Throwable -> L41
        OpenGL r12 = this.mOpenGL;     // Catch: Throwable -> L41
        if (r12 == null) goto L31;
        r12.draw(r7, this.mFrameData);     // Catch: Throwable -> L41
    L32:
        this.mEglCore.swapBuffer();     // Catch: Throwable -> L41
        r7.resetInfo();     // Catch: Throwable -> L41
        goto L34
    L31:
        CustomVideoSample r13 = new CustomVideoSample();     // Catch: Throwable -> L41
        MediaInfo r14 = r7.info;     // Catch: Throwable -> L41
        r13.width = r14.width;     // Catch: Throwable -> L41
        r13.height = r14.height;     // Catch: Throwable -> L41
        r13.videoRotateMode = this.mVideoRotateMode;     // Catch: Throwable -> L41
        r13.videoDisplayAspectRatio = this.mDisplayAspectRatio;     // Catch: Throwable -> L41
        r13.videoBufferType = r14.type;     // Catch: Throwable -> L41
        r13.videoBuffer = this.mFrameData;     // Catch: Throwable -> L41
        r13.videoBufferPlaneWidth = 0;     // Catch: Throwable -> L41
        r13.videoBufferPlaneHeight = 0;     // Catch: Throwable -> L41
        this.mCustomGLRender.glRenderVideoSample(r13);     // Catch: Throwable -> L41
        goto L32
    L18:
        if (r11 != 3) goto L20;
    L33:
        TLog.error(this, "render dirty data (out)");     // Catch: Throwable -> L41
    L39:
        monitor-exit(r0);     // Catch: Throwable -> L41
    }

    public void drawClear() {
        if (available() == false) goto L10;
        OpenGL r0 = this.mOpenGL;
        if (r0 == null) goto L7;
        r0.drawClear();
    L8:
        this.mEglCore.swapBuffer();
        return;
    L7:
        this.mCustomGLRender.glDrawClear();
        goto L8
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public int getDisplayMode() {
        return this.mDisplayMode;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public Surface getInputSurface() {
        if (this.inputSurface != null) goto L6;
        waitGLThreadStart();
        TLog.info(this, "getInputSurface : " + this.inputSurface);
    L6:
        return this.inputSurface;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public SurfaceTexture getSurfaceTexture() {
        if (this.mSurfaceTexture != null) goto L6;
        waitGLThreadStart();
        TLog.info(this, "getSurfaceTexture : " + this.mSurfaceTexture);
    L6:
        return this.mSurfaceTexture;
    }

    public void handleMessage(Message r4) {
        int r0 = r4.what;
        if (r0 != 2407) goto L5;
        TLog.info(this, "openGL surface OPENGL_RENDER_RELEASE");
        internalRelease();
        destroyWindow();
        return;
    L5:
        if (r0 == 2410) goto L75;
        switch(r0) {
            case 2401: goto L72;
            case 2402: goto L71;
            case 2403: goto L68;
            case 2404: goto L46;
            case 2405: goto L8;
            default: goto L106;
        };
    L8:
        boolean r1 = checkDisplaySizeChanged();
        Bundle r5 = r4.getData();
        if (r5 != null) goto L12;
        return;
    L12:
        if (r5.getBoolean("redraw", false) == false) goto L108;
        Object r2 = this.mLock;
        monitor-enter(r2);
        OpenGL r6 = this.mOpenGL;     // Catch: Throwable -> L43
        if (r6 == null) goto L19;
        boolean r7 = r6.available();     // Catch: Throwable -> L43
    L21:
        if (this.mRenderAvailable.get() == true) goto L23;
    L31:
        monitor-exit(r2);     // Catch: Throwable -> L43
        return;
    L23:
        if (this.mEglCore.available() == false) goto L31;
        if (r7 == false) goto L31;
        OpenGL r8 = this.mOpenGL;     // Catch: Throwable -> L43
        if (r8 == null) goto L41;
        if (r8.reDraw() == false) goto L30;
        this.mEglCore.swapBuffer();     // Catch: Throwable -> L43
    L30:
        if (r1 == true) goto L31;
        if (checkDisplaySizeChanged() == false) goto L31;
        if (this.mOpenGL.reDraw() == false) goto L31;
        IEglCore r9 = this.mEglCore;     // Catch: Throwable -> L43
    L39:
        r9.swapBuffer();     // Catch: Throwable -> L43
        goto L31
    L41:
        if (this.mCustomGLRender.glReDraw() == false) goto L31;
        r9 = this.mEglCore;     // Catch: Throwable -> L43
        goto L39
    L19:
        r7 = this.mCustomGLRender.glAvailable();     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        throw th;
    L108:
        return;
    L46:
        Object r3 = this.mLock;
        monitor-enter(r3);
        OpenGL r10 = this.mOpenGL;     // Catch: Throwable -> L65
        if (r10 == null) goto L51;
        boolean r11 = r10.available();     // Catch: Throwable -> L65
    L53:
        if (this.mRenderAvailable.get() == true) goto L55;
    L63:
        monitor-exit(r3);     // Catch: Throwable -> L65
        return;
    L55:
        if (this.mEglCore.available() == false) goto L63;
        if (r11 == false) goto L63;
        TLog.info(this, "openGL surface OPENGL_RENDER_SURFACE_CHANGED : w = " + r4.arg1 + " h = " + r4.arg2);     // Catch: Throwable -> L65
        OpenGL r12 = this.mOpenGL;     // Catch: Throwable -> L65
        if (r12 == null) goto L60;
        r12.updateSurfaceSize(r4.arg1, r4.arg2);     // Catch: Throwable -> L65
        boolean r13 = this.mOpenGL.reDraw();     // Catch: Throwable -> L65
    L61:
        if (r13 == false) goto L63;
        this.mEglCore.swapBuffer();     // Catch: Throwable -> L65
        goto L63
    L60:
        this.mCustomGLRender.glUpdateSurfaceSize(r4.arg1, r4.arg2);     // Catch: Throwable -> L65
        r13 = this.mCustomGLRender.glReDraw();     // Catch: Throwable -> L65
        goto L61
    L51:
        r11 = this.mCustomGLRender.glAvailable();     // Catch: Throwable -> L65
    L65:
        th = move-exception;
        throw th;
    L68:
        TLog.info(this, "openGL surface OPENGL_RENDER_UPDATE_FRAMEINFO " + this.mMediaInfo.toString());
        OpenGL r14 = this.mOpenGL;
        if (r14 == null) goto L99;
        r14.updateFrameSize(this.mMediaInfo);
        return;
    L99:
        return;
    L71:
        TLog.info(this, "openGL surface OPENGL_RENDER_DESTROY_SURFACE");
        destroyWindowSurface();
        this.mIsCreateWindowSurface = false;
        return;
    L72:
        TLog.info(this, "openGL surface OPENGL_RENDER_CREATE_SURFACE = " + r4.what);
        if (this.mDisableGlSurface.get() == true) goto L102;
        processSurfaceCreate();
        return;
    L102:
        return;
    L106:
        return;
    L75:
        boolean r15 = ((Boolean) r4.obj).booleanValue();
        TLog.info(this, "openGL surface OPENGL_RENDER_DISABLE_GLSURFACE = " + r15);
        if (r15 == false) goto L78;
        destroyWindowSurface();
        this.mIsCreateWindowSurface = false;
    L79:
        this.mDisableGlSurface.set(r15);
        Object r16 = this.mDisableGlSurfaceLock;
        monitor-enter(r16);
        this.mDisableGlSurfaceLock.notify();     // Catch: Throwable -> L86
        monitor-exit(r16);     // Catch: Throwable -> L86
        if (this.mDisableGlSurface.get() == true) goto L104;
        setViewDisplayMode(getView(), 0, 0, -1);
        return;
    L104:
        return;
    L86:
        th = move-exception;
        throw th;
    L78:
        processSurfaceCreate();
        goto L79
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void init(Object r1) {
    }

    public void onGLThreadStart() {
        setupEglCoreEnv();
    }

    public void readPixels(final Executor r3, final Object r4) {
        if (available() == false) goto L6;
        this.mGLThread.sendMessage(new AnonymousClass2(this, r3, r4));
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setClearColor(final float r9, final float r10, final float r11, final float r12) {
        float[] r0 = this.mClearColor;
        r0[0] = r9;
        r0[1] = r10;
        r0[2] = r11;
        r0[3] = r12;
        IYYThread r1 = this.mGLThread;
        if (r1 == null) goto L6;
        r1.sendMessage(new AnonymousClass9(this, r9, r10, r11, r12));
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setDisplayMode(final int r4) {
        if (this.mDisplayMode == r4) goto L11;
        this.mDisplayMode = r4;
        IYYThread r0 = this.mGLThread;
        if (r0 == null) goto L8;
        r0.sendMessage(new AnonymousClass4(this, r4));
    L8:
        if (this.mDisableGlSurface.get() == false) goto L12;
        View r1 = getView();
        MediaInfo r2 = this.mMediaInfo;
        setViewDisplayMode(r1, r2.width, r2.height, r4);
        return;
    L12:
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setIsSpecialMp4WithAlpha(final boolean r3) {
        if (this.mIsSpecialMp4WithAlpha == r3) goto L8;
        this.mIsSpecialMp4WithAlpha = r3;
        IYYThread r0 = this.mGLThread;
        if (r0 == null) goto L9;
        r0.sendMessage(new AnonymousClass5(this, r3));
        return;
    L9:
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setMode(final int r4, final int r5, final int r6) {
        TLog.info(this, String.format("OpenGLRender.setMode displayMode: %d rotateMode: %d orientateMode: %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)}));
        if (this.mDisplayMode == r4) goto L5;
    L8:
        this.mDisplayMode = r4;
        this.mRotateMode = r5;
        this.mOrientateMode = r6;
        IYYThread r0 = this.mGLThread;
        if (r0 == null) goto L13;
        r0.sendMessage(new AnonymousClass3(this, r4, r5, r6));
        return;
    L13:
        return;
    L5:
        if (this.mRotateMode != r5) goto L8;
        if (this.mOrientateMode != r6) goto L8;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setOnOpenGLRenderMessageListener(OnOpenGLRenderMessageListener r2) {
        this.mOnOpenGLRenderMessageListener = new WeakReference(r2);
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setOrientateMode(final int r3) {
        if (this.mOrientateMode == r3) goto L8;
        this.mOrientateMode = r3;
        IYYThread r0 = this.mGLThread;
        if (r0 == null) goto L9;
        r0.sendMessage(new AnonymousClass8(this, r3));
        return;
    L9:
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setRotateMode(final int r3) {
        if (this.mRotateMode == r3) goto L8;
        this.mRotateMode = r3;
        IYYThread r0 = this.mGLThread;
        if (r0 == null) goto L9;
        r0.sendMessage(new AnonymousClass6(this, r3));
        return;
    L9:
        return;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setVideoRTypeAndDARatio(final int r3, final float r4) {
        if (this.mVideoRotateMode == r3) goto L5;
    L6:
        this.mVideoRotateMode = r3;
        this.mDisplayAspectRatio = r4;
        IYYThread r0 = this.mGLThread;
        if (r0 == null) goto L11;
        r0.sendMessage(new AnonymousClass7(this, r3, r4));
        return;
    L11:
        return;
    L5:
        if (this.mDisplayAspectRatio != r4) goto L6;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setYYThread(IYYThread r2) {
        OpenGL r0 = this.mOpenGL;
        if (r0 == null) goto L5;
        r0.reset();
    L5:
        this.mGLThread = r2;
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void setup() {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void stop() {
    }

    @Override // com.yy.transvod.player.opengles.IVideoRender
    public void updateInfo(MediaInfo r7) {
        if (this.mMediaInfo.isChanged(r7) == true) goto L5;
        return;
    L5:
        TLog.error(this, "updateInfo : " + r7.toString());
        QualityMonitor r0 = this.mQualityMonitor.get();
        if (r0 == null) goto L12;
        TLog.info(this, "setDecodeOutputSize : " + r7.toString());
        if (this.mIsSpecialMp4WithAlpha == false) goto L10;
        int r2 = r7.width / 2;
    L11:
        r0.setDecodeOutputSize(r2, r7.height);
        goto L12
    L10:
        r2 = r7.width;
    L12:
        this.mMediaInfo.copy(r7);
        int r8 = this.mAlignment;
        if (r8 <= 0) goto L27;
        MediaInfo r1 = this.mMediaInfo;
        if (r1.type == 8) goto L27;
        int r3 = r1.planeWidth;
        int r4 = r1.width;
        if (r3 > r4) goto L19;
        r1.planeWidth = (int) MediaUtils.roundup(r4, r8);
    L19:
        MediaInfo r9 = this.mMediaInfo;
        int r5 = r9.planeHeight;
        int r6 = r9.height;
        if (r5 > r6) goto L22;
        r9.planeHeight = (int) MediaUtils.roundup(r6, this.mAlignment);
    L22:
        MediaInfo r10 = this.mMediaInfo;
        int r11 = r10.planeWidth * r10.planeHeight;
        int r12 = r10.planeSize;
        if (r12 < r11) goto L26;
        r11 = r12;
    L26:
        r10.planeSize = r11;
    L27:
        MediaInfo r13 = this.mMediaInfo;
        int r14 = r13.type;
        if (r14 != 4) goto L31;
        this.mFrameData[0] = ByteBuffer.allocateDirect(r13.planeSize * 3).order(ByteOrder.nativeOrder());
    L35:
        OpenGL r15 = this.mOpenGL;
        if (r15 == null) goto L39;
        r15.updateFrameSize(this.mMediaInfo);
        return;
    L39:
        return;
    L31:
        if (r14 != 2) goto L33;
        this.mFrameData[0] = ByteBuffer.allocateDirect(r13.planeSize).order(ByteOrder.nativeOrder());
        this.mFrameData[1] = ByteBuffer.allocateDirect(this.mMediaInfo.planeSize >> 2).order(ByteOrder.nativeOrder());
        this.mFrameData[2] = ByteBuffer.allocateDirect(this.mMediaInfo.planeSize >> 2).order(ByteOrder.nativeOrder());
        goto L35
    L33:
        if (r14 != 3) goto L35;
        this.mFrameData[0] = ByteBuffer.allocateDirect(r13.planeSize).order(ByteOrder.nativeOrder());
        this.mFrameData[1] = ByteBuffer.allocateDirect(this.mMediaInfo.planeSize >> 1).order(ByteOrder.nativeOrder());
        goto L35
    }

    protected void updateRenderAvailable(boolean r2) {
        this.mRenderAvailable.set(r2);
    }
}
