package com.yy.hiyo.relation.fanslist;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.data.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.hiyo.mvp.base.BasePresenter;

/* JADX INFO: loaded from: classes9.dex */
public class FansListPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements g {
    private t<n<com.yy.hiyo.relation.base.fans.b>> a;
    private t<Integer> b;
    private com.yy.hiyo.relation.base.fans.c c;
    private h d;
    private String f;
    private com.yy.framework.core.ui.dialog.frame.h g;
    private long h;

    class a implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FansListPresenter a;

        a(FansListPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            FansListPresenter.Xe(this.a).u();
            com.yy.base.featurelog.d.a("FTVoiceRoomFollow", "粉丝列表刷新失败, code = %d, msg = %s", new Object[]{Integer.valueOf(r2), r3});
        }

        public void a(n<com.yy.hiyo.relation.base.fans.b> r2, Object... r3) {
            FansListPresenter.Xe(this.a).u();
            FansListPresenter.Ye(this.a).q(Integer.valueOf(r2.c()));
            FansListPresenter.Ze(this.a).q(r2);
            com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "粉丝列表刷新成功, %s", new Object[]{r2});
        }
    }

    class b implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FansListPresenter a;

        b(FansListPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            FansListPresenter.Xe(this.a).u();
            com.yy.base.featurelog.d.a("FTVoiceRoomFollow", "粉丝列表加载下一页失败, code = %d, msg = %s", new Object[]{Integer.valueOf(r2), r3});
        }

        public void a(n<com.yy.hiyo.relation.base.fans.b> r2, Object... r3) {
            FansListPresenter.Xe(this.a).u();
            FansListPresenter.Ye(this.a).q(Integer.valueOf(r2.c()));
            FansListPresenter.Ze(this.a).q(r2);
            com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "粉丝列表加载下一页成功, %s", new Object[]{r2});
        }
    }

    class c implements h0 {
        final /* synthetic */ com.yy.hiyo.relation.base.fans.b a;
        final /* synthetic */ FansListPresenter b;

        c(FansListPresenter r1, com.yy.hiyo.relation.base.fans.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.relation.hiido.a.j(this.a.c().uid, FansListPresenter.af(this.b), 3);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.hiyo.relation.hiido.a.l(this.a.c().uid, FansListPresenter.af(this.b), 3);
        }
    }

    public FansListPresenter() {
        this.a = new t();
        this.b = new t();
        this.c = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.friend.a.class)).Ju(com.yy.appbase.account.b.n());
    }

    static /* synthetic */ h Xe(FansListPresenter r0) {
        return r0.d;
    }

    static /* synthetic */ t Ye(FansListPresenter r0) {
        return r0.b;
    }

    static /* synthetic */ t Ze(FansListPresenter r0) {
        return r0.a;
    }

    static /* synthetic */ String af(FansListPresenter r0) {
        return r0.f;
    }

    private com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        if (this.g != null) goto L6;
        this.g = new com.yy.framework.core.ui.dialog.frame.h(getMvpContext().getContext());
    L6:
        return this.g;
    }

    @Override // com.yy.hiyo.relation.fanslist.g
    public void Q7() {
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "粉丝列表加载下一页", new Object[0]);
        this.c.b(new b(this));
    }

    @Override // com.yy.hiyo.relation.fanslist.g
    public void Z9(h r1, long r2, String r4) {
        this.h = r2;
        this.f = r4;
        this.d = r1;
    }

    @Override // com.yy.hiyo.relation.fanslist.g
    public void c1(com.yy.hiyo.relation.base.fans.b r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.c() != null) goto L7;
        return;
    L7:
        this.c.c(getDialogLinkManager(), r5, new c(this, r5));
        boolean r0 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.a.class)).zE(r5.c().uid).isFollow();
        long r2 = r5.c().uid;
        String r6 = this.f;
        if (r0 == false) goto L10;
        com.yy.hiyo.relation.hiido.a.k(r2, r6, 3);
        com.yy.hiyo.relation.hiido.a.m();
        return;
    L10:
        com.yy.hiyo.relation.hiido.a.g(r2, r6, 3);
    }

    @Override // com.yy.hiyo.relation.fanslist.g
    public LiveData<Integer> g1() {
        return this.b;
    }

    @Override // com.yy.hiyo.relation.fanslist.g
    public void l6() {
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "粉丝列表刷新", new Object[0]);
        this.c.a(new a(this), false);
    }

    @Override // com.yy.hiyo.relation.fanslist.g
    public LiveData<n<com.yy.hiyo.relation.base.fans.b>> s() {
        return this.a;
    }
}
