package com.yy.hiyo.bbs.service.discoverpeople;

import biz.UserInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.bbs.bussiness.discovery.bean.m;
import com.yy.hiyo.bbs.bussiness.discovery.bean.p;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.CityTab;
import net.ihago.bbs.srv.mgr.CityUser;
import net.ihago.bbs.srv.mgr.DiscoverPeopleRes;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import net.ihago.bbs.srv.mgr.MakeFriendsBCTab;
import net.ihago.bbs.srv.mgr.SelfieTagTab;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f extends com.yy.base.datamapper.a<DiscoverPeopleRes, DiscoverUser, com.yy.hiyo.bbs.base.bean.c> {
    public f() {
    }

    private final GroupChatClassificationData d(ChannelDetailInfo r2) {
        ChannelInfo r3 = r2.baseInfo;
        int r0 = r3.secondType;
        if (r0 != 0) goto L7;
        r0 = r3.firstType;
    L7:
        return ((l) ServiceManagerProxy.getService(l.class)).Lg(r0);
    }

    private final p e(DiscoverPeopleRes r3) {
        MakeFriendsBCTab r0 = r3.make_friends_bc_tab;
        if (r0 == null) goto L7;
        List<UserInfo> r1 = r0.users;
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(!r1.isEmpty());
    L9:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L12;
        MakeFriendsBCTab r4 = r3.make_friends_bc_tab;
        Intrinsics.checkNotNullExpressionValue(r4, "res.make_friends_bc_tab");
        return new p(r4);
    L12:
        return null;
    L7:
        r2 = null;
        goto L9
    }

    private final com.yy.hiyo.bbs.bussiness.discovery.bean.l f(DiscoverPeopleRes r3) {
        CityTab r0 = r3.city_tab;
        if (r0 == null) goto L7;
        String r1 = r0.city;
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(!kotlin.text.h.C(r1));
    L9:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L20;
        CityTab r4 = r3.city_tab;
        if (r4 == null) goto L15;
        List<CityUser> r5 = r4.city_users;
        if (r5 == null) goto L15;
        Boolean r6 = Boolean.valueOf(!r5.isEmpty());
    L17:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L21;
        CityTab r7 = r3.city_tab;
        Intrinsics.checkNotNullExpressionValue(r7, "res.city_tab");
        return new com.yy.hiyo.bbs.bussiness.discovery.bean.l(r7);
    L21:
        return null;
    L15:
        r6 = null;
        goto L17
    L20:
        return null;
    L7:
        r2 = null;
        goto L9
    }

    private final m g(DiscoverPeopleRes r4) {
        SelfieTagTab r0 = r4.tag_tab;
        if (r0 == null) goto L5;
        Tag r2 = r0.tag;
    L6:
        if (r2 == null) goto L16;
        if (r0 == null) goto L11;
        List<UserInfo> r1 = r0.users;
        if (r1 == null) goto L11;
        Boolean r3 = Boolean.valueOf(!r1.isEmpty());
    L13:
        if (com.yy.appbase.extension.a.a(r3) == false) goto L17;
        SelfieTagTab r5 = r4.tag_tab;
        Intrinsics.checkNotNullExpressionValue(r5, "res.tag_tab");
        return new m(r5);
    L17:
        return null;
    L11:
        r3 = null;
        goto L13
    L16:
        return null;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.base.datamapper.a
    @NotNull
    protected List<com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.base.bean.c>> b() {
        return r.p(new com.yy.base.datamapper.b[]{new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.c(), new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.f(), new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.d(), new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.g(), new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.a(), new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.e(), new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.b(), new com.yy.hiyo.bbs.bussiness.discoverpeople.discovertab.h()});
    }

    @Override // com.yy.base.datamapper.a
    public /* bridge */ /* synthetic */ List<com.yy.hiyo.bbs.base.bean.c> c(DiscoverPeopleRes r1) {
        return h(r1);
    }

    @NotNull
    public List<com.yy.hiyo.bbs.base.bean.c> h(@NotNull DiscoverPeopleRes r20) {
        Intrinsics.checkNotNullParameter(r20, "res");
        ((g0) ServiceManagerProxy.getService(g0.class)).Dz(r20.users);
        ArrayList r3 = new ArrayList();
        String r4 = r20.token;
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        Iterator<DiscoverUser> r6 = r20.users.iterator();
    L7:
        if (r6.hasNext() == false) goto L27;
        DiscoverUser r7 = r6.next();
        Intrinsics.checkNotNullExpressionValue(r7, "user");
        com.yy.base.datamapper.b<DiscoverUser, com.yy.hiyo.bbs.base.bean.c> r9 = a(r7);
        if (r9 == null) goto L7;
        List<UserInfo> r10 = r7.channel.users;
        Intrinsics.checkNotNullExpressionValue(r10, "user.channel.users");
        ArrayList r11 = new ArrayList();
        Iterator<T> r12 = r10.iterator();
    L12:
        boolean r13 = false;
        if (r12.hasNext() == false) goto L19;
        Object r14 = r12.next();
        Long r15 = ((UserInfo) r14).uid;
        Intrinsics.checkNotNullExpressionValue(r15, "it.uid");
        if (r15.longValue() <= 0) goto L17;
        r13 = true;
    L17:
        if (r13 == false) goto L12;
        r11.add(r14);
        goto L12
    L19:
        ArrayList r16 = new ArrayList(r.w(r11, 10));
        Iterator r17 = r11.iterator();
    L21:
        if (r17.hasNext() == false) goto L26;
        String r18 = ((UserInfo) r17.next()).avatar;
        if (r18 != null) goto L25;
        r18 = "";
    L25:
        r16.add(r18);
        goto L21
    L26:
        l r19 = (l) ServiceManagerProxy.getService(l.class);
        Channel r110 = r7.channel;
        ChannelDetailInfo r8 = r19.nL(r110.cinfo, (int) r110.onlines.longValue(), r16);
        Intrinsics.checkNotNullExpressionValue(r8, "channelInfo");
        GroupChatClassificationData r21 = d(r8);
        g0 r111 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r112 = r7.user.uid;
        Intrinsics.checkNotNullExpressionValue(r112, "user.user.uid");
        UserInfoKS r113 = r111.u3(r112.longValue());
        Intrinsics.checkNotNullExpressionValue(r113, "serviceOf<IUserInfoServi…etUserInfo(user.user.uid)");
        r3.add(r9.b(r7, new Object[]{r4, r8, r21, r113}));
        goto L7
    L27:
        com.yy.hiyo.bbs.bussiness.discovery.bean.l r2 = f(r20);
        if (r2 == null) goto L33;
        Long r5 = r20.city_tab.misc;
        Intrinsics.checkNotNullExpressionValue(r5, "misc");
        int r22 = 1;
        if (r5.longValue() < (r3.size() + 1)) goto L32;
        r3.add(r2);
    L34:
        p r23 = e(r20);
        if (r23 == null) goto L40;
        Long r24 = r20.make_friends_bc_tab.misc;
        Intrinsics.checkNotNullExpressionValue(r24, "misc");
        if (r24.longValue() < (r3.size() + r22)) goto L39;
        r3.add(r23);
        goto L40
    L39:
        r3.add(((int) r24.longValue()) - r22, r23);
    L40:
        m r25 = g(r20);
        if (r25 == null) goto L46;
        Long r1 = r20.tag_tab.misc;
        Intrinsics.checkNotNullExpressionValue(r1, "misc");
        if (r1.longValue() < (r3.size() + r22)) goto L45;
        r3.add(r25);
        goto L46
    L45:
        r3.add(((int) r1.longValue()) - r22, r25);
    L46:
        return r3;
    L32:
        r3.add(((int) r5.longValue()) - 1, r2);
        goto L34
    L33:
        r22 = 1;
        goto L34
    }
}
