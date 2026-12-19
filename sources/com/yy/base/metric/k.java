package com.yy.base.metric;

import com.yy.base.logger.m;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class k implements h {

    @NotNull
    private final List<h> a;

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull List<? extends h> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a = r2;
    }

    @Override // com.yy.base.metric.h
    public void a() {
    L11:
        e = move-exception;
        m.e("StatReporter", e);
        return;
    L3:
        if ((!this.a.isEmpty()) == false) goto L21;
        Iterator<T> r0 = this.a.iterator();     // Catch: Exception -> L11
    L6:
        if (r0.hasNext() == false) goto L22;
        h r1 = (h) r0.next();     // Catch: Exception -> L11
        if (r1 == null) goto L6;
        r1.a();     // Catch: Exception -> L11
        goto L6
    L22:
        return;
    }

    @NotNull
    public final List<h> b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof k) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((k) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "StatDataBundle(list=" + this.a + ')';
    }
}
