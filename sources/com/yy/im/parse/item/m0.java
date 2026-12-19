package com.yy.im.parse.item;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class m0 extends com.yy.im.parse.a {
    public m0(@Nullable com.yy.im.parse.b r1) {
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@NotNull com.yy.hiyo.im.base.o r6) {
        Intrinsics.checkNotNullParameter(r6, "item");
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r6).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        if (r0 == null) goto L7;
        JSONObject r2 = r0.optJSONObject("emoji");
        if (r2 == null) goto L7;
        String r3 = r2.optString("id", "");
        r1.j(r6.l()).z0(r6.l()).y0(false).k(r3).D(com.yy.base.utils.p1.P(r6.m())).B0(r6.n()).l(1).K0(r6.b()).E(101);
    L7:
        return r1;
    }
}
