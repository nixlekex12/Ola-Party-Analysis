package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class w extends com.yy.im.parse.a {
    public w(com.yy.im.parse.b r1) {
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r5) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r5);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (r1 == null) goto L7;
        JSONObject r4 = r1.optJSONObject("bigemoji");
        if (r4 == null) goto L7;
        r3.k(r4.optString("id")).j(r5.l()).z0(r5.l()).y0(false).D(com.yy.base.utils.p1.P(r5.m())).B0(r5.n()).l(15).K0(r5.b()).E(43);
    L7:
        return r3;
    }
}
