package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class c0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public c0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r8) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r8);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (com.yy.base.logger.m.o() == true) goto L6;
        com.yy.base.logger.m.o();
    L6:
        if (r1.has("OfficialWelcome") == true) goto L8;
    L16:
        return r3;
    L8:
        if (com.yy.base.logger.m.o() == true) goto L10;
        com.yy.base.logger.m.o();
    L10:
        JSONObject r4 = r1.optJSONObject("OfficialWelcome");
        JSONObject r5 = r4.optJSONObject("message_record");
        String r6 = r5.optString("record_id");
        JSONObject r7 = r5.optJSONObject("question");
        long r9 = r7.optLong("id");
        String r10 = r7.optString("category");
        String r11 = r9 + "," + r10 + "," + r6;
        r3.k(r4.optString("text")).j(r8.l()).z0(r8.l()).y0(false).D(com.yy.base.utils.p1.P(r8.m())).B0(r8.n()).l(7).K0(r8.b()).s("").y(r11);
        if (r8.b() != 10) goto L13;
    L14:
        r3.E(21);
    L15:
        this.a.c(r8, r8.g(), "", "3");
        goto L16
    L13:
        if (r8.b() != 14) goto L15;
        goto L14
    }
}
