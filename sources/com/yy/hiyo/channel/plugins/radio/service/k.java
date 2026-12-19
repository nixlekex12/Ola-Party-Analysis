package com.yy.hiyo.channel.plugins.radio.service;

import com.yy.hiyo.channel.base.u;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements u {
    public k() {
    }

    @Override // com.yy.hiyo.channel.base.u
    public void Z8(boolean r2) {
        com.yy.appbase.screenshot.d.a.c(r2);
    }

    @Override // com.yy.hiyo.channel.base.u
    public void to(@NotNull List<Long> r2, @NotNull com.yy.appbase.callback.b<Map<Long, Boolean>> r3) {
        Intrinsics.checkNotNullParameter(r2, "uids");
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.appbase.screenshot.d.a.d(r2, r3);
    }
}
