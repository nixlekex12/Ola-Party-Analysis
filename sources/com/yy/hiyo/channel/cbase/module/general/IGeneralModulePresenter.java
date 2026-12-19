package com.yy.hiyo.channel.cbase.module.general;

import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IGeneralModulePresenter<PAGE extends c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends BaseModulePresenter<PAGE, CONTEXT> {
    public IGeneralModulePresenter() {
    }

    public abstract void jf();

    public abstract void kf(@Nullable Runnable r1);
}
