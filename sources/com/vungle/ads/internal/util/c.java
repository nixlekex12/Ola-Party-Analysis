package com.vungle.ads.internal.util;

import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c {

    @NotNull
    public static final c INSTANCE = null;

    static {
        INSTANCE = new c();
    }

    private c() {
    }

    @JvmStatic
    public static final synchronized void addToSet(@NotNull HashSet<String> r2, @NotNull String r3) {
        monitor-enter(c.class);
        Intrinsics.checkNotNullParameter(r2, "hashset");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r3, "set");     // Catch: Throwable -> L7
        r2.add(r3);     // Catch: Throwable -> L7
        monitor-exit(c.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    @NotNull
    public static final synchronized HashSet<String> getNewHashSet(@Nullable HashSet<String> r2) {
        monitor-enter(c.class);
        HashSet<String> r1 = new HashSet(r2);     // Catch: Throwable -> L7
        monitor-exit(c.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
