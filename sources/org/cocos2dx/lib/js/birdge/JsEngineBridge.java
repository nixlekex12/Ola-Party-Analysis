package org.cocos2dx.lib.js.birdge;

import android.app.Activity;
import android.view.Surface;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.cocos2dx.lib.Cocos2dxUtils;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.common.gl.ComponentSizeChooser;
import org.cocos2dx.lib.common.gl.IEglConfigChooser;
import org.cocos2dx.lib.common.gl.IEglProvider;
import org.cocos2dx.lib.common.launcher.ILauncherEnvContext;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;
import org.cocos2dx.lib.common.widget.ITouchEventListener;
import org.cocos2dx.lib.js.CanvasRenderingContext2DImpl;
import org.cocos2dx.lib.js.Cocos2dxAudioFocusManager;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.cocos2dx.lib.js.Cocos2dxRenderer;
import org.cocos2dx.lib.js.EngineLogic;
import org.cocos2dx.lib.js.UDPSocketHelper;
import org.cocos2dx.lib.js.common.Cocos2dxJsEGLConfigChooser;
import org.cocos2dx.lib.js.common.IJsGlThread;
import org.cocos2dx.lib.js.common.IJsRender;
import org.cocos2dx.lib.js.common.JsGlThread;
import org.cocos2dx.lib.lua.AndroidHelper;
import org.cocos2dx.lib.lua.common.DefaultEglProvider;

/* JADX INFO: loaded from: classes12.dex */
public class JsEngineBridge implements IJsEngineBridge {
    private boolean isSeparateThread;
    private IJsRender mCocosRender;
    private final EngineLogic mEngineLogic;
    private final ILauncherEnvContext mEnvContext;
    private IJsGlThread mGlThread;
    private boolean mUseAudioFocus;

    /* JADX INFO: renamed from: org.cocos2dx.lib.js.birdge.JsEngineBridge$2, reason: invalid class name */
    public class AnonymousClass2 implements ITouchEventListener {
        public final /* synthetic */ JsEngineBridge this$0;

        public AnonymousClass2(JsEngineBridge r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void a(AnonymousClass2 r0, int r1) {
            r0.lambda$handleKeyDown$4(r1);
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
            r0.lambda$handleActionUp$2(r1, r2, r3);
        }

        public static /* synthetic */ void f(AnonymousClass2 r0, int r1, float r2, float r3) {
            r0.lambda$handleActionDown$0(r1, r2, r3);
        }

        private /* synthetic */ void lambda$handleActionCancel$3(int[] r2, float[] r3, float[] r4) {
            JsEngineBridge.access$100(this.this$0).handleActionCancel(r2, r3, r4);
        }

        private /* synthetic */ void lambda$handleActionDown$0(int r2, float r3, float r4) {
            JsEngineBridge.access$100(this.this$0).handleActionDown(r2, r3, r4);
        }

        private /* synthetic */ void lambda$handleActionMove$1(int[] r2, float[] r3, float[] r4) {
            JsEngineBridge.access$100(this.this$0).handleActionMove(r2, r3, r4);
        }

        private /* synthetic */ void lambda$handleActionUp$2(int r2, float r3, float r4) {
            JsEngineBridge.access$100(this.this$0).handleActionUp(r2, r3, r4);
        }

        private /* synthetic */ void lambda$handleKeyDown$4(int r2) {
            JsEngineBridge.access$100(this.this$0).handleKeyDown(r2);
        }

        private /* synthetic */ void lambda$handleKeyUp$5(int r2) {
            JsEngineBridge.access$100(this.this$0).handleKeyUp(r2);
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleActionCancel(final int[] r3, final float[] r4, final float[] r5) {
            JsEngineBridge.access$200(this.this$0, new f(this, r3, r4, r5));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleActionDown(final int r3, final float r4, final float r5) {
            JsEngineBridge.access$200(this.this$0, new i(this, r3, r4, r5));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleActionMove(final int[] r3, final float[] r4, final float[] r5) {
            JsEngineBridge.access$200(this.this$0, new j(this, r3, r4, r5));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleActionUp(final int r3, final float r4, final float r5) {
            JsEngineBridge.access$200(this.this$0, new e(this, r3, r4, r5));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleKeyDown(final int r3) {
            JsEngineBridge.access$200(this.this$0, new g(this, r3));
        }

        @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
        public void handleKeyUp(final int r3) {
            JsEngineBridge.access$200(this.this$0, new h(this, r3));
        }
    }

    public JsEngineBridge(ILauncherEnvContext r2) {
        this.mUseAudioFocus = true;
        this.mEngineLogic = new EngineLogic();
        this.isSeparateThread = false;
        this.mEnvContext = r2;
    }

    public static /* synthetic */ void a(JsEngineBridge r0, Runnable r1) {
        r0.lambda$null$0(r1);
    }

    public static /* synthetic */ IJsGlThread access$000(JsEngineBridge r0) {
        return r0.mGlThread;
    }

    public static /* synthetic */ IJsRender access$100(JsEngineBridge r0) {
        return r0.mCocosRender;
    }

    public static /* synthetic */ void access$200(JsEngineBridge r0, Runnable r1) {
        r0.postToGlThreadBeforeRender(r1);
    }

    public static /* synthetic */ void b(JsEngineBridge r0, Runnable r1) {
        r0.lambda$onDestroy$1(r1);
    }

    public static /* synthetic */ void c(JsEngineBridge r0) {
        r0.lambda$onResume$2();
    }

    public static /* synthetic */ void d(JsEngineBridge r0) {
        r0.lambda$onPause$3();
    }

    private int getLauncherId() {
        return this.mEnvContext.getLauncherId();
    }

    private IEglProvider initEglProvider() {
        DefaultEglProvider r0 = new DefaultEglProvider();
        r0.setEGLContextClientVersion(Cocos2dxHelper.getGLESVersion());
        r0.setPreserveEGLContextOnPause(true);
        int[] r1 = {8, 8, 8, 8, 24, 8};
        if (AndroidHelper.isAndroidEmulator() == false) goto L5;
        IEglConfigChooser r2 = new ComponentSizeChooser(8, 8, 8, 8, 16, 0);
    L6:
        r0.setEglConfigChooser(r2);
        return r0;
    L5:
        r2 = new Cocos2dxJsEGLConfigChooser(r1);
        goto L6
    }

    private ITouchEventListener initTouchEventHandler() {
        return new AnonymousClass2(this);
    }

    private /* synthetic */ void lambda$null$0(Runnable r3) {
        Log.i("JsEngineBridge", "requestExit run on UI thread begin!");
        IJsGlThread r1 = this.mGlThread;
        if (r1 == null) goto L5;
        r1.requestExitAndWait();
    L5:
        Cocos2dxHelper.clear(getLauncherId());
        Log.i("JsEngineBridge", "requestExit run on UI thread end!");
        r3.run();
        Cocos2dxUtils.pauseStrictMode();
    }

    private /* synthetic */ void lambda$onDestroy$1(final Runnable r3) {
        Log.i("JsEngineBridge", "requestExit in GL thread begin");
        releaseEngine();
        YYRtExecutor.postToMain(new c(this, r3));
    }

    private /* synthetic */ void lambda$onPause$3() {
        IJsRender r0 = this.mCocosRender;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    private /* synthetic */ void lambda$onResume$2() {
        IJsRender r0 = this.mCocosRender;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    private void postToGlThreadBeforeRender(Runnable r2) {
        if (this.isSeparateThread == false) goto L5;
        this.mEngineLogic.queueEvent(r2);
        return;
    L5:
        IJsGlThread r0 = this.mGlThread;
        if (r0 == null) goto L10;
        r0.postToEventQueue(r2);
        return;
    }

    private void releaseEngine() {
        Log.i("JsEngineBridge", "[memory] releaseEngine: available memory: " + Cocos2dxHelper.getAvailableMemory(getLauncherId()));
        long r2 = System.nanoTime();
        IJsRender r0 = this.mCocosRender;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        UDPSocketHelper.closeAllUDPSocket(getLauncherId());
        CanvasRenderingContext2DImpl.clearTypefaceCache();
        Log.i("JsEngineBridge", "Destroying engine wastes: " + ((System.nanoTime() - r2) / 1000000) + "ms, js-instance: " + Cocos2dxHelper.getInstanceIndex());
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void addGameResource(String r2) {
        Cocos2dxHelper.addGameResource(getLauncherId(), r2);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void evalString(String r2) {
        Cocos2dxHelper.evalString(getLauncherId(), r2);
    }

    @Override // org.cocos2dx.lib.js.birdge.IJsEngineBridge
    public EngineLogic getEngineLogic() {
        return this.mEngineLogic;
    }

    @Override // org.cocos2dx.lib.js.birdge.IJsEngineBridge
    public IJsRender getRender() {
        return this.mCocosRender;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyDownloadFileFailure(int r2) {
        Cocos2dxHelper.notifyDownloadFileFailure(getLauncherId(), r2);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyDownloadFileProgress(int r2, int r3, byte[] r4, int r5) {
        Cocos2dxHelper.notifyDownloadFileProgress(getLauncherId(), r2, r3, r4, r5);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyDownloadFileSuccess(String r2, boolean r3, int r4) {
        Cocos2dxHelper.notifyDownloadFileSuccess(getLauncherId(), r2, r3, r4);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyHttpConnectionFailure(String r2, int r3) {
        Cocos2dxHelper.notifyHttpConnectionFailure(getLauncherId(), r2, r3);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyHttpConnectionResponse(int r2, String r3, byte[] r4, int r5) {
        Cocos2dxHelper.notifyHttpConnectionResponse(getLauncherId(), r2, r3, r4, r5);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyNotDownloadFileRequest(int r2) {
        Cocos2dxHelper.notifyNotDownloadFileRequest(getLauncherId(), r2);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyReceiveDataFromNetProxy(String r2, byte[] r3, byte[] r4) {
        Cocos2dxHelper.notifyReceiveDataFromNetProxy(getLauncherId(), r2, r3, r4);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnBinaryMessage(byte[] r2, int r3) {
        Cocos2dxHelper.notifyWebSocketOnBinaryMessage(getLauncherId(), r2, r3);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnClose(String r2, int r3) {
        Cocos2dxHelper.notifyWebSocketOnClose(getLauncherId(), r2, r3);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnError(String r2, int r3) {
        Cocos2dxHelper.notifyWebSocketOnError(getLauncherId(), r2, r3);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnOpen(String r2, int r3) {
        Cocos2dxHelper.notifyWebSocketOnOpen(getLauncherId(), r2, r3);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnStringMessage(String r2, int r3) {
        Cocos2dxHelper.notifyWebSocketOnStringMessage(getLauncherId(), r2, r3);
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onDestroy(final Runnable r3) {
        Activity r0 = this.mEnvContext.getActivity();
        if (r0 != null) goto L5;
    L8:
        IJsGlThread r1 = this.mGlThread;
        if (r1 == null) goto L11;
        r1.setRenderMode(0);
    L11:
        Log.i("JsEngineBridge", "requestExit before runOnGLThread");
        postToGlThread(new b(this, r3));
        return;
    L5:
        if (this.mUseAudioFocus == false) goto L7;
        Cocos2dxAudioFocusManager.unregisterAudioFocusListener(getLauncherId(), r0);
    L7:
        Cocos2dxHelper.unregisterBatteryLevelReceiver(r0);
        goto L8
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onGameViewInit(ISurfaceProvider r4) {
        this.mGlThread = new JsGlThread(initEglProvider(), new WeakReference(r4));
        Cocos2dxRenderer r0 = new Cocos2dxRenderer(getLauncherId());
        this.mCocosRender = r0;
        this.mGlThread.setRender(r0);
        r4.setTouchEventListener(initTouchEventHandler());
        r4.setSurfaceStatusListener(new AnonymousClass1(this));
        this.mGlThread.startGlThread();
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onPause() {
        Activity r0 = this.mEnvContext.getActivity();
        if (this.mUseAudioFocus == false) goto L6;
        if (r0 == null) goto L6;
        Cocos2dxAudioFocusManager.unregisterAudioFocusListener(getLauncherId(), r0);
    L6:
        Cocos2dxHelper.onPause(getLauncherId());
        IJsGlThread r1 = this.mGlThread;
        if (r1 == null) goto L9;
        r1.setRenderMode(0);
    L9:
        postToGlThreadBeforeRender(new d(this));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onResume() {
        Activity r0 = this.mEnvContext.getActivity();
        if (this.mUseAudioFocus == false) goto L6;
        if (r0 == null) goto L6;
        Cocos2dxAudioFocusManager.registerAudioFocusListener(getLauncherId(), r0);
    L6:
        IJsGlThread r1 = this.mGlThread;
        if (r1 == null) goto L9;
        r1.setRenderMode(1);
    L9:
        postToGlThreadBeforeRender(new a(this));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public boolean onStartGame(Activity r1, Map<String, Object> r2) {
        Cocos2dxHelper.getCocos2dxHelperData(getLauncherId()).mGamePath = (String) r2.get("gamePath");
        Cocos2dxHelper.setStartGameInvoked(getLauncherId());
        return true;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public boolean onStartRuntime(Activity r3, Map<String, Object> r4, int r5) {
        Cocos2dxHelper.registerBatteryLevelReceiver(r3);
        r3.setVolumeControlStream(3);
        Boolean r6 = (Boolean) r4.get("separateThread");
        boolean r0 = false;
        if (r6 == null) goto L5;
        boolean r7 = r6.booleanValue();
    L6:
        this.isSeparateThread = r7;
        Object r8 = r4.get("isWaitInWork");
        if ((r8 instanceof Boolean) == false) goto L9;
        boolean r9 = ((Boolean) r8).booleanValue();
    L10:
        this.mGlThread.setIsWaitInWordThread(r9);
        Boolean r10 = (Boolean) r4.get("useAudioFocus");
        if (r10 == null) goto L13;
        boolean r11 = r10.booleanValue();
    L14:
        this.mUseAudioFocus = r11;
        if (r11 == false) goto L17;
        Cocos2dxAudioFocusManager.registerAudioFocusListener(getLauncherId(), r3);
    L17:
        Boolean r12 = (Boolean) r4.get("useTextureView");
        if (r12 == null) goto L20;
        r0 = r12.booleanValue();
    L20:
        this.mCocosRender.setIsTextureView(r0);
        Object r13 = r4.get("fpsLimit");
        int r14 = 60;
        if ((r13 instanceof Integer) == false) goto L23;
        r14 = ((Integer) r13).intValue();
    L23:
        this.mCocosRender.setMaxFrameRate(r14);
        return true;
    L13:
        r11 = true;
        goto L14
    L9:
        r9 = false;
        goto L10
    L5:
        r7 = false;
        goto L6
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onSurfaceChange(Surface r1, int r2, int r3, int r4) {
        IJsGlThread r5 = this.mGlThread;
        if (r5 == null) goto L6;
        r5.onSurfaceChange(r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onSurfaceCreate(Surface r1) {
        IJsGlThread r2 = this.mGlThread;
        if (r2 == null) goto L6;
        r2.onSurfaceCreate();
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onSurfaceDestroy(Surface r1) {
        IJsGlThread r2 = this.mGlThread;
        if (r2 == null) goto L6;
        r2.onSurfaceDestroy();
        return;
    }

    @Override // org.cocos2dx.lib.js.birdge.IJsEngineBridge
    public void postToGlThread(Runnable r2) {
        IJsGlThread r0 = this.mGlThread;
        if (r0 == null) goto L6;
        r0.postToEventQueue(r2);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void sendMessage(String r2, Map<String, Object> r3, int r4) {
        Cocos2dxHelper.sendMessageToGame(getLauncherId(), r2, r3, r4);
    }
}
