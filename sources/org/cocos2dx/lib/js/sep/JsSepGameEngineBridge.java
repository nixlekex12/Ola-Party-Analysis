package org.cocos2dx.lib.js.sep;

import org.cocos2dx.lib.common.IEngineBridgeCallback;
import org.cocos2dx.lib.common.launcher.ILauncherEnvContext;
import org.cocos2dx.lib.common.sep.SepGameEngineBridge;
import org.cocos2dx.lib.js.Cocos2dxHelper;

/* JADX INFO: loaded from: classes12.dex */
public class JsSepGameEngineBridge extends SepGameEngineBridge {
    public JsSepGameEngineBridge(IEngineBridgeCallback r1, ILauncherEnvContext r2) {
        super(r1, r2);
    }

    @Override // org.cocos2dx.lib.common.sep.SepGameEngineBridge, org.cocos2dx.lib.common.gl.IGlBridge
    public void onDestroy(Runnable r2) {
        Cocos2dxHelper.clear(this.mEnvContext.getLauncherId());
        super.onDestroy(r2);
    }
}
