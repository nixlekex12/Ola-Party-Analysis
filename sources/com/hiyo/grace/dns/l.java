package com.hiyo.grace.dns;

import com.hiyo.grace.dns.bridge.GSLBHostResolveImpl;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class l implements h.a {

    @NotNull
    private final f a;

    @NotNull
    private final String b;

    @NotNull
    private final GSLBHostResolveImpl c;

    public l(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.a = r2;
        this.b = "GSLBHostResolver";
        this.c = new GSLBHostResolveImpl(r2);
    }

    public final void a(boolean r2) {
        this.c.e(r2);
    }

    public final void b(boolean r2) {
        this.c.f(r2);
    }

    public final void c(@NotNull String... r3) {
        Intrinsics.checkNotNullParameter(r3, "hosts");
        this.c.g((String[]) Arrays.copyOf(r3, r3.length));
    }

    public final void d(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "hosts");
        this.c.k(r2);
    }

    public final void e(@NotNull com.hiyo.grace.dns.bridge.b r2) {
        Intrinsics.checkNotNullParameter(r2, "setupData");
        this.c.l(r2);
    }

    @Override // com.hiyo.grace.dns.h.a
    @NotNull
    public i lookup(@NotNull String r10) {
        Intrinsics.checkNotNullParameter(r10, "host");
        this.a.d(this.b, "begin lookup: " + r10);
        long r0 = com.hago.kmmbase.o.a.b();
        List<String> r2 = null;
    L12:
        e = e;
        i r3 = null;
    L14:
        this.a.e(this.b, "lookup host: " + r10 + " fail", e);
        StringBuilder r5 = new StringBuilder();
        r5.append("call gslb exception: ");
        r5.append(e);
        String r4 = r5.toString();
    L15:
        long r6 = com.hago.kmmbase.o.a.b() - r0;
        if (r3 == null) goto L18;
        int r1 = r3.b();
    L19:
        i r7 = new i(r10, r1);
        if (r3 == null) goto L22;
        r2 = r3.d();
    L22:
        if (r3 == null) goto L24;
        r6 = r3.a();
    L24:
        r7.g(r2, r6, r4);
        return r7;
    L18:
        r1 = 0;
        goto L19
    L4:
        if (this.a.w(r10) == true) goto L10;
        r3 = this.c.i(r10);     // Catch: Exception -> L12
        r4 = r3.e();     // Catch: Exception -> L8
    L26:
    L8:
        e = e;
        goto L14
    L10:
        r4 = "ignore gslb for: " + r10;     // Catch: Exception -> L12
        r3 = null;
        goto L26
    }
}
