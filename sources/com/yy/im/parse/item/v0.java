package com.yy.im.parse.item;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class v0 extends com.yy.im.parse.a {
    public v0(@Nullable com.yy.im.parse.b r1) {
    }

    private final void b(com.yy.hiyo.im.base.data.f r2, a r3) {
        r2.k(r3.b()).s(r3.d()).f0(r3.c()).g0(r3.a());
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@NotNull com.yy.hiyo.im.base.o r7) {
        Intrinsics.checkNotNullParameter(r7, "item");
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r7).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        if (r0 == null) goto L7;
        JSONObject r2 = r0.optJSONObject("coupleMsg");
        if (r2 == null) goto L7;
        a r3 = new a();
        String r4 = r2.optString(RemoteMessageConst.Notification.URL, "");
        Intrinsics.checkNotNullExpressionValue(r4, "contentJson.optString(\"url\", \"\")");
        r3.h(r4);
        String r5 = r2.optString("title", "");
        Intrinsics.checkNotNullExpressionValue(r5, "contentJson.optString(\"title\", \"\")");
        r3.g(r5);
        String r6 = r2.optString(RemoteMessageConst.Notification.CONTENT, "");
        Intrinsics.checkNotNullExpressionValue(r6, "contentJson.optString(\"content\", \"\")");
        r3.f(r6);
        String r8 = r2.optString("button", "");
        Intrinsics.checkNotNullExpressionValue(r8, "contentJson.optString(\"button\", \"\")");
        r3.e(r8);
        r1.j(r7.l()).z0(r7.l()).y0(false).D(com.yy.base.utils.p1.P(r7.m())).B0(r7.n()).l(1).K0(r7.b()).E(81);
        Intrinsics.checkNotNullExpressionValue(r1, "messageBuilder");
        b(r1, r3);
    L7:
        return r1;
    }
}
