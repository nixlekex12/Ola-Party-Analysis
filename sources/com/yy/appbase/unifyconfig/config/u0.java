package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 extends a {

    @Nullable
    private BeautyIntensityConfigData a;

    public u0() {
    }

    @Nullable
    public final BeautyIntensityConfigData a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.BEAUTY_INTENSITY_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (CommonExtensionsKt.k(r2) == false) goto L6;
        this.a = (BeautyIntensityConfigData) com.yy.base.utils.json.a.j(r2, BeautyIntensityConfigData.class);
        return;
    }
}
