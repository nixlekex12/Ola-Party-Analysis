package com.yy.hiyo.relation.fanslist.ui;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.data.n;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.relation.base.widget.BaseListEmptyView;
import com.yy.hiyo.relation.base.widget.BaseListWindow;
import com.yy.hiyo.relation.fanslist.FansListPresenter;
import com.yy.hiyo.relation.fanslist.g;
import com.yy.hiyo.relation.fanslist.h;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
public class FansListWindow extends BaseListWindow implements h {
    private final g o;
    private com.yy.hiyo.relation.base.fans.b p;
    private String q;

    class a implements u<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FansListWindow a;

        a(FansListWindow r1) {
            this.a = r1;
        }

        public void a(@Nullable n<com.yy.hiyo.relation.base.fans.b> r2) {
            FansListWindow.Yc(this.a, r2);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable n<com.yy.hiyo.relation.base.fans.b> r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.relation.fanslist.ui.b.d {
        final /* synthetic */ FansListWindow a;

        b(FansListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.fanslist.ui.b.d
        public void a(com.yy.hiyo.relation.base.fans.b r2) {
            FansListWindow.ad(this.a).c1(r2);
        }

        @Override // com.yy.hiyo.relation.fanslist.ui.b.d
        public void b(com.yy.hiyo.relation.base.fans.b r6) {
            UserInfoKS r0 = r6.c();
            if (r0 != null) goto L5;
            return;
        L5:
            m.l("FansListWindow", "open profile window:%s", new Object[]{Long.valueOf(r0.uid)});
            com.yy.hiyo.user.base.b.a(r0.uid, FansListWindow.bd(this.a));
            FansListWindow.cd(this.a, r6);
            com.yy.hiyo.relation.hiido.a.e();
        }
    }

    public FansListWindow(com.yy.hiyo.mvp.base.h r2, g0 r3, long r4, String r6) {
        super(r2, r3, "FansListWindow");
        this.q = r6;
        g r5 = (g) r2.getPresenter(FansListPresenter.class);
        this.o = r5;
        r5.Z9(this, r4, r6);
        dd();
    }

    public static /* synthetic */ void Vc(FansListWindow r0, int r1) {
        r0.setListCount(r1);
    }

    static /* synthetic */ void Yc(FansListWindow r0, n r1) {
        r0.setPageData(r1);
    }

    static /* synthetic */ g ad(FansListWindow r0) {
        return r0.o;
    }

    static /* synthetic */ String bd(FansListWindow r0) {
        return r0.q;
    }

    static /* synthetic */ com.yy.hiyo.relation.base.fans.b cd(FansListWindow r0, com.yy.hiyo.relation.base.fans.b r1) {
        r0.p = r1;
        return r1;
    }

    private void dd() {
        this.o.g1().j(getMvpContext().G2(), new com.yy.hiyo.relation.fanslist.ui.a(this));
        this.o.s().j(getMvpContext().G2(), new a(this));
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Jc() {
        this.o.l6();
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Kc(BaseListEmptyView r4) {
        r4.T(R.drawable.img_list_empty, x0.k(R.string.short_title_no_fans_title), x0.k(R.string.tips_channel_no_fans_tips));
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Mc() {
        this.o.Q7();
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Nc() {
        this.o.l6();
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow
    protected void Oc() {
        super.Oc();
        this.j.w(com.yy.hiyo.relation.base.fans.b.class, com.yy.hiyo.relation.fanslist.ui.b.u(new b(this)));
    }

    @Override // com.yy.hiyo.relation.base.widget.BaseListWindow, com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        com.yy.hiyo.relation.hiido.a.f();
    }

    @Override // com.yy.hiyo.relation.fanslist.h
    public void u() {
        Ac();
    }
}
