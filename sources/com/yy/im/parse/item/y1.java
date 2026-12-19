package com.yy.im.parse.item;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class y1 extends com.yy.im.parse.a {

    @NotNull
    private final com.yy.im.parse.b a;

    public y1(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "ctlCallback");
        this.a = r2;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r7) {
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F();
        if (r7 == null) goto L11;
        JSONObject r1 = (JSONObject) com.yy.hiyo.im.p.c(r7).first;
        JSONObject r2 = r1.optJSONObject(RemoteMessageConst.Notification.CONTENT);
        if (r2 == null) goto L11;
        r0.j(r7.l()).k(com.yy.base.utils.x0.k(R.string.tips_family_notice)).z0(r7.l()).y0(false).D(com.yy.base.utils.p1.P(r7.m())).B0(r7.n()).E(67).K0(r7.b()).I0(com.yy.appbase.account.b.n()).y(r1.optString("jump_url")).k0(r2.optString("rank_type")).l0(String.valueOf(r2.optInt("my_score"))).m0(String.valueOf(r2.optInt("my_member_rank")));
        JSONObject r8 = r2.optJSONObject("lv_info");
        if (r8 == null) goto L11;
        r0.i0(String.valueOf(r8.optInt("rank")));
        r0.j0(String.valueOf(r8.optInt("contribution")));
        r0.o(r8.optInt("lv"));
        JSONObject r9 = r8.optJSONObject("info");
        if (r9 == null) goto L11;
        r0.p(r9.optString("name"));
        r0.A(r9.optLong("member_count"));
        r0.B(r9.optLong("member_limit"));
        r0.H0(r9.optString("avatar"));
    L11:
        return r0;
    }
}
