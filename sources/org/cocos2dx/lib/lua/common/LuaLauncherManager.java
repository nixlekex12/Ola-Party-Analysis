package org.cocos2dx.lib.lua.common;

import java.lang.ref.WeakReference;
import org.cocos2dx.lib.lua.LuaLauncherEvnContext;

/* JADX INFO: loaded from: classes12.dex */
public class LuaLauncherManager {
    private static volatile LuaLauncherManager mInstance;
    private WeakReference<LuaLauncherEvnContext> mEvnContext;

    public LuaLauncherManager() {
    }

    public static LuaLauncherManager getInstance() {
        if (mInstance != null) goto L15;
        monitor-enter(LuaLauncherManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new LuaLauncherManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(LuaLauncherManager.class);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    public LuaLauncherEvnContext getLauncherEvnContext() {
        WeakReference<LuaLauncherEvnContext> r0 = this.mEvnContext;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get();
    }

    public void setLauncherEvnContext(LuaLauncherEvnContext r2) {
        this.mEvnContext = new WeakReference(r2);
    }
}
