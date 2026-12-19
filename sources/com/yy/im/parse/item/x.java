package com.yy.im.parse.item;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class x extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public x(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r7) {
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r7).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r2 = r0.optJSONObject("guide");
        String r3 = r2.optString("txt");
        String r4 = r2.optString("image");
        int r5 = r2.optInt("bind");
        r1.k(r3).j(r7.l()).z0(r7.l()).y0(false).D(com.yy.base.utils.p1.P(r7.m())).B0(r7.n()).E(39).K0(r7.b()).s(r4).f(r5);
        return r1;
    }
}
