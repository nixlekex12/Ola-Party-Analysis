package org.cocos2dx.lib.js.common;

import javax.microedition.khronos.opengles.GL10;
import org.cocos2dx.lib.common.gl.IRenderer;
import org.cocos2dx.lib.common.widget.ITouchEventListener;
import org.cocos2dx.lib.js.debugHelper.FpsCallback;

/* JADX INFO: loaded from: classes12.dex */
public interface IJsRender extends IRenderer, ITouchEventListener {
    boolean canHandleEvent();

    void disableGetFps();

    void enableGetFps(FpsCallback r1);

    void onDrawFrame(GL10 r1, OnSwapBufferListener r2);

    void setIsTextureView(boolean r1);

    void setMaxFrameRate(int r1);
}
