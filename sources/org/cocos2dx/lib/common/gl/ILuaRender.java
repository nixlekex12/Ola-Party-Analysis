package org.cocos2dx.lib.common.gl;

import javax.microedition.khronos.opengles.GL10;
import org.cocos2dx.lib.common.widget.ITouchEventListener;
import org.cocos2dx.lib.lua.LuaLauncherEvnContext;
import org.cocos2dx.lib.lua.data.GameConfigs;

/* JADX INFO: loaded from: classes12.dex */
public interface ILuaRender extends ITouchEventListener, IRenderer {
    void onDrawFrame(GL10 r1) throws InterruptedException;

    void onViewSizeChange(int r1, int r2);

    void setFirstFrameListener(RenderCallback r1);

    void setGameConfig(GameConfigs r1);

    void setLuaLauncherEnvContext(LuaLauncherEvnContext r1);
}
