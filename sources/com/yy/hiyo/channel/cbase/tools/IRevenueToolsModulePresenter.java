package com.yy.hiyo.channel.cbase.tools;

import android.graphics.Point;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IRevenueToolsModulePresenter<PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends BaseModulePresenter<PAGE, CONTEXT> {
    public IRevenueToolsModulePresenter() {
    }

    public abstract void Af();

    public abstract void Bf();

    public abstract void Cf();

    public abstract void Df(@NotNull com.yy.hiyo.wallet.base.revenue.prop.bean.e r1);

    public abstract void Ef(boolean r1);

    @NotNull
    public abstract c Ff(@NotNull YYPlaceHolderView r1);

    public abstract void Gf(@NotNull YYPlaceHolderView r1);

    public abstract void H0(@Nullable f r1);

    public abstract void Hf(@Nullable h r1);

    public abstract void If(@NotNull com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r1);

    public abstract void Jf();

    public abstract void Kf();

    public abstract void Lf();

    public abstract void Mf(@NotNull View r1, long r2, @NotNull BubbleStyle.ArrowDirection r4);

    public abstract void Nf(@NotNull View r1, long r2, @NotNull BubbleStyle.ArrowDirection r4, @NotNull String r5, @NotNull List<PackageGiftInfo> r6);

    public abstract void Of();

    public abstract void Pf(long r1, @Nullable String r3, @Nullable com.yy.hiyo.channel.base.bean.g r4);

    public abstract void Qf(long r1, @Nullable Point r3);

    public abstract void Z0(@Nullable f r1);

    public abstract void jf(@NotNull com.yy.hiyo.wallet.base.revenue.gift.event.b r1);

    public abstract void kf(@NotNull com.yy.appbase.roomfloat.a r1);

    public abstract void lf();

    public abstract void mf(int r1, int r2, @NotNull com.yy.appbase.callback.b<Boolean> r3);

    @NotNull
    public abstract com.yy.hiyo.channel.pk.point.a nf(@NotNull YYPlaceHolderView r1, @NotNull Function0<? extends View> r2, @NotNull String r3, long r4, @NotNull com.yy.hiyo.channel.pk.point.b r6, @NotNull Function0<Unit> r7);

    @Nullable
    public abstract ViewGroup pf();

    @Nullable
    public abstract String qf(int r1);

    @Nullable
    public abstract String rf(long r1);

    public abstract void sf();

    public abstract void start();

    public abstract boolean tf(@Nullable String r1);

    public abstract void uf(@NotNull Message r1);

    public abstract void vf();

    public abstract void wf();

    public abstract void xf(int r1, @Nullable List<Integer> r2);

    public abstract void yf(int r1);

    public abstract void zf(@NotNull ShowGiftPanelParam r1);
}
