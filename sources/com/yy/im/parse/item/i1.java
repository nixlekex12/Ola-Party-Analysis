package com.yy.im.parse.item;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class i1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public i1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r6) {
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r6).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r2 = r0.optJSONObject("click");
        if (r2 == null) goto L5;
        r1.j(r6.l()).z0(r6.l()).D(com.yy.base.utils.p1.P(r6.m())).B0(r6.n()).E(38).K0(r6.b()).y0(false).k(r2.optString("txt")).I0(r2.optLong("uid")).J0(r2.optString("nick")).n(r2.optString("other_nick")).H0(r2.optString("avatar")).f(r2.optInt("bind"));
    L5:
        return r1;
    }
}
