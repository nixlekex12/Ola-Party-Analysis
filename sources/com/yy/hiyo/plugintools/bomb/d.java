package com.yy.hiyo.plugintools.bomb;

import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.hitbymouth.CloseGameRes;
import net.ihago.money.api.hitbymouth.GameNotifyInfo;
import net.ihago.money.api.hitbymouth.PublishAnswerRes;
import net.ihago.money.api.hitbymouth.RandomWordRes;
import net.ihago.money.api.hitbymouth.StartGameRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class d extends com.yy.hiyo.channel.service.a {
    public d(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Wh(d r0, com.yy.appbase.push.pushhiido.a r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        r0.Th(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeGame");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fi(d r0, com.yy.appbase.push.pushhiido.a r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = null;
    L6:
        r0.ci(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: playAgain");
    }

    public abstract void A1();

    public abstract void Nh(@NotNull com.yy.appbase.push.pushhiido.a<GameNotifyInfo> r1);

    public abstract void Th(@Nullable com.yy.appbase.push.pushhiido.a<CloseGameRes> r1);

    @NotNull
    public abstract BombModuleData Zh();

    public abstract void bi(long r1);

    public abstract void ci(@Nullable com.yy.appbase.push.pushhiido.a<StartGameRes> r1);

    public abstract void gi(long r1, long r3, @Nullable com.yy.appbase.push.pushhiido.a<PublishAnswerRes> r5);

    public abstract void hi(@NotNull String r1, @Nullable com.yy.appbase.push.pushhiido.a<RandomWordRes> r2);

    public abstract void ki(@NotNull com.yy.appbase.push.pushhiido.a<GameNotifyInfo> r1);

    public abstract void oi(@NotNull List<Long> r1, long r2, long r4, @Nullable com.yy.appbase.push.pushhiido.a<StartGameRes> r6);

    public abstract void si(@NotNull List<Long> r1, @NotNull String r2, @NotNull String r3, @Nullable com.yy.appbase.push.pushhiido.a<StartGameRes> r4);
}
