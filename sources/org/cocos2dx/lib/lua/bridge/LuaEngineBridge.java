package org.cocos2dx.lib.lua.bridge;

import android.app.Activity;
import android.view.Surface;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.JniHelper;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.common.gl.ComponentSizeChooser;
import org.cocos2dx.lib.common.gl.IEglConfigChooser;
import org.cocos2dx.lib.common.gl.IEglProvider;
import org.cocos2dx.lib.common.gl.ILuaRender;
import org.cocos2dx.lib.common.gl.RenderCallback;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;
import org.cocos2dx.lib.common.widget.ITouchEventListener;
import org.cocos2dx.lib.lua.AndroidHelper;
import org.cocos2dx.lib.lua.AudioHelper;
import org.cocos2dx.lib.lua.Cocos2dxAudioFocusManager;
import org.cocos2dx.lib.lua.Cocos2dxEditBoxHelper;
import org.cocos2dx.lib.lua.Cocos2dxHelper;
import org.cocos2dx.lib.lua.LuaLauncherEvnContext;
import org.cocos2dx.lib.lua.NativeBridge;
import org.cocos2dx.lib.lua.common.DefaultEglProvider;
import org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate;
import org.cocos2dx.lib.lua.common.LuaGLThread;
import org.cocos2dx.lib.lua.data.GameConfigs;
import org.cocos2dx.lib.lua.gl.Cocos2dxLuaEGLConfigChooser;
import org.cocos2dx.lib.lua.gl.ILuaGlThread;
import org.cocos2dx.lib.lua.gl.LuaCocos2dxRender;

/* JADX INFO: loaded from: classes12.dex */
public class LuaEngineBridge implements ILuaEngineBridge {
    private ILuaRender mCocosRender;
    private final GameConfigs mGameConfigs;
    private ILuaGlThread mGlThread;
    private final LuaLauncherEvnContext mLuaEnvContext;

    /* JADX INFO: renamed from: org.cocos2dx.lib.lua.bridge.LuaEngineBridge$2, reason: invalid class name */
    public class AnonymousClass2 implements ITouchEventListener {
        public final /* synthetic */ LuaEngineBridge this$0;

        public AnonymousClass2(LuaEngineBridge r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void a(AnonymousClass2 r0, int r1, float r2, float r3) {
            r0.lambda$handleActionUp$2(r1, r2, r3);
        }

        public static /* synthetic */ void b(AnonymousClass2 r0, int r1) {
            r0.lambda$handleKeyUp$5(r1);
        }

        public static /* synthetic */ void c(AnonymousClass2 r0, int[] r1, float[] r2, float[] r3) {
            r0.lambda$handleActionCancel$3(r1, r2, r3);
        }

        public static /* synthetic */ void d(AnonymousClass2 r0, int[] r1, float[] r2, float[] r3) {
            r0.lambda$handleActionMove$1(r1, r2, r3);
        }

        public static /* synthetic */ void e(AnonymousClass2 r0, int r1, float r2, float r3) {
            r0.lambda$handleActionDown$0(r1, r2, r3);
        }

        public static /* synthetic */ void f(AnonymousClass2 r0, int r1) {
            r0.lambda$handleKeyDown$4(r1);
        }

        private /* synthetic */ void lambda$handleActionCancel$3(int[] r2, float[] r3, float[] r4) {
            LuaEngineBridge.access$100(this.this$0).handleActionCancel(r2, r3, r4);
        }

        private /* synthetic */ void lambda$handleActionDown$0(int r2, float r3, float r4) {
            LuaEngineBridge.access$100(this.this$0).handleActionDown(r2, r3, r4);
        }

        private /* synthetic */ void lambda$handleActionMove$1(int[] r2, float[] r3, float[] r4) {
            LuaEngineBridge.access$100(this.this$0).handleActionMove(r2, r3, r4);
        }

        private /* synthetic */ void lambda$handleActionUp$2(int r2, float r3, float r4) {
            LuaEngineBridge.access$100(this.this$0).handleActionUp(r2, r3, r4);
        }

        private /* synthetic */ void lambda$handleKeyDown$4(int r2) {
            LuaEngineBridge.access$100(this.this$0).handleKeyDown(r2);
        }

        private /* synthetic */ void lambda$handleKeyUp$5(int r2) {
            LuaEngineBridge.access$100(this.this$0).handleKeyUp(r2);
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleActionCancel(final int[] r3, final float[] r4, final float[] r5) {
            this.this$0.postToEventQueue(new q(this, r3, r4, r5));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleActionDown(final int r3, final float r4, final float r5) {
            this.this$0.postToEventQueue(new r(this, r3, r4, r5));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleActionMove(final int[] r3, final float[] r4, final float[] r5) {
            this.this$0.postToEventQueue(new n(this, r3, r4, r5));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleActionUp(final int r3, final float r4, final float r5) {
            this.this$0.postToEventQueue(new p(this, r3, r4, r5));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleKeyDown(final int r3) {
            this.this$0.postToEventQueue(new o(this, r3));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleKeyUp(final int r3) {
            this.this$0.postToEventQueue(new m(this, r3));
        }
    }

    public LuaEngineBridge(LuaLauncherEvnContext r2) {
        this.mGameConfigs = new GameConfigs();
        this.mLuaEnvContext = r2;
    }

    public static /* synthetic */ void a(byte[] r0, int r1) {
        lambda$notifyWebSocketOnBinaryMessage$9(r0, r1);
    }

    public static /* synthetic */ ILuaGlThread access$000(LuaEngineBridge r0) {
        return r0.mGlThread;
    }

    public static /* synthetic */ ILuaRender access$100(LuaEngineBridge r0) {
        return r0.mCocosRender;
    }

    public static /* synthetic */ void b(String r0, int r1) {
        lambda$notifyWebSocketOnOpen$7(r0, r1);
    }

    public static /* synthetic */ void c() {
        lambda$onResume$0();
    }

    public static /* synthetic */ void d(String r0, int r1) {
        lambda$notifyWebSocketOnStringMessage$8(r0, r1);
    }

    public static /* synthetic */ void e(LuaEngineBridge r0, Runnable r1) {
        r0.lambda$onDestroy$4(r1);
    }

    public static /* synthetic */ void f(LuaEngineBridge r0) {
        r0.lambda$onResume$1();
    }

    public static /* synthetic */ void g(LuaEngineBridge r0) {
        r0.lambda$onPause$5();
    }

    public static /* synthetic */ void h(String r0, int r1) {
        lambda$notifyWebSocketOnError$10(r0, r1);
    }

    public static /* synthetic */ void i(LuaEngineBridge r0, Runnable r1) {
        r0.lambda$onDestroy$3(r1);
    }

    private IEglProvider initEglProvider() {
        DefaultEglProvider r0 = new DefaultEglProvider();
        int[] r1 = JniHelper.getGLContextAttrs();
        if (r1 != null) goto L6;
        r1 = new int[]{8, 8, 8, 8, 24, 8, 0};
    L6:
        if (AndroidHelper.isAndroidEmulator() == false) goto L8;
        IEglConfigChooser r2 = new ComponentSizeChooser(8, 8, 8, 8, 16, 0);
    L9:
        r0.setEglConfigChooser(r2);
        return r0;
    L8:
        r2 = new Cocos2dxLuaEGLConfigChooser(r1);
        goto L9
    }

    private ILuaGlThread initGlThread(WeakReference<ISurfaceProvider> r2, IEglProvider r3) {
        return new LuaGLThread(r3, r2);
    }

    private ILuaRender initRenderer() {
        LuaCocos2dxRender r0 = new LuaCocos2dxRender();
        r0.setLuaLauncherEnvContext(this.mLuaEnvContext);
        return r0;
    }

    private ITouchEventListener initTouchEventHandler() {
        return new AnonymousClass2(this);
    }

    public static /* synthetic */ void j(LuaEngineBridge r0, String r1, String r2, byte[] r3) {
        r0.lambda$notifyReceiveDataFromNetProxy$6(r1, r2, r3);
    }

    public static /* synthetic */ void k(String r0, int r1) {
        lambda$notifyWebSocketOnClose$11(r0, r1);
    }

    public static /* synthetic */ void l(LuaEngineBridge r0, Runnable r1) {
        r0.lambda$null$2(r1);
    }

    private /* synthetic */ void lambda$notifyReceiveDataFromNetProxy$6(String r3, String r4, byte[] r5) {
        LuaLauncherEvnContext r0 = this.mLuaEnvContext;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isLauncherCanWorkNormal() == false) goto L9;
        NativeBridge.nativeAppToGame("appReceiveData", new String[]{r3, r4}, r5);
        return;
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnBinaryMessage$9(byte[] r0, int r1) {
        Cocos2dxHelper.nativeNotifyWebSocketOnBinaryMessage(r0, r1);
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnClose$11(String r0, int r1) {
        Cocos2dxHelper.nativeNotifyWebSocketOnClose(r0, r1);
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnError$10(String r0, int r1) {
        Cocos2dxHelper.nativeNotifyWebSocketOnError(r0, r1);
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnOpen$7(String r0, int r1) {
        Cocos2dxHelper.nativeNotifyWebSocketOnOpen(r0, r1);
    }

    private static /* synthetic */ void lambda$notifyWebSocketOnStringMessage$8(String r0, int r1) {
        Cocos2dxHelper.nativeNotifyWebSocketOnStringMessage(r0, r1);
    }

    private /* synthetic */ void lambda$null$2(Runnable r3) {
        Log.i("LuaGameEngineBridge", "clearAfterNative runnable start");
        Activity r1 = this.mLuaEnvContext.getActivity();
        if (r1 == null) goto L5;
        Cocos2dxAudioFocusManager.unregisterAudioFocusListener(r1);
    L5:
        Cocos2dxEditBoxHelper.clear();
        Cocos2dxHelper.clear();
        ILuaGlThread r2 = this.mGlThread;
        if (r2 == null) goto L8;
        r2.requestExitAndWait();
    L8:
        if (r3 == null) goto L10;
        r3.run();
    L10:
        Log.i("LuaGameEngineBridge", "clearAfterNative runnable end");
    }

    private /* synthetic */ void lambda$onDestroy$3(final Runnable r2) {
        YYRtExecutor.postToMain(new f(this, r2));
    }

    private /* synthetic */ void lambda$onDestroy$4(Runnable r3) {
        Log.i("LuaGameEngineBridge", "cleanEngine native clear start");
        ILuaRender r1 = this.mCocosRender;
        if (r1 == null) goto L5;
        r1.onDestroy();
        this.mCocosRender = null;
    L5:
        Log.i("LuaGameEngineBridge", "cleanEngine native clear end");
        r3.run();
    }

    private /* synthetic */ void lambda$onPause$5() {
        ILuaRender r0 = this.mCocosRender;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    private static /* synthetic */ void lambda$onResume$0() {
        boolean r0 = AudioHelper.willPlayBackgroundMusic();
        Log.d("LuaGameEngineBridge", "onResume: willPlayBackgroundMusic flag =" + r0);
        Cocos2dxAudioFocusManager.nativeOnAudioFocusChange(!r0 ? 1 : 0);
    }

    private /* synthetic */ void lambda$onResume$1() {
        ILuaRender r0 = this.mCocosRender;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    private void runOnGlThread(Runnable r1) {
        postToEndQueue(r1);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void addGameResource(String r3) {
        Log.e("LuaGameEngineBridge", "addGameResource not implemented in lua engine, gameResPath=" + r3);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void evalString(String r3) {
        Log.e("LuaGameEngineBridge", "evalString not implemented in lua engine, codeStr=" + r3);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyDownloadFileFailure(int r2) {
        Log.e("LuaGameEngineBridge", "notifyDownloadFileFailure is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyDownloadFileProgress(int r1, int r2, byte[] r3, int r4) {
        Log.e("LuaGameEngineBridge", "notifyDownloadFileProgress is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyDownloadFileSuccess(String r1, boolean r2, int r3) {
        Log.e("LuaGameEngineBridge", "notifyDownloadFileSuccess is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyHttpConnectionFailure(String r1, int r2) {
        Log.e("LuaGameEngineBridge", "notifyHttpConnectionFailure is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyHttpConnectionResponse(int r1, String r2, byte[] r3, int r4) {
        Log.e("LuaGameEngineBridge", "notifyHttpConnectionResponse is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyNotDownloadFileRequest(int r2) {
        Log.e("LuaGameEngineBridge", "notifyNotDownloadFileRequest is supported for lua engine, please check your code!");
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyReceiveDataFromNetProxy(final String r3, byte[] r4, final byte[] r5) {
        final String r0 = new String(r4, "UTF-8");     // Catch: UnsupportedEncodingException -> L4
    L6:
        if (r0 != null) goto L9;
        Log.d("LuaGameEngineBridge", "proxyReceive skip, header is null");
        return;
    L9:
        runOnGlThread(new i(this, r3, r0, r5));
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        r0 = null;
        goto L6
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnBinaryMessage(final byte[] r2, final int r3) {
        runOnGlThread(new l(r2, r3));
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnClose(final String r2, final int r3) {
        runOnGlThread(new h(r2, r3));
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnError(final String r2, final int r3) {
        runOnGlThread(new d(r2, r3));
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnOpen(final String r2, final int r3) {
        runOnGlThread(new g(r2, r3));
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnStringMessage(final String r2, final int r3) {
        runOnGlThread(new a(r2, r3));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onDestroy(final Runnable r3) {
        final Runnable r0 = new b(this, r3);
        ILuaGlThread r4 = this.mGlThread;
        if (r4 == null) goto L5;
        r4.setSwapEnable(false);
        Runnable r5 = new c(this, r0);
        this.mGlThread.setGLThreadExitCallback(r5);
        this.mGlThread.onDestroy();
        return;
    L5:
        Log.i("LuaGameEngineBridge", "cleanEngine native but gl thread == null");
        r0.run();
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onGameViewInit(ISurfaceProvider r3) {
        IEglProvider r0 = initEglProvider();
        this.mGlThread = initGlThread(new WeakReference(r3), r0);
        ILuaRender r1 = initRenderer();
        this.mCocosRender = r1;
        this.mGlThread.setRender(r1);
        this.mGlThread.setIsWaitInWordThread(this.mGameConfigs.isWaitInWorkThread());
        r3.setTouchEventListener(initTouchEventHandler());
        r3.setSurfaceStatusListener(new AnonymousClass1(this));
        ILuaEditBoxHelperDelegate r4 = this.mLuaEnvContext.getLuaEditBoxDelegate();
        if (r4 == null) goto L6;
        Cocos2dxEditBoxHelper.setEditBoxHelperDelegate(r4);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onPause() {
        Cocos2dxHelper.onPause();
        ILuaGlThread r0 = this.mGlThread;
        if (r0 == null) goto L6;
        r0.setRenderMode(0);
        postToEventQueue(new e(this));
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onResume() {
        Cocos2dxHelper.onResume();
        if (this.mGlThread != null) goto L5;
        return;
    L5:
        if (AudioHelper.autoSwitchExternalAppMusic == false) goto L7;
        postToEventQueue(new j());
    L7:
        this.mGlThread.onResume();
        this.mGlThread.setRenderMode(1);
        postToEventQueue(new k(this));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public boolean onStartGame(Activity r1, Map<String, Object> r2) {
        if (this.mGameConfigs.parseStartGameConfig(r2) == true) goto L6;
        return false;
    L6:
        this.mCocosRender.setGameConfig(this.mGameConfigs);
        this.mCocosRender.setLuaLauncherEnvContext(this.mLuaEnvContext);
        ILuaGlThread r3 = this.mGlThread;
        if (r3 == null) goto L11;
        r3.startGlThread();
        return true;
    L11:
        return true;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public boolean onStartRuntime(Activity r1, Map<String, Object> r2, int r3) {
        if (this.mGameConfigs.parseInitConfig(r2) == true) goto L6;
        return false;
    L6:
        Cocos2dxHelper.init(r1, this.mGameConfigs.getExternalAppMusic());
        return true;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onSurfaceChange(Surface r1, int r2, int r3, int r4) {
        ILuaGlThread r5 = this.mGlThread;
        if (r5 == null) goto L6;
        r5.onSurfaceChange(r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onSurfaceCreate(Surface r1) {
        ILuaGlThread r2 = this.mGlThread;
        if (r2 == null) goto L6;
        r2.onSurfaceCreate();
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onSurfaceDestroy(Surface r1) {
        ILuaGlThread r2 = this.mGlThread;
        if (r2 == null) goto L6;
        r2.onSurfaceDestroy();
        return;
    }

    @Override // org.cocos2dx.lib.lua.bridge.ILuaEngineBridge
    public void postToEndQueue(Runnable r2) {
        ILuaGlThread r0 = this.mGlThread;
        if (r0 == null) goto L6;
        r0.postToEndQueue(r2);
        return;
    }

    @Override // org.cocos2dx.lib.lua.bridge.ILuaEngineBridge
    public void postToEventQueue(Runnable r2) {
        ILuaGlThread r0 = this.mGlThread;
        if (r0 == null) goto L6;
        r0.postToEventQueue(r2);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void sendMessage(String r1, Map<String, Object> r2, int r3) {
        NativeBridge.handleAppMessage(r1, r2, r3);
    }

    @Override // org.cocos2dx.lib.lua.bridge.ILuaEngineBridge
    public void setFirstFrameListener(RenderCallback r2) {
        ILuaRender r0 = this.mCocosRender;
        if (r0 == null) goto L6;
        r0.setFirstFrameListener(r2);
        return;
    }
}
