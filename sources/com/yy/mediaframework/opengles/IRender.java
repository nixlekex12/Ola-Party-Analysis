package com.yy.mediaframework.opengles;

import com.yy.mediaframework.model.YMFImageBuffer;

/* JADX INFO: loaded from: classes9.dex */
public interface IRender {
    void clip(int r1, int r2, int r3, int r4);

    void flipHorizontal();

    void flipHorizontalWater();

    void flipReset();

    void flipResetWater();

    void flipVertical();

    void flipVerticalWater();

    boolean prepareInputImageData(YMFImageBuffer r1);

    boolean prepareInputTexture(YMFTexture r1);

    boolean prepareInputTextureTransformMatrix(float[] r1);

    boolean prepareOutputTexture(YMFTexture r1);

    void prepareWaterTexture(YMFTexture r1);

    void release();

    void render();

    void rotate(int r1);
}
