package org.cocos2dx.lib.lua.gl;

import android.app.ActivityManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.gl.ILuaRender;
import org.cocos2dx.lib.common.gl.RenderCallback;
import org.cocos2dx.lib.lua.AndroidHelper;
import org.cocos2dx.lib.lua.AudioHelper;
import org.cocos2dx.lib.lua.Cocos2dxAudioFocusManager;
import org.cocos2dx.lib.lua.LuaLauncherEvnContext;
import org.cocos2dx.lib.lua.data.GameConfigs;

/* JADX INFO: loaded from: classes12.dex */
public class LuaCocos2dxRender implements ILuaRender {
    private static final AtomicBoolean luaEngineState = null;
    private static WeakReference<LuaCocos2dxRender> sRender;
    public boolean isFirstFrame;
    private long mAnimationInterval;
    private long mAnimationIntervalLimit;
    private int mFramesToInitEngine;
    private GameConfigs mGameConfig;
    private boolean mIsInBackground;
    private boolean mIsOnResumeInvoked;
    private boolean mIsOnSurfaceChangedInvoked;
    private boolean mIsOnSurfaceCreatedInvoked;
    private long mLastTickInNanoSeconds;
    private WeakReference<LuaLauncherEvnContext> mLuaLauncherEvnContext;
    private boolean mNativeInitCompleted;
    private RenderCallback mRenderCallback;
    private int mScreenHeight;
    private int mScreenWidth;

    static {
        luaEngineState = new AtomicBoolean(false);
    }

    public LuaCocos2dxRender() {
        this.isFirstFrame = false;
        this.mNativeInitCompleted = false;
        this.mIsInBackground = false;
        this.mIsOnResumeInvoked = false;
        this.mIsOnSurfaceCreatedInvoked = false;
        this.mIsOnSurfaceChangedInvoked = false;
        this.mFramesToInitEngine = 0;
        this.mAnimationInterval = 16666668;
        this.mAnimationIntervalLimit = 0;
        sRender = new WeakReference(this);
    }

    private void callNativeInit() {
        if (this.mGameConfig != null) goto L6;
        Log.e("Cocos2dxRenderer", "onSurfaceCreated data is null");
        return;
    L6:
        LuaLauncherEvnContext r1 = this.mLuaLauncherEvnContext.get();
        if (r1 != null) goto L9;
    L17:
        Log.i("Cocos2dxRenderer", "onSurfaceCreated, engine is clearing");
        return;
    L9:
        if (r1.matchLauncherState(new byte[]{7, 8}) == true) goto L17;
        String r7 = this.mGameConfig.getGameName();
        String r8 = this.mGameConfig.getGamePath();
        String r9 = this.mGameConfig.getGameURL();
        String r11 = this.mGameConfig.getLanguage();
        String[] r10 = this.mGameConfig.getPkgList();
        String r12 = this.mGameConfig.getSharedWritableDir();
        Log.d("Cocos2dxRenderer", "name=" + r7 + " path=" + r8 + " url=" + r9 + " lan=" + r11 + " sharedWritableDir=" + r12);
        if (((ActivityManager) AndroidHelper.getContext().getSystemService("activity")).getDeviceConfigurationInfo().reqGlEsVersion < 196608) goto L14;
        int r6 = 3;
    L15:
        luaEngineState.set(true);
        nativeInit(this.mScreenWidth, this.mScreenHeight, r6, r7, r8, r9, r10, r11, r12, this.mGameConfig.isUseFixLuaWebSocket(), this.mGameConfig.getMinLogLevel(), this.mGameConfig.isTransparentGLSurfaceView(), this.mGameConfig.isThreadInpectorEnabled(), this.mGameConfig.isAsyncDestroySLObject(), this.mGameConfig.getFpsLimit(), this.mGameConfig.getTextureCompressedType().getValue(), this.mGameConfig.isIsFixFileHashConflict());
        this.mLastTickInNanoSeconds = System.nanoTime();
        this.mNativeInitCompleted = true;
        this.mGameConfig = null;
        AndroidHelper.printMemoryUsage("startGame");
        return;
    L14:
        r6 = 2;
        goto L15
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

    public static String getContentText() {
        return nativeGetContentText();
    }

    public static void handleDeleteBackward() {
        nativeDeleteBackward();
    }

    public static void handleInsertText(String r0) {
        nativeInsertText(r0);
    }

    public static native void nativeClear();

    private static native void nativeDeleteBackward();

    private static native String nativeGetContentText();

    private static native void nativeInit(int r0, int r1, int r2, String r3, String r4, String r5, String[] r6, String r7, String r8, boolean r9, int r10, boolean r11, boolean r12, boolean r13, int r14, int r15, boolean r16);

    private static native void nativeInsertText(String r0);

    private static native boolean nativeKeyEvent(int r0, boolean r1);

    private static native void nativeOnPause();

    private static native void nativeOnResume();

    private static native void nativeOnSurfaceChanged(int r0, int r1);

    private static native void nativeRender();

    public static native void nativeTouchesBegin(int r0, float r1, float r2);

    private static native void nativeTouchesCancel(int[] r0, float[] r1, float[] r2);

    private static native void nativeTouchesEnd(int r0, float r1, float r2);

    private static native void nativeTouchesMove(int[] r0, float[] r1, float[] r2);

    public static void onRenderInitedJNI(int r2) {
        Log.i("Cocos2dxRenderer", "onRenderInitedJNI ret=" + r2);
        LuaCocos2dxRender r0 = sRender.get();
        if (r0 == null) goto L12;
        RenderCallback r1 = r0.getRenderCallback();
        if (r1 == null) goto L10;
        if (r2 != 0) goto L8;
        r1.onEngineStartSuccess();
        goto L10
    L8:
        r1.onEngineStartFailure(r2);
        return;
    L10:
        r0.isFirstFrame = true;
        return;
    }

    public static void setAnimationInterval(float r3) {
        WeakReference<LuaCocos2dxRender> r0 = sRender;
        if (r0 == null) goto L8;
        LuaCocos2dxRender r1 = r0.get();
        if (r1 == null) goto L9;
        r1.setAnimationInterval((long) (r3 * 1.0E9f));
        return;
    L9:
        return;
    }

    public RenderCallback getRenderCallback() {
        return this.mRenderCallback;
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionCancel(int[] r2, float[] r3, float[] r4) {
        if (this.mNativeInitCompleted == false) goto L5;
        nativeTouchesCancel(r2, r3, r4);
        return;
    L5:
        Log.i("Cocos2dxRenderer", "handleActionCancel invoked when native init not completed");
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionDown(int r2, float r3, float r4) {
        if (this.mIsInBackground == true) goto L5;
        nativeTouchesBegin(r2, r3, r4);
        return;
    L5:
        Log.i("Cocos2dxRenderer", "handleActionDown invoked when activity is in bakcground");
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionMove(int[] r2, float[] r3, float[] r4) {
        if (this.mIsInBackground == true) goto L5;
        nativeTouchesMove(r2, r3, r4);
        return;
    L5:
        Log.i("Cocos2dxRenderer", "handleActionMove invoked when activity is in bakcground");
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionUp(int r2, float r3, float r4) {
        if (this.mIsInBackground == true) goto L5;
        nativeTouchesEnd(r2, r3, r4);
        return;
    L5:
        Log.i("Cocos2dxRenderer", "handleActionUp invoked when activity is in bakcground");
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleKeyDown(int r2) {
        if (this.mIsInBackground == true) goto L5;
        nativeKeyEvent(r2, true);
        return;
    L5:
        Log.i("Cocos2dxRenderer", "handleKeyDown invoked when activity is in bakcground");
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleKeyUp(int r2) {
        if (this.mIsInBackground == true) goto L5;
        nativeKeyEvent(r2, false);
        return;
    L5:
        Log.i("Cocos2dxRenderer", "handleKeyUp invoked when activity is in bakcground");
    }

    public void handleOnPause() {
        this.mIsInBackground = true;
        if (this.mNativeInitCompleted == false) goto L6;
        AudioHelper.onEnterBackground();
        nativeOnPause();
        return;
    }

    public void handleOnResume() {
        this.mIsOnResumeInvoked = true;
        if (this.mNativeInitCompleted == false) goto L5;
        AudioHelper.onEnterForeground();
        nativeOnResume();
    L5:
        this.mIsInBackground = false;
    }

    @Override // org.cocos2dx.lib.common.gl.IRenderer
    public void onDestroy() {
        if (luaEngineState.compareAndSet(true, false) == false) goto L6;
        nativeClear();
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.ILuaRender
    public void onDrawFrame(GL10 r5) throws InterruptedException {
        if (this.mNativeInitCompleted == true) goto L9;
        this.mFramesToInitEngine++;
        if (canInvokeNativeInit() == false) goto L7;
        callNativeInit();
        goto L9
    L7:
        return;
    L9:
        if (this.mAnimationInterval > 16666668) goto L11;
    L10:
        nativeRender();
        if (this.isFirstFrame == true) goto L18;
        return;
    L18:
        if (AudioHelper.autoSwitchExternalAppMusic == false) goto L20;
        Cocos2dxAudioFocusManager.nativeOnAudioFocusChange(!AudioHelper.willPlayBackgroundMusicFlag ? 1 : 0);
    L20:
        RenderCallback r6 = this.mRenderCallback;
        if (r6 == null) goto L23;
        r6.onFirstFrameDraw();
    L23:
        this.mRenderCallback = null;
        this.isFirstFrame = false;
        return;
    L11:
        long r0 = System.nanoTime() - this.mLastTickInNanoSeconds;
        long r2 = this.mAnimationInterval;
        if (r0 >= r2) goto L14;
        Thread.sleep((r2 - r0) / 1000000);
    L14:
        this.mLastTickInNanoSeconds = System.nanoTime();
        goto L10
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
    public void onSurfaceChanged(GL10 r3, int r4, int r5) {
        boolean r6 = true;
        this.mIsOnSurfaceChangedInvoked = true;
        if (this.mNativeInitCompleted == true) goto L5;
        return;
    L5:
        GameConfigs r0 = this.mGameConfig;
        if (r0 != null) goto L8;
    L10:
        r6 = false;
    L11:
        Log.d("Cocos2dxRenderer", "onSurfaceChanged width=" + r4 + " height=" + r5 + " isHorizontalScreen=" + r6);
        if (r6 == false) goto L16;
        if (r4 > r5) goto L16;
        nativeOnSurfaceChanged(r5, r4);
        return;
    L16:
        nativeOnSurfaceChanged(r4, r5);
        return;
    L8:
        if (r0.isHorizontalScreen() == false) goto L10;
        goto L10
    }

    @Override // org.cocos2dx.lib.common.gl.IRenderer
    public void onSurfaceCreated(GL10 r1, EGLConfig r2) {
        this.mIsOnSurfaceCreatedInvoked = true;
    }

    @Override // org.cocos2dx.lib.common.gl.ILuaRender
    public void onViewSizeChange(int r2, int r3) {
        this.mScreenWidth = r2;
        this.mScreenHeight = r3;
        GameConfigs r0 = this.mGameConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isHorizontalScreen() == false) goto L11;
        if (r2 <= r3) goto L8;
        this.mScreenWidth = r2;
        this.mScreenHeight = r3;
        return;
    L8:
        this.mScreenWidth = r3;
        this.mScreenHeight = r2;
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IRenderer
    public void setAnimationInterval(long r1) {
        this.mAnimationInterval = r1;
    }

    @Override // org.cocos2dx.lib.common.gl.ILuaRender
    public void setFirstFrameListener(RenderCallback r1) {
        this.mRenderCallback = r1;
    }

    @Override // org.cocos2dx.lib.common.gl.ILuaRender
    public void setGameConfig(GameConfigs r1) {
        this.mGameConfig = r1;
    }

    @Override // org.cocos2dx.lib.common.gl.ILuaRender
    public void setLuaLauncherEnvContext(LuaLauncherEvnContext r2) {
        this.mLuaLauncherEvnContext = new WeakReference(r2);
    }
}
