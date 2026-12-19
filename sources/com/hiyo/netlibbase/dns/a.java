package com.hiyo.netlibbase.dns;

import com.hago.kmmbase.g;
import com.hiyo.grace.r0;
import com.hiyo.grace.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class a {

    @NotNull
    private final r0.a a;

    public a(@NotNull r0.a r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.a = r2;
    }

    @NotNull
    protected final r0.a a() {
        return this.a;
    }

    @NotNull
    public final List<String> b(@Nullable String r6) {
        if (r6 == null) goto L4;
        List<String> r0 = null;
        v r1 = this.a.getDns();     // Catch: Exception -> L12
        if (r1 == null) goto L9;
        r0 = r1.lookup(r6);     // Catch: Exception -> L12
    L9:
        if (r0 != null) goto L16;
        r0 = r.m();     // Catch: Exception -> L12
    L16:
        if (r0 == null) goto L18;
        return r0;
    L18:
        return r.m();
    L12:
        e = move-exception;
        g r2 = this.a.logger();
        if (r2 == null) goto L16;
        r2.e("BaseNetworkDns", "lookup " + r6 + " error", e);
        goto L16
    L4:
        return r.m();
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof a) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a.getDns(), ((a) r4).a.getDns()) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        v r0 = this.a.getDns();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }
}
