package com.yy.transvod.player.custom;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public interface ICustomGLRender {
    boolean glAvailable();

    int glCreateOesTexture(int r1);

    void glDrawClear();

    void glInit(GLRenderInitConfig r1);

    boolean glReDraw();

    void glReadPixels(Executor r1, Object r2);

    void glRelease();

    void glRenderVideoSample(CustomVideoSample r1);

    void glUpdateClearColor(float r1, float r2, float r3, float r4);

    void glUpdateDeviceOrientateMode(int r1);

    void glUpdateDisplayMode(int r1);

    void glUpdateSurfaceSize(int r1, int r2);

    void glUpdateUserRotateMode(int r1);
}
