package org.cocos2dx.lib.js.launcher;

import android.app.Activity;
import org.cocos2dx.lib.JsDebugInfoListener;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;
import org.cocos2dx.lib.js.Cocos2dxEditBox;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.cocos2dx.lib.js.Cocos2dxHelperData;
import org.cocos2dx.lib.js.birdge.IJsEngineBridge;
import org.cocos2dx.lib.js.sep.DebugInfoListenerWrapper;

/* JADX INFO: loaded from: classes12.dex */
public class JsGameProxyLauncher extends JsLauncher {
    private DebugInfoListenerWrapper mDebugInfoListener;
    private final ISurfaceProvider mSurfaceProvider;

    public JsGameProxyLauncher(ISurfaceProvider r1) {
        this.mSurfaceProvider = r1;
    }

    public static /* synthetic */ DebugInfoListenerWrapper access$000(JsGameProxyLauncher r0) {
        return r0.mDebugInfoListener;
    }

    public static /* synthetic */ void j(JsGameProxyLauncher r0, float r1) {
        r0.lambda$setDebugInfoListener$0(r1);
    }

    private /* synthetic */ void lambda$setDebugInfoListener$0(float r2) {
        DebugInfoListenerWrapper r0 = this.mDebugInfoListener;
        if (r0 == null) goto L6;
        r0.onFPSUpdated(r2);
        return;
    }

    @Override // org.cocos2dx.lib.js.launcher.AbsJsLauncher, org.cocos2dx.lib.common.launcher.ILauncherEnvContext
    public ISurfaceProvider getSurfaceProvider() {
        return this.mSurfaceProvider;
    }

    @Override // org.cocos2dx.lib.js.launcher.AbsJsLauncher
    public void initGameLayout(Activity r1) {
    }

    @Override // org.cocos2dx.lib.js.launcher.AbsJsLauncher
    public void initGameView(Activity r1, Cocos2dxHelperData r2) {
        ((IJsEngineBridge) this.mEngineBridge).onGameViewInit(this.mSurfaceProvider);
    }

    @Override // org.cocos2dx.lib.js.launcher.JsLauncher, org.cocos2dx.lib.common.launcher.BaseGameLauncher
    public String initLogTag() {
        return "JsGameProxyLauncher_" + getLauncherId();
    }

    @Override // org.cocos2dx.lib.js.launcher.JsLauncher
    public void openDebugView() {
        DebugInfoListenerWrapper r0 = this.mDebugInfoListener;
        if (r0 == null) goto L6;
        r0.onOpenDebugView();
        return;
    }

    @Override // org.cocos2dx.lib.js.launcher.JsLauncher, org.cocos2dx.lib.ICocos2dxLauncher
    public void requestExit(Runnable r2) {
        Cocos2dxEditBox.setDelegate(null);
        this.mDebugInfoListener = null;
        ((IJsEngineBridge) this.mEngineBridge).getRender().disableGetFps();
        super.requestExit(r2);
    }

    public void setDebugInfoListener(JsDebugInfoListener r2) {
        this.mDebugInfoListener = new DebugInfoListenerWrapper(r2);
        ((IJsEngineBridge) this.mEngineBridge).getRender().enableGetFps(new g(this));
        Cocos2dxHelperData r3 = Cocos2dxHelper.getCocos2dxHelperData(getLauncherId());
        r3.mOnGameInfoUpdatedListener = new AnonymousClass1(this);
    }
}
