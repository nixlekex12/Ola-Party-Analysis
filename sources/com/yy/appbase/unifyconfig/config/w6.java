package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w6 extends a {
    private x6 a;

    public w6() {
    }

    @Nullable
    public final x6 a() {
        x6 r0 = this.a;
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
        return BssCode.KTV_WORKS_SAVE_ENTRANCE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L10;
        Object r4 = com.yy.base.utils.json.a.j(r3, x6.class);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r4, "parseJsonObject(it, KtvW…EntranceData::class.java)");     // Catch: Exception -> L5
        this.a = (x6) r4;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("KtvWorksEntranceConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
        return;
    }
}
