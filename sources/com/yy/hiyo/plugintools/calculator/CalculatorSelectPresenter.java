package com.yy.hiyo.plugintools.calculator;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.plugintools.calculator.callback.CalculatorType;
import com.yy.hiyo.plugintools.calculator.callback.a;
import com.yy.hiyo.plugintools.calculator.ui.CalculatorSelectPanel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.room.api.calculator.ListSpinGameReq;
import net.ihago.room.api.calculator.SpinGame;
import net.ihago.room.api.calculator.SpinGameMeta;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class CalculatorSelectPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements a {

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final List<Integer> j;
    private boolean k;

    public CalculatorSelectPresenter() {
        this.h = k.b(CalculatorSelectPresenter$rpcService$2.INSTANCE);
        this.i = k.b(new CalculatorSelectPresenter$mPanel$2(this));
        this.j = new ArrayList();
    }

    public static final /* synthetic */ CalculatorSelectPanel jf(CalculatorSelectPresenter r0) {
        return r0.mf();
    }

    public static final /* synthetic */ void kf(CalculatorSelectPresenter r0, SpinGame r1) {
        r0.pf(r1);
    }

    public static final /* synthetic */ void lf(CalculatorSelectPresenter r0, boolean r1) {
        r0.k = r1;
    }

    private final CalculatorSelectPanel mf() {
        return (CalculatorSelectPanel) this.i.getValue();
    }

    private final net.ihago.room.api.calculator.a nf() {
        return (net.ihago.room.api.calculator.a) this.h.getValue();
    }

    private final void pf(SpinGame r3) {
        Integer r4 = r3.meta.game_id;
        if (this.j.contains(r4) == false) goto L5;
        this.j.remove(r4);
        return;
    L5:
        List<Integer> r0 = this.j;
        Intrinsics.checkNotNullExpressionValue(r4, "id");
        r0.add(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
    }

    @Override // com.yy.hiyo.plugintools.calculator.callback.a
    public void Pb(@NotNull CalculatorType r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.hiyo.channel.cbase.channelhiido.a.a.t3();
        if (r3 == CalculatorType.FLOAT_GAME_TYPE) goto L5;
    L8:
        j();
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).xf(r3.getValue(), this.j);
        return;
    L5:
        if (this.j.isEmpty() == false) goto L8;
        ToastUtils.n(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.k(R.string.tips_float_game_start_error));
    }

    @Override // com.yy.hiyo.plugintools.calculator.callback.b
    public boolean U9(@NotNull SpinGame r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        List<Integer> r0 = this.j;
        SpinGameMeta r3 = r2.meta;
        if (r3 == null) goto L5;
        Integer r4 = r3.game_id;
    L7:
        return r.Y(r0, r4);
    L5:
        r4 = null;
        goto L7
    }

    public final void j() {
        mf().w3();
    }

    @Override // com.yy.hiyo.plugintools.calculator.callback.b
    public void kd(@NotNull SpinGame r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        pf(r2);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.p1(String.valueOf(r2.meta.game_id));
    }

    public final void qf() {
        mf().a0(ef());
        if (this.k == false) goto L5;
        return;
    L5:
        nf().a(new ListSpinGameReq()).d(e()).a().a(new CalculatorSelectPresenter$showPanel$1(this));
    }
}
