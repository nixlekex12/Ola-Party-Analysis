package com.ycloud.svplayer.surface;

import com.ycloud.mediaprocess.k;
import com.ycloud.svplayer.FrameInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface IPlayerGLManager {
    PlayerGLManager.SurfaceWrapper getInputSurface();

    void processImages(String r1, int r2);

    void renderFrame(FrameInfo r1, int r2, boolean r3);

    void returnSurface(int r1);

    void setVideoFilter(k r1);
}
