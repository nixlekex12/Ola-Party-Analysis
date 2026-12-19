package com.yy.mediaframework.opengles;

/* JADX INFO: loaded from: classes9.dex */
public interface IProgram {
    void clip(int r1, int r2, int r3, int r4);

    void drawFrame();

    void enableWaterMarker(boolean r1);

    void flipHorizontal();

    void flipHorizontalWater();

    void flipReset();

    void flipResetWater();

    void flipVertical();

    void flipVerticalWater();

    void prepareInputTextureTransformMatrix(float[] r1);

    int programType();

    void release();

    void rotation(int r1);

    void useProgram();
}
