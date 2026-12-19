package com.yy.hiyo.channel.component.bottombar.toolsItem.turntable;

import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.money.api.turntableclg.CheckEntryReq;
import net.ihago.money.api.turntableclg.CheckEntryRes;
import net.ihago.money.api.turntableclg.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TurnTablePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    private final j h;

    @Nullable
    private CheckEntryRes i;

    public TurnTablePresenter() {
        this.h = k.b(TurnTablePresenter$rpcService$2.INSTANCE);
    }

    public static final /* synthetic */ CheckEntryRes jf(TurnTablePresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ void kf(TurnTablePresenter r0, CheckEntryRes r1) {
        r0.i = r1;
    }

    private final a mf() {
        return (a) this.h.getValue();
    }

    private final void pf() {
        mf().a(new CheckEntryReq()).a().a(new TurnTablePresenter$reqData$1(this)).a(TurnTablePresenter$reqData$2.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        pf();
        return;
    }

    @NotNull
    public final String lf() {
        CheckEntryRes r0 = this.i;
        if (r0 == null) goto L5;
        String r1 = r0.url;
    L6:
        if (r1 != null) goto L9;
        return "";
    L9:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    public final boolean nf() {
        CheckEntryRes r0 = this.i;
        if (r0 == null) goto L5;
        Boolean r1 = r0.pass;
    L6:
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.booleanValue();
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r1, int r2) {
        super.onMyRoleChanged(r1, r2);
        pf();
    }
}
