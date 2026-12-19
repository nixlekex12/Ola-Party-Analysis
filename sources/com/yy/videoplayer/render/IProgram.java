package com.yy.videoplayer.render;

import com.yy.videoplayer.decoder.VideoConstant;

/* JADX INFO: loaded from: classes10.dex */
public interface IProgram {
    boolean checkUpdateMirrorMode(boolean r1);

    void clip(int r1, int r2, int r3, int r4, int r5, int r6, boolean r7);

    void clip(int r1, int r2, int r3, int r4, VideoConstant.ScaleMode r5);

    void drawFrame();

    void enableWaterMarker(boolean r1);

    void flipHorizontal();

    void flipVertical();

    int programType();

    void release();

    void rotation(int r1);

    void useProgram();
}
