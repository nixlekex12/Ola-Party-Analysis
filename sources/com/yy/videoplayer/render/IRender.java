package com.yy.videoplayer.render;

import android.graphics.Bitmap;
import com.yy.videoplayer.decoder.VideoConstant;

/* JADX INFO: loaded from: classes10.dex */
public interface IRender {
    boolean checkUpdateMirrorMode(boolean r1);

    void clip(int r1, int r2, int r3, int r4, int r5, int r6, boolean r7);

    void clip(int r1, int r2, int r3, int r4, VideoConstant.ScaleMode r5);

    void flipHorizontal();

    void flipVertical();

    int prepareInputBackgroundTexture(Bitmap r1, int r2, int r3);

    boolean prepareInputImageData(YMFImageBuffer r1);

    boolean prepareInputTexture(YMFTexture r1);

    boolean prepareOutputTexture(YMFTexture r1);

    void prepareWaterTexture(YMFTexture r1);

    void release();

    void render();

    void rotate(int r1);
}
