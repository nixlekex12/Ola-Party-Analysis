package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.http.utils.HagoCdnConfigUtils;
import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k5 extends a {
    public k5() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HAGO_CDN_LIST;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("HagoCdnConfig", " hago cdn config = " + r4, new Object[0]);
    L5:
        HagoCdnConfigUtils.Companion.saveDataToLocal(r4);
    }
}
