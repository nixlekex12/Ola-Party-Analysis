package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g1<T> {

    @NotNull
    public final Function0<T> a;
    public final boolean b;
    public volatile T c;

    @NotNull
    public final AtomicBoolean d;
    public boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public g1(T r2, @NotNull Function0<? extends T> r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "refreshLogic");
        this.a = r3;
        this.b = r4;
        this.c = r2;
        this.d = new AtomicBoolean(false);
        if (r5 == false) goto L6;
        a();
        return;
    }

    public /* synthetic */ g1(Object r3, Function0 r4, boolean r5, boolean r6, int r7) {
        if ((r7 & 4) == 0) goto L6;
        r5 = false;
    L6:
        if ((r7 & 8) == 0) goto L8;
        r6 = false;
    L8:
        this(r3, r4, r5, r6);
    }

    public static final void a(g1 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.c = r3.a.invoke();     // Catch: Throwable -> L5 Exception -> L7
    L9:
        r3.d.set(false);
        return;
    L7:
        e = move-exception;
        Intrinsics.o("Exception occurred while refreshing property value: ", e.getMessage());     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        r3.d.set(false);
        throw th;
    }

    public final void a() {
        if (this.d.compareAndSet(false, true) == false) goto L6;
        this.e = true;
        n4.a.b().submit(new qg(this));
        return;
    }

    public T getValue(@Nullable Object r1, @NotNull kotlin.reflect.l<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "property");
        if (this.b == false) goto L5;
    L6:
        a();
    L8:
        return this.c;
    L5:
        if (this.e == true) goto L8;
        goto L6
    }
}
