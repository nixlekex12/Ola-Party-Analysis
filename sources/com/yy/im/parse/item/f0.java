package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class f0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public f0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r7) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r7);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        String r4 = r1.optJSONObject("em").optString("txt");
        int r5 = r1.optJSONObject("em").optInt("type");
        r3.k(r4).j(r7.l()).z0(r7.l()).y0(false).D(com.yy.base.utils.p1.P(r7.m())).B0(r7.n()).l(1).K0(r7.b()).E(14).f0(String.valueOf(r5)).g0(String.valueOf(0));
        this.a.c(r7, r7.g(), "", "10");
        return r3;
    }
}
