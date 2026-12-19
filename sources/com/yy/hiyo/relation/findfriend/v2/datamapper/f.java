package com.yy.hiyo.relation.findfriend.v2.datamapper;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.e0;
import ikxd.apigateway.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements com.yy.base.datamapper.d<UserInfo, e0> {
    public f() {
    }

    private final String c(UserInfo r6) {
        Boolean r0 = r6.friend_type.is_addrlist;
        Intrinsics.checkNotNullExpressionValue(r0, "input.friend_type.is_addrlist");
        String r1 = "";
        if (r0.booleanValue() == false) goto L10;
        Object[] r3 = new Object[1];
        String r7 = r6.friend_type.addr_nick;
        if (r7 == null) goto L8;
        r1 = r7;
    L8:
        r3[0] = r1;
        String r8 = x0.l(R.string.tips_find_friend_contacts_friend, r3);
        String r2 = "getString(\n             …k.orEmpty()\n            )";
    L9:
        Intrinsics.checkNotNullExpressionValue(r8, r2);
        return r8;
    L10:
        Boolean r4 = r6.friend_type.is_facebook;
        Intrinsics.checkNotNullExpressionValue(r4, "input.friend_type.is_facebook");
        if (r4.booleanValue() == false) goto L17;
        Object[] r5 = new Object[1];
        String r9 = r6.friend_type.facebook_nick;
        if (r9 == null) goto L16;
        r1 = r9;
    L16:
        r5[0] = r1;
        r8 = x0.l(R.string.tips_find_friend_fb_friend, r5);
        r2 = "getString(R.string.tips_….facebook_nick.orEmpty())";
        goto L9
    L17:
        Boolean r10 = r6.friend_type.is_zalo;
        Intrinsics.checkNotNullExpressionValue(r10, "input.friend_type.is_zalo");
        if (r10.booleanValue() == false) goto L24;
        Object[] r11 = new Object[1];
        String r12 = r6.friend_type.zalo_nick;
        if (r12 == null) goto L23;
        r1 = r12;
    L23:
        r11[0] = r1;
        r8 = x0.l(R.string.tips_find_friend_zalo_friend, r11);
        r2 = "getString(R.string.tips_…type.zalo_nick.orEmpty())";
        goto L9
    L24:
        r8 = x0.k(R.string.tips_find_friend_hago_friend);
        r2 = "getString(R.string.tips_find_friend_hago_friend)";
        goto L9
    }

    @Override // com.yy.base.datamapper.d
    public /* bridge */ /* synthetic */ e0 a(UserInfo r1) {
        return b(r1);
    }

    @NotNull
    public e0 b(@NotNull UserInfo r8) {
        Intrinsics.checkNotNullParameter(r8, "input");
        com.yy.hiyo.relation.findfriend.v2.data.c.a r0 = new com.yy.hiyo.relation.findfriend.v2.data.c.a();
        Long r1 = r8.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "input.uid");
        r0.r(r1.longValue());
        String r2 = r8.avatar;
        String r3 = "";
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r0.n(r2);
        String r4 = r8.nick;
        if (r4 == null) goto L9;
        r3 = r4;
    L9:
        r0.p(r3);
        r0.o(c(r8));
        Boolean r5 = r8.party_status.online;
        boolean r6 = false;
        if (r5 != null) goto L12;
        boolean r7 = false;
    L13:
        r0.q(r7);
        Boolean r9 = r8.friend_type.is_addrlist;
        Intrinsics.checkNotNullExpressionValue(r9, "input.friend_type.is_addrlist");
        r0.e(r9.booleanValue());
        Boolean r10 = r8.friend_type.is_facebook;
        Intrinsics.checkNotNullExpressionValue(r10, "input.friend_type.is_facebook");
        r0.f(r10.booleanValue());
        Boolean r11 = r8.friend_type.is_zalo;
        Intrinsics.checkNotNullExpressionValue(r11, "input.friend_type.is_zalo");
        r0.h(r11.booleanValue());
        Long r12 = r8.bHagoFriend;
        if (r12 != null) goto L17;
    L19:
        r0.g(r6);
        return r0;
    L17:
        if (r12.longValue() != 1) goto L19;
        r6 = true;
        goto L19
    L12:
        Intrinsics.checkNotNullExpressionValue(r5, "input.party_status.online ?: false");
        r7 = r5.booleanValue();
        goto L13
    }
}
