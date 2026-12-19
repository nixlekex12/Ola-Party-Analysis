package com.yy.hiyo.channel.service.pluginservice;

import com.yy.hiyo.channel.base.service.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class b extends com.yy.hiyo.channel.service.audiopk.a {
    public b(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.service.audiopk.a
    public boolean Nh(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        return false;
    }
}
