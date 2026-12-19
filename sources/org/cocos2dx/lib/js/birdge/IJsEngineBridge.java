package org.cocos2dx.lib.js.birdge;

import org.cocos2dx.lib.common.IGameEngineBridge;
import org.cocos2dx.lib.js.EngineLogic;
import org.cocos2dx.lib.js.common.IJsRender;

/* JADX INFO: loaded from: classes12.dex */
public interface IJsEngineBridge extends IGameEngineBridge {
    EngineLogic getEngineLogic();

    IJsRender getRender();

    void postToGlThread(Runnable r1);
}
