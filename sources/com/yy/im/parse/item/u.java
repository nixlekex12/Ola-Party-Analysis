package com.yy.im.parse.item;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class u extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public u(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r10) {
        JSONObject r1 = (JSONObject) com.yy.hiyo.im.p.c(r10).first;
        com.yy.hiyo.im.base.data.f r2 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r3 = r1.optJSONObject("post");
        com.yy.base.logger.m.l("MsgInnerBbsNotice", "parseMsg %s", new Object[]{r3.toString()});
        r2.k(r3.toString()).j(r10.l()).z0(r10.l()).y0(false).D(com.yy.base.utils.p1.P(r10.m())).B0(r10.n()).E(42).K0(r10.b());
        String r4 = r10.h();
    L11:
        e = move-exception;
        com.yy.base.logger.m.d("MsgInnerBbsNotice", "MsgInnerBbsNotice error:%s", new Object[]{r4});
        com.yy.base.logger.m.e("MsgInnerBbsNotice", e);
    L14:
        if (com.yy.im.utils.a.a() == false) goto L16;
        com.yy.im.utils.a.b(false);
    L16:
        return r2;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: JSONException -> L11
        String r7 = r5.optString("push_source");     // Catch: JSONException -> L11
        if (r5.has("display_front") == false) goto L8;
        this.a.a(r10, r7, r5.optBoolean("display_front"));     // Catch: JSONException -> L11
    L9:
        r2.D0(Integer.parseInt(r7));     // Catch: JSONException -> L11
        goto L14
    L8:
        this.a.a(r10, r7, false);     // Catch: JSONException -> L11
        goto L9
    }
}
