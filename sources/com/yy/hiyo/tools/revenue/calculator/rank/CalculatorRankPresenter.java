package com.yy.hiyo.tools.revenue.calculator.rank;

import android.widget.RelativeLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class CalculatorRankPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.tools.revenue.calculator.rank.c {
    private d h;
    private com.yy.hiyo.tools.revenue.calculator.rank.b i;
    private com.yy.hiyo.tools.revenue.calculator.rank.help.a j;
    private l k;
    private com.yy.hiyo.tools.revenue.calculator.rank.b.InterfaceC2368b l;

    class a extends l.f {
        final /* synthetic */ CalculatorRankPresenter a;

        a(CalculatorRankPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(l r2) {
            super.o9(r2);
            CalculatorRankPresenter.lf(this.a, null);
        }
    }

    class b extends l.f {
        final /* synthetic */ CalculatorRankPresenter a;

        b(CalculatorRankPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(l r2) {
            if (CalculatorRankPresenter.mf(this.a) == null) goto L5;
            CalculatorRankPresenter.mf(this.a).destroy();
        L5:
            CalculatorRankPresenter.nf(this.a, null);
        }
    }

    class c implements com.yy.hiyo.tools.revenue.calculator.rank.b.InterfaceC2368b {
        final /* synthetic */ CalculatorRankPresenter a;

        c(CalculatorRankPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.tools.revenue.calculator.rank.b.InterfaceC2368b
        public void a() {
            if (CalculatorRankPresenter.kf(this.a) == null) goto L6;
            CalculatorRankPresenter.kf(this.a).showError();
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.calculator.rank.b.InterfaceC2368b
        public void c(long r2, List<com.yy.hiyo.tools.revenue.calculator.rank.a> r4) {
            if (CalculatorRankPresenter.kf(this.a) == null) goto L12;
            CalculatorRankPresenter.kf(this.a).bc(r2);
            if (r4 != null) goto L7;
        L10:
            CalculatorRankPresenter.kf(this.a).e9();
            return;
        L7:
            if (r4.isEmpty() == true) goto L10;
            CalculatorRankPresenter.kf(this.a).I3(r4);
            return;
        }
    }

    public CalculatorRankPresenter() {
        this.l = new c(this);
    }

    public static /* synthetic */ void jf(CalculatorRankPresenter r0) {
        r0.qf();
    }

    static /* synthetic */ d kf(CalculatorRankPresenter r0) {
        return r0.h;
    }

    static /* synthetic */ d lf(CalculatorRankPresenter r0, d r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.tools.revenue.calculator.rank.help.a mf(CalculatorRankPresenter r0) {
        return r0.j;
    }

    static /* synthetic */ com.yy.hiyo.tools.revenue.calculator.rank.help.a nf(CalculatorRankPresenter r0, com.yy.hiyo.tools.revenue.calculator.rank.help.a r1) {
        r0.j = r1;
        return r1;
    }

    private void pf(long r9, long r11) {
        if (df() == null) goto L6;
        this.i.a(df().getRoomId(), r9, r11, this.l);
        return;
    }

    private /* synthetic */ void qf() {
        if (this.k == null) goto L6;
        ef().getPanelLayer().jc(this.k, true);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.c
    public void Ad(long r3) {
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(10);
        r0.setSelectedUid(Collections.singletonList(Long.valueOf(r3)));
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Bf(r0);
        d r4 = this.h;
        if (r4 == null) goto L6;
        r4.t(ef());
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.c
    public void a3(com.yy.hiyo.tools.revenue.calculator.rank.a r5) {
        com.yy.base.featurelog.d.b("FTCalculator", "CalculatorRankPresenter 点击item，uid: %s", new Object[]{Long.valueOf(r5.f())});
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Bf(r5.f(), true, OpenProfileFrom.FROM_OTHER);
        d r6 = this.h;
        if (r6 == null) goto L6;
        r6.t(ef());
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.calculator.rank.c
    public String getRoomId() {
        if (df() != null) goto L7;
        return "";
    L7:
        return df().getRoomId();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1) {
        super.mo751if(r1);
        this.i = new com.yy.hiyo.tools.revenue.calculator.rank.b();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void rf() {
        if (this.j != null) goto L8;
        this.j = new com.yy.hiyo.tools.revenue.calculator.rank.help.a(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), true, 0);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, (int) (((double) w0.j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext())) * 1.3d));
        this.j.setListener(new f(this));
        r0.addRule(12);
        if (this.k != null) goto L7;
        l r2 = new l(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.k = r2;
        r2.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.k;
        r3.setHideAnim(r3.createBottomHideAnimation());
        this.k.setListener(new b(this));
    L7:
        this.k.setContent(this.j, r0);
    L8:
        ef().getPanelLayer().xc(this.k, true);
    }

    public void sf(long r8, String r10, com.yy.hiyo.channel.base.bean.g r11) {
        if (r11.b() != 8) goto L5;
        d r0 = new FloatGameRankPanel(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L6:
        this.h = r0;
        this.h.setPresenter(this);
        this.h.setPanelListener(new a(this));
        pf(r8, r11.b());
        if (r11.b() != 4) goto L9;
        boolean r6 = true;
    L10:
        this.h.Gb(ef(), r8, r10, r6);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.a1(r11.b());
        return;
    L9:
        r6 = false;
        goto L10
    L5:
        r0 = new CalculatorRankPanelNew(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        goto L6
    }
}
