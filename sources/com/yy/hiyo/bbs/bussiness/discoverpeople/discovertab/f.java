package com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.strategy.EDiscoverType;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.bussiness.discovery.bean.f> {
    public f() {
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ boolean a(DiscoverUser r1) {
        return c(r1);
    }

    @Override // com.yy.base.datamapper.b
    public /* bridge */ /* synthetic */ com.yy.hiyo.bbs.bussiness.discovery.bean.f b(DiscoverUser r1, Object[] r2) {
        return d(r1, r2);
    }

    public boolean c(@NotNull DiscoverUser r8) {
        Intrinsics.checkNotNullParameter(r8, "input");
        String r0 = r8.channel.cinfo.cid;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L27;
        Long r2 = r8.type;
        long r3 = EDiscoverType.DiscoverGroups0.getValue();
        if (r2 != null) goto L14;
    L15:
        Long r4 = r8.type;
        long r5 = EDiscoverType.DiscoverGroups1.getValue();
        if (r4 != null) goto L19;
    L20:
        Long r9 = r8.type;
        long r6 = EDiscoverType.DiscoverGroups2.getValue();
        if (r9 != null) goto L24;
        return false;
    L24:
        if (r9.longValue() != r6) goto L28;
    L25:
        return true;
    L28:
        return false;
    L19:
        if (r4.longValue() == r5) goto L25;
    L14:
        if (r2.longValue() == r3) goto L25;
    L27:
        return false;
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @NotNull
    public com.yy.hiyo.bbs.bussiness.discovery.bean.f d(@NotNull DiscoverUser r25, @NotNull Object... r26) {
        Intrinsics.checkNotNullParameter(r25, "input");
        Intrinsics.checkNotNullParameter(r26, "params");
        Long r2 = r25.type;
        long r3 = EDiscoverType.DiscoverGroups0.getValue();
        if (r2 != null) goto L6;
    L8:
        long r4 = EDiscoverType.DiscoverGroups1.getValue();
        if (r2 != null) goto L12;
    L14:
        long r5 = EDiscoverType.DiscoverGroups2.getValue();
        if (r2 != null) goto L18;
    L20:
        int r14 = 0;
    L21:
        Object r6 = r26[1];
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.ChannelDetailInfo");
        ChannelDetailInfo r10 = (ChannelDetailInfo) r6;
        Object r7 = r26[2];
        if ((r7 instanceof GroupChatClassificationData) == false) goto L24;
        GroupChatClassificationData r8 = (GroupChatClassificationData) r7;
    L25:
        GroupChatClassificationData r11 = r8;
        Long r9 = r25.channel.group_members;
        Intrinsics.checkNotNullExpressionValue(r9, "input.channel.group_members");
        long r12 = r9.longValue();
        Object r13 = r26[3];
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
        UserInfoKS r15 = (UserInfoKS) r13;
        String r16 = r25.reason;
        if (r16 != null) goto L28;
        String r17 = "";
    L29:
        String r18 = r25.distance;
        if (r18 != null) goto L32;
        String r19 = "";
    L33:
        Boolean r20 = r25.online;
        if (r20 != null) goto L36;
        boolean r110 = false;
    L37:
        Long r21 = r25.type;
        Intrinsics.checkNotNullExpressionValue(r21, "input.type");
        long r111 = r21.longValue();
        Object r1 = r26[0];
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        Long r0 = r25.offline_at;
        Intrinsics.checkNotNullExpressionValue(r0, "input.offline_at");
        return new com.yy.hiyo.bbs.bussiness.discovery.bean.f(r10, r11, r12, r14, r15, r17, r19, r110, r111, (String) r1, r0.longValue());
    L36:
        r110 = r20.booleanValue();
        goto L37
    L32:
        r19 = r18;
        goto L33
    L28:
        r17 = r16;
        goto L29
    L24:
        r8 = null;
        goto L25
    L18:
        if (r2.longValue() != r5) goto L20;
        r14 = 3;
        goto L21
    L12:
        if (r2.longValue() != r4) goto L14;
        r14 = 1;
        goto L21
    L6:
        if (r2.longValue() != r3) goto L8;
        r14 = 2;
        goto L21
    }
}
