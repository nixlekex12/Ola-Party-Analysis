package com.inmobi.media;

import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class p0 {

    @NotNull
    public final com.inmobi.ads.controllers.a a;

    @NotNull
    public final pd b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;

    @NotNull
    public final a i;

    public final class a {
        public final /* synthetic */ p0 a;

        public a(p0 r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.a = r2;
        }
    }

    public p0(@NotNull com.inmobi.ads.controllers.a r2) {
        Intrinsics.checkNotNullParameter(r2, "adUnit");
        this.a = r2;
        this.b = new pd();
        this.i = new a(this);
    }

    @NotNull
    public final String a() {
        com.inmobi.ads.controllers.a r0 = this.a;
        if (r0 == null) goto L16;
        m0 r1 = r0.G();
        if (r1 == null) goto L16;
        LinkedList<e> r2 = r1.f();
        if (r2 == null) goto L16;
        e r3 = (e) kotlin.collections.r.j0(r2);
        if (r3 == null) goto L16;
        String r4 = r3.w();
        if (r4 == null) goto L16;
        return r4;
    L16:
        return "";
    }
}
