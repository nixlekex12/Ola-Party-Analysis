package org.cocos2dx.lib.lua.gl;

import org.cocos2dx.lib.common.gl.IGlThread;
import org.cocos2dx.lib.common.gl.ILuaRender;

/* JADX INFO: loaded from: classes12.dex */
public interface ILuaGlThread extends IGlThread {
    void postToEndQueue(Runnable r1);

    void setRender(ILuaRender r1);

    void setSwapEnable(boolean r1);
}
