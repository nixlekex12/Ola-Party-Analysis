package com.yy.im.parse.item;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class j extends com.yy.im.parse.a {
    public j() {
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r9) {
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r9).first;
        if (r0 != null) goto L5;
        return null;
    L5:
        com.yy.hiyo.im.base.data.f r2 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r1 = r0.optJSONObject("friendguide");
        if (r1 != null) goto L9;
        return null;
    L9:
        if (r1.has("txt") == true) goto L11;
        return null;
    L11:
        com.yy.hiyo.im.base.data.f r3 = r2.k(r1.optString("txt")).j(r9.l()).z0(r9.l());
        if (r9.b() != com.yy.appbase.account.b.n()) goto L14;
        boolean r4 = true;
    L15:
        r3.y0(r4).D(com.yy.base.utils.p1.P(r9.m())).B0(r9.n()).l(1).K0(r9.b()).E(40);
        return r2;
    L14:
        r4 = false;
        goto L15
    }
}
