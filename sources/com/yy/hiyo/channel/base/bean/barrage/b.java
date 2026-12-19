package com.yy.hiyo.channel.base.bean.barrage;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.roommsg.BulletScreenBroadCast;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends a {

    @NotNull
    private final BulletScreenBroadCast d;

    public b(@NotNull BulletScreenBroadCast r2) {
        Intrinsics.checkNotNullParameter(r2, "bulletScreen");
        super(1);
        this.d = r2;
    }

    @NotNull
    public final BulletScreenBroadCast f() {
        return this.d;
    }
}
