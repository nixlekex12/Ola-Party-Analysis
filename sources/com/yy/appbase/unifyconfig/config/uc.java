package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class uc extends a {
    private vc a;

    public uc() {
    }

    @Nullable
    public final vc a() {
        vc r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 != null) goto L8;
        Intrinsics.x("mData");
        goto L7
    L8:
        return r0;
    L7:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.USER_NATION_FLAG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l("UserNationFlagConfig", "configs %s", new Object[]{r5});
        if (r5 == null) goto L11;
        Object r6 = com.yy.base.utils.json.a.j(r5, vc.class);     // Catch: Exception -> L6
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(it, User…tionFlagData::class.java)");     // Catch: Exception -> L6
        this.a = (vc) r6;     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("UserNationFlagConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
        return;
    }
}
