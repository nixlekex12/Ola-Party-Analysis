package com.yy.im.parse.item;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class t extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public t(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r7) {
        JSONObject r1 = (JSONObject) com.yy.hiyo.im.p.c(r7).first;
        com.yy.hiyo.im.base.data.f r2 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r3 = r1.optJSONObject("notify");
        if (r3 == null) goto L5;
        r2.k(r3.toString()).j(r7.l()).z0(r7.l()).y0(false).D(com.yy.base.utils.p1.P(r7.m())).B0(r7.n()).E(42).l(16).K0(r7.b());
    L5:
        String r4 = r7.h();
        if (TextUtils.isEmpty(r4) == false) goto L16;
    L14:
        return r2;
    L16:
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: JSONException -> L12
        String r6 = r5.optString("push_source");     // Catch: JSONException -> L12
        if (r5.has("display_front") == false) goto L10;
        boolean r0 = r5.optBoolean("display_front");     // Catch: JSONException -> L12
        this.a.a(r7, r6, r0);     // Catch: JSONException -> L12
    L15:
        goto L14
    L10:
        this.a.a(r7, r6, false);     // Catch: JSONException -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("MsgInnerBbsFollowNotice", e);
        goto L14
    }
}
