package org.cocos2dx.lib.lua;

import android.view.ViewGroup;
import org.cocos2dx.lib.common.launcher.ILauncherEnvContext;
import org.cocos2dx.lib.lua.common.ILuaEditBoxHelperDelegate;

/* JADX INFO: loaded from: classes12.dex */
public interface LuaLauncherEvnContext extends ILauncherEnvContext {
    ViewGroup getGameLayoutView();

    ILuaEditBoxHelperDelegate getLuaEditBoxDelegate();

    boolean isLauncherCanWorkNormal();

    boolean isLauncherInInitOrDestroy();

    boolean matchLauncherState(byte... r1);

    void postToEndQueue(Runnable r1);

    void postToEventQueue(Runnable r1);
}
