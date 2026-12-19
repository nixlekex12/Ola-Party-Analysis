package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class n1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public n1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r15) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r15);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (r1 == null) goto L13;
        JSONObject r4 = r1.optJSONObject("pictxt");
        if (r4 == null) goto L13;
        String r5 = r4.optString("txt");
        String r6 = r4.optString(RemoteMessageConst.Notification.URL);
        String r7 = r4.optString("jump_url");
        String r8 = r4.optString("launch_pkg");
        String r9 = r4.optString("launch_uri");
        String r10 = r4.optString("avatar_url");
        String r11 = r4.optString("user_name");
        String r12 = r4.optString("app_icon_url");
        boolean r13 = r4.optBoolean("use_image_size", false);
        r3.k(r5).j(r15.l()).z0(r15.l()).y0(false).D(com.yy.base.utils.p1.P(r15.m())).B0(r15.n()).l(7).K0(r15.b()).s(r6).y(r7).k0(r10).l0(r11).h0(r12).i0(r13 + "").j0(r9).n(r8);
        if (r15.b() != 10) goto L9;
    L12:
        r3.E(46);
        this.a.c(r15, r15.g(), "", "10");
        goto L13
    L9:
        if (r15.b() == 14) goto L12;
        r3.E(29);
    L13:
        return r3;
    }
}
