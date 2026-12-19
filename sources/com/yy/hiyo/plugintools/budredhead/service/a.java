package com.yy.hiyo.plugintools.budredhead.service;

import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.plugintools.base.budredhead.BudRedheadModuleData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.truthordare.GetGameInfoRsp;
import net.ihago.money.api.truthordare.PlayGameRsp;
import net.ihago.money.api.truthordare.ReportEndRsp;
import net.ihago.money.api.truthordare.SetSeatsRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a extends com.yy.hiyo.channel.service.a {
    public a(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Wh(a r0, com.yy.appbase.push.pushhiido.a r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        r0.Th(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGameStatus");
    }

    @NotNull
    public abstract BudRedheadModuleData Nh();

    public abstract void Th(@Nullable com.yy.appbase.push.pushhiido.a<GetGameInfoRsp> r1);

    public abstract void Zh(@Nullable com.yy.appbase.push.pushhiido.a<PlayGameRsp> r1);

    public abstract void bi(@Nullable com.yy.appbase.push.pushhiido.a<ReportEndRsp> r1);

    public abstract void ci(@NotNull List<Long> r1, @Nullable com.yy.appbase.push.pushhiido.a<SetSeatsRsp> r2);

    public abstract void fi(@Nullable com.yy.hiyo.plugintools.base.budredhead.a r1);
}
