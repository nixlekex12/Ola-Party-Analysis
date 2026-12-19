package com.yy.hiyo.plugintools;

import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbsPlayToolsPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    public AbsPlayToolsPresenter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void kf(AbsPlayToolsPresenter r0, com.yy.appbase.callback.b r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        r0.jf(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onClose");
    }

    public abstract void jf(@Nullable com.yy.appbase.callback.b<String> r1);

    public abstract void lf(@NotNull e r1);
}
