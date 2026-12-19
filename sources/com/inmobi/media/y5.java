package com.inmobi.media;

import com.inmobi.commons.core.configs.CrashConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class y5 {

    @NotNull
    public final rc a;

    @NotNull
    public final rc b;

    @NotNull
    public final rc c;

    @NotNull
    public final rc d;

    public y5(@NotNull CrashConfig r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        this.a = new rc(r4.getCrashConfig().getSamplingPercent());
        this.b = new rc(r4.getCatchConfig().getSamplingPercent());
        this.c = new rc(r4.getANRConfig().getWatchdog().getSamplingPercent());
        this.d = new rc(r4.getANRConfig().getAppExitReason().getSamplingPercent());
    }
}
