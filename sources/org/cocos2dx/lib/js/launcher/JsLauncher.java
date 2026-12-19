package org.cocos2dx.lib.js.launcher;

import android.view.ViewGroup;
import org.cocos2dx.lib.ICocos2dxLauncherCallback;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.IGameEngineBridge;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.cocos2dx.lib.js.EngineLogic;
import org.cocos2dx.lib.js.birdge.IJsEngineBridge;
import org.cocos2dx.lib.js.birdge.JsEngineBridge;
import org.cocos2dx.lib.js.common.IJsRender;
import org.cocos2dx.lib.js.debugHelper.DebugView;

/* JADX INFO: loaded from: classes12.dex */
public class JsLauncher extends AbsJsLauncher<IJsEngineBridge> {
    public JsLauncher() {
        addStageObserver(new j(this));
    }

    public static /* synthetic */ void g(JsLauncher r0, int r1, Runnable r2) {
        r0.lambda$requestExit$2(r1, r2);
    }

    public static /* synthetic */ void h(JsLauncher r0) {
        r0.lambda$openDebugView$1();
    }

    public static /* synthetic */ void i(JsLauncher r0, byte r1) {
        r0.lambda$new$0(r1);
    }

    private /* synthetic */ void lambda$new$0(byte r4) {
        if (r4 != 1) goto L5;
        com.hiyo.gamebase.c.a.c("jsEngine", getLauncherId());
        return;
    L5:
        if (r4 != 4) goto L7;
        com.hiyo.gamebase.c.a.b("jsEngine", this.mGameId, getLauncherId());
        return;
    L7:
        if (r4 != 8) goto L15;
        com.hiyo.gamebase.c.a.a("jsEngine", this.mGameId, getLauncherId());
        return;
    }

    private /* synthetic */ void lambda$openDebugView$1() {
        ViewGroup r0 = this.mGameView;
        if (r0 == null) goto L6;
        DebugView r1 = new DebugView(r0.getContext());
        r0.addView(r1);
        ((IJsEngineBridge) this.mEngineBridge).getRender().enableGetFps(r1);
        Cocos2dxHelper.getCocos2dxHelperData(getLauncherId()).mOnGameInfoUpdatedListener = r1;
        return;
    }

    private /* synthetic */ void lambda$requestExit$2(int r4, Runnable r5) {
        if (this.mLauncherCallback == null) goto L5;
        Log.i(this.mLogTag, "Before invoking onExitGameSuccess, js-instance: " + r4);
        this.mLauncherCallback.onExitGameSuccess();
    L6:
        if (r5 == null) goto L9;
        r5.run();
        return;
    L9:
        return;
    L5:
        Log.e(this.mLogTag, "mLauncherCallback is null, js-instance: " + r4);
        goto L6
    }

    public EngineLogic getEngineLogic() {
        T r0 = this.mEngineBridge;
        if (r0 != 0) goto L5;
        return null;
    L5:
        return ((IJsEngineBridge) r0).getEngineLogic();
    }

    public IJsRender getRender() {
        T r0 = this.mEngineBridge;
        if (r0 != 0) goto L5;
        return null;
    L5:
        return ((IJsEngineBridge) r0).getRender();
    }

    @Override // org.cocos2dx.lib.js.launcher.AbsJsLauncher
    public /* bridge */ /* synthetic */ IGameEngineBridge initEngineBridge() {
        return initEngineBridge();
    }

    @Override // org.cocos2dx.lib.js.launcher.AbsJsLauncher
    public IJsEngineBridge initEngineBridge() {
        return new JsEngineBridge(this);
    }

    @Override // org.cocos2dx.lib.common.launcher.BaseGameLauncher
    public String initLogTag() {
        return "JsLauncher_" + getLauncherId();
    }

    public void openDebugView() {
        YYRtExecutor.postToMain(new i(this));
    }

    @Override // org.cocos2dx.lib.ICocos2dxLauncher
    public void requestExit(final Runnable r5) {
        if (this.mCurrentStage > 1) goto L9;
        Log.w(this.mLogTag, "requestExit: Cocos2dxHelper.isInitialized: false");
        notifyExitGameFailure(3, "Cocos2dxHelper is not initialized");
        if (r5 == null) goto L19;
        r5.run();
        return;
    L19:
        return;
    L9:
        if (this.mCurrentStage >= 7) goto L20;
        updateLauncherStage((byte) 7);
        final int r0 = Cocos2dxHelper.getInstanceIndex();
        String r1 = "{\"function_Id\":\"6\",\"event_time\":\"" + System.currentTimeMillis() + "\"}";
        ICocos2dxLauncherCallback r2 = this.mLauncherCallback;
        if (r2 == null) goto L13;
        r2.onStatisticEvent(Cocos2dxHelper.sStatisticsID, r1);
    L13:
        Runnable r3 = new h(this, r0, r5);
        T r6 = this.mEngineBridge;
        if (r6 == 0) goto L16;
        ((IJsEngineBridge) r6).onDestroy(r3);
    L17:
        Log.i(this.mLogTag, "requestExit: " + this + ", js-instance: " + r0);
        return;
    L16:
        r3.run();
        goto L17
    }
}
