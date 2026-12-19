package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends x5 {
    public final int g;

    @NotNull
    public final String h;

    public v0(int r10, @Nullable String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, "trace");
        StringBuilder r0 = new StringBuilder();
        r0.append("reason - ");
        r0.append(r10);
        r0.append(" description - ");
        if (r11 != null) goto L5;
        r11 = "ApplicationExit";
    L5:
        r0.append(r11);
        super(null, "AppExitReasonReporting", "AppExitReasonEvent", me.a("AppExitEvent", r0.toString(), r12, null, 8), 1);
        this.g = r10;
        this.h = r12;
    }
}
