package com.hiyo.gamebase;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final CopyOnWriteArrayList<b> b = null;

    static {
        a = new c();
        b = new CopyOnWriteArrayList();
    }

    private c() {
    }

    public final void a(@NotNull String r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "engineType");
        Intrinsics.checkNotNullParameter(r4, "gameId");
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((b) r0.next()).c(r3, r4, r5);
        goto L4
    }

    public final void b(@NotNull String r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "engineType");
        Intrinsics.checkNotNullParameter(r4, "gameId");
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((b) r0.next()).a(r3, r4, r5);
        goto L4
    }

    public final void c(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "engineType");
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((b) r0.next()).b(r3, r4);
        goto L4
    }
}
