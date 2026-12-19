package org.cocos2dx.lib.common.sep;

import android.app.Activity;
import android.content.ComponentName;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.Surface;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.YYRtGameCallback;
import org.cocos2dx.lib.YYRtGameProxy;
import org.cocos2dx.lib.common.IEngineBridgeCallback;
import org.cocos2dx.lib.common.ISepGameEngineBridge;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.common.launcher.ILauncherEnvContext;
import org.cocos2dx.lib.common.sep.open.ILauncherEventCallback;
import org.cocos2dx.lib.common.sep.open.IServiceConnection;
import org.cocos2dx.lib.common.sep.open.SepServiceManager;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;

/* JADX INFO: loaded from: classes12.dex */
public class SepGameEngineBridge implements IServiceConnection, ISepGameEngineBridge {
    private Runnable destroyRunnable;
    private Activity mActivity;
    private final IEngineBridgeCallback mEngineBridgeCallback;
    public final ILauncherEnvContext mEnvContext;
    private String mGameId;
    private GameProxyWrapper mGameProxyWrapper;
    private int mLauncherId;
    private final LinkedBlockingQueue<ServiceWaitingTask> mProxyQueue;
    private int mServiceId;
    private Map<String, Object> startRuntimeConfig;

    /* JADX INFO: renamed from: org.cocos2dx.lib.common.sep.SepGameEngineBridge$4, reason: invalid class name */
    public class AnonymousClass4 extends YYRtGameCallback.Stub {
        public final /* synthetic */ SepGameEngineBridge this$0;

        public AnonymousClass4(SepGameEngineBridge r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void Z(ICocos2dxLauncherCallback r0, String r1, int r2) {
            lambda$onTryDownloadFile$11(r0, r1, r2);
        }

        public static /* synthetic */ void a0(ICocos2dxLauncherCallback r0, String r1) {
            lambda$onAddGameResourceSuccess$12(r0, r1);
        }

        public static /* synthetic */ void b0(ICocos2dxLauncherCallback r0, String r1) {
            lambda$onSetCrashExtensionField$6(r0, r1);
        }

        public static /* synthetic */ void c0(ICocos2dxLauncherCallback r0, int r1) {
            lambda$onWebSocketRequestClose$3(r0, r1);
        }

        public static /* synthetic */ void d0(ICocos2dxLauncherCallback r0, String r1, Map r2, int r3) {
            lambda$onReceiveMessage$4(r0, r1, r2, r3);
        }

        public static /* synthetic */ void e0(ICocos2dxLauncherCallback r0, byte[] r1, int r2) {
            lambda$onWebSocketRequestSendBinary$2(r0, r1, r2);
        }

        public static /* synthetic */ void f0(ICocos2dxLauncherCallback r0, String r1, byte[] r2, byte[] r3) {
            lambda$onNotifyNetProxySendData$8(r0, r1, r2, r3);
        }

        public static /* synthetic */ void g0(ICocos2dxLauncherCallback r0, String r1, String r2) {
            lambda$onStatisticEvent$7(r0, r1, r2);
        }

        public static /* synthetic */ void h0(ICocos2dxLauncherCallback r0, String r1, int r2) {
            lambda$onWebSocketRequestSendString$1(r0, r1, r2);
        }

        public static /* synthetic */ void i0(ICocos2dxLauncherCallback r0, String r1, String r2, int r3) {
            lambda$onWebSocketRequestOpen$0(r0, r1, r2, r3);
        }

        public static /* synthetic */ void j0(ICocos2dxLauncherCallback r0, int r1, String r2, byte[] r3, String r4, int r5, int r6, int r7, int r8) {
            lambda$onHttpConnectionSend$9(r0, r1, r2, r3, r4, r5, r6, r7, r8);
        }

        public static /* synthetic */ void k0(ICocos2dxLauncherCallback r0, String r1, String r2) {
            lambda$onAddGameResourceFailure$13(r0, r1, r2);
        }

        public static /* synthetic */ void l0(ICocos2dxLauncherCallback r0, int r1, String r2, String r3, String r4, String r5) {
            lambda$onReportException$5(r0, r1, r2, r3, r4, r5);
        }

        private static /* synthetic */ void lambda$onAddGameResourceFailure$13(ICocos2dxLauncherCallback r0, String r1, String r2) {
            r0.onAddGameResourceFailure(r1, r2);
        }

        private static /* synthetic */ void lambda$onAddGameResourceSuccess$12(ICocos2dxLauncherCallback r0, String r1) {
            r0.onAddGameResourceSuccess(r1);
        }

        private static /* synthetic */ void lambda$onHttpConnectionAbort$10(ICocos2dxLauncherCallback r0, int r1) {
            r0.onHttpConnectionAbort(r1);
        }

        private static /* synthetic */ void lambda$onHttpConnectionSend$9(ICocos2dxLauncherCallback r0, int r1, String r2, byte[] r3, String r4, int r5, int r6, int r7, int r8) {
            r0.onHttpConnectionSend(r1, r2, r3, r4, r5, r6, r7, r8);
        }

        private static /* synthetic */ void lambda$onNotifyNetProxySendData$8(ICocos2dxLauncherCallback r0, String r1, byte[] r2, byte[] r3) {
            r0.onNotifyNetProxySendData(r1, r2, r3);
        }

        private static /* synthetic */ void lambda$onReceiveMessage$4(ICocos2dxLauncherCallback r0, String r1, Map r2, int r3) {
            r0.onReceiveMessage(r1, r2, r3);
        }

        private static /* synthetic */ void lambda$onReportException$5(ICocos2dxLauncherCallback r0, int r1, String r2, String r3, String r4, String r5) {
            r0.onReportException(r1, r2, r3, r4, r5);
        }

        private static /* synthetic */ void lambda$onSetCrashExtensionField$6(ICocos2dxLauncherCallback r0, String r1) {
            r0.onSetCrashExtensionField(r1);
        }

        private static /* synthetic */ void lambda$onStatisticEvent$7(ICocos2dxLauncherCallback r0, String r1, String r2) {
            r0.onStatisticEvent(r1, r2);
        }

        private static /* synthetic */ void lambda$onTryDownloadFile$11(ICocos2dxLauncherCallback r0, String r1, int r2) {
            r0.onTryDownloadFile(r1, r2);
        }

        private static /* synthetic */ void lambda$onWebSocketRequestClose$3(ICocos2dxLauncherCallback r0, int r1) {
            r0.onWebSocketRequestClose(r1);
        }

        private static /* synthetic */ void lambda$onWebSocketRequestOpen$0(ICocos2dxLauncherCallback r0, String r1, String r2, int r3) {
            r0.onWebSocketRequestOpen(r1, r2, r3);
        }

        private static /* synthetic */ void lambda$onWebSocketRequestSendBinary$2(ICocos2dxLauncherCallback r0, byte[] r1, int r2) {
            r0.onWebSocketRequestSendBinary(r1, r2);
        }

        private static /* synthetic */ void lambda$onWebSocketRequestSendString$1(ICocos2dxLauncherCallback r0, String r1, int r2) {
            r0.onWebSocketRequestSendString(r1, r2);
        }

        public static /* synthetic */ void m0(ICocos2dxLauncherCallback r0, int r1) {
            lambda$onHttpConnectionAbort$10(r0, r1);
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onAddGameResourceFailure(final String r3, final String r4) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new o(r0, r3, r4));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onAddGameResourceSuccess(final String r3) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new q(r0, r3));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onDestroyFailure(int r1) {
            SepGameEngineBridge.access$100(this.this$0).onExitSuccess();
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onDestroySuccess() {
            if (SepGameEngineBridge.access$200(this.this$0) == null) goto L5;
            SepGameEngineBridge.access$200(this.this$0).run();
            SepGameEngineBridge.access$202(this.this$0, null);
        L5:
            SepGameEngineBridge.access$100(this.this$0).onExitSuccess();
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onHttpConnectionAbort(final int r3) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new p(r0, r3));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onHttpConnectionSend(final int r13, final String r14, final byte[] r15, final String r16, final int r17, final int r18, final int r19, final int r20) {
            final ICocos2dxLauncherCallback r3 = this.this$0.mEnvContext.getLauncherCallback();
            if (r3 == null) goto L6;
            YYRtExecutor.runInMainThread(new a0(r3, r13, r14, r15, r16, r17, r18, r19, r20));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onInitFailure(int r1, String r2) {
            SepGameEngineBridge.access$100(this.this$0).onStartRuntimeFailure(r1);
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onInitSuccess() {
            SepGameEngineBridge.access$100(this.this$0).onStartRuntimeSuccess();
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onNotifyNetProxySendData(final String r3, final byte[] r4, final byte[] r5) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new u(r0, r3, r4, r5));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public boolean onPreHandleTouchEvent(MotionEvent r2) {
            ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 != null) goto L5;
            return false;
        L5:
            return r0.onPreHandleTouchEvent(r2);
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onReceiveMessage(final String r3, final Map r4, final int r5) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new b0(r0, r3, r4, r5));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public String onReceiveMessageSync(String r2, Map r3, int r4) {
            ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 != null) goto L5;
            return null;
        L5:
            return r0.onReceiveMessageSync(r2, r3, r4).toString();
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onReportException(final int r9, final String r10, final String r11, final String r12, final String r13) {
            final ICocos2dxLauncherCallback r2 = this.this$0.mEnvContext.getLauncherCallback();
            if (r2 == null) goto L6;
            YYRtExecutor.runInMainThread(new t(r2, r9, r10, r11, r12, r13));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onSetCrashExtensionField(final String r3) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new s(r0, r3));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onStartFailure(int r2, String r3) {
            SepGameEngineBridge.access$100(this.this$0).onStartGameFailure(r2, r3);
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onStartSuccess() {
            SepGameEngineBridge.access$100(this.this$0).onStartGameSuccess();
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onStatisticEvent(final String r3, final String r4) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new w(r0, r3, r4));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onTryDownloadFile(final String r3, final int r4) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new v(r0, r3, r4));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onWebSocketRequestClose(final int r3) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new r(r0, r3));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onWebSocketRequestOpen(final String r3, final String r4, final int r5) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new x(r0, r3, r4, r5));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onWebSocketRequestSendBinary(final byte[] r3, final int r4) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new z(r0, r3, r4));
            return;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onWebSocketRequestSendString(final String r3, final int r4) {
            final ICocos2dxLauncherCallback r0 = this.this$0.mEnvContext.getLauncherCallback();
            if (r0 == null) goto L6;
            YYRtExecutor.runInMainThread(new y(r0, r3, r4));
            return;
        }
    }

    public SepGameEngineBridge(IEngineBridgeCallback r2, ILauncherEnvContext r3) {
        this.mProxyQueue = new LinkedBlockingQueue();
        this.mServiceId = -1;
        this.mEngineBridgeCallback = r2;
        this.mEnvContext = r3;
    }

    public static /* synthetic */ void a(SepGameEngineBridge r0, Surface r1, int r2, int r3, int r4) {
        r0.lambda$onSurfaceChange$2(r1, r2, r3, r4);
    }

    public static /* synthetic */ GameProxyWrapper access$000(SepGameEngineBridge r0) {
        return r0.mGameProxyWrapper;
    }

    public static /* synthetic */ IEngineBridgeCallback access$100(SepGameEngineBridge r0) {
        return r0.mEngineBridgeCallback;
    }

    public static /* synthetic */ Runnable access$200(SepGameEngineBridge r0) {
        return r0.destroyRunnable;
    }

    public static /* synthetic */ Runnable access$202(SepGameEngineBridge r0, Runnable r1) {
        r0.destroyRunnable = r1;
        return r1;
    }

    private void addToWaitTask(ServiceWaitingTask r5) {
        if (r5.replaceable == false) goto L10;
        Iterator<ServiceWaitingTask> r0 = this.mProxyQueue.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        ServiceWaitingTask r1 = r0.next();
        if (Objects.equals(r1.tag, r5.tag) == false) goto L6;
        r1.runnable = r5.runnable;
        boolean r2 = false;
    L11:
        if (r2 == false) goto L17;
        this.mProxyQueue.offer(r5);
        return;
    L17:
        return;
    L10:
        r2 = true;
        goto L11
    }

    public static /* synthetic */ void b(SepGameEngineBridge r0, Surface r1) {
        r0.lambda$onSurfaceCreate$1(r1);
    }

    public static /* synthetic */ void c(SepGameEngineBridge r0, byte r1) {
        r0.lambda$onGameViewInit$0(r1);
    }

    public static /* synthetic */ void d(SepGameEngineBridge r0, Surface r1) {
        r0.lambda$onSurfaceDestroy$3(r1);
    }

    private void doDestroy() {
        if (this.mActivity == null) goto L5;
        SepServiceManager.getInstance().stopService(this.mActivity, this, this.mServiceId);
    L5:
        this.mActivity = null;
    }

    public static /* synthetic */ void e(ILauncherEventCallback r0, byte r1) {
        lambda$addLauncherEventCallback$4(r0, r1);
    }

    private static /* synthetic */ void lambda$addLauncherEventCallback$4(ILauncherEventCallback r1, byte r2) {
        if (r2 != 8) goto L6;
        r1.onDestroyed();
        return;
    }

    private /* synthetic */ void lambda$onGameViewInit$0(byte r2) {
        if (r2 != 8) goto L6;
        doDestroy();
        return;
    }

    private /* synthetic */ void lambda$onSurfaceChange$2(Surface r1, int r2, int r3, int r4) {
        onSurfaceChange(r1, r2, r3, r4);
    }

    private /* synthetic */ void lambda$onSurfaceCreate$1(Surface r1) {
        onSurfaceCreate(r1);
    }

    private /* synthetic */ void lambda$onSurfaceDestroy$3(Surface r1) {
        onSurfaceDestroy(r1);
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void addGameResource(String r2) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.addGameResource(r2);
        return;
    }

    @Override // org.cocos2dx.lib.common.sep.open.IServiceConnection
    public void addLauncherEventCallback(final ILauncherEventCallback r3) {
        this.mEnvContext.addLauncherStageObserver(new j(r3));
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void evalString(String r2) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.evalString(r2);
        return;
    }

    @Override // org.cocos2dx.lib.common.sep.open.IServiceConnection
    public String getGameId() {
        return this.mGameId;
    }

    @Override // org.cocos2dx.lib.common.ISepGameEngineBridge
    public GameProxyWrapper getWrapper() {
        GameProxyWrapper r0 = this.mGameProxyWrapper;
        if (r0 != null) goto L5;
    L8:
        Log.i("SepGameEngineBridge", "getGameProxy but return null");
        return null;
    L5:
        if (r0.asBinder().isBinderAlive() == false) goto L8;
        return this.mGameProxyWrapper;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyDownloadFileFailure(int r2) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyDownloadFileFailure(r2);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyDownloadFileProgress(int r2, int r3, byte[] r4, int r5) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyDownloadFileProgress(r2, r3, r4, r5);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyDownloadFileSuccess(String r2, boolean r3, int r4) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyDownloadFileSuccess(r2, r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyHttpConnectionFailure(String r2, int r3) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyHttpConnectionFailure(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyHttpConnectionResponse(int r2, String r3, byte[] r4, int r5) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyHttpConnectionResponse(r2, r3, r4, r5);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyNotDownloadFileRequest(int r2) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyNotDownloadFileRequest(r2);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyReceiveDataFromNetProxy(String r2, byte[] r3, byte[] r4) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyReceiveDataFromNetProxy(r2, r3, r4);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnBinaryMessage(byte[] r2, int r3) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnBinaryMessage(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnClose(String r2, int r3) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnClose(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnError(String r2, int r3) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnError(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnOpen(String r2, int r3) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnOpen(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void notifyWebSocketOnStringMessage(String r2, int r3) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.notifyWebSocketOnStringMessage(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onDestroy(Runnable r2) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L5;
        this.destroyRunnable = r2;
        r0.onDestroy();
        return;
    L5:
        if (r2 == null) goto L7;
        r2.run();
    L7:
        this.mEngineBridgeCallback.onExitSuccess();
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onGameViewInit(ISurfaceProvider r2) {
        r2.setTouchEventListener(new AnonymousClass1(this));
        r2.setSurfaceStatusListener(new AnonymousClass2(this));
        this.mEnvContext.addLauncherStageObserver(new k(this));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onPause() {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L5;
        r0.onPause();
        return;
    L5:
        addToWaitTask(new ServiceWaitingTask("resume_pause", new h(this)));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onResume() {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L5;
        r0.onResume();
        return;
    L5:
        addToWaitTask(new ServiceWaitingTask("resume_pause", new n(this)));
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r3, IBinder r4) {
        GameProxyWrapper r5 = new GameProxyWrapper(YYRtGameProxy.Stub.asInterface(r4));
        this.mGameProxyWrapper = r5;
        r5.setFailureListener(new AnonymousClass3(this));
        this.mGameProxyWrapper.init(this.startRuntimeConfig, this.mLauncherId, new GameCallbackWrapper(new AnonymousClass4(this)));
    L3:
        ServiceWaitingTask r6 = this.mProxyQueue.poll();
        if (r6 == null) goto L8;
        Runnable r0 = r6.runnable;
        if (r0 == null) goto L3;
        r0.run();
        Log.d("SepGameEngineBridge", "execute task :" + r6.tag);
        goto L3
    L8:
        Log.i("SepGameEngineBridge", "serviceConnected");
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r3) {
        Log.i("SepGameEngineBridge", "onServiceDisconnected");
        SepServiceManager.getInstance().onServiceCrash(this.mActivity, this, this.mServiceId);
        IEngineBridgeCallback r4 = this.mEngineBridgeCallback;
        if (r4 == null) goto L6;
        r4.onExceptionAndReqExit(18);
        return;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public boolean onStartGame(Activity r2, Map<String, Object> r3) {
        Log.e("SepGameEngineBridge", "onStartGame");
        GameProxyWrapper r4 = getWrapper();
        if (r4 == null) goto L6;
        r4.startGame(r3);
        return true;
    L6:
        return false;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public boolean onStartRuntime(Activity r2, Map<String, Object> r3, int r4) {
        this.mActivity = r2;
        this.startRuntimeConfig = r3;
        this.mLauncherId = r4;
        if (r3.containsKey("gameName") == false) goto L5;
        this.mGameId = (String) r3.get("gameName");
    L5:
        this.mServiceId = SepServiceManager.getInstance().startService(r2, this, null);
        return true;
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onSurfaceChange(final Surface r9, final int r10, final int r11, final int r12) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L5;
        r0.onSurfaceChange(r9, r10, r11, r12);
        return;
    L5:
        addToWaitTask(new ServiceWaitingTask("surfaceChange", new l(this, r9, r10, r11, r12)));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onSurfaceCreate(final Surface r3) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L5;
        r0.onSurfaceCreate(r3);
        return;
    L5:
        addToWaitTask(new ServiceWaitingTask("onSurfaceCreate", new i(this, r3)));
    }

    @Override // org.cocos2dx.lib.common.gl.IGlBridge
    public void onSurfaceDestroy(final Surface r3) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L5;
        r0.onSurfaceDestroy(r3);
        return;
    L5:
        addToWaitTask(new ServiceWaitingTask("onSurfaceDestroy", new m(this, r3)));
    }

    @Override // org.cocos2dx.lib.common.gl.IAppToEngine
    public void sendMessage(String r2, Map<String, Object> r3, int r4) {
        GameProxyWrapper r0 = getWrapper();
        if (r0 == null) goto L6;
        r0.sendMessage(r2, r3, r4);
        return;
    }
}
