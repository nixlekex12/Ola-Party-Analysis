package com.yy.hiyo.channel.plugins.pickme;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.theme.ThemePresenter;
import com.yy.hiyo.channel.plugins.pickme.ui.r;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.mvp.base.h;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public class PickMePresenter extends AbsPluginPresenter implements com.yy.hiyo.channel.plugins.pickme.base.a {
    private com.yy.hiyo.channel.plugins.pickme.base.d l;
    private boolean m;
    private boolean n;
    private boolean o;
    private com.yy.hiyo.channel.plugins.pickme.ui.base.c p;
    private com.yy.hiyo.channel.plugins.pickme.business.base.b q;
    private com.yy.hiyo.channel.base.service.plugin.a.b r;

    class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ PickMePresenter a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.pickme.PickMePresenter$a$a, reason: collision with other inner class name */
        class C1615a implements com.yy.hiyo.channel.plugins.pickme.business.base.c {
            final /* synthetic */ a a;

            C1615a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.plugins.pickme.business.base.c
            public void a() {
            }

            @Override // com.yy.hiyo.channel.plugins.pickme.business.base.c
            public void onFailure() {
            }

            @Override // com.yy.hiyo.channel.plugins.pickme.business.base.c
            public void onSuccess() {
                if (this.a.a.isDestroyed() == false) goto L5;
                return;
            L5:
                if (PickMePresenter.wf(this.a.a) == null) goto L9;
                PickMePresenter.wf(this.a.a).resume();
                return;
            }
        }

        a(PickMePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            if (this.a.isDestroyed() == true) goto L9;
            if (r1 == true) goto L6;
            return;
        L6:
            if (PickMePresenter.uf(this.a) == null) goto L11;
            PickMePresenter.uf(this.a).d(new C1615a(this));
            return;
        L11:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    class b implements com.yy.hiyo.channel.plugins.pickme.business.base.c {
        final /* synthetic */ PickMePresenter a;

        b(PickMePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.base.c
        public void a() {
            m.d("FTPickMe#PickMePresenter", "preparePickMe , but not support", new Object[0]);
            PickMePresenter.vf(this.a, null);
            PickMePresenter.yf(this.a, false);
            PickMePresenter.zf(this.a, false);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.base.c
        public void onFailure() {
            m.d("FTPickMe#PickMePresenter", "preparePickMe failed", new Object[0]);
            PickMePresenter.vf(this.a, null);
            PickMePresenter.yf(this.a, false);
            PickMePresenter.zf(this.a, false);
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.business.base.c
        public void onSuccess() {
            m.l("FTPickMe#PickMePresenter", "preparePickMe success", new Object[0]);
            if (PickMePresenter.xf(this.a) == true) goto L7;
            m.l("FTPickMe#PickMePresenter", "PickMe closed", new Object[0]);
            return;
        L7:
            if (this.a.isDestroyed() == false) goto L10;
            m.l("FTPickMe#PickMePresenter", "PickMe destroyed", new Object[0]);
            return;
        L10:
            PickMePresenter.zf(this.a, true);
            PickMePresenter.Af(this.a);
            PickMePresenter.Bf(this.a);
        }
    }

    public PickMePresenter() {
        this.r = new a(this);
    }

    static /* synthetic */ void Af(PickMePresenter r0) {
        r0.Ff();
    }

    static /* synthetic */ void Bf(PickMePresenter r0) {
        r0.Jf();
    }

    private void Cf() {
        m.l("FTPickMe#PickMePresenter", "closePickMe", new Object[0]);
        com.yy.hiyo.channel.plugins.pickme.business.base.b r1 = this.q;
        if (r1 == null) goto L5;
        r1.b();
        this.q = null;
    L5:
        com.yy.hiyo.channel.plugins.pickme.ui.base.c r2 = this.p;
        if (r2 == null) goto L8;
        r2.clear();
        this.p = null;
    L8:
        this.l.e(false);
        this.m = false;
        this.n = false;
        this.o = false;
    }

    private void Ff() {
        if (this.o == true) goto L5;
        return;
    L5:
        if (this.n == false) goto L7;
        return;
    L7:
        if (this.q == null) goto L12;
        this.n = true;
        YYPlaceHolderView r5 = (YYPlaceHolderView) bf().m(R.id.pickMeFunctionMenuHolder);
        YYPlaceHolderView r6 = (YYPlaceHolderView) bf().m(R.id.pickMeStageViewHolder);
        YYPlaceHolderView r7 = (YYPlaceHolderView) bf().m(R.id.pickMeWaitingStageViewHolder);
        r r0 = new r((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), ef(), this.l, r5, r6, r7);
        this.p = r0;
        r0.e(this.q.c());
        this.p.e(this);
        this.p.x(this.q.f());
        this.p.resume();
        return;
    }

    private static /* synthetic */ void Gf(Boolean r2) {
        m.l("FTPickMe#PickMePresenter", "requestSwitchMode, switchMode result=%b", new Object[]{r2});
    }

    private void Hf() {
        m.l("FTPickMe#PickMePresenter", "preparePickMe", new Object[0]);
        if (this.m == false) goto L6;
        m.d("FTPickMe#PickMePresenter", "preparePickMe failed, PickMe plugin is running", new Object[0]);
        return;
    L6:
        ((SeatPresenter) getPresenter(SeatPresenter.class)).Cg(false);
        this.m = true;
        com.yy.hiyo.channel.plugins.pickme.base.d r0 = new com.yy.hiyo.channel.plugins.pickme.base.d();
        this.l = r0;
        r0.h((com.yy.hiyo.channel.cbase.context.c) getMvpContext());
        this.l.g(df());
        GameInfo r1 = ((i) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(i.class)).getGameInfoByGid("pickme");
        if (r1 == null) goto L9;
        this.l.f(r1.getGname());
    L10:
        com.yy.hiyo.channel.plugins.pickme.business.b r2 = new com.yy.hiyo.channel.plugins.pickme.business.b(this.l);
        this.q = r2;
        r2.e(new b(this));
        return;
    L9:
        this.l.f(x0.k(R.string.title_pick_me));
        goto L10
    }

    private void If() {
        m.l("FTPickMe#PickMePresenter", "requestSwitchMode", new Object[0]);
        ((ProxyPresenter) getPresenter(ProxyPresenter.class)).mf(com.yy.hiyo.mvp.base.callback.c.d(this, new d()));
    }

    private void Jf() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (Ze().baseInfo.theme != null) goto L8;
    L11:
        ((ThemePresenter) getPresenter(ThemePresenter.class)).Q9().q(new com.yy.hiyo.channel.base.bean.theme.a(R.drawable.bg_pick_me, true));
        return;
    L8:
        if (Ze().baseInfo.theme.getThemeId() <= 0) goto L11;
        m.l("FTPickMe#PickMePresenter", "showPickMeTheme: %d", new Object[]{Integer.valueOf(Ze().baseInfo.theme.getThemeId())});
    }

    public static /* synthetic */ void tf(Boolean r0) {
        Gf(r0);
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.business.base.b uf(PickMePresenter r0) {
        return r0.q;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.business.base.b vf(PickMePresenter r0, com.yy.hiyo.channel.plugins.pickme.business.base.b r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.base.c wf(PickMePresenter r0) {
        return r0.p;
    }

    static /* synthetic */ boolean xf(PickMePresenter r0) {
        return r0.m;
    }

    static /* synthetic */ boolean yf(PickMePresenter r0, boolean r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ boolean zf(PickMePresenter r0, boolean r1) {
        r0.o = r1;
        return r1;
    }

    @Nullable
    public com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a Df() {
        com.yy.hiyo.channel.plugins.pickme.business.base.b r0 = this.q;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.f();
    }

    @Nullable
    public com.yy.hiyo.channel.plugins.pickme.model.base.b Ef() {
        com.yy.hiyo.channel.plugins.pickme.business.base.b r0 = this.q;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.a();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        Ff();
        if (r2 == false) goto L8;
        com.yy.hiyo.channel.plugins.pickme.ui.base.c r3 = this.p;
        if (r3 == null) goto L9;
        r3.resume();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.base.a
    public void Gd(int r1, @Nullable Bundle r2) {
        if (r1 != com.yy.hiyo.channel.plugins.pickme.common.a.f) goto L6;
        If();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NonNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        super.mo751if(r2);
        getChannel().R2().Y2(this.r);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        com.yy.hiyo.channel.plugins.pickme.ui.base.c r2 = this.p;
        if (r2 == null) goto L6;
        r2.pause();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter
    public void lf(long r2) {
        super.lf(r2);
        m.l("FTPickMe#PickMePresenter", "handleModeChange, mode=%d, mPickMeRunning=%b", new Object[]{Long.valueOf(r2), Boolean.valueOf(this.m)});
        if (this.m == true) goto L6;
        Hf();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        com.yy.hiyo.channel.plugins.pickme.ui.base.c r0 = this.p;
        if (r0 == null) goto L5;
        r0.n();
    L5:
        super.onDestroy();
        Cf();
        getChannel().R2().k1(this.r);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(@NonNull h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
