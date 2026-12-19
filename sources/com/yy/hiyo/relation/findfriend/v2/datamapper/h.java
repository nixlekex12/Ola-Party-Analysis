package com.yy.hiyo.relation.findfriend.v2.datamapper;

import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.e0;
import ikxd.apigateway.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements com.yy.base.datamapper.d<UserInfo, e0> {
    public h() {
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
    public e0 b(@NotNull UserInfo r14) {
        Intrinsics.checkNotNullParameter(r14, "input");
        boolean r8 = true;
        String r10 = "";
        if (Intrinsics.c(r14.party_status.plugin, "multivideo") == false) goto L5;
    L70:
        com.yy.hiyo.relation.findfriend.v2.data.c.a r0 = new com.yy.hiyo.relation.findfriend.v2.data.c.a();
        Long r11 = r14.uid;
        Intrinsics.checkNotNullExpressionValue(r11, "input.uid");
        r0.r(r11.longValue());
        String r7 = r14.avatar;
        if (r7 != null) goto L73;
        r7 = "";
    L73:
        r0.n(r7);
        String r9 = r14.nick;
        if (r9 == null) goto L77;
        r10 = r9;
    L77:
        r0.p(r10);
        r0.o(c(r14));
        Boolean r12 = r14.party_status.online;
        if (r12 != null) goto L80;
        boolean r1 = false;
    L81:
        r0.q(r1);
        Boolean r2 = r14.friend_type.is_addrlist;
        Intrinsics.checkNotNullExpressionValue(r2, "input.friend_type.is_addrlist");
        r0.e(r2.booleanValue());
        Boolean r3 = r14.friend_type.is_facebook;
        Intrinsics.checkNotNullExpressionValue(r3, "input.friend_type.is_facebook");
        r0.f(r3.booleanValue());
        Boolean r4 = r14.friend_type.is_zalo;
        Intrinsics.checkNotNullExpressionValue(r4, "input.friend_type.is_zalo");
        r0.h(r4.booleanValue());
        Long r15 = r14.bHagoFriend;
        com.yy.hiyo.relation.findfriend.v2.data.f r5 = r0;
        if (r15 == null) goto L87;
        com.yy.hiyo.relation.findfriend.v2.data.f r6 = r0;
        r5 = r0;
        if (r15.longValue() != 1) goto L87;
    L88:
        r6.g(r8);
        return r6;
    L87:
        r8 = false;
        r6 = r5;
        goto L88
    L80:
        Intrinsics.checkNotNullExpressionValue(r12, "input.party_status.online ?: false");
        r1 = r12.booleanValue();
        goto L81
    L5:
        if (Intrinsics.c(r14.party_status.plugin, "pickme") == true) goto L70;
        if (Intrinsics.c(r14.party_status.plugin, "base") == true) goto L70;
        if (CommonExtensionsKt.k(r14.party_status.plugin) == false) goto L30;
        com.yy.hiyo.relation.findfriend.v2.data.a.C2285a r13 = new com.yy.hiyo.relation.findfriend.v2.data.a.C2285a();
        Long r16 = r14.uid;
        Intrinsics.checkNotNullExpressionValue(r16, "input.uid");
        r13.t(r16.longValue());
        String r17 = r14.avatar;
        if (r17 != null) goto L14;
        r17 = "";
    L14:
        r13.o(r17);
        String r18 = r14.nick;
        if (r18 != null) goto L17;
        r18 = "";
    L17:
        r13.r(r18);
        String r19 = r14.party_status.cid;
        if (r19 != null) goto L20;
        r19 = "";
    L20:
        r13.p(r19);
        String r20 = r14.party_status.plugin;
        if (r20 == null) goto L24;
        r10 = r20;
    L24:
        r13.s(r10);
        String r21 = r14.cid_name;
        Intrinsics.checkNotNullExpressionValue(r21, "input.cid_name");
        r13.q(r21);
        Boolean r22 = r14.friend_type.is_addrlist;
        Intrinsics.checkNotNullExpressionValue(r22, "input.friend_type.is_addrlist");
        r13.e(r22.booleanValue());
        Boolean r23 = r14.friend_type.is_facebook;
        Intrinsics.checkNotNullExpressionValue(r23, "input.friend_type.is_facebook");
        r13.f(r23.booleanValue());
        Boolean r24 = r14.friend_type.is_zalo;
        Intrinsics.checkNotNullExpressionValue(r24, "input.friend_type.is_zalo");
        r13.h(r24.booleanValue());
        Long r110 = r14.bHagoFriend;
        r5 = r13;
        if (r110 == null) goto L87;
        r6 = r13;
        r5 = r13;
        if (r110.longValue() != 1) goto L87;
    L30:
        String r25 = r14.party_status.plugin;
        if (r25 != null) goto L33;
    L36:
        boolean r26 = true;
    L37:
        if (r26 == true) goto L39;
    L53:
        com.yy.hiyo.relation.findfriend.v2.data.c.a r27 = new com.yy.hiyo.relation.findfriend.v2.data.c.a();
        Long r111 = r14.uid;
        Intrinsics.checkNotNullExpressionValue(r111, "input.uid");
        r27.r(r111.longValue());
        String r28 = r14.avatar;
        if (r28 != null) goto L56;
        r28 = "";
    L56:
        r27.n(r28);
        String r29 = r14.nick;
        if (r29 == null) goto L60;
        r10 = r29;
    L60:
        r27.p(r10);
        r27.o(c(r14));
        Boolean r30 = r14.party_status.online;
        if (r30 != null) goto L63;
        boolean r31 = false;
    L64:
        r27.q(r31);
        Boolean r32 = r14.friend_type.is_addrlist;
        Intrinsics.checkNotNullExpressionValue(r32, "input.friend_type.is_addrlist");
        r27.e(r32.booleanValue());
        Boolean r33 = r14.friend_type.is_facebook;
        Intrinsics.checkNotNullExpressionValue(r33, "input.friend_type.is_facebook");
        r27.f(r33.booleanValue());
        Boolean r34 = r14.friend_type.is_zalo;
        Intrinsics.checkNotNullExpressionValue(r34, "input.friend_type.is_zalo");
        r27.h(r34.booleanValue());
        Long r112 = r14.bHagoFriend;
        r5 = r27;
        if (r112 == null) goto L87;
        r6 = r27;
        r5 = r27;
        if (r112.longValue() != 1) goto L87;
    L63:
        Intrinsics.checkNotNullExpressionValue(r30, "input.party_status.online ?: false");
        r31 = r30.booleanValue();
        goto L64
    L39:
        if (CommonExtensionsKt.k(r14.party_status.gid) == false) goto L53;
        com.yy.hiyo.relation.findfriend.v2.data.b.a r35 = new com.yy.hiyo.relation.findfriend.v2.data.b.a();
        Long r36 = r14.uid;
        Intrinsics.checkNotNullExpressionValue(r36, "input.uid");
        r35.p(r36.longValue());
        String r37 = r14.avatar;
        if (r37 != null) goto L43;
        r37 = "";
    L43:
        r35.m(r37);
        String r38 = r14.nick;
        if (r38 == null) goto L47;
        r10 = r38;
    L47:
        r35.o(r10);
        String r39 = r14.party_status.gid;
        Intrinsics.checkNotNullExpressionValue(r39, "input.party_status.gid");
        r35.n(r39);
        Boolean r40 = r14.friend_type.is_addrlist;
        Intrinsics.checkNotNullExpressionValue(r40, "input.friend_type.is_addrlist");
        r35.e(r40.booleanValue());
        Boolean r41 = r14.friend_type.is_facebook;
        Intrinsics.checkNotNullExpressionValue(r41, "input.friend_type.is_facebook");
        r35.f(r41.booleanValue());
        Boolean r42 = r14.friend_type.is_zalo;
        Intrinsics.checkNotNullExpressionValue(r42, "input.friend_type.is_zalo");
        r35.h(r42.booleanValue());
        Long r113 = r14.bHagoFriend;
        r5 = r35;
        if (r113 == null) goto L87;
        r6 = r35;
        r5 = r35;
        if (r113.longValue() != 1) goto L87;
    L33:
        if (kotlin.text.h.C(r25) == true) goto L36;
        r26 = false;
        goto L37
    }
}
