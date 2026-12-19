package com.yy.hiyo.channel.cbase.plugintools;

import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import com.yy.weight.YYPlaceHolderView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IPlayToolsManager<PAGE extends c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends BaseModulePresenter<PAGE, CONTEXT> {
    public IPlayToolsManager() {
    }

    public abstract void jf();

    public abstract void kf(@NotNull e r1);

    @NotNull
    public abstract b lf(@Nullable YYPlaceHolderView r1);

    public abstract void mf();
}
