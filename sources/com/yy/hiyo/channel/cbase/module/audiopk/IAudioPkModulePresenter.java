package com.yy.hiyo.channel.cbase.module.audiopk;

import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IAudioPkModulePresenter<PAGE extends c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends BaseModulePresenter<PAGE, CONTEXT> {
    public IAudioPkModulePresenter() {
    }

    public abstract void jf();

    public abstract int kf();

    public abstract long lf();

    @NotNull
    public abstract String mf();

    public abstract int nf();

    public abstract void pf(@NotNull NotifyDataDefine.a r1);

    public abstract void qf(@NotNull a r1);

    public abstract void rf(@NotNull a r1);
}
