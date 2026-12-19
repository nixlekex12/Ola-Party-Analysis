package com.yy.hiyo.channel.cbase.module.radio;

import com.yy.hiyo.channel.base.bean.b1;
import com.yy.hiyo.channel.base.bean.c1;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IRadioModulePresenter<PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends BaseModulePresenter<PAGE, CONTEXT> {
    public IRadioModulePresenter() {
    }

    public abstract void Af();

    public abstract void Bf();

    @Nullable
    public abstract String Cf();

    public abstract void Df();

    public abstract void Ef();

    public abstract void Ff();

    public abstract void Gf(@NotNull b1 r1, int r2);

    public abstract void Hf();

    public abstract void If();

    public abstract void Jf(boolean r1);

    public abstract void Kf(boolean r1, @Nullable c1 r2);

    public abstract void Lf();

    public abstract void jf(boolean r1);

    public abstract void kf(@NotNull com.yy.base.callback.a<Integer> r1);

    public abstract void lf(boolean r1);

    @Nullable
    public abstract FansBadgeBean mf();

    public abstract int nf();

    public abstract void pf(@NotNull com.yy.appbase.callback.b<b> r1);

    public abstract boolean qf();

    public abstract void rf(@NotNull com.yy.hiyo.channel.cbase.module.radio.mask.a r1);

    public abstract boolean sf();

    public abstract void switchCamera();

    public abstract boolean tf();

    public abstract boolean uf();

    public abstract boolean vf();

    public abstract boolean wf();

    public abstract boolean xf();

    public abstract void yf();

    public abstract void zf();
}
