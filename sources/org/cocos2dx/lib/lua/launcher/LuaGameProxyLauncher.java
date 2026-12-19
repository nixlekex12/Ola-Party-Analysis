package org.cocos2dx.lib.lua.launcher;

import android.app.Activity;
import java.util.Map;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;
import org.cocos2dx.lib.lua.bridge.ILuaEngineBridge;

/* JADX INFO: loaded from: classes12.dex */
public class LuaGameProxyLauncher extends LuaLauncher {
    private final ISurfaceProvider mSurfaceProvider;

    public LuaGameProxyLauncher(ISurfaceProvider r1) {
        this.mSurfaceProvider = r1;
    }

    @Override // org.cocos2dx.lib.lua.launcher.AbsLuaLauncher, org.cocos2dx.lib.common.launcher.ILauncherEnvContext
    public ISurfaceProvider getSurfaceProvider() {
        return this.mSurfaceProvider;
    }

    @Override // org.cocos2dx.lib.lua.launcher.LuaLauncher
    public void initEditBoxView() {
    }

    @Override // org.cocos2dx.lib.lua.launcher.AbsLuaLauncher
    public void initGameLayout(Activity r1, Map<String, Object> r2) {
    }

    @Override // org.cocos2dx.lib.lua.launcher.AbsLuaLauncher
    public void initGameView(Activity r1, Map<String, Object> r2) {
        ((ILuaEngineBridge) this.mEngineBridge).onGameViewInit(this.mSurfaceProvider);
    }

    @Override // org.cocos2dx.lib.lua.launcher.LuaLauncher, org.cocos2dx.lib.common.launcher.BaseGameLauncher
    public String initLogTag() {
        return "LuaGameProxyLauncher";
    }
}
