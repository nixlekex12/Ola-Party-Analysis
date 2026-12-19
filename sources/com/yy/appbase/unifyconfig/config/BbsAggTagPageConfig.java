package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class BbsAggTagPageConfig extends a {

    @Nullable
    private BbsAggTagPageData data;

    public BbsAggTagPageConfig() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.BBS_ADD_TAG_PAGE_CONFIG;
    }

    public final boolean isEnable() {
        BbsAggTagPageData r0 = this.data;
        if (r0 == null) goto L5;
        List<String> r1 = r0.getAppEntryCountry();
    L6:
        if (r1 != null) goto L8;
    L11:
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "not in white,current Country is " + com.yy.appbase.account.b.v(), new Object[0]);
        return false;
    L8:
        if (r1.contains(com.yy.appbase.account.b.v()) == false) goto L11;
        return true;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "configs:" + r5, new Object[0]);
        if (r5 == null) goto L11;
        this.data = (BbsAggTagPageData) com.yy.base.utils.json.a.j(r5, BbsAggTagPageData.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "parse AgeRestrainConfig failed!", e, new Object[0]);
        return;
    }
}
