package com.yy.hiyo.channel.component.theme;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.j;
import com.yy.weight.YYPlaceHolderView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class ThemePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements a, com.yy.hiyo.channel.cbase.context.e {
    private final t<ThemeItemBean> h;
    private final t<ThemeItemBean> i;
    private final t<com.yy.hiyo.channel.base.bean.theme.a> j;
    private e k;
    private final j.a<q> l;

    public ThemePresenter() {
        this.h = new t();
        this.i = new t();
        this.j = new t();
        this.l = new b(this);
    }

    public static /* synthetic */ void jf(ThemePresenter r0, q r1) {
        r0.mf(r1);
    }

    private /* synthetic */ void mf(q r9) {
        if (r9 != null) goto L5;
    L13:
        if (r9 != null) goto L15;
        return;
    L15:
        if (r9.b != q.b.t) goto L21;
        m.l("FTVoiceRoom ThemePresenter", "UriNewThemeNotify", new Object[0]);
        if (bf().t() == false) goto L22;
        ((TopPresenter) getPresenter(TopPresenter.class)).pg();
        ((TopPresenter) getPresenter(TopPresenter.class)).qg();
        return;
    L22:
        return;
    L21:
        return;
    L5:
        if (p1.k(r9.a, getChannel().e()) == false) goto L13;
        if (r9.b != q.b.s) goto L13;
        m.l("FTVoiceRoom ThemePresenter", "UriSetThemeNotify theme:" + r9.c.o.b, new Object[0]);
        pf(r9.c.o.b);
        if (ChannelDefine.c(B()) == true) goto L13;
        if (Ze().baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L13;
        d1.y(com.yy.hiyo.channel.creator.m.a.a(cf(), Integer.valueOf(B())), com.yy.base.utils.json.a.o(Ze().baseInfo.theme));
        goto L13
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        e r3 = this.k;
        if (r3 == null) goto L5;
        r3.k(r2);
    L5:
        if (r2 == true) goto L11;
        if (this.h.f() == null) goto L18;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.N0(this.h.f().getThemeId());
        return;
    L18:
        return;
    L11:
        if (this.j.f() == null) goto L15;
        LiveData r4 = this.j;
        Object r5 = (com.yy.hiyo.channel.base.bean.theme.a) r4.f();
    L13:
        r4.q(r5);
        return;
    L15:
        if (this.h.f() == null) goto L19;
        r4 = this.h;
        r5 = (ThemeItemBean) r4.f();
        goto L13
    }

    @Override // com.yy.hiyo.channel.component.theme.a
    public t<com.yy.hiyo.channel.base.bean.theme.a> Q9() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.component.theme.a
    public LiveData<ThemeItemBean> f0() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r5) {
        super.mo751if(r5);
        com.yy.base.featurelog.d.b("FTVoiceRoomTheme", "onInit", new Object[0]);
        m.l("FTVoiceRoom ThemePresenter", "onInit gid:%s theme:%s", new Object[]{cf(), Ze().baseInfo.theme});
        pf(Ze().baseInfo.theme);
        L2().a(this.l);
        if (ChannelDefine.c(B()) == false) goto L5;
        return;
    L5:
        if (Ze().baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L9;
        d1.y(com.yy.hiyo.channel.creator.m.a.a(cf(), Integer.valueOf(B())), com.yy.base.utils.json.a.o(Ze().baseInfo.theme));
        return;
    }

    public Drawable kf() {
        e r0 = this.k;
        if (r0 != null) goto L5;
        return null;
    L5:
        View r1 = r0.c().findViewById(R.id.channelBgImgView);
        if ((r1 instanceof ImageView) == true) goto L8;
        return null;
    L8:
        return ((ImageView) r1).getDrawable();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        e r2 = this.k;
        if (r2 == null) goto L6;
        r2.l();
        return;
    }

    public LiveData<ThemeItemBean> lf() {
        return this.i;
    }

    public void nf(ThemeItemBean r3) {
        if (Ze() == null) goto L5;
        Ze().baseInfo.partyTheme = r3;
    L5:
        ThemeResManager.INSTANCE.setPartyTheme(getChannel().l(), r3);
        this.i.q(r3);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        L2().b(this.l);
        e r0 = this.k;
        if (r0 == null) goto L5;
        r0.j();
        this.k = null;
    L5:
        super.onDestroy();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onPageResume() {
        m.l("FTVoiceRoom ThemePresenter", "onPageResume gid:%s theme:%s", new Object[]{cf(), f0().f()});
        if (f0().f() == null) goto L6;
        pf(f0().f());
        return;
    }

    public void pf(ThemeItemBean r4) {
        m.l("FTVoiceRoom ThemePresenter", "setTheme pluginId:%s theme:%s", new Object[]{cf(), r4});
        if (Ze() == null) goto L6;
        if (r4 == null) goto L6;
        Ze().baseInfo.theme = r4;
    L6:
        this.h.q(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    @NotNull
    public void ta(@NonNull View r3) {
        if ((r3 instanceof YYPlaceHolderView) == false) goto L6;
        e r0 = new e(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.k = r0;
        ((YYPlaceHolderView) r3).c(r0.c());
    L10:
        e r4 = this.k;
        if (r4 == null) goto L14;
        r4.m(this);
        return;
    L14:
        return;
    L6:
        if (this.k != null) goto L10;
        if ((r3 instanceof YYFrameLayout) == false) goto L10;
        this.k = new e((YYFrameLayout) r3);
        goto L10
    }
}
