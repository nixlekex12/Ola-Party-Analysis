package org.cocos2dx.lib.js.launcher;

import android.app.Activity;
import android.view.ViewGroup;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.JsEditBoxEventCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.IEngineBridgeCallback;
import org.cocos2dx.lib.common.IGameEngineBridge;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.common.launcher.GameRestartHelper;
import org.cocos2dx.lib.common.sep.GameProxyWrapper;
import org.cocos2dx.lib.js.Cocos2dxEditBox;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.cocos2dx.lib.js.common.IJsEditBoxEventCallback;
import org.cocos2dx.lib.js.debugHelper.DebugView;
import org.cocos2dx.lib.js.sep.JsEditBoxEventCallbackWrapper;
import org.cocos2dx.lib.js.sep.JsSepGameEngineBridge;
import org.cocos2dx.lib.js.sep.MainJsEditBoxEventListener;
import org.cocos2dx.lib.js.widget.JsSurfaceView;

/* JADX INFO: loaded from: classes12.dex */
public class SepJsLauncher extends AbsJsLauncher<JsSepGameEngineBridge> implements IEngineBridgeCallback, IJsEditBoxEventCallback {
    private DebugView mDebugView;
    private IJsEditBoxEventCallback mJsEditBoxEventCallback;

    public SepJsLauncher() {
    }

    public static /* synthetic */ DebugView access$000(SepJsLauncher r0) {
        return r0.mDebugView;
    }

    public static /* synthetic */ void access$100(SepJsLauncher r0) {
        r0.openDebugView();
    }

    private void doExit(final Runnable r5, final int r6) {
        if (this.mCurrentStage >= 7) goto L20;
        updateLauncherStage((byte) 7);
        final int r0 = Cocos2dxHelper.getInstanceIndex();
        String r1 = "{\"function_Id\":\"6\",\"event_time\":\"" + System.currentTimeMillis() + "\"}";
        ICocos2dxLauncherCallback r2 = this.mLauncherCallback;
        if (r2 == null) goto L7;
        r2.onStatisticEvent(Cocos2dxHelper.sStatisticsID, r1);
    L7:
        T r3 = this.mEngineBridge;
        if (r3 == 0) goto L11;
        ((JsSepGameEngineBridge) r3).onDestroy(new l(this, r0, r6, r5));
    L18:
        Log.i(this.mLogTag, "requestExit: " + this + ", js-instance: " + r0);
        return;
    L11:
        if (this.mLauncherCallback == null) goto L16;
        Log.i(this.mLogTag, "Before invoking onExitGameSuccess, js-instance: " + r0);
        if (r6 != 0) goto L15;
        this.mLauncherCallback.onExitGameSuccess();
        goto L16
    L15:
        this.mLauncherCallback.onExitGameError(r6);
    L16:
        if (r5 == null) goto L18;
        r5.run();
        goto L18
    }

    private void doRestartLogic(final Activity r4, int r5) {
        this.mCurRestartTime++;
        JsSurfaceView r0 = this.mSurfaceView;
        if (r0 == null) goto L5;
        r0.removeOnAttachStateChangeListener(this.mOnAttachStateChangeListener);
    L5:
        ViewGroup r1 = this.mGameView;
        if (r1 == null) goto L8;
        r1.removeAllViews();
    L8:
        GameRestartHelper r2 = new GameRestartHelper(this, new AnonymousClass2(this, r4));
        Log.e(this.mLogTag, "doRestartLogic");
        if (r2.doRestartLogic(r4) == true) goto L12;
        Log.e(this.mLogTag, "doRestartLogic failed");
        doExit(null, r5);
        return;
    }

    public static /* synthetic */ void g(SepJsLauncher r0, int r1, int r2, Runnable r3) {
        r0.lambda$doExit$0(r1, r2, r3);
    }

    public static /* synthetic */ void h(SepJsLauncher r0) {
        r0.lambda$openDebugView$1();
    }

    private /* synthetic */ void lambda$doExit$0(int r4, int r5, Runnable r6) {
        if (this.mLauncherCallback == null) goto L8;
        Log.i(this.mLogTag, "Before invoking onExitGameSuccess, js-instance: " + r4);
        ICocos2dxLauncherCallback r7 = this.mLauncherCallback;
        if (r5 != 0) goto L7;
        r7.onExitGameSuccess();
    L9:
        if (r6 == null) goto L12;
        r6.run();
        return;
    L12:
        return;
    L7:
        r7.onExitGameError(r5);
        goto L9
    L8:
        Log.e(this.mLogTag, "mLauncherCallback is null, js-instance: " + r4);
        goto L9
    }

    private /* synthetic */ void lambda$openDebugView$1() {
        ViewGroup r0 = this.mGameView;
        if (r0 == null) goto L6;
        DebugView r1 = new DebugView(r0.getContext());
        this.mDebugView = r1;
        r0.addView(r1);
        return;
    }

    private void openDebugView() {
        YYRtExecutor.postToMain(new k(this));
    }

    @Override // org.cocos2dx.lib.js.launcher.AbsJsLauncher
    public void initEitBox() {
        new Cocos2dxEditBox(getLauncherId(), this.mGameView, this);
    }

    @Override // org.cocos2dx.lib.js.launcher.AbsJsLauncher
    public /* bridge */ /* synthetic */ IGameEngineBridge initEngineBridge() {
        return initEngineBridge();
    }

    @Override // org.cocos2dx.lib.js.launcher.AbsJsLauncher
    public JsSepGameEngineBridge initEngineBridge() {
        return new JsSepGameEngineBridge(this, this);
    }

    @Override // org.cocos2dx.lib.common.launcher.BaseGameLauncher
    public String initLogTag() {
        return "SepJsLauncher_" + getLauncherId();
    }

    @Override // org.cocos2dx.lib.js.launcher.AbsJsLauncher
    public void initMaxFrameRate() {
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onExceptionAndReqExit(int r4) {
        Log.i(this.mLogTag, "onExceptionAndReqExit,code=" + r4);
        Activity r0 = getActivity();
        if (r0 != null) goto L5;
    L8:
        doExit(null, r4);
        return;
    L5:
        if (isEnableRestart(r0) == false) goto L8;
        doRestartLogic(r0, r4);
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onExitFailure(int r1) {
        notifyExitFailure(r1);
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onExitSuccess() {
        notifyExitSuccess();
    }

    @Override // org.cocos2dx.lib.js.common.IJsEditBoxEventCallback
    public void onKeyboardComplete(int r2, String r3) {
        IJsEditBoxEventCallback r0 = this.mJsEditBoxEventCallback;
        if (r0 == null) goto L6;
        r0.onKeyboardComplete(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.js.common.IJsEditBoxEventCallback
    public void onKeyboardConfirm(int r2, String r3) {
        IJsEditBoxEventCallback r0 = this.mJsEditBoxEventCallback;
        if (r0 == null) goto L6;
        r0.onKeyboardConfirm(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.js.common.IJsEditBoxEventCallback
    public void onKeyboardInput(int r2, String r3) {
        IJsEditBoxEventCallback r0 = this.mJsEditBoxEventCallback;
        if (r0 == null) goto L6;
        r0.onKeyboardInput(r2, r3);
        return;
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartGameFailure(int r2) {
        notifyStartGameFailure(r2, "");
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartGameFailure(int r1, String r2) {
        notifyStartGameFailure(r1, r2);
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartGameSuccess() {
        GameProxyWrapper r0 = ((JsSepGameEngineBridge) this.mEngineBridge).getWrapper();
        if (r0 == null) goto L8;
        JsEditBoxEventCallback r1 = r0.initJsEditBoxEvent(new MainJsEditBoxEventListener());
        if (r1 == null) goto L7;
        this.mJsEditBoxEventCallback = new JsEditBoxEventCallbackWrapper(r1);
        goto L8
    L7:
        Log.e(this.mLogTag, "init editBox callback but is null");
    L8:
        notifyStartGameSuccess();
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartRuntimeFailure(int r2) {
        notifyStartRuntimeFailure(r2, "");
    }

    @Override // org.cocos2dx.lib.common.IEngineBridgeCallback
    public void onStartRuntimeSuccess() {
        GameProxyWrapper r0 = ((JsSepGameEngineBridge) this.mEngineBridge).getWrapper();
        if (r0 == null) goto L5;
        r0.setJsDebugInfoListener(new AnonymousClass1(this));
    L5:
        notifyStartRuntimeSuccess();
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void requestExit(Runnable r2) {
        doExit(r2, 0);
    }
}
