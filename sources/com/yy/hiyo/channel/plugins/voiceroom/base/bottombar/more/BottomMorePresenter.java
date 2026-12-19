package com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more;

import com.live.party.R;
import com.yy.base.featurelog.d;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class BottomMorePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements j1, b {

    @Nullable
    private c h;

    @Nullable
    private a i;

    public BottomMorePresenter() {
    }

    private final boolean jf() {
        String r0 = x0.k(R.string.short_tips_charisma_calcu);
        if (ChannelDefine.m(getChannel().R2().yf().mode) == true) goto L8;
        Integer r1 = 14;
        if (r1.equals(Integer.valueOf(getChannel().R2().yf().mode)) == true) goto L7;
        String r2 = x0.k(R.string.short_tips_game);
        ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.l(R.string.tips_click_x_when_in_x, new Object[]{r0, r2}), 0);
    L7:
        return false;
    L8:
        return true;
    }

    private final boolean kf() {
        if (e0() == true) goto L7;
        if (getChannel().t3().N() == true) goto L7;
    L15:
        a r0 = nf();
        if (r0 == null) goto L20;
        r0.setCalculatorView(0);
        return false;
    L20:
        return false;
    L7:
        if (getChannel().T2().X1(com.yy.appbase.account.b.n()) == false) goto L15;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.z();
        if (ChannelDefine.m(getChannel().R2().yf().mode) == false) goto L11;
        sf();
    L14:
        return true;
    L11:
        a r1 = nf();
        if (r1 == null) goto L14;
        r1.setCalculatorView(3);
        goto L14
    }

    protected final boolean C8() {
        if (getChannel().t3().d4() != 15) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        getChannel().T2().o2(this);
        this.h = r2;
    }

    public void I7() {
        b.a.a(this);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.more.b
    public void Vb() {
        j();
        d.b("FTChannelBottomBar", "点击 计数器, isGameMode: %s", new Object[]{Boolean.valueOf(qf())});
        if (jf() == false) goto L5;
        pf();
    L5:
        d1.u("key_channel_calculator", true);
    }

    protected final boolean e0() {
        return getChannel().t3().O(com.yy.appbase.account.b.n());
    }

    public void j() {
        a r0 = nf();
        if (r0 == null) goto L6;
        r0.n7(ef());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable c r1) {
        super.la(r1);
        getChannel().T2().Q6(this);
    }

    public void lf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        boolean r1 = kf();
        boolean r2 = mf();
        if (r1 == true) goto L10;
        if (r2 == true) goto L10;
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Mi(false, false);
        return;
    L10:
        ((BottomPresenter) getPresenter(BottomPresenter.class)).Mi(true, false);
    }

    protected boolean mf() {
        return false;
    }

    @Nullable
    protected a nf() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        rf(null);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r1, int r2) {
        super.onMyRoleChanged(r1, r2);
        lf();
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r1) {
        if (e0() == false) goto L5;
    L6:
        lf();
        return;
    L5:
        if (getChannel().t3().N() == true) goto L6;
    }

    protected void pf() {
        ((IPlayToolsManager) getPresenter(IPlayToolsManager.class)).jf();
        RoomTrack r0 = RoomTrack.INSTANCE;
        String r1 = getChannel().e();
        if (((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).tf(getChannel().e()) == false) goto L5;
        String r2 = "2";
    L6:
        r0.moreCalculatorClick(r1, r2);
        return;
    L5:
        r2 = "1";
        goto L6
    }

    protected final boolean qf() {
        return ChannelDefine.f(getChannel().R2().yf().mode);
    }

    protected void rf(@Nullable a r1) {
        this.i = r1;
    }

    protected void sf() {
        if (((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).tf(getChannel().e()) == false) goto L7;
        a r0 = nf();
        if (r0 == null) goto L12;
        int r1 = 2;
    L10:
        r0.setCalculatorView(r1);
        return;
    L12:
        return;
    L7:
        r0 = nf();
        if (r0 == null) goto L13;
        r1 = 1;
        goto L10
    }

    public void x6() {
        b.a.b(this);
    }
}
