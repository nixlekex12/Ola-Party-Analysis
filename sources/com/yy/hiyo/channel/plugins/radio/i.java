package com.yy.hiyo.channel.plugins.radio;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    public final boolean a(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        return r2.R2().yf().isVideoMode();
    }

    public final boolean b(boolean r1) {
        return r1;
    }

    public final boolean c() {
        return true;
    }
}
