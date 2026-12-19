package com.hiyo.grace;

import com.hiyo.grace.exception.GraceCodeException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class o0 {

    @NotNull
    public static final o0 a = null;

    @NotNull
    private static final CopyOnWriteArrayList<h0> b = null;

    static {
        a = new o0();
        b = new CopyOnWriteArrayList();
    }

    private o0() {
    }

    private final int b(Throwable r3) {
        if (com.hiyo.grace.bridge.d.g() == true) goto L6;
        return 250;
    L6:
        if ((r3 instanceof GraceCodeException) == true) goto L11;
        return 31;
    L11:
        return (int) ((GraceCodeException) r3).getCode();
    }

    private final int d(Throwable r4) {
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        int r1 = ((h0) r0.next()).a(r4);
        if (r1 == 31) goto L4;
        return r1;
    L8:
        return 31;
    }

    public final void a(@NotNull h0 r3) {
        Intrinsics.checkNotNullParameter(r3, "transform");
        CopyOnWriteArrayList<h0> r0 = b;
        if (r0.contains(r3) == true) goto L6;
        r0.add(r3);
        return;
    }

    public final int c(@Nullable Throwable r3) {
        int r0 = d(r3);
        if (r0 == 31) goto L6;
        return r0;
    L6:
        return b(r3);
    }

    public final boolean e(@Nullable Throwable r3) {
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        Boolean r1 = ((h0) r0.next()).b(r3);
        if (r1 == null) goto L4;
        return r1.booleanValue();
    L10:
        if (com.hiyo.grace.bridge.d.g() == true) goto L13;
        return false;
    L13:
        if ((r3 instanceof GraceCodeException) == true) goto L15;
        return false;
    L15:
        return ((GraceCodeException) r3).getCanRetry();
    }
}
