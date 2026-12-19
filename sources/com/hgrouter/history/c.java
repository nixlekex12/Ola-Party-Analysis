package com.hgrouter.history;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {

    @NotNull
    private final String a;

    public c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.a = r2;
    }
}
