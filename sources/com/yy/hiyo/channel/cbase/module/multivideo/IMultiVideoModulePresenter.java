package com.yy.hiyo.channel.cbase.module.multivideo;

import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IMultiVideoModulePresenter<PAGE extends c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends BaseModulePresenter<PAGE, CONTEXT> {
    public IMultiVideoModulePresenter() {
    }

    public abstract boolean jf();

    public abstract void kf(@NotNull Function0<Unit> r1);

    public abstract void lf(boolean r1);

    public abstract void mf();

    public abstract void nf(int r1, long r2, boolean r4, boolean r5, @Nullable z0 r6);

    public abstract void pf();

    public abstract void qf();

    public abstract boolean rf();

    public abstract void sf(boolean r1);
}
