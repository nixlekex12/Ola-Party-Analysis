package com.tencent.monet.api.module.singleinput;

import com.tencent.monet.api.module.IMonetSingleInputModule;

/* JADX INFO: loaded from: classes4.dex */
public interface IMonetGaussianBlurVideoOverlayModule extends IMonetSingleInputModule {
    void setBlurBackgroundSize(int r1, int r2);

    void setBlurRect(float r1, float r2, float r3, float r4);

    void setOverlayRect(float r1, float r2, float r3, float r4);
}
