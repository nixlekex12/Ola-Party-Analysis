package com.tencent.monet.api.module.singleinput;

import com.tencent.monet.api.module.IMonetSingleInputModule;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public interface IMonetVRPanoramaModule extends IMonetSingleInputModule {

    @Retention(RetentionPolicy.SOURCE)
    public @interface MonetVRType {
    }

    void doRotate(float r1, float r2, float r3);

    void setVRType(int r1);
}
