package org.cocos2dx.lib.lua.bridge;

import org.cocos2dx.lib.common.IGameEngineBridge;
import org.cocos2dx.lib.common.gl.RenderCallback;

/* JADX INFO: loaded from: classes12.dex */
public interface ILuaEngineBridge extends IGameEngineBridge {
    void postToEndQueue(Runnable r1);

    void postToEventQueue(Runnable r1);

    void setFirstFrameListener(RenderCallback r1);
}
