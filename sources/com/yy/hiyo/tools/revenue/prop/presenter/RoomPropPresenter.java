package com.yy.hiyo.tools.revenue.prop.presenter;

import android.graphics.Point;
import android.os.Message;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.tools.f;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.wallet.base.revenue.gift.bean.d;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.base.revenue.prop.bean.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RoomPropPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {
    public RoomPropPresenter() {
    }

    private final boolean sf() {
        if (getChannel().R2().yf().mode != 19) goto L5;
        return true;
    L5:
        return false;
    }

    public final void Af(int r2) {
        if (sf() == false) goto L5;
        ((RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class)).Gf(r2);
        return;
    L5:
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Xf(r2);
    }

    public final void Bf(@NotNull ShowGiftPanelParam r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        if (sf() == false) goto L5;
        ((RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class)).Hf(r2);
        return;
    L5:
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Yf(r2);
    }

    public final void Cf(@Nullable String r2) {
        if (sf() == true) goto L6;
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Zf(r2);
        return;
    }

    public final void Df(@Nullable String r3) {
        if (sf() == false) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(RoomInnerGiftPresenter.class) == false) goto L9;
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).ag(r3);
        return;
    }

    public final void Ef(long r2, @Nullable Point r4) {
        if (sf() == true) goto L6;
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).bg(Long.valueOf(r2), r4);
        return;
    }

    public final void H0(@Nullable f r2) {
        if (sf() == false) goto L5;
        AbsRoomPropPresenter r0 = (RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class);
    L6:
        r0.H0(r2);
        return;
    L5:
        r0 = (RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class);
        goto L6
    }

    public final void Z0(@Nullable f r2) {
        if (sf() == false) goto L5;
        AbsRoomPropPresenter r0 = (RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class);
    L6:
        r0.Z0(r2);
        return;
    L5:
        r0 = (RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class);
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        if (sf() == false) goto L5;
        Class r3 = RoomInnerVirtualPropPresenter.class;
    L6:
        getPresenter(r3);
        return;
    L5:
        r3 = RoomInnerGiftPresenter.class;
        goto L6
    }

    public final void jf(@Nullable d r2, int r3) {
        if (sf() == true) goto L6;
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Jf(r2, r3);
        return;
    }

    public final void kf(@Nullable com.yy.hiyo.wallet.base.revenue.gift.event.a r2) {
        if (sf() == true) goto L6;
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Kf(r2);
        return;
    }

    public final void lf(@NotNull com.yy.hiyo.wallet.base.revenue.gift.event.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        if (sf() == false) goto L5;
        AbsRoomPropPresenter r0 = (RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class);
    L6:
        r0.kf(r2);
        return;
    L5:
        r0 = (RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class);
        goto L6
    }

    public final void mf(int r2, int r3, @NotNull com.yy.appbase.callback.b<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (sf() == true) goto L5;
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).mf(r2, r3, r4);
    L5:
        r4.O1(Boolean.FALSE, new Object[0]);
    }

    public final void nf(int r2, int r3, @NotNull com.yy.appbase.callback.b<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (sf() == true) goto L5;
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Lf(r2, r3, r4);
    L5:
        r4.O1(Boolean.FALSE, new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Nullable
    public final ViewGroup pf() {
        if (sf() == false) goto L5;
        return null;
    L5:
        return ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Mf();
    }

    public final int qf() {
        if (sf() == false) goto L5;
        AbsRoomPropPresenter r0 = (RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class);
    L7:
        return r0.pf();
    L5:
        r0 = (RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class);
        goto L7
    }

    @Nullable
    public final com.yy.hiyo.wallet.base.revenue.prop.bean.b rf() {
        if (sf() == false) goto L5;
        AbsRoomPropPresenter r0 = (RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class);
    L6:
        r0.qf();
        return null;
    L5:
        r0 = (RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class);
        goto L6
    }

    public final void tf(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (sf() == false) goto L5;
        AbsRoomPropPresenter r0 = (RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class);
    L6:
        r0.wf(r2);
        return;
    L5:
        r0 = (RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class);
        goto L6
    }

    public final void uf() {
        if (sf() == false) goto L5;
        ((RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class)).xf();
        return;
    L5:
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).xf();
    }

    public final void vf() {
        if (sf() == true) goto L6;
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Sf();
        return;
    }

    public final void wf(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        if (sf() == false) goto L5;
        AbsRoomPropPresenter r0 = (RoomInnerVirtualPropPresenter) getPresenter(RoomInnerVirtualPropPresenter.class);
    L6:
        r0.yf(r2);
        return;
    L5:
        r0 = (RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class);
        goto L6
    }

    public final void xf(boolean r2) {
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Tf(r2);
    }

    public final void yf(@Nullable com.yy.hiyo.channel.cbase.tools.h r2) {
        if (sf() == true) goto L6;
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Uf(r2);
        return;
    }

    public final void zf(@NotNull com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        ((RoomInnerGiftPresenter) getPresenter(RoomInnerGiftPresenter.class)).Vf(r2);
    }
}
