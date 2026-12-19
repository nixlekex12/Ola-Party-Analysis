package org.cocos2dx.lib.lua.launcher;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.IGameEngineBridge;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.common.launcher.BaseGameLauncher;
import org.cocos2dx.lib.common.launcher.IGameStageCallbackInterceptor;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;
import org.cocos2dx.lib.lua.Cocos2dxAudioFocusManager;
import org.cocos2dx.lib.lua.LuaLauncherEvnContext;
import org.cocos2dx.lib.lua.bridge.ILuaEngineBridge;
import org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate;
import org.cocos2dx.lib.lua.widget.LuaGameLayout;
import org.cocos2dx.lib.lua.widget.LuaSurfaceView;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbsLuaLauncher<T extends IGameEngineBridge> extends BaseGameLauncher<T> implements LuaLauncherEvnContext {
    public LuaGameLayout mGameView;
    public View.OnAttachStateChangeListener mOnAttachStateChangeListener;
    public LuaSurfaceView mSurfaceView;

    public AbsLuaLauncher() {
        this.mOnAttachStateChangeListener = new AnonymousClass1(this);
        addStageObserver(new e(this));
    }

    public static /* synthetic */ void a(AbsLuaLauncher r0) {
        r0.lambda$notifyExitSuccess$5();
    }

    public static /* synthetic */ String access$000(AbsLuaLauncher r0) {
        return r0.mLogTag;
    }

    public static /* synthetic */ void b(AbsLuaLauncher r0, int r1, String r2) {
        r0.lambda$notifyStartGameFailure$3(r1, r2);
    }

    public static /* synthetic */ void c(AbsLuaLauncher r0) {
        r0.lambda$notifyStartGameSuccess$4();
    }

    public static /* synthetic */ void d(AbsLuaLauncher r0, int r1, String r2) {
        r0.lambda$notifyStartRuntimeFailure$2(r1, r2);
    }

    public static /* synthetic */ void e(AbsLuaLauncher r0, byte r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void f(AbsLuaLauncher r0, int r1) {
        r0.lambda$notifyExitFailure$6(r1);
    }

    public static /* synthetic */ void g(AbsLuaLauncher r0) {
        r0.lambda$notifyStartRuntimeSuccess$1();
    }

    public static String getInitErrorString(int r2) {
        switch(r2) {
            case 11: goto L17;
            case 12: goto L15;
            case 13: goto L13;
            case 14: goto L11;
            case 15: goto L9;
            case 16: goto L7;
            case 17: goto L5;
            default: goto L4;
        };
    L5:
        return "start runtime failed by remote exception.";
    L7:
        return "Null lz4EntryUtils.";
    L9:
        return "Data is wrong in pkg file.";
    L11:
        return "pkg file not exist.";
    L13:
        return "FileUtil init error.";
    L15:
        return "Load main.lua error.";
    L17:
        return "Can not open pkg file.";
    L4:
        return "Init lua game unknownError:" + r2;
    }

    private /* synthetic */ void lambda$new$0(byte r4) {
        if (r4 != 1) goto L5;
        com.hiyo.gamebase.c.a.c("luaEngine", getLauncherId());
        return;
    L5:
        if (r4 != 4) goto L7;
        com.hiyo.gamebase.c.a.b("luaEngine", this.mGameId, getLauncherId());
        return;
    L7:
        if (r4 != 8) goto L15;
        com.hiyo.gamebase.c.a.a("luaEngine", this.mGameId, getLauncherId());
        return;
    }

    private /* synthetic */ void lambda$notifyExitFailure$6(int r3) {
        if (matchAndUpdateStage((byte) 7, (byte) 8) == false) goto L8;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L9;
        r0.onExitGameError(r3);
        return;
    L9:
        return;
    }

    private /* synthetic */ void lambda$notifyExitSuccess$5() {
        if (matchAndUpdateStage((byte) 7, (byte) 8) == false) goto L8;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L9;
        r0.onExitGameSuccess();
        return;
    L9:
        return;
    }

    private /* synthetic */ void lambda$notifyStartGameFailure$3(int r3, String r4) {
        if (matchAndUpdateStage((byte) 4, (byte) 5) == false) goto L9;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L7;
        r0.onStartGameFailure(r3, r4);
    L7:
        onDestroy();
        return;
    }

    private /* synthetic */ void lambda$notifyStartGameSuccess$4() {
        if (matchAndUpdateStage((byte) 4, (byte) 6) == false) goto L10;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 != null) goto L8;
        Log.e(this.mLogTag, "notifyStartGameSuccess: mLauncherCallback is null");
        return;
    L8:
        r0.onStartGameSuccess();
        return;
    }

    private /* synthetic */ void lambda$notifyStartRuntimeFailure$2(int r3, String r4) {
        if (matchAndUpdateStage((byte) 1, (byte) 3) == false) goto L9;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L7;
        r0.onStartRuntimeFailure(r3, r4);
    L7:
        onDestroy();
        return;
    }

    private /* synthetic */ void lambda$notifyStartRuntimeSuccess$1() {
        if (matchAndUpdateStage((byte) 1, (byte) 2) == false) goto L8;
        ICocos2dxLauncherCallback r0 = this.mLauncherCallback;
        if (r0 == null) goto L9;
        r0.onStartRuntimeSuccess();
        return;
    L9:
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void addGameResource(String r4) {
        Log.e(this.mLogTag, "addGameResource not implemented in lua engine, gameResPath=" + r4);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void evalString(String r4) {
        Log.e(this.mLogTag, "evalString not implemented in lua engine, codeStr=" + r4);
    }

    @Override // org.cocos2dx.lib.lua.LuaLauncherEvnContext
    public ViewGroup getGameLayoutView() {
        return this.mGameView;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public View getGameView() {
        return this.mGameView;
    }

    @Override // org.cocos2dx.lib.lua.LuaLauncherEvnContext
    public ILuaEditBoxHelperDelegate getLuaEditBoxDelegate() {
        LuaGameLayout r0 = this.mGameView;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getEditBox();
    }

    @Override // org.cocos2dx.lib.common.launcher.ILauncherEnvContext
    public ISurfaceProvider getSurfaceProvider() {
        return this.mSurfaceView;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public View getSurfaceView() {
        return this.mSurfaceView;
    }

    public abstract T initEngineBridge();

    public void initGameLayout(Activity r2, Map<String, Object> r3) {
        this.mGameView = new LuaGameLayout(r2);
        Object r4 = r3.get("horizontalScreen");
        if ((r4 instanceof Boolean) == false) goto L5;
        this.mGameView.getEditBox().setHorizontalScreen(((Boolean) r4).booleanValue());
    L5:
        Object r5 = r3.get("fitKeyboardHeight");
        if ((r5 instanceof Boolean) == false) goto L8;
        this.mGameView.getEditBox().setFitKeyBoardHeight(((Boolean) r5).booleanValue());
    L8:
        this.mGameView.getEditBox().setEnvContext(this);
    }

    public void initGameView(Activity r2, Map<String, Object> r3) {
        LuaSurfaceView r4 = new LuaSurfaceView(r2);
        this.mSurfaceView = r4;
        r4.addOnAttachStateChangeListener(this.mOnAttachStateChangeListener);
        this.mEngineBridge.onGameViewInit(this.mSurfaceView);
        this.mGameView.addView(this.mSurfaceView, -1, -1);
    }

    public boolean isEngineActive() {
        return matchStage(new byte[]{2, 4, 6});
    }

    @Override // org.cocos2dx.lib.lua.LuaLauncherEvnContext
    public boolean isLauncherCanWorkNormal() {
        return matchStage(new byte[]{6});
    }

    @Override // org.cocos2dx.lib.lua.LuaLauncherEvnContext
    public boolean isLauncherInInitOrDestroy() {
        return matchLauncherState(new byte[]{0, 7, 8});
    }

    @Override // org.cocos2dx.lib.lua.LuaLauncherEvnContext
    public boolean matchLauncherState(byte... r1) {
        return matchStage(r1);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyDownloadFileFailure(int r2) {
        Log.e(this.mLogTag, "notifyDownloadFileFailure is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyDownloadFileProgress(int r1, int r2, byte[] r3, int r4) {
        Log.e(this.mLogTag, "notifyDownloadFileProgress is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyDownloadFileSuccess(String r1, boolean r2, int r3) {
        Log.e(this.mLogTag, "notifyDownloadFileSuccess is supported for lua engine, please check your code!");
    }

    public void notifyExitFailure(final int r2) {
        YYRtExecutor.postToMain(new c(this, r2));
    }

    public void notifyExitSuccess() {
        YYRtExecutor.postToMain(new b(this));
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyHttpConnectionFailure(String r1, int r2) {
        Log.e(this.mLogTag, "notifyHttpConnectionFailure is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyHttpConnectionResponse(int r1, String r2, byte[] r3, int r4) {
        Log.e(this.mLogTag, "notifyHttpConnectionResponse is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyNotDownloadFileRequest(int r2) {
        Log.e(this.mLogTag, "notifyNotDownloadFileRequest is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyReceiveDataFromNetProxy(String r2, byte[] r3, byte[] r4) {
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L6;
        r0.notifyReceiveDataFromNetProxy(r2, r3, r4);
        return;
    }

    public void notifyStartGameFailure(final int r2, final String r3) {
        IGameStageCallbackInterceptor r0 = this.mGameStageCallbackInterceptor;
        if (r0 != null) goto L5;
    L7:
        YYRtExecutor.postToMain(new f(this, r2, r3));
        return;
    L5:
        if (r0.onStartGameFailure(r2, r3) == false) goto L7;
    }

    public void notifyStartGameSuccess() {
        IGameStageCallbackInterceptor r0 = this.mGameStageCallbackInterceptor;
        if (r0 != null) goto L5;
    L7:
        YYRtExecutor.postToMain(new a(this));
        return;
    L5:
        if (r0.onStartGameSuccess() == false) goto L7;
    }

    public void notifyStartRuntimeFailure(final int r2, final String r3) {
        IGameStageCallbackInterceptor r0 = this.mGameStageCallbackInterceptor;
        if (r0 != null) goto L5;
    L7:
        YYRtExecutor.postToMain(new d(this, r2, r3));
        return;
    L5:
        if (r0.onStartRuntimeFailure(r2, r3) == false) goto L7;
    }

    public void notifyStartRuntimeSuccess() {
        IGameStageCallbackInterceptor r0 = this.mGameStageCallbackInterceptor;
        if (r0 != null) goto L5;
    L7:
        YYRtExecutor.postToMain(new g(this));
        return;
    L5:
        if (r0.onStartRuntimeSuccess() == false) goto L7;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnBinaryMessage(byte[] r2, int r3) {
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnBinaryMessage(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnClose(String r2, int r3) {
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnClose(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnError(String r2, int r3) {
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnError(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnOpen(String r2, int r3) {
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnOpen(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void notifyWebSocketOnStringMessage(String r2, int r3) {
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnStringMessage(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onPause() {
        Log.d(this.mLogTag, "onPause");
        if (isEngineActive() == true) goto L6;
        Log.d(this.mLogTag, "onPause: engine is not active");
        return;
    L6:
        Activity r0 = this.mActivity.get();
        if (r0 == null) goto L9;
        Cocos2dxAudioFocusManager.unregisterAudioFocusListener(r0);
    L9:
        T r1 = this.mEngineBridge;
        if (r1 == null) goto L13;
        r1.onPause();
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onResume() {
        Log.d(this.mLogTag, "onResume");
        if (isEngineActive() == true) goto L6;
        Log.d(this.mLogTag, "onResume: engine is not active");
        return;
    L6:
        Activity r0 = this.mActivity.get();
        if (r0 == null) goto L9;
        Cocos2dxAudioFocusManager.registerAudioFocusListener(r0);
    L9:
        T r1 = this.mEngineBridge;
        if (r1 == null) goto L13;
        r1.onResume();
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void onWindowFocusChanged(boolean r4) {
        Log.d(this.mLogTag, "onWindowFocusChanged() mHasFocus=" + r4);
    }

    @Override // org.cocos2dx.lib.lua.LuaLauncherEvnContext
    public void postToEndQueue(Runnable r3) {
        T r0 = this.mEngineBridge;
        if ((r0 instanceof ILuaEngineBridge) == false) goto L6;
        ((ILuaEngineBridge) r0).postToEndQueue(r3);
        return;
    }

    @Override // org.cocos2dx.lib.lua.LuaLauncherEvnContext
    public void postToEventQueue(Runnable r3) {
        T r0 = this.mEngineBridge;
        if ((r0 instanceof ILuaEngineBridge) == false) goto L6;
        ((ILuaEngineBridge) r0).postToEventQueue(r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void runOnGLThread(Runnable r1) {
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void sendMessage(String r2, Map<String, Object> r3, int r4) {
        T r0 = this.mEngineBridge;
        if (r0 == null) goto L6;
        r0.sendMessage(r2, r3, r4);
        return;
    }
}
