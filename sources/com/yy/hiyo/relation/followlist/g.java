package com.yy.hiyo.relation.followlist;

import androidx.annotation.NonNull;
import biz.CInfo;
import com.inmobi.commons.core.configs.AdConfig;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import net.ihago.channel.srv.follow.ChannelFollowInfo;
import net.ihago.channel.srv.follow.GetFollowListReq;
import net.ihago.channel.srv.follow.GetFollowListRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class g implements h {
    private final long a;
    private int b;
    private Page c;
    private long d;
    private com.yy.hiyo.relation.followlist.a e;
    private boolean f;
    private boolean g;

    class a extends k<GetFollowListRes> {
        final /* synthetic */ n g;
        final /* synthetic */ com.yy.appbase.callback.b h;
        final /* synthetic */ g i;

        a(g r1, n r2, com.yy.appbase.callback.b r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull @NotNull Object r1, long r2, String r4) {
            x((GetFollowListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r3, int r4) {
            super.u(r3, r4);
            m.l("FollowListModel", "requestFollowChannelListData,onError,code=%s, msg=$s", new Object[]{Integer.valueOf(r4), r3});
            com.yy.hiyo.relation.proto.c.a.c(this.h, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull @NotNull AndroidMessage r1, long r2, String r4) {
            x((GetFollowListRes) r1, r2, r4);
        }

        public void x(@NonNull @NotNull GetFollowListRes r6, long r7, String r9) {
            boolean r1 = true;
            m.l("FollowListModel", "requestFollowChannelListData,onResponse, code=%s, msg=$s", new Object[]{Long.valueOf(r7), r9});
            super.w(r6, r7, r9);
            if (r.u(r7) == false) goto L18;
            g.i(this.i, r6.page);
            g.j(this.i, r6.cursor.longValue());
            n r8 = this.g;
            if (g.h(this.i).offset.longValue() < g.h(this.i).total.longValue()) goto L8;
            r1 = false;
        L8:
            r8.g(r1);
            ArrayList r10 = new ArrayList();
            if (com.yy.base.utils.r.f(this.g.a()) == true) goto L12;
            r10.addAll(this.g.a());
        L12:
            if (com.yy.base.utils.r.f(r6.channels) == true) goto L18;
            Iterator<ChannelFollowInfo> r11 = r6.channels.iterator();
        L15:
            if (r11.hasNext() == false) goto L17;
            r10.add(g.k(this.i, r11.next().cinfo));
            goto L15
        L17:
            this.g.f(r10);
        L18:
            com.yy.hiyo.relation.proto.c.a.e(this.h, this.g, new Object[0]);
        }
    }

    public g(long r2) {
        this.g = true;
        this.a = r2;
    }

    public static /* synthetic */ Unit d(com.yy.appbase.callback.b r0, Long r1, String r2) {
        return o(r0, r1, r2);
    }

    public static /* synthetic */ Unit e(g r0, com.yy.appbase.callback.b r1, List r2, Boolean r3, Long r4) {
        return r0.p(r1, r2, r3, r4);
    }

    public static /* synthetic */ Unit f(g r0, int r1, com.yy.appbase.callback.b r2, List r3, Boolean r4, Long r5) {
        return r0.n(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ Unit g(com.yy.appbase.callback.b r0, Long r1, String r2) {
        return q(r0, r1, r2);
    }

    static /* synthetic */ Page h(g r0) {
        return r0.c;
    }

    static /* synthetic */ Page i(g r0, Page r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ long j(g r0, long r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.relation.base.fans.b k(g r0, CInfo r1) {
        return r0.m(r1);
    }

    private n<com.yy.hiyo.relation.base.fans.b> l(boolean r4, List<com.yy.hiyo.relation.base.follow.b> r5, boolean r6, long r7) {
        this.f = false;
        n<com.yy.hiyo.relation.base.fans.b> r1 = new n();
        if (r4 == false) goto L5;
        r1.h(0);
    L6:
        r1.g(r6);
        ArrayList r8 = new ArrayList(r5.size());
        Iterator<com.yy.hiyo.relation.base.follow.b> r9 = r5.iterator();
    L8:
        if (r9.hasNext() == false) goto L10;
        com.yy.hiyo.relation.base.follow.b r10 = r9.next();
        com.yy.hiyo.relation.base.fans.b r0 = new com.yy.hiyo.relation.base.fans.b();
        r0.h(r10.c());
        r0.g(r10.a());
        r8.add(r0);
        goto L8
    L10:
        r1.f(r8);
        r1.i((int) r7);
        return r1;
    L5:
        r1.h(1);
        goto L6
    }

    private com.yy.hiyo.relation.base.fans.b m(CInfo r5) {
        com.yy.hiyo.relation.base.fans.b r0 = new com.yy.hiyo.relation.base.fans.b();
        com.yy.appbase.recommend.bean.d r1 = new com.yy.appbase.recommend.bean.d(r5.cid);
        r1.setChannelAvatar(r5.room_avatar);
        r1.setOwnerUid(r5.owner.longValue());
        r1.setName(r5.name);
        r1.setCarouselType(r5.carousel_type.intValue());
        r0.e(r1);
        return r0;
    }

    private /* synthetic */ Unit n(int r13, com.yy.appbase.callback.b r14, List r15, Boolean r16, Long r17) {
        n<com.yy.hiyo.relation.base.fans.b> r10 = l(false, r15, r16.booleanValue(), r17.longValue());
        if (com.yy.base.utils.r.f(r10.a()) == true) goto L9;
        if (r16.booleanValue() == false) goto L9;
        com.yy.hiyo.relation.proto.c.a.e(r14, r10, new Object[0]);
    L11:
        return Unit.a;
    L9:
        r(this.a, r13, r10, r14);
        goto L11
    }

    private static /* synthetic */ Unit o(com.yy.appbase.callback.b r1, Long r2, String r3) {
        com.yy.hiyo.relation.proto.c.a.c(r1, r2.intValue(), r3);
        return Unit.a;
    }

    private /* synthetic */ Unit p(com.yy.appbase.callback.b r8, List r9, Boolean r10, Long r11) {
        this.b = 0;
        n<com.yy.hiyo.relation.base.fans.b> r4 = l(true, r9, r10.booleanValue(), r11.longValue());
        if (com.yy.base.utils.r.f(r4.a()) == false) goto L5;
    L8:
        r(this.a, this.b, r4, r8);
    L10:
        return Unit.a;
    L5:
        if (r10.booleanValue() == false) goto L8;
        com.yy.hiyo.relation.proto.c.a.e(r8, r4, new Object[0]);
        goto L10
    }

    private static /* synthetic */ Unit q(com.yy.appbase.callback.b r1, Long r2, String r3) {
        com.yy.hiyo.relation.proto.c.a.c(r1, r2.intValue(), r3);
        return Unit.a;
    }

    private void r(long r8, int r10, n<com.yy.hiyo.relation.base.fans.b> r11, com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> r12) {
        m.l("FollowListModel", "requestFollowChannelListData, uid= %d,mNeedRequstChannel = %s", new Object[]{Long.valueOf(r8), Boolean.valueOf(this.g)});
        if (this.g == true) goto L6;
        com.yy.hiyo.relation.proto.c.a.e(r12, r11, new Object[0]);
        return;
    L6:
        if (r10 != 0) goto L8;
    L11:
        this.c = new Page(0L, 0L, 0L, 0L);
    L12:
        this.f = true;
        n<com.yy.hiyo.relation.base.fans.b> r0 = new n();
        r0.h(r10);
        if (r11 != null) goto L15;
        r11 = r0;
    L15:
        r.o().H(new GetFollowListReq.Builder().uid(Long.valueOf(r8)).page(this.c).cursor(Long.valueOf(this.d)).with_cinfo(Boolean.TRUE).selector(new CInfo.Builder().cid("1").room_avatar("1").name("1").owner(1L).carousel_type(1).build()).build(), new a(this, r11, r12));
        return;
    L8:
        if (this.f == false) goto L11;
        if (this.c != null) goto L12;
        goto L11
    }

    @Override // com.yy.hiyo.relation.base.fans.c
    public void a(final com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> r5, boolean r6) {
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).PK(this.a, new c(this, r5), new d(r5));
    }

    @Override // com.yy.hiyo.relation.base.fans.c
    public void b(final com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> r8) {
        final int r4 = this.b + 1;
        if (this.f == false) goto L5;
        r(this.a, r4, null, r8);
        return;
    L5:
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).ik(this.a, new e(this, r4, r8), new f(r8));
    }

    @Override // com.yy.hiyo.relation.base.fans.c
    public void c(@NotNull com.yy.framework.core.ui.dialog.frame.h r2, @Nullable com.yy.hiyo.relation.base.fans.b r3, @Nullable h0 r4) {
        if (this.e != null) goto L5;
        this.e = new com.yy.hiyo.relation.followlist.a();
    L5:
        this.e.b(r2, r3, r4);
    }

    public void s(boolean r1) {
        this.g = r1;
    }
}
