package com.yy.hiyo.channel.component.act;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.wallet.base.action.GiftPanelAction;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private t<GiftPanelAction> h;
    private t<Boolean> i;
    private com.yy.hiyo.wallet.base.action.c j;
    private com.yy.hiyo.channel.base.service.plugin.a.b k;

    class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ ActivityPresenter a;

        a(ActivityPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(String r1, boolean r2) {
            ActivityPresenter.kf(this.a, true);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r1, r2, r3);
        }
    }

    public ActivityPresenter() {
        this.k = new a(this);
    }

    public static /* synthetic */ void jf(ActivityPresenter r0, GiftPanelAction r1) {
        r0.nf(r1);
    }

    static /* synthetic */ void kf(ActivityPresenter r0, boolean r1) {
        r0.qf(r1);
    }

    @NotNull
    private com.yy.hiyo.wallet.base.action.c m3() {
        ChannelTagItem r0 = Ze().baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r1 = new com.yy.hiyo.wallet.base.action.c("" + r0.getTagId(), r0.getName());
        r1.m(getChannel().R2().yf().mode);
        r1.k(getChannel().R2().yf().getPluginId());
        r1.l(com.yy.hiyo.channel.base.bean.plugins.a.a(getChannel().R2().yf()));
        r1.j(getChannel().t3().d4());
        return r1;
    }

    private /* synthetic */ void nf(GiftPanelAction r6) {
        boolean r1 = false;
        m.l("FTVoiceRoom activity ActivityPresenter", "fetchGiftActivities response %s, isGiftIconClicked %b", new Object[]{r6, Boolean.valueOf(mf())});
        this.h.q(r6);
        t<Boolean> r0 = this.i;
        if (r6 != null) goto L5;
    L7:
        r0.q(Boolean.valueOf(r1));
        return;
    L5:
        if (mf() == true) goto L7;
        r1 = true;
        goto L7
    }

    private void qf(boolean r5) {
        m.l("FTVoiceRoom activity ActivityPresenter", "requestActivities isGiftIconClicked %b", new Object[]{Boolean.valueOf(mf())});
        com.yy.hiyo.wallet.base.action.c r0 = m3();
        this.j = r0;
        ((com.yy.hiyo.wallet.base.b) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.b.class)).O1(e(), r0, com.yy.hiyo.mvp.base.callback.c.d(this, new e(this)), r5);
        if (mf() == false) goto L6;
        this.i.q(Boolean.FALSE);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        super.Fc(r3, r4);
        if (r4 == false) goto L5;
    L7:
        final com.yy.weight.reddot.d r5 = com.yy.weight.reddot.d.b(false);
        LiveData<Boolean> r6 = lf();
        i r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2();
        Objects.requireNonNull(r5);
        r6.j(r0, new d(r5));
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Kf(r5);
        return;
    L5:
        if (ChannelDefine.n(getChannel().R2().yf().mode) == false) goto L7;
        getChannel().R2().Y2(this.k);
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1) {
        super.mo751if(r1);
        this.h = new com.yy.hiyo.channel.component.seat.d();
        this.i = new com.yy.hiyo.channel.component.seat.d();
        qf(true);
    }

    public LiveData<Boolean> lf() {
        return this.i;
    }

    public boolean mf() {
        return com.yy.hiyo.channel.cbase.utils.preference.a.b().getBoolean("first_charge", false);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((com.yy.hiyo.wallet.base.e) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(com.yy.hiyo.wallet.base.e.class)).aI();
        getChannel().R2().k1(this.k);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void pf() {
        com.yy.hiyo.channel.cbase.utils.preference.a.b().edit().putBoolean("first_charge", true).apply();
        this.i.q(Boolean.FALSE);
    }
}
