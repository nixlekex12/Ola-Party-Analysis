package org.cocos2dx.lib.common.gl;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes12.dex */
public interface IRenderer {
    void onDestroy();

    void onPause();

    void onResume();

    void onSurfaceChanged(GL10 r1, int r2, int r3);

    void onSurfaceCreated(GL10 r1, EGLConfig r2);

    void setAnimationInterval(long r1);
}
