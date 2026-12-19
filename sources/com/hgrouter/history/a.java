package com.hgrouter.history;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {

    @NotNull
    private final String a;

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        this.a = r2;
    }
}
