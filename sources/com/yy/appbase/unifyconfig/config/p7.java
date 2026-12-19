package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class p7 extends a {
    private boolean a;

    public p7() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.MINE_PAGE_FAMILY_ENTRY;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L10;
        this.a = com.yy.base.utils.json.a.f(r3).optBoolean("showEntry", false);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("MinePageFamilyEntryConfig", e);
        return;
    }
}
