package com.yy.hiyo.channel.cbase.module.audiopk;

import android.util.Pair;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.BaseModulePresenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IAudioInnerPkModulePresenter<PAGE extends c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> extends BaseModulePresenter<PAGE, CONTEXT> {
    public IAudioInnerPkModulePresenter() {
    }

    public abstract void jf(@NotNull String r1, @NotNull Function1<? super Boolean, Unit> r2);

    public abstract int kf();

    public abstract long lf();

    @NotNull
    public abstract String mf();

    public abstract int nf();

    @NotNull
    public abstract Pair<List<Long>, List<Long>> pf();

    public abstract void showInvitePanel();
}
