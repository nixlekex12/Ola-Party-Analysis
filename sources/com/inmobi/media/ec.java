package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ec<T> implements Runnable {

    @NotNull
    public final cc<T> a;

    @Nullable
    public final Function2<cc<?>, Long, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public ec(@NotNull cc<T> r2, @Nullable Function2<? super cc<?>, ? super Long, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "request");
        this.a = r2;
        this.b = r3;
    }

    public static final void a(ec r1, gc r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$response");
        cc<T> r3 = r1.a;
        r3.getClass();
        Intrinsics.checkNotNullParameter(r2, "response");
        hc<T> r0 = r3.l;
        if (r0 == null) goto L6;
        r0.a(r2);
    L6:
        r3.l = null;
        dc r4 = dc.a;
        Intrinsics.checkNotNullParameter(r3, "request");
        dc.b.remove(r3);     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        Intrinsics.o("Error occurred while removing requests from set: ", e.getMessage());
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.getClass();
        final gc<T> r0 = ba.a.a(this.a, this.b);
        ca r1 = r0.a;
        if (r1 != null) goto L5;
        g4 r2 = null;
    L7:
        if (r2 == g4.o) goto L10;
        n4.a.a().execute(new gg(this, r0));
        this.a.getClass();
        return;
    L10:
        return;
    L5:
        r2 = r1.a;
        goto L7
    }
}
