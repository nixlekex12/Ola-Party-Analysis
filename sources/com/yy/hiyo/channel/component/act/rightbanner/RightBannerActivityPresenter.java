package com.yy.hiyo.channel.component.act.rightbanner;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.s;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.tools.g;
import com.yy.hiyo.mvp.base.h;

/* JADX INFO: loaded from: classes6.dex */
public class RightBannerActivityPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e, s {
    protected com.yy.hiyo.channel.cbase.tools.actweb.b h;
    private com.yy.hiyo.channel.base.service.plugin.a.b i;
    private com.yy.hiyo.wallet.base.e.c j;

    class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ RightBannerActivityPresenter a;

        a(RightBannerActivityPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(String r3, ChannelPluginData r4) {
            m.l("FTVoiceRoom RightBannerActivityPresenter", "onPluginInfoChanged", new Object[0]);
            this.a.h.r6(false, true);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
            m.l("FTVoiceRoom RightBannerActivityPresenter", "onModeChanged", new Object[0]);
            RightBannerActivityPresenter.jf(this.a);
        }
    }

    class b implements com.yy.hiyo.wallet.base.e.c {
        final /* synthetic */ RightBannerActivityPresenter a;

        b(RightBannerActivityPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.e.c
        public String a() {
            return this.a.getRoomId();
        }

        @Override // com.yy.hiyo.wallet.base.e.c
        public com.yy.hiyo.wallet.base.action.c h(String r2) {
            if (this.a.getRoomId() != null) goto L5;
            return null;
        L5:
            if (this.a.getRoomId().equals(r2) == true) goto L7;
            return null;
        L7:
            return this.a.m3();
        }
    }

    public RightBannerActivityPresenter() {
        this.i = new a(this);
        this.j = new b(this);
    }

    static /* synthetic */ void jf(RightBannerActivityPresenter r0) {
        r0.kf();
    }

    private void kf() {
        this.h.r6(false, false);
    }

    public void C2(com.yy.base.callback.a<int[]> r2) {
        this.h.C2(r2);
    }

    @Override // com.yy.hiyo.channel.base.s
    public boolean C8() {
        if (getChannel().t3().S1() == false) goto L5;
    L8:
        return true;
    L5:
        if (getChannel().t3().N() == true) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(c r1, boolean r2) {
        super.Fc(r1, r2);
        getChannel().R2().Y2(this.i);
        this.h.K0();
    }

    @Override // com.yy.hiyo.channel.base.s
    public int getLocation() {
        if (getChannel().R2().yf().isParty3D() == false) goto L5;
        return 29;
    L5:
        return 3;
    }

    @Override // com.yy.hiyo.channel.base.s
    public String getRoomId() {
        return Ze().baseInfo.gid;
    }

    public void h3(com.yy.base.callback.a<int[]> r2) {
        this.h.h3(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c<c> r2) {
        super.mo751if(r2);
        com.yy.hiyo.channel.cbase.tools.actweb.b r3 = ((g) ServiceManagerProxy.getService(g.class)).pi(r2);
        this.h = r3;
        r3.u5(this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.callback.a
    @NonNull
    public LiveData<Boolean> isDestroyData() {
        return super.isDestroyData();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(c r2) {
        super.la(r2);
        getChannel().R2().k1(this.i);
        this.h.f();
    }

    public void lf(Boolean r2) {
        this.h.setVisible(r2.booleanValue());
    }

    @Override // com.yy.hiyo.channel.base.s
    @Nullable
    public com.yy.hiyo.wallet.base.action.c m3() {
        ChannelTagItem r0 = Ze().baseInfo.tag.getFirstTag();
        com.yy.hiyo.wallet.base.action.c r1 = new com.yy.hiyo.wallet.base.action.c("" + r0.getTagId(), r0.getName());
        r1.m(getChannel().R2().yf().mode);
        r1.k(getChannel().R2().yf().getPluginId());
        r1.l(com.yy.hiyo.channel.base.bean.plugins.a.a(getChannel().R2().yf()));
        r1.j(getChannel().t3().d4());
        return r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).aI();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(String r4, int r5) {
        m.l("FTVoiceRoom RightBannerActivityPresenter", "onMyRoleChanged channelId=%s, newRoleType =%s", new Object[]{r4, Integer.valueOf(r5)});
        this.h.r6(true, false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.h.onPause();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.h.onResume();
    }

    public void sa(boolean r2) {
        this.h.sa(r2);
        if (((IRadioModulePresenter) getPresenter(IRadioModulePresenter.class)).uf() == false) goto L6;
        this.h.setVisible(false);
        return;
    }

    public void se() {
        this.h.se();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NonNull View r2) {
        this.h.ta(r2);
    }
}
