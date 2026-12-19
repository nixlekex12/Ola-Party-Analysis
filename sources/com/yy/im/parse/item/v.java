package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class v extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public v(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r17) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r17);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (r1 == null) goto L10;
        JSONObject r4 = r1.optJSONObject("share");
        if (r4 == null) goto L10;
        String r5 = r4.optString(RemoteMessageConst.Notification.URL);
        String r6 = r4.optString("id");
        String r7 = r4.optString("type");
        String r8 = r4.optString("jump_url");
        String r9 = r4.optString("title");
        String r10 = r4.optString("subtitle");
        String r11 = r4.optString(RemoteMessageConst.Notification.CONTENT);
        String r12 = r4.optString("smallUrl");
        int r13 = r4.optInt("source", 0);
        boolean r14 = r4.optBoolean("is_circle");
        String r15 = r4.optString("plugin_id", "");
        if (r4.optBoolean("is_multi_video") == false) goto L9;
        r14 = false;
    L9:
        String r16 = r4.optString("extra");
        String r18 = r4.optString("reverse");
        r3.k(r11).r(r6).s(r5).y(r8).f0(r9).g0(r10).h0(r7).i0(r15).n0(r12).w(r14).n(r16).A0(r18).q(r13).j(r17.l()).z0(r17.l()).y0(false).D(com.yy.base.utils.p1.P(r17.m())).B0(r17.n()).l(1).K0(r17.b()).E(65);
    L10:
        if (r2 != null) goto L12;
    L14:
        this.a.a(r17, "1017", false);
        return r3;
    L12:
        if (r2.has("set_id") == false) goto L14;
        r3.C0(r2.optString("set_id"));
        goto L14
    }
}
