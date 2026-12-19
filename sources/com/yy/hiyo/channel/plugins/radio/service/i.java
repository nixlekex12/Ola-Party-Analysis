package com.yy.hiyo.channel.plugins.radio.service;

import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.plugins.radio.RadioPage;
import com.yy.hiyo.channel.plugins.radio.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements com.yy.hiyo.channel.service.radio.a {
    public i() {
    }

    public static /* synthetic */ String b(String r0) {
        return c(r0);
    }

    private static final String c(String r1) {
        Intrinsics.checkNotNullParameter(r1, "$cid");
        return r1;
    }

    @Override // com.yy.hiyo.channel.service.radio.a
    @NotNull
    public com.yy.hiyo.channel.cbase.module.radio.a Ga(@NotNull final String r3, @NotNull AbsChannelWindow r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "window");
        return new RadioPage(r4, new h(r3));
    }

    @Override // com.yy.hiyo.channel.service.radio.a
    public boolean QJ() {
        return w.a.a();
    }
}
