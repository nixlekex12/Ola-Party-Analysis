package org.cocos2dx.lib.js.launcher;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import java.util.Map;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.IGameEngineBridge;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.common.launcher.BaseGameLauncher;
import org.cocos2dx.lib.common.launcher.IGameStageCallbackInterceptor;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;
import org.cocos2dx.lib.js.Cocos2dxEditBox;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.cocos2dx.lib.js.Cocos2dxHelperData;
import org.cocos2dx.lib.js.widget.JsSurfaceView;
import org.cocos2dx.lib.js.widget.JsTextureView;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbsJsLauncher<T extends IGameEngineBridge> extends BaseGameLauncher<T> {
    public int mFrameRate;
    public ViewGroup mGameView;
    public View.OnAttachStateChangeListener mOnAttachStateChangeListener;
    public JsSurfaceView mSurfaceView;
    public JsTextureView mTextureView;
    public boolean useTextureView;

    public AbsJsLauncher() {
        this.mOnAttachStateChangeListener = new AnonymousClass1(this);
    }

    public static /* synthetic */ void a(AbsJsLauncher r0, int r1, String r2) {
        r0.lambda$notifyExitGameFailure$5(r1, r2);
    }

    public static /* synthetic */ String access$000(AbsJsLauncher r0) {
        return r0.mLogTag;
    }

    public static /* synthetic */ void b(AbsJsLauncher r0, int r1, String r2) {
        r0.lambda$notifyStartGameFailure$1(r1, r2);
    }

    public static /* synthetic */ void c(AbsJsLauncher r0, int r1) {
        r0.lambda$notifyExitFailure$4(r1);
    }

    public static /* synthetic */ void d(AbsJsLauncher r0) {
        r0.lambda$notifyStartGameSuccess$2();
    }

    public static /* synthetic */ void e(AbsJsLauncher r0) {
        r0.lambda$notifyExitSuccess$3();
    }

    public static /* synthetic */ void f(AbsJsLauncher r0, int r1, String r2) {
        r0.lambda$notifyStartRuntimeFailure$0(r1, r2);
    }

    private boolean isInDestroyStatus() {
        if (this.mCurrentStage < 7) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void lambda$notifyExitFailure$4(int r3) {
        if (matchAndUpdateStage((byte) 7, (byte) 8) == false) goto L8;
        updateLauncherStage((byte) 8);
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L9;
        r0.onExitGameError(r3);
        return;
    L9:
        return;
    }

    private /* synthetic */ void lambda$notifyExitGameFailure$5(int r3, String r4) {
        if (matchAndUpdateStage((byte) 7, (byte) 8) == false) goto L8;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L9;
        r0.onExitGameFailure(r3, r4);
        this.mLauncherCallback = null;
        return;
    L9:
        return;
    }

    private /* synthetic */ void lambda$notifyExitSuccess$3() {
        if (matchAndUpdateStage((byte) 7, (byte) 8) == false) goto L8;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L9;
        r0.onExitGameSuccess();
        return;
    L9:
        return;
    }

    private /* synthetic */ void lambda$notifyStartGameFailure$1(int r3, String r4) {
        if (matchAndUpdateStage((byte) 4, (byte) 5) == false) goto L9;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L7;
        r0.onStartGameFailure(r3, r4);
    L7:
        onDestroy();
        return;
    }

    private /* synthetic */ void lambda$notifyStartGameSuccess$2() {
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L6;
        r0.onStartGameSuccess();
        return;
    }

    private /* synthetic */ void lambda$notifyStartRuntimeFailure$0(int r3, String r4) {
        if (matchAndUpdateStage((byte) 1, (byte) 3) == false) goto L8;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L9;
        r0.onStartRuntimeFailure(r3, r4);
        return;
    L9:
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void addGameResource(String r2) {
        if (this.mEngineBridge != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        this.mEngineBridge.addGameResource(r2);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void evalString(String r2) {
        if (this.mEngineBridge != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        this.mEngineBridge.evalString(r2);
        return;
    }

    public T getGameEngineBridge() {
        return this.mEngineBridge;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public View getGameView() {
        return this.mGameView;
    }

    @Override // org.cocos2dx.lib.common.launcher.ILauncherEnvContext
    public ISurfaceProvider getSurfaceProvider() {
        JsTextureView r0 = this.mTextureView;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.mSurfaceView;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public View getSurfaceView() {
        if (this.useTextureView == false) goto L7;
        return this.mTextureView;
    L7:
        return this.mSurfaceView;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public boolean init(int r7, Activity r8, Map<String, Object> r9) {
        Log.i(this.mLogTag, "JsLauncher init, launcherID: " + r7);
        if (r8 != null) goto L6;
        return false;
    L6:
        if (matchAndUpdateStage((byte) 0, (byte) 1) == false) goto L13;
        initLauncher(r7, r8);
        Cocos2dxHelperData r2 = Cocos2dxHelper.doInit(r9, false, this);
        r9.put("game_type", 2);
        if (r2 != null) goto L11;
        Log.e(this.mLogTag, String.format("Invalid config object: %s", new Object[]{r9}));
        notifyStartRuntimeFailure(2, "Invalid config object");
        return false;
    L11:
        this.mEnableRestart = r2.isEnableRestart;
        this.mFrameRate = r2.mFpsLimit;
        this.mGameId = r2.mGameName;
        this.mEngineBridge = (T) initEngineBridge();
        com.hiyo.gamebase.a.a.a("gId", this.mGameId);
        initGameLayout(r8);
        initGameView(r8, r2);
        this.mEngineBridge.onStartRuntime(r8, r9, r7);
        return true;
    L13:
        return false;
    }

    public void initEitBox() {
        new Cocos2dxEditBox(getLauncherId(), this.mGameView);
    }

    public abstract T initEngineBridge();

    public void initGameLayout(Activity r3) {
        this.mGameView = (ViewGroup) r3.getLayoutInflater().inflate(R.layout.cc_game_view_layout, null);
        initEitBox();
    }

    public void initGameView(Activity r4, Cocos2dxHelperData r5) {
        if (this.useTextureView == false) goto L7;
        Log.i(this.mLogTag, "use GLTextureView");
        JsTextureView r0 = new JsTextureView(r4);
        this.mTextureView = r0;
        r0.setLauncherId(getLauncherId());
        if (r5.mIsTransparentGLSurfaceView == false) goto L11;
        this.mTextureView.setOpaque(false);
    L11:
        this.mEngineBridge.onGameViewInit(getSurfaceProvider());
        getSurfaceView().addOnAttachStateChangeListener(this.mOnAttachStateChangeListener);
        this.mGameView.addView(getSurfaceView(), 0);
        return;
    L7:
        JsSurfaceView r1 = new JsSurfaceView(r4);
        this.mSurfaceView = r1;
        r1.setLauncherId(getLauncherId());
        if (r5.mIsTransparentGLSurfaceView == false) goto L10;
        this.mSurfaceView.getHolder().setFormat(-3);
        this.mSurfaceView.setZOrderOnTop(true);
    L10:
        Log.i(this.mLogTag, "use GLSurfaceView");
        goto L11
    }

    public void initMaxFrameRate() {
        int r0 = this.mFrameRate;
        if (r0 == 60) goto L7;
        if (r0 <= 0) goto L8;
        evalString("window.fpsLimit = " + this.mFrameRate + ";");
        return;
    L8:
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyDownloadFileFailure(int r2) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyDownloadFileFailure(r2);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyDownloadFileProgress(int r2, int r3, byte[] r4, int r5) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyDownloadFileProgress(r2, r3, r4, r5);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyDownloadFileSuccess(String r2, boolean r3, int r4) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyDownloadFileSuccess(r2, r3, r4);
        return;
    }

    public void notifyExitFailure(final int r2) {
        YYRtExecutor.postToMain(new b(this, r2));
    }

    public void notifyExitGameFailure(final int r2, final String r3) {
        YYRtExecutor.postToMain(new a(this, r2, r3));
    }

    public void notifyExitSuccess() {
        YYRtExecutor.postToMain(new d(this));
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyHttpConnectionFailure(String r2, int r3) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyHttpConnectionFailure(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyHttpConnectionResponse(int r2, String r3, byte[] r4, int r5) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyHttpConnectionResponse(r2, r3, r4, r5);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyNotDownloadFileRequest(int r2) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyNotDownloadFileRequest(r2);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyReceiveDataFromNetProxy(String r2, byte[] r3, byte[] r4) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyReceiveDataFromNetProxy(r2, r3, r4);
        return;
    }

    public void notifyStartGameFailure(final int r2, final String r3) {
        IGameStageCallbackInterceptor r0 = this.mGameStageCallbackInterceptor;
        if (r0 != null) goto L5;
    L7:
        Cocos2dxHelper.recordStartGameFailure();
        YYRtExecutor.postToMain(new e(this, r2, r3));
        return;
    L5:
        if (r0.onStartGameFailure(r2, r3) == false) goto L7;
    }

    public void notifyStartGameSuccess() {
        IGameStageCallbackInterceptor r0 = this.mGameStageCallbackInterceptor;
        if (r0 == null) goto L8;
        if (r0.onStartGameSuccess() == false) goto L8;
        return;
    L8:
        if (matchAndUpdateStage((byte) 4, (byte) 6) == false) goto L11;
        YYRtExecutor.postToMain(new c(this));
        return;
    }

    public void notifyStartRuntimeFailure(final int r2, final String r3) {
        IGameStageCallbackInterceptor r0 = this.mGameStageCallbackInterceptor;
        if (r0 != null) goto L5;
    L7:
        YYRtExecutor.postToMain(new f(this, r2, r3));
        return;
    L5:
        if (r0.onStartRuntimeFailure(r2, r3) == false) goto L7;
    }

    public void notifyStartRuntimeSuccess() {
        IGameStageCallbackInterceptor r0 = this.mGameStageCallbackInterceptor;
        if (r0 != null) goto L5;
    L7:
        initMaxFrameRate();
        if (matchAndUpdateStage((byte) 1, (byte) 2) == false) goto L13;
        ICocos2dxLauncherCallback r1 = this.mLauncherCallback;
        if (r1 == null) goto L14;
        r1.onStartRuntimeSuccess();
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r0.onStartRuntimeSuccess() == false) goto L7;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnBinaryMessage(byte[] r2, int r3) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyWebSocketOnBinaryMessage(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnClose(String r2, int r3) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyWebSocketOnClose(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnError(String r2, int r3) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyWebSocketOnError(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnOpen(String r2, int r3) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyWebSocketOnOpen(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnStringMessage(String r2, int r3) {
        if (isInDestroyStatus() == false) goto L5;
        return;
    L5:
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L9;
        r0.notifyWebSocketOnStringMessage(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onDestroy() {
        requestExit(null);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onPause() {
        Log.i(this.mLogTag, "onPause");
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onResume() {
        Log.i(this.mLogTag, "onResume");
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onWindowFocusChanged(boolean r4) {
        Log.i(this.mLogTag, "onWindowFocusChanged() mHasFocus=" + r4);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void runOnGLThread(Runnable r1) {
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void sendMessage(String r2, Map<String, Object> r3, int r4) {
        if (TextUtils.isEmpty(r2) == true) goto L10;
        if (r3 == null) goto L12;
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L11;
        r0.sendMessage(r2, r3, r4);
        return;
    L11:
        return;
    L12:
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void startGame(Activity r4, Map<String, Object> r5) {
        if (matchAndUpdateStage((byte) 2, (byte) 4) == false) goto L13;
        String r1 = (String) r5.get("gamePath");
        if (TextUtils.isEmpty(r1) == false) goto L8;
        Log.e(this.mLogTag, "Invalid config object: gamePath + :" + r1);
        notifyStartGameFailure(2, "Invalid config object");
        return;
    L8:
        Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(getLauncherId());
        if (r0 == null) goto L11;
        r0.putConfigToCache(r5);
    L11:
        this.mEngineBridge.onStartGame(r4, r5);
        return;
    }
}
