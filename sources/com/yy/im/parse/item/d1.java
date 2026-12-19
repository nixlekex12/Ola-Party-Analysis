package com.yy.im.parse.item;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class d1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public d1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r5) {
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r5).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r2 = r0.optJSONObject("notify");
        if (r2 == null) goto L5;
        r1.k(r2.toString()).j(r5.l()).z0(r5.l()).y0(false).D(com.yy.base.utils.p1.P(r5.m())).B0(r5.n()).E(42).l(17).K0(r5.b());
    L5:
        return r1;
    }
}
