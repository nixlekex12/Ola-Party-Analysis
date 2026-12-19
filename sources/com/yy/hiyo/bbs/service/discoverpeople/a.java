package com.yy.hiyo.bbs.service.discoverpeople;

import biz.UserInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.strategy.DiscoverUser;
import net.ihago.base.srv.strategy.GetSharedUsersRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends com.yy.base.datamapper.a<GetSharedUsersRes, DiscoverUser, com.yy.hiyo.bbs.base.bean.c> {
    public a() {
    }

    private final GroupChatClassificationData d(ChannelDetailInfo r2) {
        ChannelInfo r3 = r2.baseInfo;
        int r0 = r3.secondType;
        if (r0 != 0) goto L7;
        r0 = r3.firstType;
    L7:
        return ((l) ServiceManagerProxy.getService(l.class)).Lg(r0);
    }

    @Override // com.yy.base.datamapper.a
    @NotNull
    protected List<com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.base.bean.c>> b() {
        return r.p(new com.yy.base.datamapper.b[]{new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.share.a(), new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.share.b()});
    }

    @Override // com.yy.base.datamapper.a
    public /* bridge */ /* synthetic */ List<com.yy.hiyo.bbs.base.bean.c> c(GetSharedUsersRes r1) {
        return e(r1);
    }

    @NotNull
    public List<com.yy.hiyo.bbs.base.bean.c> e(@NotNull GetSharedUsersRes r15) {
        Intrinsics.checkNotNullParameter(r15, "res");
        ((g0) ServiceManagerProxy.getService(g0.class)).oB(r15.users);
        ArrayList r1 = new ArrayList();
        Iterator<DiscoverUser> r16 = r15.users.iterator();
    L4:
        if (r16.hasNext() == false) goto L31;
        DiscoverUser r2 = r16.next();
        Intrinsics.checkNotNullExpressionValue(r2, "user");
        com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.base.bean.c> r3 = a(r2);
        if (r3 == null) goto L4;
        Long r4 = r2.uid;
        long r5 = com.yy.appbase.account.b.n();
        if (r4 == null) goto L13;
        if (r4.longValue() == r5) goto L4;
    L13:
        List<UserInfo> r6 = r2.channel.users;
        Intrinsics.checkNotNullExpressionValue(r6, "user.channel.users");
        ArrayList r7 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
    L14:
        boolean r9 = true;
        if (r8.hasNext() == false) goto L22;
        Object r10 = r8.next();
        Long r11 = ((UserInfo) r10).uid;
        Intrinsics.checkNotNullExpressionValue(r11, "it.uid");
        if (r11.longValue() > 0) goto L20;
        r9 = false;
    L20:
        if (r9 == false) goto L14;
        r7.add(r10);
        goto L14
    L22:
        ArrayList r12 = new ArrayList(r.w(r7, 10));
        Iterator r13 = r7.iterator();
    L23:
        String r14 = "";
        if (r13.hasNext() == false) goto L30;
        String r17 = ((UserInfo) r13.next()).avatar;
        if (r17 == null) goto L29;
        r14 = r17;
    L29:
        r12.add(r14);
        goto L23
    L30:
        l r18 = (l) ServiceManagerProxy.getService(l.class);
        net.ihago.base.srv.strategy.ChannelInfo r19 = r2.channel;
        ChannelDetailInfo r20 = r18.nL(r19.cinfo, (int) r19.onlines.longValue(), r12);
        Intrinsics.checkNotNullExpressionValue(r20, "channelInfo");
        GroupChatClassificationData r21 = d(r20);
        g0 r22 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r110 = r2.user_info.uid;
        Intrinsics.checkNotNullExpressionValue(r110, "user.user_info.uid");
        UserInfoKS r23 = r22.u3(r110.longValue());
        Intrinsics.checkNotNullExpressionValue(r23, "serviceOf<IUserInfoServi…rInfo(user.user_info.uid)");
        r1.add(r3.b(r2, new Object[]{"", r20, r21, r23}));
        goto L4
    L31:
        return r1;
    }
}
