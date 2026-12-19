package org.cocos2dx.lib.js;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.cocos2dx.lib.ICocos2dxLauncher;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.js.ar.Cocos2dxARLauncher;
import org.cocos2dx.lib.js.ar.RendererLogic;
import org.cocos2dx.lib.js.common.IJsRender;
import org.cocos2dx.lib.js.common.OnSwapBufferListener;
import org.cocos2dx.lib.js.debugHelper.FpsCallback;
import org.cocos2dx.lib.js.launcher.JsLauncher;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxRenderer implements IJsRender {
    private static Map<Integer, WeakReference<Cocos2dxRenderer>> sCocos2dxRendererMap;
    private long mAnimationInterval;
    private long mAppPtr;
    private FpsCallback mFpsCallback;
    private long mFrameCount;
    private int mFramesToInitEngine;
    private int mGameLauncherID;
    private boolean mHasDrawCommands;
    private boolean mIsAsyncInitChecked;
    private boolean mIsEngineInited;
    private boolean mIsFirstDrawDone;
    private boolean mIsOnResumeInvoked;
    private boolean mIsOnSurfaceChangedInvoked;
    private boolean mIsOnSurfaceCreatedInvoked;
    private boolean mIsRendererDestroyed;
    private boolean mIsRuntimeInited;
    private boolean mIsTextureView;
    private long mLastTickInNanoSeconds;
    private long mMaxFrameRate;
    private boolean mNeedShowFPS;
    private boolean mNeedSwapBuffer;
    private long mOldNanoTime;
    private int mScreenHeight;
    private int mScreenWidth;

    static {
        sCocos2dxRendererMap = new HashMap();
    }

    public Cocos2dxRenderer(int r5) {
        this.mOldNanoTime = 0;
        this.mFrameCount = 0;
        this.mAnimationInterval = 16666666;
        this.mMaxFrameRate = 16666666;
        this.mFramesToInitEngine = 0;
        this.mIsRuntimeInited = false;
        this.mIsEngineInited = false;
        this.mIsRendererDestroyed = false;
        this.mNeedShowFPS = false;
        this.mHasDrawCommands = false;
        this.mIsFirstDrawDone = false;
        this.mIsOnResumeInvoked = false;
        this.mIsOnSurfaceCreatedInvoked = false;
        this.mIsOnSurfaceChangedInvoked = false;
        this.mNeedSwapBuffer = false;
        this.mAppPtr = 0;
        this.mIsTextureView = false;
        this.mIsAsyncInitChecked = false;
        this.mGameLauncherID = r5;
        sCocos2dxRendererMap.put(Integer.valueOf(r5), new WeakReference(this));
        Log.i("Cocos2dxRenderer", "sCocos2dxRendererMap size: " + sCocos2dxRendererMap.size());
    }

    public static /* synthetic */ int access$000(Cocos2dxRenderer r0) {
        return r0.mGameLauncherID;
    }

    public static /* synthetic */ boolean access$102(Cocos2dxRenderer r0, boolean r1) {
        r0.mIsAsyncInitChecked = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$200(Cocos2dxRenderer r0) {
        return r0.mIsRendererDestroyed;
    }

    public static /* synthetic */ boolean access$300(Cocos2dxRenderer r0) {
        return r0.mIsEngineInited;
    }

    public static /* synthetic */ boolean access$402(Cocos2dxRenderer r0, boolean r1) {
        r0.mIsOnResumeInvoked = r1;
        return r1;
    }

    private boolean canInvokeNativeInit() {
        if (this.mIsOnResumeInvoked == false) goto L10;
        if (this.mIsOnSurfaceCreatedInvoked == false) goto L10;
        if (this.mIsOnSurfaceChangedInvoked == false) goto L10;
    L11:
        return true;
    L10:
        if (this.mFramesToInitEngine > 8) goto L11;
        return false;
    }

    private boolean checkAsyncInit() {
        if (this.mIsAsyncInitChecked == false) goto L5;
        return true;
    L5:
        Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(this.mGameLauncherID);
        if (r0 != null) goto L10;
        Log.i("Cocos2dxRenderer", "checkAsyncInit, cocos2dxHelperData is null");
        return false;
    L10:
        if (r0.mIsLocalStorageInSubThread == true) goto L14;
        this.mIsAsyncInitChecked = true;
        return true;
    L14:
        if (r0.mIsLocalStorageInited == false) goto L17;
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass1(this));
        return true;
    L17:
        return false;
    }

    public static native void nativeAsyncInitCallback(int r0);

    public static native void nativeDestroy(long r0);

    public static native void nativeInit(long r0, int r2, int r3);

    public static native void nativeInitForARGame(long r0, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9);

    public static native boolean nativeIsDrawCommandCalled(long r0);

    public static native boolean nativeKeyEvent(int r0, int r1, boolean r2);

    public static native void nativeOnPause(int r0);

    public static native void nativeOnResume(int r0);

    public static native void nativeOnSurfaceChanged(int r0, int r1, int r2);

    public static native boolean nativeRender(long r0);

    public static native void nativeStartGame(long r0, int r2, int r3);

    public static native void nativeStartGameForARGame(long r0, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9);

    public static native void nativeTouchesBegin(int r0, int r1, float r2, float r3);

    public static native void nativeTouchesCancel(int r0, int[] r1, float[] r2, float[] r3);

    public static native void nativeTouchesEnd(int r0, int r1, float r2, float r3);

    public static native void nativeTouchesMove(int r0, int[] r1, float[] r2, float[] r3);

    private boolean needSwapBuffer() {
        if (this.mIsFirstDrawDone == true) goto L5;
    L8:
        return true;
    L5:
        if (this.mHasDrawCommands == true) goto L8;
        return false;
    }

    private static void setPreferredFramesPerSecondJNI(int r4, int r5) {
        Log.i("Cocos2dxRenderer", "setPreferredFramesPerSecondJNI, gameLauncherID: " + r4 + ", fps: " + r5);
        long r0 = (long) ((1.0d / ((double) r5)) * 1.0E9d);
        ICocos2dxLauncher r6 = Cocos2dxHelper.getLauncher(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        if ((r6 instanceof JsLauncher) == false) goto L10;
        IJsRender r7 = ((JsLauncher) r6).getRender();
        if (r7 == null) goto L16;
        r7.setAnimationInterval(r0);
        return;
    L16:
        return;
    L10:
        if ((r6 instanceof Cocos2dxARLauncher) == false) goto L18;
        RendererLogic r8 = ((Cocos2dxARLauncher) r6).getRendererLogic();
        if (r8 == null) goto L19;
        r8.mAnimationInterval = r0;
        return;
    L19:
        return;
    }

    @Override // org.cocos2dx.lib.js.common.IJsRender
    public boolean canHandleEvent() {
        if (this.mIsRuntimeInited == true) goto L7;
        if (this.mIsEngineInited == true) goto L7;
    L9:
        return false;
    L7:
        if (this.mIsRendererDestroyed == true) goto L9;
        return true;
    }

    @Override // org.cocos2dx.lib.js.common.IJsRender
    public void disableGetFps() {
        this.mNeedShowFPS = false;
        this.mFpsCallback = null;
    }

    @Override // org.cocos2dx.lib.js.common.IJsRender
    public void enableGetFps(FpsCallback r2) {
        this.mNeedShowFPS = true;
        this.mFpsCallback = r2;
    }

    public void finalize() throws Throwable {
        sCocos2dxRendererMap.remove(Integer.valueOf(this.mGameLauncherID));
        super.finalize();
    }

    public int getGameLauncherID() {
        return this.mGameLauncherID;
    }

    public int getScreenHeight() {
        return this.mScreenHeight;
    }

    public int getScreenWidth() {
        return this.mScreenWidth;
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionCancel(final int[] r3, final float[] r4, final float[] r5) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass5(this, r3, r4, r5));
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionDown(final int r3, final float r4, final float r5) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass3(this, r3, r4, r5));
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionMove(final int[] r3, final float[] r4, final float[] r5) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass6(this, r3, r4, r5));
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionUp(final int r3, final float r4, final float r5) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass4(this, r3, r4, r5));
    }

    public void handleDestroy() {
        if (this.mIsRendererDestroyed == false) goto L5;
        Log.w("Cocos2dxRenderer", "handleDestroy was invoked");
        return;
    L5:
        if (this.mIsEngineInited == false) goto L7;
        nativeDestroy(this.mAppPtr);
    L8:
        sCocos2dxRendererMap.remove(Integer.valueOf(this.mGameLauncherID));
        this.mIsRendererDestroyed = true;
        return;
    L7:
        Log.w("Cocos2dxRenderer", "handleDestroy without nativeInit");
        goto L8
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleKeyDown(final int r3) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass7(this, r3));
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleKeyUp(final int r3) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass8(this, r3));
    }

    public void handleOnPause() {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass9(this));
    }

    public void handleOnResume() {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass10(this));
    }

    @Override // org.cocos2dx.lib.common.gl.IRenderer
    public void onDestroy() {
        handleDestroy();
    }

    @Override // org.cocos2dx.lib.js.common.IJsRender
    public void onDrawFrame(GL10 r10, OnSwapBufferListener r11) {
        if (this.mIsRendererDestroyed == false) goto L5;
        return;
    L5:
        boolean r0 = false;
        if (this.mFramesToInitEngine != (-1)) goto L21;
        if (this.mIsEngineInited == false) goto L21;
        if (Cocos2dxHelper.isStartGameCallbackInvoked(this.mGameLauncherID) == false) goto L13;
        return;
    L13:
        if (TextUtils.isEmpty(Cocos2dxHelper.getStartGameErrorMsg(this.mGameLauncherID)) == true) goto L15;
        Cocos2dxHelper.notifyStartGameFailure(this.mGameLauncherID);
        goto L21
    L15:
        if (nativeIsDrawCommandCalled(this.mAppPtr) == false) goto L21;
        this.mFramesToInitEngine = 0;
        this.mIsFirstDrawDone = true;
        if (Cocos2dxHelper.isCloseLoadingViewByGame(this.mGameLauncherID) == true) goto L21;
        Cocos2dxHelper.notifyStartGameSuccessJNI(this.mGameLauncherID);
    L21:
        if (this.mIsEngineInited == true) goto L32;
        this.mFramesToInitEngine++;
        if (canInvokeNativeInit() == true) goto L25;
        return;
    L25:
        if (this.mIsRuntimeInited == true) goto L28;
        long r5 = System.nanoTime();
        this.mOldNanoTime = r5;
        this.mLastTickInNanoSeconds = r5;
        long r6 = Cocos2dxHelper.initOnGLThread(this.mGameLauncherID);
        this.mAppPtr = r6;
        nativeInit(r6, this.mScreenWidth, this.mScreenHeight);
        Log.i("Cocos2dxRenderer", "Initializing runtime wastes: " + ((System.nanoTime() - this.mLastTickInNanoSeconds) / 1000000) + "ms, js-instance: " + Cocos2dxHelper.getInstanceIndex());
        this.mIsRuntimeInited = true;
    L28:
        if (Cocos2dxHelper.isStartGameInvoked(this.mGameLauncherID) == false) goto L32;
        long r7 = System.nanoTime();
        this.mOldNanoTime = r7;
        this.mLastTickInNanoSeconds = r7;
        Cocos2dxHelper.setGameConfigOnGLThread(this.mAppPtr, this.mGameLauncherID);
        nativeStartGame(this.mAppPtr, this.mScreenWidth, this.mScreenHeight);
        this.mFramesToInitEngine = -1;
        this.mIsEngineInited = true;
    L32:
        if (checkAsyncInit() == true) goto L35;
        return;
    L35:
        if (this.mIsTextureView == false) goto L38;
    L39:
        r0 = true;
    L40:
        if (r0 == true) goto L42;
    L41:
        this.mHasDrawCommands = nativeRender(this.mAppPtr);
        boolean r12 = needSwapBuffer();
        this.mNeedSwapBuffer = r12;
        if (r12 == false) goto L53;
        r11.onSwapBuffer();
    L55:
        if (this.mNeedShowFPS == true) goto L57;
        return;
    L57:
        if (this.mNeedSwapBuffer == false) goto L68;
        this.mFrameCount++;
        long r13 = System.nanoTime() - this.mOldNanoTime;
        if (r13 <= 1000000000) goto L69;
        double r1 = (this.mFrameCount * 1.0E9d) / r13;
        FpsCallback r14 = this.mFpsCallback;
        if (r14 == null) goto L63;
        r14.onFPSUpdated((float) r1);
    L63:
        this.mFrameCount = 0;
        this.mOldNanoTime = System.nanoTime();
        return;
    L69:
        return;
    L68:
        return;
    L53:
        r11.onYieldOrSleep();
        goto L55
    L42:
        long r2 = System.nanoTime() - this.mLastTickInNanoSeconds;
        long r8 = this.mAnimationInterval;
        if (r2 < r8) goto L65;
    L49:
        this.mLastTickInNanoSeconds = System.nanoTime();
        goto L41
    L65:
        Thread.sleep((r8 - r2) / 1000000);     // Catch: Exception -> L47
    L47:
        e = move-exception;
        e.printStackTrace();
        goto L49
    L38:
        if (this.mAnimationInterval <= 16666666) goto L40;
        goto L39
    }

    @Override // org.cocos2dx.lib.common.gl.IRenderer
    public void onPause() {
        handleOnPause();
    }

    @Override // org.cocos2dx.lib.common.gl.IRenderer
    public void onResume() {
        handleOnResume();
    }

    @Override // org.cocos2dx.lib.common.gl.IRenderer
    public void onSurfaceChanged(GL10 r2, final int r3, final int r4) {
        setScreenSize(r3, r4);
        this.mIsOnSurfaceChangedInvoked = true;
        if (this.mIsRendererDestroyed == false) goto L5;
        return;
    L5:
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass2(this, r3, r4));
    }

    @Override // org.cocos2dx.lib.common.gl.IRenderer
    public void onSurfaceCreated(GL10 r1, EGLConfig r2) {
        this.mIsOnSurfaceCreatedInvoked = true;
    }

    @Override // org.cocos2dx.lib.common.gl.IRenderer
    public void setAnimationInterval(long r4) {
        if (this.mMaxFrameRate <= r4) goto L6;
        this.mAnimationInterval = r4;
        return;
    }

    @Override // org.cocos2dx.lib.js.common.IJsRender
    public void setIsTextureView(boolean r1) {
        this.mIsTextureView = r1;
    }

    @Override // org.cocos2dx.lib.js.common.IJsRender
    public void setMaxFrameRate(int r5) {
        long r0 = (long) ((1.0d / ((double) r5)) * 1.0E9d);
        this.mMaxFrameRate = r0;
        this.mAnimationInterval = r0;
    }

    public void setScreenSize(int r6, int r7) {
        Log.i("Cocos2dxRenderer", "setScreenSize, w: " + r6 + " h:" + r7);
        this.mScreenWidth = r6;
        this.mScreenHeight = r7;
        Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(this.mGameLauncherID);
        if (r0 == null) goto L6;
        Log.i("Cocos2dxRenderer", "setScreenSize to Cocos2dxHelperData, w: " + r6 + " h:" + r7);
        r0.mScreenWidth = r6;
        r0.mScreenHeight = r7;
        return;
    }

    public void showFPS() {
        this.mNeedShowFPS = true;
    }
}
