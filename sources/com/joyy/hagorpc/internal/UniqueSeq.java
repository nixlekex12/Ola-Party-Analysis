package com.joyy.hagorpc.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class UniqueSeq {

    @NotNull
    public static final UniqueSeq a = null;

    @NotNull
    private static final com.hago.kmmbase.k b = null;
    private static long c;

    static {
        a = new UniqueSeq();
        b = new com.hago.kmmbase.k();
        c = com.hago.kmmbase.c.a.a();
    }

    private UniqueSeq() {
    }

    public static final /* synthetic */ long a() {
        return c;
    }

    public static final /* synthetic */ void b(long r0) {
        c = r0;
    }

    public final long c() {
        return ((Number) com.hago.kmmbase.l.d(b, null, UniqueSeq$uniqueSeq$1.INSTANCE, 1, null)).longValue();
    }
}
