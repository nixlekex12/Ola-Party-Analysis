package com.yy.hiyo.channel.service.audiopk;

import com.yy.hiyo.channel.base.service.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends com.yy.hiyo.channel.service.a {
    public a(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    public abstract boolean Nh(@NotNull Function1<? super Boolean, Unit> r1);
}
