package com.yy.hiyo.relation.followlist.ui;

import android.os.Message;
import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import biz.SourceEntry;
import com.live.party.R;
import com.yy.appbase.data.n;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.relation.base.widget.BaseListEmptyView;
import com.yy.hiyo.relation.base.widget.BaseListWindow;
import com.yy.hiyo.relation.followlist.FollowListPresenter;
import com.yy.hiyo.relation.followlist.i;
import com.yy.hiyo.relation.followlist.j;

/* JADX INFO: loaded from: classes9.dex */
public class FollowListWindow extends BaseListWindow implements j {
    private final i o;

    class a implements u<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FollowListWindow a;

        a(FollowListWindow r1) {
            this.a = r1;
        }

        public void a(@Nullable n<com.yy.hiyo.relation.base.fans.b> r2) {
            FollowListWindow.Yc(this.a, r2);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable n<com.yy.hiyo.relation.base.fans.b> r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.relation.followlist.ui.b.e {
        final /* synthetic */ FollowListWindow a;

        b(FollowListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.followlist.ui.b.e
        public void a(com.yy.hiyo.relation.base.fans.b r2) {
            FollowListWindow.ad(this.a).c1(r2);
        }

        @Override // com.yy.hiyo.relation.followlist.ui.b.e
        public void b(com.yy.hiyo.relation.base.fans.b r5) {
            UserInfoKS r0 = r5.c();
            if (r0 == null) goto L6;
            m.l("FollowListWindow", "open profile window:%s", new Object[]{Long.valueOf(r0.uid)});
            com.yy.hiyo.user.base.b.a(r0.uid, FollowListWindow.ad(this.a).getRoomId());
            com.yy.hiyo.relation.hiido.a.h();
            return;
        L6:
            if (r5.a() == null) goto L10;
            EnterParam r6 = EnterParam.of(r5.a().getId()).Z(SourceEntry.SE_FOLLOW.getValue()).a0(new EntryInfo(FirstEntType.FOLLOWING, null, null)).V();
            Message r1 = Message.obtain();
            r1.what = com.yy.appbase.a.d.f;
            r1.obj = r6;
            v.r().v(r1);
            return;
        }
    }

    public FollowListWindow(h r2, g0 r3, long r4, String r6) {
        super(r2, r3, "FollowListWindow");
        i r5 = (i) r2.getPresenter(FollowListPresenter.class);
        this.o = r5;
        r5.W3(this, r4, r6);
        bd();
    }

    public static /* synthetic */ void Vc(FollowListWindow r0, int r1) {
        r0.setListCount(r1);
    }

    static /* synthetic */ void Yc(FollowListWindow r0, n r1) {
        r0.setPageData(r1);
    }

    static /* synthetic */ i ad(FollowListWindow r0) {
        return r0.o;
    }

    private void bd() {
        this.o.g1().j(getMvpContext().G2(), new com.yy.hiyo.relation.followlist.ui.a(this));
        this.o.s().j(getMvpContext().G2(), new a(this));
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Jc() {
        this.o.rc();
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Kc(BaseListEmptyView r4) {
        r4.T(R.drawable.img_list_empty, x0.k(R.string.short_title_no_follow_title), x0.k(R.string.tips_no_follow_tips));
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Mc() {
        this.o.Pc();
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Nc() {
        this.o.rc();
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Oc() {
        super.Oc();
        this.j.w(com.yy.hiyo.relation.base.fans.b.class, com.yy.hiyo.relation.followlist.ui.b.w(new b(this)));
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow, com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        com.yy.hiyo.relation.hiido.a.i();
    }

    @Override // com.yy.hiyo.relation.followlist.j
    public void u() {
        Ac();
    }
}
