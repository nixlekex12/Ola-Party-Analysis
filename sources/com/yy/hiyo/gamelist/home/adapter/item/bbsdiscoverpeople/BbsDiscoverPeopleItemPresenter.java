package com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.bean.l;
import com.yy.hiyo.bbs.base.bean.n;
import com.yy.hiyo.bbs.base.bean.o;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.t;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class BbsDiscoverPeopleItemPresenter extends com.yy.hiyo.gamelist.home.adapter.item.a<BbsDiscoverPeopleItemHolder> {

    @NotNull
    private final j a;

    @NotNull
    private final a b;

    public static final class a implements f {
        final /* synthetic */ BbsDiscoverPeopleItemPresenter a;

        a(BbsDiscoverPeopleItemPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.f
        public void a(@NotNull BbsDiscoverPeopleItemData r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "itemData");
            e.a.b(0);
            BbsDiscoverPeopleItemPresenter.j(this.a, r4, r5, "43");
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_enter_type", "43").p("follow_uid", String.valueOf(r4.getDiscoverUserItem().a().uid)).p("token", r4.getDiscoverUserItem().getToken()).p("source", "5"));
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.f
        public void b(@NotNull BbsDiscoverPeopleItemData r4) {
            Intrinsics.checkNotNullParameter(r4, "itemData");
            e.a.b(0);
            BbsDiscoverPeopleItemPresenter.h(this.a, r4.getDiscoverUserItem().a().uid);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followtab_recommenduser_avatar_click").p("token", r4.getDiscoverUserItem().getToken()).p("other_uid", String.valueOf(r4.getDiscoverUserItem().a().uid)).p("re_uid", String.valueOf(r4.getDiscoverUserItem().a().uid)).p("source", "5").p("uid_type", String.valueOf(r4.getDiscoverUserItem().getType())).p("post_pg_source", "23"));
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.f
        public void c(@NotNull BbsDiscoverPeopleItemData r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "itemData");
            e.a.b(0);
            BbsDiscoverPeopleItemPresenter.i(this.a, r3, r4);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followtab_recommenduser_closebtn_click").p("token", r3.getDiscoverUserItem().getToken()).p("other_uid", String.valueOf(r3.getDiscoverUserItem().a().uid)).p("source", "5"));
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.f
        public void d(@NotNull BbsDiscoverPeopleItemData r3) {
            Intrinsics.checkNotNullParameter(r3, "itemData");
            e.a.b(0);
            BbsDiscoverPeopleItemPresenter.k(this.a, r3);
        }
    }

    public BbsDiscoverPeopleItemPresenter() {
        this.a = k.b(BbsDiscoverPeopleItemPresenter$relationService$2.INSTANCE);
        this.b = new a(this);
    }

    public static final /* synthetic */ void h(BbsDiscoverPeopleItemPresenter r0, long r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ void i(BbsDiscoverPeopleItemPresenter r0, BbsDiscoverPeopleItemData r1, int r2) {
        r0.p(r1, r2);
    }

    public static final /* synthetic */ void j(BbsDiscoverPeopleItemPresenter r0, BbsDiscoverPeopleItemData r1, int r2, String r3) {
        r0.q(r1, r2, r3);
    }

    public static final /* synthetic */ void k(BbsDiscoverPeopleItemPresenter r0, BbsDiscoverPeopleItemData r1) {
        r0.r(r1);
    }

    private final com.yy.hiyo.relation.base.a l() {
        return (com.yy.hiyo.relation.base.a) this.a.getValue();
    }

    private final void m(String r2) {
        EnterParam r3 = EnterParam.of(r2).Z(119).h0("73").e0(false).V();
        Intrinsics.checkNotNullExpressionValue(r3, "of(channelId)\n          …lse)\n            .build()");
        t r0 = (t) ServiceManagerProxy.getService(t.class);
        if (r0 == null) goto L6;
        r0.zd(r3);
        return;
    }

    private final void n(com.yy.hiyo.bbs.base.bean.k r5) {
        BasePostInfo r0 = (BasePostInfo) r.k0(r5.d(), 0);
        if (r0 != null) goto L5;
        return;
    L5:
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.C0726a.a;
        Bundle r2 = new Bundle();
        r2.putString("bbs_post_detail_postid", r0.getPostId());
        r2.putInt("bbs_post_detail_from", 8);
        r2.putString("bbs_post_detail_token", r5.getToken());
        r1.setData(r2);
        v.r().v(r1);
    }

    private final void o(long r3) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r3));
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r0.setSource(0);
        v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r0);
    }

    private final void p(BbsDiscoverPeopleItemData r2, int r3) {
        r2.dispatchEventToParent(new c(r3));
        long r4 = r2.getDiscoverUserItem().a().uid;
        ((com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class)).x8(r4);
    }

    private final void q(final BbsDiscoverPeopleItemData r18, final int r19, String r20) {
        long r0 = r18.getDiscoverUserItem().a().uid;
        com.yy.hiyo.relation.base.a r2 = l();
        if (r2 == null) goto L16;
        RelationInfo r1 = r2.zE(r0);
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.isFollow() == false) goto L12;
        com.yy.hiyo.relation.base.a r3 = l();
        if (r3 == null) goto L17;
        com.yy.hiyo.relation.base.a.C2277a.f(r3, r1.getUid(), null, null, 6, null);
        return;
    L17:
        return;
    L12:
        com.yy.hiyo.relation.base.a r9 = l();
        if (r9 == null) goto L19;
        com.yy.hiyo.relation.base.a.C2277a.b(r9, r1.getUid(), com.yy.hiyo.relation.base.follow.c.a.b(r20), new BbsDiscoverPeopleItemPresenter$handleFollowEvent$1(r18, r19), null, 8, null);
        return;
    L19:
        return;
    }

    private final void r(BbsDiscoverPeopleItemData r6) {
        o r0 = r6.getDiscoverUserItem();
        int r2 = 2;
        if ((r0 instanceof com.yy.hiyo.bbs.base.bean.k) == false) goto L6;
        n((com.yy.hiyo.bbs.base.bean.k) r6.getDiscoverUserItem());
        r2 = 1;
    L13:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "followtab_recommenduser_card_click").p("token", r6.getDiscoverUserItem().getToken()).p("other_uid", String.valueOf(r6.getDiscoverUserItem().a().uid)).p("source", "5").p("re_uid", String.valueOf(r6.getDiscoverUserItem().a().uid)).p("uid_type", String.valueOf(r6.getDiscoverUserItem().getType())).p("post_pg_source", "23").p("jump_to", String.valueOf(r2)));
        return;
    L6:
        if ((r0 instanceof n) == false) goto L10;
        String r1 = ((n) r6.getDiscoverUserItem()).d();
    L8:
        m(r1);
        goto L13
    L10:
        if ((r0 instanceof l) == false) goto L12;
        r1 = ((l) r6.getDiscoverUserItem()).d();
        goto L8
    L12:
        o(r6.getDiscoverUserItem().a().uid);
        r2 = 4;
        goto L13
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return s(r1, r2);
    }

    @NotNull
    public BbsDiscoverPeopleItemHolder s(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        View r5 = X2CUtils.inflate(r3.getContext(), R.layout.home_page_bbs_discover_people_item, r3, false);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        BbsDiscoverPeopleItemHolder r6 = new BbsDiscoverPeopleItemHolder(r5);
        r6.P(this.b);
        return r6;
    }
}
