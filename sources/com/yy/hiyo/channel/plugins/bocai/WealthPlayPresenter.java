package com.yy.hiyo.channel.plugins.bocai;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.tools.h;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.bocai.base.j;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.channel.plugins.bocai.seat.WealthSeatPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.GamePreparePresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes7.dex */
public class WealthPlayPresenter extends AbsPluginPresenter implements j1 {
    private com.yy.hiyo.channel.plugins.bocai.base.a l;
    private com.yy.hiyo.channel.plugins.bocai.base.d m;
    private h n;
    private boolean o;

    @SuppressLint({"StaticFieldLeak"})
    private FrameLayout p;
    private boolean q;
    private com.yy.hiyo.channel.cbase.context.pagelifecycle.b r;

    class a implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.s {
        final /* synthetic */ WealthPlayPresenter a;

        a(WealthPlayPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void b(long r2, String r4) {
            com.yy.base.featurelog.d.b("FTWealth", "closeGame fail, code:%s, reason:%s", new Object[]{Long.valueOf(r2), r4});
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void c(String r3, long r4) {
            WealthDataService.INSTANCE.getWealthDataModel().s(6);
            WealthPlayPresenter.uf(this.a, false);
            com.yy.base.featurelog.d.b("FTWealth", "closeGame success, roomId:%s, recordId:%s", new Object[]{r3, Long.valueOf(r4)});
        }
    }

    class b implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.s {
        final /* synthetic */ WealthPlayPresenter a;

        b(WealthPlayPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void b(long r3, String r5) {
            WealthPlayPresenter.vf(this.a, false);
            com.yy.base.featurelog.d.b("FTWealth", "cancelJoin cancel fail, code:%s, reason:%s", new Object[]{Long.valueOf(r3), r5});
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void c(String r3, long r4) {
            WealthPlayPresenter.vf(this.a, false);
            com.yy.base.featurelog.d.b("FTWealth", "cancelJoin cancel success, roomId:%s, recordId:%s", new Object[]{r3, Long.valueOf(r4)});
            WealthDataService.INSTANCE.getWealthDataModel().z(false);
        }
    }

    class c implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ WealthPlayPresenter a;

        c(WealthPlayPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void l() {
            if (WealthPlayPresenter.tf(this.a) == false) goto L5;
            return;
        L5:
            if (WealthPlayPresenter.yf(this.a).t() == true) goto L7;
            return;
        L7:
            if (WealthPlayPresenter.xf(this.a) == null) goto L12;
            WealthPlayPresenter.xf(this.a).o(this.a.getChannel().e());
            WealthPlayPresenter.uf(this.a, true);
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            if (WealthPlayPresenter.tf(this.a) == false) goto L5;
            return;
        L5:
            if (WealthPlayPresenter.wf(this.a).t() == true) goto L7;
            return;
        L7:
            if (WealthPlayPresenter.xf(this.a) == null) goto L12;
            WealthPlayPresenter.xf(this.a).o(this.a.getChannel().e());
            WealthPlayPresenter.uf(this.a, true);
            return;
        }
    }

    public WealthPlayPresenter() {
        this.r = new c(this);
    }

    private void Bf() {
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(SeatLocationPresenter.class);
    }

    static /* synthetic */ boolean tf(WealthPlayPresenter r0) {
        return r0.q;
    }

    static /* synthetic */ boolean uf(WealthPlayPresenter r0, boolean r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ boolean vf(WealthPlayPresenter r0, boolean r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c wf(WealthPlayPresenter r0) {
        return r0.bf();
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.bocai.base.a xf(WealthPlayPresenter r0) {
        return r0.l;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.c yf(WealthPlayPresenter r0) {
        return r0.bf();
    }

    private void zf() {
        if (this.o == false) goto L6;
        com.yy.base.featurelog.d.b("FTWealth", "cancelJoin requesting", new Object[0]);
        return;
    L6:
        WealthDataService r0 = WealthDataService.INSTANCE;
        long r3 = r0.getWealthDataModel().g();
        if (r3 != 0) goto L11;
        com.yy.base.featurelog.d.b("FTWealth", "cancelJoin recordId 0", new Object[0]);
        return;
    L11:
        if (r0.getWealthDataModel().d() != 0) goto L13;
    L29:
        com.yy.base.featurelog.d.b("FTWealth", "cancelJoin status none , close", new Object[0]);
        return;
    L13:
        if (r0.getWealthDataModel().d() == 6) goto L29;
        Boolean r5 = r0.getWealthDataModel().a().f();
        if (r5 != null) goto L18;
    L21:
        Boolean r6 = r0.getWealthDataModel().k().f();
        if (r6 != null) goto L24;
    L27:
        this.o = true;
        r0.getProtoServiceManager().a(getChannel().e(), r3, new b(this));
        return;
    L24:
        if (r6.booleanValue() == true) goto L27;
        com.yy.base.featurelog.d.b("FTWealth", "cancelJoin had canceled", new Object[0]);
        return;
    L18:
        if (r5.booleanValue() == true) goto L21;
        com.yy.base.featurelog.d.b("FTWealth", "cancelJoin not join", new Object[0]);
    }

    public void Af() {
        WealthDataService r0 = WealthDataService.INSTANCE;
        long r1 = r0.getWealthDataModel().g();
        r0.getProtoServiceManager().b(getChannel().e(), r1, new a(this));
    }

    public void Cf(h r1) {
        this.n = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        super.Fc(r2, r3);
        com.yy.base.featurelog.d.b("FTWealth", "onPageAttach", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@Nonnull com.yy.hiyo.channel.cbase.context.c r2) {
        super.mo751if(r2);
        this.p = new YYFrameLayout(r2.getContext());
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a jf(@Nullable GameInfo r3, @Nullable GameInfo r4) {
        com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a r5 = new com.yy.hiyo.channel.plugins.voiceroom.plugin.d.a();
        WealthDataService r6 = WealthDataService.INSTANCE;
        boolean r1 = true;
        if (r6.getWealthDataModel() != null) goto L6;
    L4:
        r5.a = r1;
        return r5;
    L6:
        if (r6.getWealthDataModel().d() != 2) goto L4;
        r1 = false;
        goto L4
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(com.yy.hiyo.channel.cbase.c r3) {
        super.la(r3);
        com.yy.base.featurelog.d.b("FTWealth", "onPageDetach", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public void lf(long r5) {
        super.lf(r5);
        com.yy.base.featurelog.d.b("FTWealth", "handleModeChange:%s", new Object[]{Long.valueOf(r5)});
        if (getChannel() != null) goto L6;
        com.yy.base.featurelog.d.b("FTWealth", "onPageAttach roomData null", new Object[0]);
        return;
    L6:
        Bf();
        this.p.removeAllViews();
        if (this.m != null) goto L10;
        this.m = new com.yy.hiyo.channel.plugins.bocai.base.c((WealthSeatPresenter) getPresenter(SeatPresenter.class));
    L10:
        if (this.l != null) goto L13;
        this.l = new j((com.yy.hiyo.channel.cbase.context.c) getMvpContext());
    L13:
        if (this.q == false) goto L15;
    L17:
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().G4(this.r);
        this.l.n((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), (com.yy.hiyo.channel.plugins.voiceroom.b) bf(), this.p, this.m);
        this.m.d1((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), this.n);
        WealthDataService.INSTANCE.getWealthDataModel().x(getChannel());
        rf(true);
        ((GamePreparePresenter) getPresenter(GamePreparePresenter.class)).Gf("GAMING");
        getChannel().T2().o2(this);
        return;
    L15:
        if (bf().t() == false) goto L17;
        this.l.o(getChannel().e());
        this.q = true;
        goto L17
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.featurelog.d.b("FTWealth", "WealthPlayPresenter onDestroy", new Object[0]);
        com.yy.hiyo.channel.plugins.bocai.base.a r1 = this.l;
        if (r1 == null) goto L5;
        r1.p();
    L5:
        com.yy.hiyo.channel.plugins.bocai.base.d r2 = this.m;
        if (r2 == null) goto L8;
        r2.destroy();
    L8:
        zf();
        WealthDataService.INSTANCE.clear();
        getChannel().T2().Q6(this);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().t6(this.r);
        if (ServiceManagerProxy.d() != null) goto L11;
        return;
    L11:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class) == null) goto L15;
        ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).ra("wealth_open");
        ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).ra("wealth_winner");
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(@Nonnull com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(List<m1> r7) {
        WealthDataService r8 = WealthDataService.INSTANCE;
        int r0 = r8.getWealthDataModel().d();
        com.yy.hiyo.channel.plugins.bocai.base.d r1 = this.m;
        if (r1 != null) goto L5;
    L9:
        boolean r2 = false;
        Iterator<Long> r9 = getChannel().T2().g6().getSeatUidsList().iterator();
    L11:
        if (r9.hasNext() == false) goto L15;
        long r3 = r9.next().longValue();
        if (com.yy.appbase.account.b.n() != r3) goto L11;
        r2 = true;
    L15:
        if (r2 == true) goto L21;
        zf();
        return;
    L21:
        return;
    L5:
        if (r0 == 2) goto L9;
        if (r0 == 3) goto L9;
        r1.l1(r8.getWealthDataModel().d());
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(View r2) {
        if ((r2 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        ((YYPlaceHolderView) r2).c(this.p);
    }
}
