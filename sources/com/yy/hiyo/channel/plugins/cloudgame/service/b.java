package com.yy.hiyo.channel.plugins.cloudgame.service;

import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ymicro.srv.cloudgaming.GetRoomGameStatusRes;
import net.ihago.ymicro.srv.cloudgaming.LaunchGameRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends com.yy.hiyo.channel.service.a {
    public b(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    public abstract void Nh();

    public abstract void Th(@Nullable k<GetRoomGameStatusRes> r1);

    public abstract void Wh(@NotNull String r1, @NotNull String r2, @NotNull Function1<? super List<? extends GiftItemInfo>, Unit> r3);

    public abstract void Zh(@NotNull String r1, @NotNull String r2, @NotNull k<LaunchGameRes> r3);
}
