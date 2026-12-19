package org.cocos2dx.lib.js.ar;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.js.Cocos2dxEditBox;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.cocos2dx.lib.js.Cocos2dxHelperData;
import org.cocos2dx.lib.js.Cocos2dxRenderer;

/* JADX INFO: loaded from: classes12.dex */
public class RendererLogic {
    public long mAnimationInterval;
    private long mAppPtr;
    private float[] mConvertPointResult;
    private long mFrameCount;
    private int mFramesToInitEngine;
    private QueueEventHandler mGLQueueEventHandler;
    private int mGameLauncherID;
    private boolean mHasDrawCommands;
    private boolean mIsAsyncInitChecked;
    private volatile boolean mIsEngineInited;
    private boolean mIsFirstDrawDone;
    private boolean mIsNativeInited;
    private boolean mIsOnResumeInvoked;
    private boolean mIsOnSurfaceChangedInvoked;
    private boolean mIsOnSurfaceCreatedInvoked;
    private volatile boolean mIsRendererDestroyed;
    private volatile boolean mIsRuntimeInited;
    private boolean mIsRuntimeReady;
    private long mLastTickInNanoSeconds;
    private boolean mNeedShowFPS;
    private boolean mNeedSwapBuffer;
    private long mOldNanoTime;
    private Rect mRenderSafeArea;
    private boolean mScaleDirty;
    private float mScaleX;
    private float mScaleY;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mViewHeight;
    private int mViewWidth;
    private Rect mViewport;

    public static class Rect {
        public int height;
        public int width;
        public int x;
        public int y;

        private Rect() {
        }

        public /* synthetic */ Rect(AnonymousClass1 r1) {
            this();
        }

        public void set(int r1, int r2, int r3, int r4) {
            this.x = r1;
            this.y = r2;
            this.width = r3;
            this.height = r4;
        }
    }

    public RendererLogic(int r5) {
        this.mAnimationInterval = 16666666;
        this.mGLQueueEventHandler = new QueueEventHandler();
        this.mOldNanoTime = 0;
        this.mFrameCount = 0;
        this.mFramesToInitEngine = 0;
        this.mGameLauncherID = 0;
        this.mIsRuntimeInited = false;
        this.mIsEngineInited = false;
        this.mIsRendererDestroyed = false;
        this.mNeedShowFPS = false;
        this.mHasDrawCommands = false;
        this.mIsFirstDrawDone = false;
        this.mIsRuntimeReady = false;
        this.mIsNativeInited = false;
        this.mIsOnResumeInvoked = false;
        this.mIsOnSurfaceCreatedInvoked = true;
        this.mIsOnSurfaceChangedInvoked = false;
        this.mNeedSwapBuffer = false;
        this.mAppPtr = 0;
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        AnonymousClass1 r1 = null;
        this.mViewport = new Rect(r1);
        this.mRenderSafeArea = new Rect(r1);
        this.mScaleDirty = true;
        this.mConvertPointResult = new float[2];
        this.mIsAsyncInitChecked = false;
        Log.i("RendererLogic", "constructor: " + this + ", gameLauncherID: " + r5);
        this.mGameLauncherID = r5;
    }

    public static /* synthetic */ int access$100(RendererLogic r0) {
        return r0.mGameLauncherID;
    }

    public static /* synthetic */ boolean access$202(RendererLogic r0, boolean r1) {
        r0.mIsAsyncInitChecked = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$300(RendererLogic r0) {
        return r0.mIsRendererDestroyed;
    }

    public static /* synthetic */ boolean access$400(RendererLogic r0) {
        return r0.mIsEngineInited;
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
        Log.i("RendererLogic", "checkAsyncInit, cocos2dxHelperData is null");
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

    private void convertPointFromViewSizeToRenderSize(float r3, float r4, float[] r5) {
        Rect r0 = this.mViewport;
        r5[0] = (r3 - r0.x) / this.mScaleX;
        r5[1] = (r4 - r0.y) / this.mScaleY;
    }

    private void convertPointsFromViewSizeToRenderSize(float[] r7, float[] r8) {
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        convertPointFromViewSizeToRenderSize(r7[r2], r8[r2], this.mConvertPointResult);
        float[] r3 = this.mConvertPointResult;
        r7[r2] = r3[0];
        r8[r2] = r3[1];
        r2 = r2 + 1;
        goto L3
    }

    private void handleActionCancel(final int[] r3, final float[] r4, final float[] r5) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass5(this, r3, r4, r5));
    }

    private void handleActionDown(final int r3, final float r4, final float r5) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass3(this, r3, r4, r5));
    }

    private void handleActionMove(final int[] r3, final float[] r4, final float[] r5) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass6(this, r3, r4, r5));
    }

    private void handleActionUp(final int r3, final float r4, final float r5) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass4(this, r3, r4, r5));
    }

    private void handleKeyDown(final int r3) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass7(this, r3));
    }

    private void handleKeyUp(final int r3) {
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass8(this, r3));
    }

    private native void nativeInit(int r1, int r2);

    private native void nativeRender(long r1, int r3, int r4);

    private boolean needSwapBuffer() {
        if (this.mIsFirstDrawDone == true) goto L5;
    L8:
        return true;
    L5:
        if (this.mHasDrawCommands == true) goto L8;
        return false;
    }

    private void renderImplJNI(int r21, int r22) {
        if (this.mFramesToInitEngine != (-1)) goto L18;
        if (this.mIsEngineInited == false) goto L18;
        if (Cocos2dxHelper.isStartGameCallbackInvoked(this.mGameLauncherID) == false) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(Cocos2dxHelper.getStartGameErrorMsg(this.mGameLauncherID)) == true) goto L12;
        Cocos2dxHelper.notifyStartGameFailure(this.mGameLauncherID);
        goto L18
    L12:
        if (Cocos2dxRenderer.nativeIsDrawCommandCalled(this.mAppPtr) == false) goto L18;
        this.mFramesToInitEngine = 0;
        this.mIsFirstDrawDone = true;
        if (Cocos2dxHelper.isCloseLoadingViewByGame(this.mGameLauncherID) == true) goto L18;
        Cocos2dxHelper.notifyStartGameSuccessJNI(this.mGameLauncherID);
    L18:
        if (this.mIsEngineInited == true) goto L33;
        this.mFramesToInitEngine++;
        boolean r0 = Cocos2dxHelper.isStartGameInvoked(this.mGameLauncherID);
        if (canInvokeNativeInit() == true) goto L22;
    L30:
        if (r0 == false) goto L33;
        return;
    L22:
        if (this.mIsRuntimeInited == true) goto L28;
        long r10 = System.nanoTime();
        this.mOldNanoTime = r10;
        this.mLastTickInNanoSeconds = r10;
        long r11 = Cocos2dxHelper.initOnGLThread(this.mGameLauncherID);
        this.mAppPtr = r11;
        if (r11 != 0) goto L27;
        Log.e("RendererLogic", "initOnGLThread failed, mGameLauncherID: " + this.mGameLauncherID);
        return;
    L27:
        int r12 = this.mScreenWidth;
        int r13 = this.mScreenHeight;
        Rect r8 = this.mRenderSafeArea;
        Cocos2dxRenderer.nativeInitForARGame(r11, r12, r13, r8.x, r8.y, r8.width, r8.height, r21, r22);
        this.mIsRuntimeInited = true;
    L28:
        if (r0 == false) goto L30;
        Log.i("RendererLogic", "Initializing engine wastes: " + ((System.nanoTime() - this.mLastTickInNanoSeconds) / 1000000) + "ms, js-instance: " + Cocos2dxHelper.getInstanceIndex());
        Log.i("RendererLogic", "[memory] Available memory: " + Cocos2dxHelper.getAvailableMemory(this.mGameLauncherID) + ", start fail count: " + Cocos2dxHelper.getStartGameFailureCount());
        Cocos2dxHelper.setGameConfigOnGLThread(this.mAppPtr, this.mGameLauncherID);
        long r9 = this.mAppPtr;
        int r14 = this.mScreenWidth;
        int r15 = this.mScreenHeight;
        Rect r6 = this.mRenderSafeArea;
        Cocos2dxRenderer.nativeStartGameForARGame(r9, r14, r15, r6.x, r6.y, r6.width, r6.height, r21, r22);
        this.mFramesToInitEngine = -1;
        this.mIsEngineInited = true;
    L33:
        if (checkAsyncInit() == true) goto L36;
        return;
    L36:
        if (Cocos2dxHelper.isStartGameInvoked(this.mGameLauncherID) == true) goto L38;
        return;
    L38:
        QueueEventHandler r1 = this.mGLQueueEventHandler;
        if (r1 == null) goto L45;
        r1.update();
        if (this.mIsRendererDestroyed == false) goto L45;
        this.mGLQueueEventHandler.clear();
        this.mGLQueueEventHandler = null;
        return;
    L45:
        if (this.mAnimationInterval > 16666666) goto L47;
    L46:
        this.mHasDrawCommands = Cocos2dxRenderer.nativeRender(this.mAppPtr);
        boolean r2 = needSwapBuffer();
        this.mNeedSwapBuffer = r2;
        if (this.mNeedShowFPS == false) goto L67;
        if (r2 == false) goto L68;
        this.mFrameCount++;
        long r3 = System.nanoTime() - this.mOldNanoTime;
        if (r3 <= 1000000000) goto L69;
        double r4 = (this.mFrameCount * 1.0E9d) / r3;
        Cocos2dxHelper.OnGameInfoUpdatedListener r5 = Cocos2dxHelper.getOnGameInfoUpdatedListener(this.mGameLauncherID);
        if (r5 == null) goto L63;
        r5.onFPSUpdated((float) r4);
    L63:
        this.mFrameCount = 0;
        this.mOldNanoTime = System.nanoTime();
        return;
    L69:
        return;
    L68:
        return;
    L67:
        return;
    L47:
        long r7 = System.nanoTime() - this.mLastTickInNanoSeconds;
        long r16 = this.mAnimationInterval;
        if (r7 < r16) goto L65;
    L54:
        this.mLastTickInNanoSeconds = System.nanoTime();
        goto L46
    L65:
        Thread.sleep((r16 - r7) / 1000000);     // Catch: Exception -> L52
    L52:
        e = move-exception;
        e.printStackTrace();
        goto L54
    }

    private boolean updateScale() {
        if (this.mScaleDirty == true) goto L5;
        return true;
    L5:
        int r0 = this.mViewWidth;
        if (r0 == 0) goto L16;
        int r4 = this.mViewHeight;
        if (r4 == 0) goto L16;
        int r5 = this.mScreenWidth;
        if (r5 == 0) goto L16;
        int r6 = this.mScreenHeight;
        if (r6 == 0) goto L16;
        float r1 = (r0 * 1.0f) / r5;
        this.mScaleX = r1;
        float r7 = (r4 * 1.0f) / r6;
        this.mScaleY = r7;
        float r2 = Math.max(r1, r7);
        this.mScaleY = r2;
        this.mScaleX = r2;
        int r8 = (int) (this.mScreenWidth * r2);
        int r3 = (int) (this.mScreenHeight * r2);
        int r9 = (this.mViewWidth - r8) / 2;
        int r10 = (this.mViewHeight - r3) / 2;
        this.mViewport.set(r9, r10, r8, r3);
        Log.i("RendererLogic", "set device viewport(" + this.mViewport.x + ", " + this.mViewport.y + ", " + this.mViewport.width + ", " + this.mViewport.height + ")");
        int r11 = (int) (((float) (-r9)) / this.mScaleX);
        int r12 = (int) (((float) (-r10)) / this.mScaleY);
        this.mRenderSafeArea.set(r11, r12, this.mScreenWidth - (r11 * 2), this.mScreenHeight - (r12 * 2));
        Log.i("RendererLogic", "set render safe area(" + this.mRenderSafeArea.x + ", " + this.mRenderSafeArea.y + ", " + this.mRenderSafeArea.width + ", " + this.mRenderSafeArea.height + ")");
        this.mScaleDirty = false;
        return true;
    L16:
        Log.w("RendererLogic", "updateScale failed, mViewWidth: " + this.mViewWidth + ", mViewHeight: " + this.mViewHeight + ", mScreenWidth: " + this.mScreenWidth + ", mScreenHeight: " + this.mScreenHeight);
        return false;
    }

    public boolean canHandleEvent() {
        if (this.mIsEngineInited == true) goto L5;
    L11:
        return false;
    L5:
        if (this.mIsRendererDestroyed == true) goto L11;
        if (this.mIsAsyncInitChecked == false) goto L11;
        if (this.mIsRuntimeReady == false) goto L11;
        return true;
    }

    public void handleDestroy() {
        Log.w("RendererLogic", "handleDestroy ...");
        if (this.mIsRendererDestroyed == false) goto L5;
        Log.w("RendererLogic", "handleDestroy was invoked");
        return;
    L5:
        if (this.mIsEngineInited == false) goto L7;
        Cocos2dxRenderer.nativeDestroy(this.mAppPtr);
    L8:
        this.mIsRendererDestroyed = true;
        return;
    L7:
        Log.w("RendererLogic", "handleDestroy without nativeInit");
        goto L8
    }

    public void handleOnPause() {
        Log.w("RendererLogic", "handleOnPause");
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass9(this));
    }

    public void handleOnResume() {
        Log.w("RendererLogic", "handleOnResume");
        this.mIsOnResumeInvoked = true;
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass10(this));
    }

    public void hideEditBox() {
        Cocos2dxEditBox.complete(this.mGameLauncherID);
    }

    public boolean isDestroyed() {
        return this.mIsRendererDestroyed;
    }

    public boolean isStopHandleTouchAndKeyEvents() {
        Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(this.mGameLauncherID);
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.mStopHandleTouchAndKeyEvents;
    }

    public boolean onKeyDown(int r1, KeyEvent r2) {
        if (r1 != 4) goto L5;
    L13:
        handleKeyDown(r1);
        return true;
    L5:
        if (r1 == 66) goto L13;
        if (r1 == 82) goto L13;
        if (r1 == 85) goto L13;
        switch(r1) {
            case 19: goto L13;
            case 20: goto L13;
            case 21: goto L13;
            case 22: goto L13;
            case 23: goto L13;
            default: goto L11;
        };
    L11:
        return false;
    }

    public boolean onKeyUp(int r1, KeyEvent r2) {
        if (r1 != 4) goto L5;
    L13:
        handleKeyUp(r1);
        return true;
    L5:
        if (r1 == 66) goto L13;
        if (r1 == 82) goto L13;
        if (r1 == 85) goto L13;
        switch(r1) {
            case 19: goto L13;
            case 20: goto L13;
            case 21: goto L13;
            case 22: goto L13;
            case 23: goto L13;
            default: goto L11;
        };
    L11:
        return false;
    }

    public boolean onTouchEvent(MotionEvent r8) {
        if (updateScale() == true) goto L5;
        return false;
    L5:
        int r0 = r8.getPointerCount();
        int[] r2 = new int[r0];
        float[] r3 = new float[r0];
        float[] r4 = new float[r0];
        int r5 = 0;
    L6:
        if (r5 >= r0) goto L8;
        r2[r5] = r8.getPointerId(r5);
        r3[r5] = r8.getX(r5);
        r4[r5] = r8.getY(r5);
        r5 = r5 + 1;
        goto L6
    L8:
        int r1 = r8.getAction() & 255;
        if (r1 == 0) goto L30;
        if (r1 != 1) goto L12;
        int r9 = r8.getPointerId(0);
        convertPointFromViewSizeToRenderSize(r3[0], r4[0], this.mConvertPointResult);
        float[] r6 = this.mConvertPointResult;
        handleActionUp(r9, r6[0], r6[1]);
    L34:
        return true;
    L12:
        if (r1 != 2) goto L14;
        convertPointsFromViewSizeToRenderSize(r3, r4);
        handleActionMove(r2, r3, r4);
        goto L34
    L14:
        if (r1 != 3) goto L16;
        convertPointsFromViewSizeToRenderSize(r3, r4);
        handleActionCancel(r2, r3, r4);
        goto L34
    L16:
        if (r1 == 5) goto L22;
        if (r1 != 6) goto L34;
        int r7 = r8.getAction() >> 8;
        int r10 = r8.getPointerId(r7);
        convertPointFromViewSizeToRenderSize(r8.getX(r7), r8.getY(r7), this.mConvertPointResult);
        float[] r11 = this.mConvertPointResult;
        handleActionUp(r10, r11[0], r11[1]);
        goto L34
    L22:
        if (isStopHandleTouchAndKeyEvents() == false) goto L25;
        hideEditBox();
        return true;
    L25:
        int r12 = r8.getAction() >> 8;
        int r13 = r8.getPointerId(r12);
        convertPointFromViewSizeToRenderSize(r8.getX(r12), r8.getY(r12), this.mConvertPointResult);
        float[] r14 = this.mConvertPointResult;
        handleActionDown(r13, r14[0], r14[1]);
        goto L34
    L30:
        if (isStopHandleTouchAndKeyEvents() == false) goto L33;
        hideEditBox();
        return true;
    L33:
        int r15 = r8.getPointerId(0);
        convertPointFromViewSizeToRenderSize(r3[0], r4[0], this.mConvertPointResult);
        float[] r16 = this.mConvertPointResult;
        handleActionDown(r15, r16[0], r16[1]);
        goto L34
    }

    public void queueGLEvent(Runnable r2) {
        QueueEventHandler r0 = this.mGLQueueEventHandler;
        if (r0 == null) goto L6;
        r0.add(r2);
        return;
    }

    public void render(int[] r5, int r6) {
        if (this.mIsRendererDestroyed == false) goto L5;
        return;
    L5:
        if (this.mScreenWidth != 0) goto L7;
        return;
    L7:
        if (this.mScreenHeight != 0) goto L10;
        return;
    L10:
        if (r5 != null) goto L12;
    L14:
        int r7 = 0;
    L16:
        if (r7 >= 0) goto L18;
        Log.w("RendererLogic", "render, invalid inTextures[0]=" + r7);
        r7 = 0;
    L18:
        if (r6 >= 0) goto L21;
        Log.w("RendererLogic", "render, invalid outTexture=" + r6);
        r6 = 0;
    L21:
        if (this.mIsNativeInited == true) goto L23;
        Cocos2dxHelper.nativeSetClassLoader(getClass().getClassLoader());
        nativeInit(this.mScreenWidth, this.mScreenHeight);
        this.mIsNativeInited = true;
    L23:
        nativeRender(this.mAppPtr, r7, r6);
        return;
    L12:
        if (r5.length <= 0) goto L14;
        r7 = r5[0];
        goto L16
    }

    public void renderSizeChanged(final int r4, final int r5) {
        Log.w("RendererLogic", "renderSizeChanged, w: " + r4 + ", h: " + r5);
        setScreenSize(r4, r5);
        this.mIsOnSurfaceChangedInvoked = true;
        if (this.mIsRendererDestroyed == false) goto L5;
        return;
    L5:
        Cocos2dxHelper.runOnEngineLogic(this.mGameLauncherID, new AnonymousClass2(this, r4, r5));
        this.mScaleDirty = true;
        updateScale();
    }

    public void setRuntimeReady() {
        this.mIsRuntimeReady = true;
    }

    public void setScreenSize(int r3, int r4) {
        Log.i("RendererLogic", "setScreenSize, w: " + r3 + " h:" + r4);
        this.mScreenWidth = r3;
        this.mScreenHeight = r4;
        Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(this.mGameLauncherID);
        if (r0 == null) goto L6;
        r0.mScreenWidth = r3;
        r0.mScreenHeight = r4;
        return;
    }

    public void showFPS() {
        this.mNeedShowFPS = true;
    }

    public void viewSizeChanged(int r3, int r4) {
        Log.w("RendererLogic", "viewSizeChanged, w: " + r3 + ", h: " + r4);
        this.mViewWidth = r3;
        this.mViewHeight = r4;
        this.mScaleDirty = true;
        updateScale();
    }
}
