package org.cocos2dx.lib.common.gl;

/* JADX INFO: loaded from: classes12.dex */
public interface IGlThread {
    int getRenderMode();

    void onDestroy();

    void onPause();

    void onResume();

    void onSurfaceChange(int r1, int r2);

    void onSurfaceCreate();

    void onSurfaceDestroy();

    void postToEventQueue(Runnable r1);

    void requestExitAndWait();

    void requestRender();

    void requestRenderAndWait();

    void setGLThreadExitCallback(Runnable r1);

    void setIsWaitInWordThread(boolean r1);

    void setRenderMode(int r1);

    void startGlThread();
}
