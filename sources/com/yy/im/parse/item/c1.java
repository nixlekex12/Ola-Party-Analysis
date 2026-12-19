package com.yy.im.parse.item;

import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class c1 extends com.yy.im.parse.a {
    public c1() {
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r10) {
        if (r10 != null) goto L5;
        return null;
    L5:
        JSONObject r1 = (JSONObject) com.yy.hiyo.im.p.c(r10).first;
        if (r1 != null) goto L8;
        return null;
    L8:
        JSONObject r2 = r1.optJSONObject("post");
        if (r2 != null) goto L11;
        return null;
    L11:
        String r0 = r2.optString("post_id", "");
        long r3 = r2.optLong("author", 0);
        String r5 = r2.optString("sender_nick", "");
        String r4 = r2.optString("receiver_nick", "");
        com.yy.hiyo.im.base.data.f r6 = com.yy.hiyo.im.base.data.f.F();
        r6.j(r10.l()).z0(r10.l()).y0(false).D(com.yy.base.utils.p1.P(r10.m())).B0(r10.n()).K0(r10.b()).f0(r5).g0(r4).I0(r3).O(r0).l(1).E(69).g();
        return r6;
    }
}
