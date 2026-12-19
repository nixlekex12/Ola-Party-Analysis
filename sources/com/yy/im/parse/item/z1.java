package com.yy.im.parse.item;

import android.util.Pair;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class z1 extends com.yy.im.parse.a {

    @Nullable
    private final com.yy.im.parse.b a;

    public z1(@Nullable com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r6) {
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F();
        if (r6 == null) goto L7;
        Pair<JSONObject, JSONObject> r1 = com.yy.hiyo.im.p.c(r6);
        JSONObject r2 = (JSONObject) r1.first;
        JSONObject r3 = (JSONObject) r1.second;
        if (r2 == null) goto L7;
        r0.j(r6.l()).z0(r6.l()).y0(false).D(com.yy.base.utils.p1.P(r6.m())).B0(r6.n()).E(72).K0(r6.b()).I0(com.yy.appbase.account.b.n()).n(r2.toString());
    L7:
        return r0;
    }
}
