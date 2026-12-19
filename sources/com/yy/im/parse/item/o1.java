package com.yy.im.parse.item;

import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class o1 extends com.yy.im.parse.a {

    @Nullable
    private final com.yy.im.parse.b a;

    public o1(@Nullable com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r6) {
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F();
        if (r6 == null) goto L9;
        JSONObject r1 = (JSONObject) com.yy.hiyo.im.p.c(r6).first;
        if (r1 == null) goto L9;
        JSONObject r2 = r1.optJSONObject("notify");
        if (r2 == null) goto L9;
        r0.j(r6.l()).z0(r6.l()).y0(false).D(com.yy.base.utils.p1.P(r6.m())).B0(r6.n()).E(76).l(18).K0(r6.b()).I0(com.yy.appbase.account.b.n()).k(r2.toString());
    L9:
        return r0;
    }
}
