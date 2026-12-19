package com.yy.hiyo.channel.cbase.publicscreen.callback;

import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IPublicScreenModulePresenter<PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends BaseModulePresenter<PAGE, CONTEXT> {
    public IPublicScreenModulePresenter() {
    }

    public abstract void jf(@NotNull Function1<? super Message, Unit> r1);

    @Nullable
    public abstract View kf();

    @NotNull
    public abstract a lf();

    @Nullable
    public abstract View mf(@NotNull Context r1, @Nullable ViewGroup r2, @NotNull BaseImMsg r3);

    @NotNull
    public final g nf() {
        return ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
    }

    @Nullable
    public abstract j pf();

    public abstract void qf();

    @Nullable
    public abstract c rf(@NotNull com.yy.hiyo.channel.base.service.j r1, @NotNull EnterParam r2, @NotNull YYPlaceHolderView r3, @Nullable b r4, boolean r5);

    public abstract void sf();

    public abstract void ta(@Nullable View r1);

    public abstract void tf(@NotNull String r1);

    public abstract void uf(@NotNull String r1, @NotNull com.yy.base.callback.a<List<String>> r2);

    public abstract void vf(long r1);

    public abstract void wf();

    public abstract void xf();

    public abstract void yf(@NotNull String r1, @Nullable String r2, @Nullable String r3, long r4, @NotNull String r6, @Nullable BaseImMsg r7);

    public abstract void zf(boolean r1);
}
