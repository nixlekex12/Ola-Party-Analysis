package com.yy.hiyo.channel.component.divide;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.cbase.tools.f;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class Divide3DGiftPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private boolean h;

    @NotNull
    private final j i;

    @NotNull
    private final Runnable j;

    @NotNull
    private final j k;

    public Divide3DGiftPresenter() {
        this.i = k.b(new Divide3DGiftPresenter$animView$2(this));
        this.j = new a();
        this.k = k.b(new Divide3DGiftPresenter$mGiftBroadcastCallback$2(this));
    }

    public static /* synthetic */ void jf() {
        rf();
    }

    public static final /* synthetic */ d kf(Divide3DGiftPresenter r0) {
        return r0.pf();
    }

    public static final /* synthetic */ Runnable lf(Divide3DGiftPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ boolean mf(Divide3DGiftPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void nf(Divide3DGiftPresenter r0, boolean r1) {
        r0.h = r1;
    }

    private final d pf() {
        return (d) this.i.getValue();
    }

    private final f qf() {
        return (f) this.k.getValue();
    }

    private static final void rf() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        m r1 = (m) r0.U(m.class);
        if (r1 == null) goto L11;
        BalanceKvoInfo r2 = r1.Sf();
        if (r2 == null) goto L12;
        r2.forceReq();
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).H0(qf());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        d r0 = pf();
        if (r0.getParent() != null) goto L5;
    L13:
        u.Z(this.j);
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Z0(qf());
        return;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (g.f == false) goto L13;
        throw e;
    }
}
