package com.yy.webgame.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.HashMap;
import java.util.Map;
import org.cocos2dx.lib.Cocos2dxUtils;
import org.cocos2dx.lib.ICocos2dxLauncher;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.js.ar.Cocos2dxARLauncher;
import org.cocos2dx.lib.js.launcher.JsLauncher;
import org.cocos2dx.lib.js.launcher.SepJsLauncher;
import org.cocos2dx.lib.lua.launcher.LuaLauncher;
import org.cocos2dx.lib.lua.launcher.SepLuaLauncher;

/* JADX INFO: loaded from: classes10.dex */
public class GameLauncher implements ICocos2dxLauncherCallback {
    private static int sInstanceIDCounter = 0;
    private static boolean sIsAutoLoadRuntimeSo = true;
    private static boolean sIsRuntimeSoLoaded;
    private static ILogger sLogger;
    private static int sPreloadRuntimeCount;
    private static int sStartGameCount;
    private static String sVersion;
    private Map<String, IAddGameResourceCallback> mAddGameResourceCallbackMap;
    private ICocos2dxLauncher mCocos2dxLauncher;
    private IExitGameCallback mExitGameCallback;
    private IGameLauncherCallback mGameLauncherCallback;
    private int mInstanceID;
    private boolean mIsGameExited;
    private boolean mIsOnStartRuntimeSuccessInvoking;
    private boolean mIsRequestExit;
    private boolean mIsStartRuntimeInvoked;
    private IStartGameCallback mStartGameCallback;
    private IStartRuntimeCallback mStartRuntimeCallback;

    public interface IAddGameResourceCallback {
        void onAddGameResourceFailure(String r1, int r2, String r3);

        void onAddGameResourceSuccess(String r1);
    }

    public interface IExitGameCallback {
        void onExitGameFailure(int r1, String r2);

        void onExitGameSuccess();
    }

    public interface ILogger {
        void onLogMessage(int r1, String r2, String r3);

        void onLogMessage(int r1, String r2, String r3, Throwable r4);
    }

    public interface IStartGameCallback {
        void onGameReady();

        void onStartGameFailure(int r1, String r2);

        void onStartGameSuccess();
    }

    public interface IStartRuntimeCallback {
        void onStartRuntimeFailure(int r1, String r2);

        void onStartRuntimeSuccess();
    }

    static {
    }

    public GameLauncher() {
        this.mIsOnStartRuntimeSuccessInvoking = false;
        this.mIsStartRuntimeInvoked = false;
        this.mIsGameExited = false;
        this.mIsRequestExit = false;
        this.mAddGameResourceCallbackMap = null;
        int r0 = sInstanceIDCounter + 1;
        sInstanceIDCounter = r0;
        this.mInstanceID = r0;
    }

    public static /* synthetic */ void a(GameLauncher r0) {
        r0.lambda$exitGame$0();
    }

    public static /* synthetic */ IStartRuntimeCallback access$000(GameLauncher r0) {
        return r0.mStartRuntimeCallback;
    }

    public static /* synthetic */ IStartRuntimeCallback access$002(GameLauncher r0, IStartRuntimeCallback r1) {
        r0.mStartRuntimeCallback = r1;
        return r1;
    }

    public static /* synthetic */ Map access$100(GameLauncher r0) {
        return r0.mAddGameResourceCallbackMap;
    }

    public static void destroyJavaScriptVM() {
        nativeDestroyJavaScriptVM();
    }

    public static void destroyScriptVM() {
        destroyJavaScriptVM();
    }

    public static String[] getFileListInPKG(String r4) {
        long r0 = nativeOpenPKG(r4);
        if (r0 != 0) goto L6;
        return null;
    L6:
        String[] r5 = nativeGetFileListInPKG(r0);
        nativeClosePKG(r0);
        return r5;
    }

    public static ILogger getLogger() {
        return sLogger;
    }

    private boolean hasSoftInputResize() {
        Context r1 = getGameView().getContext();     // Catch: Exception -> L14
        if ((r1 instanceof Activity) == false) goto L19;
        Window r2 = ((Activity) r1).getWindow();     // Catch: Exception -> L14
        if (r2 == null) goto L20;
        WindowManager.LayoutParams r3 = r2.getAttributes();     // Catch: Exception -> L14
        if (r3 == null) goto L21;
        if ((r3.softInputMode & 16) != 0) goto L23;
        return false;
    L23:
        return true;
    L21:
        return true;
    L20:
        return true;
    L19:
        return true;
    L14:
        e = move-exception;
        Log.e("GameLauncher", "hasSoftInputResize", e);
        return true;
    }

    public static void initJavaScriptVM(AssetManager r0) {
        nativeInitJavaScriptVM(r0);
    }

    public static void initScriptVM(AssetManager r0) {
        initJavaScriptVM(r0);
    }

    private /* synthetic */ void lambda$exitGame$0() {
        this.mGameLauncherCallback = null;
        this.mStartGameCallback = null;
        this.mCocos2dxLauncher = null;
    }

    private static boolean loadRuntimeSo() {
        if (sIsRuntimeSoLoaded == false) goto L6;
        Log.i("GameLauncher", "Runtime so was loaded, no need to load again!");
        return true;
    L6:
        Cocos2dxUtils.pauseStrictMode();
        long r3 = System.nanoTime();
        com.yy.hiyo.aab.aop.a.d("yyruntime");     // Catch: Throwable -> L10 Exception -> L12
        Cocos2dxUtils.resumeStrictMode();
        Log.i("GameLauncher", "System.loadLibrary wastes: " + ((System.nanoTime() - r3) / 1000000) + " ms");
        sIsRuntimeSoLoaded = true;
        return true;
    L10:
        th = move-exception;
        Cocos2dxUtils.resumeStrictMode();
        throw th;
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L10
        Cocos2dxUtils.resumeStrictMode();
        return false;
    }

    public static native void nativeClosePKG(long r0);

    private static native void nativeDestroyJavaScriptVM();

    public static native String[] nativeGetFileListInPKG(long r0);

    private static native void nativeInitJavaScriptVM(AssetManager r0);

    public static native boolean nativeIsFileExistInPKG(long r0, String r2);

    public static native long nativeOpenPKG(String r0);

    public static native byte[] nativeReadFileBinaryInPKG(long r0, String r2);

    public static native String nativeReadFileTextInPKG(long r0, String r2);

    public static byte[] readFileBinaryInPKG(String r4, String r5) {
        long r0 = nativeOpenPKG(r4);
        if (r0 != 0) goto L6;
        return null;
    L6:
        byte[] r6 = nativeReadFileBinaryInPKG(r0, r5);
        nativeClosePKG(r0);
        return r6;
    }

    public static String readFileTextInPKG(String r4, String r5) {
        long r0 = nativeOpenPKG(r4);
        if (r0 != 0) goto L6;
        return null;
    L6:
        String r6 = nativeReadFileTextInPKG(r0, r5);
        nativeClosePKG(r0);
        return r6;
    }

    public static void setAutoLoadRuntimeSo(boolean r0) {
        sIsAutoLoadRuntimeSo = r0;
    }

    public static void setLogger(ILogger r0) {
        sLogger = r0;
    }

    public void _closePKG(long r4) {
        if (r4 != 0) goto L6;
        Log.e("GameLauncher", "_closePKG, pkg is not opened");
        return;
    L6:
        nativeClosePKG(r4);
    }

    public long _openPKG(String r3) {
        return nativeOpenPKG(r3);
    }

    public void addGameResource(final String r3, final IAddGameResourceCallback r4) {
        GameLauncherUtils.assertIfNotMainThread();
        Log.i("GameLauncher", "addGameResource: instanceID: " + this.mInstanceID + ", gameResPath : " + r3);
        if (this.mIsGameExited == false) goto L7;
        Log.e("GameLauncher", "addGameResource, GameLauncher was exited, instanceID: " + this.mInstanceID + ", gameResPath: " + r3);
        return;
    L7:
        if (this.mCocos2dxLauncher == null) goto L14;
        if (r4 != null) goto L10;
    L13:
        this.mCocos2dxLauncher.addGameResource(r3);
        return;
    L10:
        if (this.mAddGameResourceCallbackMap != null) goto L12;
        this.mAddGameResourceCallbackMap = new HashMap();
    L12:
        this.mAddGameResourceCallbackMap.put(r3, r4);
        goto L13
    L14:
        YYRtExecutor.postToMain(new AnonymousClass7(this, r4, r3));
    }

    public void evalString(String r4) {
        if (this.mIsGameExited == false) goto L5;
    L14:
        Log.e("GameLauncher", "evalString, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L14;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 != null) goto L10;
        return;
    L10:
        if (this.mIsOnStartRuntimeSuccessInvoking == false) goto L12;
        r0.evalString(r4);
        return;
    L12:
        Log.e("GameLauncher", "Don't evalString outside onRuntimeReady callback!");
    }

    public void exitGame(IExitGameCallback r10) {
        GameLauncherUtils.assertIfNotMainThread();
        Log.i("GameLauncher", "exitGame, instanceID: " + this.mInstanceID);
        if (this.mIsRequestExit == false) goto L6;
        Log.w("GameLauncher", "exitGame was invoked, no need to call it again!");
        return;
    L6:
        this.mIsRequestExit = true;
        if (this.mIsGameExited == false) goto L10;
        Log.e("GameLauncher", "exitGame, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L10:
        Runtime r0 = Runtime.getRuntime();
        long r2 = (r0.totalMemory() - r0.freeMemory()) / 1048576;
        long r6 = r0.maxMemory() / 1048576;
        Log.i("GameLauncher", "[memory] exitGame: Used heap: " + r2 + "MB, max heap size: " + r6 + "MB, available heap size: " + (r6 - r2) + "MB");
        this.mExitGameCallback = r10;
        ICocos2dxLauncher r11 = this.mCocos2dxLauncher;
        if (r11 == null) goto L13;
        r11.requestExit(new a(this));
        return;
    L13:
        Log.e("GameLauncher", "exitGame: mCocos2dxLauncher is null, instanceID: " + this.mInstanceID);
        this.mStartGameCallback = null;
        IExitGameCallback r1 = this.mExitGameCallback;
        if (r1 == null) goto L16;
        r1.onExitGameFailure(5, "Cocos2dxLauncher is null");
        this.mExitGameCallback = null;
    L16:
        this.mGameLauncherCallback = null;
    }

    public IGameLauncherCallback getGameLauncherCallback() {
        return this.mGameLauncherCallback;
    }

    public View getGameView() {
        GameLauncherUtils.assertIfNotMainThread();
        if (this.mIsGameExited == false) goto L5;
    L14:
        String r0 = "getGameView, GameLauncher was exited, instanceID: " + this.mInstanceID;
    L12:
        Log.e("GameLauncher", r0);
        return null;
    L5:
        if (this.mIsRequestExit == true) goto L14;
        ICocos2dxLauncher r1 = this.mCocos2dxLauncher;
        if (r1 != null) goto L10;
        r0 = "getGameView return null!";
        goto L12
    L10:
        return r1.getGameView();
    }

    public int getInstanceID() {
        return this.mInstanceID;
    }

    public View getSurfaceView() {
        GameLauncherUtils.assertIfNotMainThread();
        if (this.mIsGameExited == false) goto L5;
    L14:
        String r0 = "getSurfaceView, GameLauncher was exited, instanceID: " + this.mInstanceID;
    L12:
        Log.e("GameLauncher", r0);
        return null;
    L5:
        if (this.mIsRequestExit == true) goto L14;
        ICocos2dxLauncher r1 = this.mCocos2dxLauncher;
        if (r1 != null) goto L10;
        r0 = "getSurfaceView return null!";
        goto L12
    L10:
        return r1.getSurfaceView();
    }

    public boolean isFileExistInPKG(long r1, String r3) {
        return nativeIsFileExistInPKG(r1, r3);
    }

    public void notifyDownloadFileFailure(int r2) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyDownloadFileFailure, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyDownloadFileFailure(r2);
        return;
    }

    public void notifyDownloadFileProgress(int r2, int r3, byte[] r4, int r5) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyDownloadFileProgress, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyDownloadFileProgress(r2, r3, r4, r5);
        return;
    }

    public void notifyDownloadFileSuccess(String r2, boolean r3, int r4) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyDownloadFileSuccess, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyDownloadFileSuccess(r2, r3, r4);
        return;
    }

    public void notifyHttpConnectionFailure(String r2, int r3) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyHttpConnectionFailure, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyHttpConnectionFailure(r2, r3);
        return;
    }

    public void notifyHttpConnectionResponse(int r2, String r3, byte[] r4, int r5) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyHttpConnectionResponse, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyHttpConnectionResponse(r2, r3, r4, r5);
        return;
    }

    public void notifyNotDownloadFileRequest(int r2) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyNotDownloadFileRequest, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyNotDownloadFileRequest(r2);
        return;
    }

    public void notifyReceiveDataFromNetProxy(String r2, byte[] r3, byte[] r4) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyReceiveDataFromNetProxy, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyReceiveDataFromNetProxy(r2, r3, r4);
        return;
    }

    public void notifyWebSocketOnBinaryMessage(byte[] r2, int r3) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyWebSocketOnBinaryMessage, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyWebSocketOnBinaryMessage(r2, r3);
        return;
    }

    public void notifyWebSocketOnClose(String r2, int r3) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyWebSocketOnClose, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyWebSocketOnClose(r2, r3);
        return;
    }

    public void notifyWebSocketOnError(String r2, int r3) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyWebSocketOnError, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyWebSocketOnError(r2, r3);
        return;
    }

    public void notifyWebSocketOnOpen(String r2, int r3) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyWebSocketOnOpen, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyWebSocketOnOpen(r2, r3);
        return;
    }

    public void notifyWebSocketOnStringMessage(String r2, int r3) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "notifyWebSocketOnStringMessage, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.notifyWebSocketOnStringMessage(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onAddGameResourceFailure(final String r2, final String r3) {
        YYRtExecutor.postToMain(new AnonymousClass3(this, r2, r3));
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onAddGameResourceSuccess(final String r2) {
        YYRtExecutor.postToMain(new AnonymousClass2(this, r2));
    }

    public void onDestroy() {
        GameLauncherUtils.assertIfNotMainThread();
        Log.i("GameLauncher", "onDestroy, instanceID: " + this.mInstanceID);
        if (this.mIsGameExited == false) goto L5;
    L12:
        Log.e("GameLauncher", "onDestroy, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L12;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L10;
        r0.onDestroy();
        this.mCocos2dxLauncher = null;
    L10:
        this.mStartGameCallback = null;
        this.mExitGameCallback = null;
        this.mGameLauncherCallback = null;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onExitGameError(int r2) {
        this.mIsGameExited = true;
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L5;
        r0.onExitGameError(r2);
        this.mGameLauncherCallback = null;
        return;
    L5:
        Log.e("GameLauncher", "onExitGameError: mGameLauncherCallback is null, instanceID: " + this.mInstanceID);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onExitGameFailure(int r2, String r3) {
        this.mIsGameExited = true;
        IExitGameCallback r0 = this.mExitGameCallback;
        if (r0 == null) goto L5;
        r0.onExitGameFailure(r2, r3);
        this.mExitGameCallback = null;
        return;
    L5:
        Log.e("GameLauncher", "onExitGameFailure: mExitGameCallback is null, instanceID: " + this.mInstanceID);
        onExitGameError(2);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onExitGameSuccess() {
        this.mIsGameExited = true;
        IExitGameCallback r0 = this.mExitGameCallback;
        if (r0 == null) goto L7;
        r0.onExitGameSuccess();
        Log.i("GameLauncher", "Set mExitGameCallback to null, instanceID: " + this.mInstanceID);
        this.mExitGameCallback = null;
        if (this.mStartGameCallback == null) goto L9;
        Log.e("GameLauncher", "mStartGameCallback isn't null, instanceID: " + this.mInstanceID);
        return;
    L9:
        return;
    L7:
        Log.e("GameLauncher", "onExitGameSuccess: mExitGameCallback is null, instanceID: " + this.mInstanceID);
        onExitGameError(2);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onGameReady() {
        IStartGameCallback r0 = this.mStartGameCallback;
        if (r0 == null) goto L5;
        r0.onGameReady();
        return;
    L5:
        Log.e("GameLauncher", "onGameReady: mStartGameCallback is null, instanceID: " + this.mInstanceID);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onHttpConnectionAbort(int r2) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onHttpConnectionAbort(r2);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onHttpConnectionSend(int r11, String r12, byte[] r13, String r14, int r15, int r16, int r17, int r18) {
        IGameLauncherCallback r1 = this.mGameLauncherCallback;
        if (r1 == null) goto L6;
        r1.onHttpConnectionSend(r11, r12, r13, r14, r15, r16, r17, r18);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onNotifyNetProxySendData(String r2, byte[] r3, byte[] r4) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onNotifyNetProxySendData(r2, r3, r4);
        return;
    }

    public void onPause() {
        GameLauncherUtils.assertIfNotMainThread();
        Log.i("GameLauncher", "onPause, instanceID: " + this.mInstanceID);
        if (this.mIsGameExited == false) goto L6;
        Log.e("GameLauncher", "onPause, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L6:
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L10;
        r0.onPause();
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public boolean onPreHandleTouchEvent(MotionEvent r2) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.onPreHandleTouchEvent(r2);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onReceiveMessage(String r2, Map<String, Object> r3, int r4) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onReceiveMessage(r2, r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public Object onReceiveMessageSync(String r2, Map<String, Object> r3, int r4) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.onReceiveMessageSync(r2, r3, r4);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onReportException(int r9, String r10, String r11, String r12, String r13) {
        Log.i("GameLauncher", "[" + this.mInstanceID + "] onReportException: type=" + r9 + ", location: " + r10 + ", message: " + r11 + ", content: " + r12 + ", extJson: " + r13);
        IGameLauncherCallback r2 = this.mGameLauncherCallback;
        if (r2 == null) goto L6;
        r2.onReportException(r9, r10, r11, r12, r13);
        return;
    }

    public void onResume() {
        GameLauncherUtils.assertIfNotMainThread();
        Log.i("GameLauncher", "onResume, instanceID: " + this.mInstanceID);
        if (this.mIsGameExited == false) goto L6;
        Log.e("GameLauncher", "onResume, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L6:
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L10;
        r0.onResume();
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onSetCrashExtensionField(String r2) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onSetCrashExtensionField(r2);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStartGameFailure(int r2, String r3) {
        IStartGameCallback r0 = this.mStartGameCallback;
        if (r0 == null) goto L5;
        r0.onStartGameFailure(r2, r3);
        this.mStartGameCallback = null;
        return;
    L5:
        Log.e("GameLauncher", "onStartGameFailure: mStartGameCallback is null, instanceID: " + this.mInstanceID);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStartGameSuccess() {
        IStartGameCallback r0 = this.mStartGameCallback;
        if (r0 == null) goto L5;
        r0.onStartGameSuccess();
        this.mStartGameCallback = null;
    L7:
        if (hasSoftInputResize() == true) goto L10;
        HashMap r1 = new HashMap(2);
        r1.put("context", "");
        r1.put("seqId", Integer.MAX_VALUE);
        sendMessage("appKeyBoardAdjustPan", r1, 0);
        return;
    L10:
        return;
    L5:
        Log.e("GameLauncher", "onStartGameSuccess: mStartGameCallback is null, instanceID: " + this.mInstanceID);
        goto L7
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStartRuntimeFailure(final int r2, final String r3) {
        if (this.mStartRuntimeCallback == null) goto L5;
        YYRtExecutor.postToMain(new AnonymousClass1(this, r2, r3));
        return;
    L5:
        Log.e("GameLauncher", "onStartRuntimeFailure: mStartRuntimeCallback is null, instanceID: " + this.mInstanceID);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStartRuntimeSuccess() {
        IStartRuntimeCallback r0 = this.mStartRuntimeCallback;
        if (r0 == null) goto L5;
        this.mIsOnStartRuntimeSuccessInvoking = true;
        r0.onStartRuntimeSuccess();
        this.mIsOnStartRuntimeSuccessInvoking = false;
        return;
    L5:
        Log.e("GameLauncher", "onStartRuntimeSuccess: mStartRuntimeCallback is null, instanceID: " + this.mInstanceID);
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onStatisticEvent(String r2, String r3) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onStatisticEvent(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onTryDownloadFile(String r2, int r3) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onTryDownloadFile(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onWebSocketRequestClose(int r2) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onWebSocketRequestClose(r2);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onWebSocketRequestOpen(String r2, String r3, int r4) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onWebSocketRequestOpen(r2, r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onWebSocketRequestSendBinary(byte[] r2, int r3) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onWebSocketRequestSendBinary(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncherCallback
    public void onWebSocketRequestSendString(String r2, int r3) {
        IGameLauncherCallback r0 = this.mGameLauncherCallback;
        if (r0 == null) goto L6;
        r0.onWebSocketRequestSendString(r2, r3);
        return;
    }

    public void onWindowFocusChanged(boolean r3) {
        GameLauncherUtils.assertIfNotMainThread();
        Log.i("GameLauncher", "onWindowFocusChanged, hasFocus: " + r3 + ", instanceID: " + this.mInstanceID);
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "onWindowFocusChanged, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.onWindowFocusChanged(r3);
        return;
    }

    public void sendMessage(String r2, Map<String, Object> r3, int r4) {
        if (this.mIsGameExited == false) goto L5;
    L11:
        Log.e("GameLauncher", "sendMessage, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L11;
        ICocos2dxLauncher r0 = this.mCocos2dxLauncher;
        if (r0 == null) goto L13;
        r0.sendMessage(r2, r3, r4);
        return;
    }

    public void setGameLauncherCallback(IGameLauncherCallback r1) {
        GameLauncherUtils.assertIfNotMainThread();
        this.mGameLauncherCallback = r1;
    }

    public void startGame(Activity r7, Map<String, Object> r8, IStartGameCallback r9) {
        GameLauncherUtils.assertIfNotMainThread();
        sStartGameCount++;
        if (this.mIsStartRuntimeInvoked == true) goto L7;
        Log.e("GameLauncher", "startGame fail, It needs to invoke startRuntime first!");
        return;
    L7:
        if (this.mIsGameExited == false) goto L9;
    L17:
        Log.e("GameLauncher", "startGame, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L9:
        if (this.mIsRequestExit == true) goto L17;
        if (this.mCocos2dxLauncher != null) goto L15;
        Log.e("GameLauncher", "startRuntime has invoked, but mCocos2dxLauncher is null, instanceID: " + this.mInstanceID);
        return;
    L15:
        Log.i("GameLauncher", "StartGame: start game count: " + sStartGameCount + ", instanceID: " + this.mInstanceID);
        this.mStartGameCallback = r9;
        this.mCocos2dxLauncher.startGame(r7, r8);
        Runtime r10 = Runtime.getRuntime();
        long r11 = (r10.totalMemory() - r10.freeMemory()) / 1048576;
        long r4 = r10.maxMemory() / 1048576;
        Log.i("GameLauncher", "[memory] startGame: Used heap: " + r11 + "MB, max heap size: " + r4 + "MB, available heap size: " + (r4 - r11) + "MB");
    }

    public void startRuntime(Activity r5, Map<String, Object> r6, IStartRuntimeCallback r7) {
        GameLauncherUtils.assertIfNotMainThread();
        sPreloadRuntimeCount++;
        if (this.mIsGameExited == false) goto L5;
    L41:
        Log.e("GameLauncher", "startRuntime, GameLauncher was exited, instanceID: " + this.mInstanceID);
        return;
    L5:
        if (this.mIsRequestExit == true) goto L41;
        if (this.mCocos2dxLauncher == null) goto L11;
        Log.e("GameLauncher", "GameLauncher was initialized, but destroy method isn't called, instanceID: " + this.mInstanceID);
        return;
    L11:
        Log.i("GameLauncher", "startRuntime instanceID: " + this.mInstanceID);
        this.mIsStartRuntimeInvoked = true;
        this.mStartRuntimeCallback = r7;
        if (r5 != null) goto L15;
        YYRtExecutor.postToMain(new AnonymousClass4(this));
        return;
    L15:
        Boolean r8 = (Boolean) r6.get("sepProcess");
        String r0 = (String) r6.get("engineType");
        if ("luaEngine".equals(r0) == false) goto L23;
        if (r8.booleanValue() == false) goto L20;
        ICocos2dxLauncher r9 = new SepLuaLauncher();
    L21:
        this.mCocos2dxLauncher = r9;
        this.mCocos2dxLauncher.setCocos2dxLauncherCallback(this);
        if (sIsAutoLoadRuntimeSo == true) goto L34;
    L37:
        this.mCocos2dxLauncher.init(this.mInstanceID, r5, r6);
        Runtime r10 = Runtime.getRuntime();
        long r11 = (r10.totalMemory() - r10.freeMemory()) / 1048576;
        long r12 = r10.maxMemory() / 1048576;
        return;
    L34:
        if (loadRuntimeSo() == true) goto L37;
        YYRtExecutor.postToMain(new AnonymousClass6(this));
        return;
    L20:
        r9 = new LuaLauncher();
        goto L21
    L23:
        if ("jsEngine".equals(r0) == false) goto L29;
        if (r8.booleanValue() == false) goto L27;
        r9 = new SepJsLauncher();
        goto L21
    L27:
        r9 = new JsLauncher();
        goto L21
    L29:
        if ("js_ar".equals(r0) == false) goto L39;
        r9 = new Cocos2dxARLauncher();
        goto L21
    L39:
        YYRtExecutor.postToMain(new AnonymousClass5(this));
    }
}
