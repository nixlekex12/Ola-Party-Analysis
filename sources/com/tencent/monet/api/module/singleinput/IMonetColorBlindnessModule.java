package com.tencent.monet.api.module.singleinput;

import androidx.annotation.NonNull;
import com.tencent.monet.api.module.IMonetSingleInputModule;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public interface IMonetColorBlindnessModule extends IMonetSingleInputModule {

    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorBlindnessMode {
    }

    void setColorBlindnessMode(String r1);

    void setLutPath(@NonNull String r1);
}
