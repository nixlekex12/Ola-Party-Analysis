package com.yy.hiyo.relation.followlist;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.data.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.hiyo.mvp.base.BasePresenter;

/* JADX INFO: loaded from: classes9.dex */
public class FollowListPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements i {
    private t<n<com.yy.hiyo.relation.base.fans.b>> a;
    private t<Integer> b;
    private h c;
    private j d;
    private String f;
    private com.yy.framework.core.ui.dialog.frame.h g;

    class a implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FollowListPresenter a;

        a(FollowListPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            FollowListPresenter.Xe(this.a).u();
            com.yy.base.featurelog.d.a("FTVoiceRoomFollow", "关注类表刷新失败, code = %d, msg = %s", new Object[]{Integer.valueOf(r2), r3});
        }

        public void a(n<com.yy.hiyo.relation.base.fans.b> r2, Object... r3) {
            FollowListPresenter.Xe(this.a).u();
            FollowListPresenter.Ye(this.a).q(Integer.valueOf(r2.c()));
            FollowListPresenter.Ze(this.a).q(r2);
            com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "关注列表刷新成功, %s", new Object[]{r2});
        }
    }

    class b implements com.yy.appbase.callback.b<n<com.yy.hiyo.relation.base.fans.b>> {
        final /* synthetic */ FollowListPresenter a;

        b(FollowListPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(n<com.yy.hiyo.relation.base.fans.b> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            FollowListPresenter.Xe(this.a).u();
            com.yy.base.featurelog.d.a("FTVoiceRoomFollow", "关注列表加载下一页失败, code = %d, msg = %s", new Object[]{Integer.valueOf(r2), r3});
        }

        public void a(n<com.yy.hiyo.relation.base.fans.b> r2, Object... r3) {
            FollowListPresenter.Xe(this.a).u();
            FollowListPresenter.Ye(this.a).q(Integer.valueOf(r2.c()));
            FollowListPresenter.Ze(this.a).q(r2);
            com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "关注列表加载下一页成功, %s", new Object[]{r2});
        }
    }

    class c implements h0 {
        final /* synthetic */ com.yy.hiyo.relation.base.fans.b a;
        final /* synthetic */ FollowListPresenter b;

        c(FollowListPresenter r1, com.yy.hiyo.relation.base.fans.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.relation.hiido.a.j(this.a.c().uid, FollowListPresenter.af(this.b), 4);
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
            com.yy.hiyo.relation.hiido.a.l(this.a.c().uid, FollowListPresenter.af(this.b), 4);
        }
    }

    public FollowListPresenter() {
        this.a = new t();
        this.b = new t();
    }

    static /* synthetic */ j Xe(FollowListPresenter r0) {
        return r0.d;
    }

    static /* synthetic */ t Ye(FollowListPresenter r0) {
        return r0.b;
    }

    static /* synthetic */ t Ze(FollowListPresenter r0) {
        return r0.a;
    }

    static /* synthetic */ String af(FollowListPresenter r0) {
        return r0.f;
    }

    private com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        if (this.g != null) goto L6;
        this.g = new com.yy.framework.core.ui.dialog.frame.h(getMvpContext().getContext());
    L6:
        return this.g;
    }

    @Override // com.yy.hiyo.relation.followlist.i
    public void Pc() {
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "关注列表加载下一页", new Object[0]);
        this.c.b(new b(this));
    }

    @Override // com.yy.hiyo.relation.followlist.i
    public void W3(j r1, long r2, String r4) {
        this.f = r4;
        this.d = r1;
        this.c = new g(r2);
    }

    @Override // com.yy.hiyo.relation.followlist.i
    public void c1(com.yy.hiyo.relation.base.fans.b r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.c() != null) goto L7;
        return;
    L7:
        this.c.c(getDialogLinkManager(), r5, new c(this, r5));
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.d().U(com.yy.hiyo.relation.base.a.class)).zE(r5.c().uid).isFollow();
        com.yy.hiyo.relation.hiido.a.k(r5.c().uid, this.f, 4);
        com.yy.hiyo.relation.hiido.a.m();
    }

    @Override // com.yy.hiyo.relation.followlist.i
    public LiveData<Integer> g1() {
        return this.b;
    }

    @Override // com.yy.hiyo.relation.followlist.i
    public String getRoomId() {
        return this.f;
    }

    @Override // com.yy.hiyo.relation.followlist.i
    public void rc() {
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "关注列表刷新", new Object[0]);
        this.c.a(new a(this), false);
    }

    @Override // com.yy.hiyo.relation.followlist.i
    public LiveData<n<com.yy.hiyo.relation.base.fans.b>> s() {
        return this.a;
    }
}
