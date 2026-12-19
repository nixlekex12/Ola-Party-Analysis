package com.yy.im.parse.item;

import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class i extends com.yy.im.parse.a {

    @Nullable
    private final com.yy.im.parse.b a;

    public i(@Nullable com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r8) {
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F();
        if (r8 == null) goto L7;
        Pair<JSONObject, JSONObject> r1 = com.yy.hiyo.im.p.c(r8);
        JSONObject r2 = (JSONObject) r1.first;
        JSONObject r3 = (JSONObject) r1.second;
        if (r2 == null) goto L7;
        String r4 = r2.getString(RemoteMessageConst.Notification.CHANNEL_ID);
        String r5 = r2.getString("channelName");
        String r6 = r2.getString("gid");
        r0.j(r8.l()).z0(r8.l()).y0(false).D(com.yy.base.utils.p1.P(r8.m())).B0(r8.n()).E(73).K0(r8.b()).I0(com.yy.appbase.account.b.n()).t0(r4).r(r6).u0(r5).k(r8.d());
    L7:
        return r0;
    }
}
