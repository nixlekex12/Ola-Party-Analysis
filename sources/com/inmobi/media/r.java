package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    @NotNull
    public WeakReference<com.inmobi.ads.controllers.a.AbstractC0556a> a;

    @NotNull
    public final String b;
    public boolean c;

    @NotNull
    public final AtomicBoolean d;

    @NotNull
    public final String e;

    @Nullable
    public l5 f;

    public r(@NotNull WeakReference<com.inmobi.ads.controllers.a.AbstractC0556a> r2, @NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "adUnitEventListener");
        Intrinsics.checkNotNullParameter(r3, "adtype");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = new AtomicBoolean(false);
        this.e = String.valueOf(kotlin.jvm.internal.z.b(r.class).f());
    }

    public final void a(@Nullable od r10) {
        boolean r1 = true;
        if (this.d.getAndSet(true) == false) goto L27;
        l5 r0 = this.f;
        if (r0 == null) goto L8;
        r0.a(this.e, "skipping as Impression is already Called");
    L8:
        if (r10 == null) goto L64;
        p0 r2 = r10.a;
        if (r2 == null) goto L22;
        pd r3 = r2.b;
        if (r3 == null) goto L22;
        AtomicBoolean r4 = r3.a;
        if (r4 == null) goto L22;
        if (r4.getAndSet(true) != true) goto L22;
    L23:
        if (r1 == true) goto L65;
        r10.a().put("networkType", u3.q());
        r10.a().put("errorCode", (short) 2179);
        fd.a("AdImpressionSuccessful", r10.a(), null, 4);
        return;
    L65:
        return;
    L22:
        r1 = false;
        goto L23
    L64:
        return;
    L27:
        xc r5 = xc.a;
        String r6 = this.b;
        Boolean r7 = Boolean.valueOf(this.c);
        r5.getClass();
        Intrinsics.checkNotNullParameter(r6, "adtype");
        if (Intrinsics.c(r6, "banner") == false) goto L33;
        if (r5.a(1) == false) goto L33;
        List<Integer> r8 = xc.g;
        r8.set(0, Integer.valueOf(Math.min(r8.get(0).intValue() + 1, Integer.MAX_VALUE)));
    L33:
        if (Intrinsics.c(r6, "int") == false) goto L40;
        if (Intrinsics.c(r7, Boolean.TRUE) == true) goto L40;
        if (r5.a(2) == false) goto L40;
        List<Integer> r9 = xc.g;
        r9.set(1, Integer.valueOf(Math.min(r9.get(1).intValue() + 1, Integer.MAX_VALUE)));
    L40:
        if (Intrinsics.c(r6, "native") == false) goto L45;
        if (r5.a(4) == false) goto L45;
        List<Integer> r11 = xc.g;
        r11.set(3, Integer.valueOf(Math.min(r11.get(3).intValue() + 1, Integer.MAX_VALUE)));
    L45:
        if (Intrinsics.c(r7, Boolean.TRUE) == true) goto L47;
    L49:
        com.inmobi.ads.controllers.a.AbstractC0556a r12 = this.a.get();
        if (r12 != null) goto L54;
        if (r10 == null) goto L55;
        r10.c();
    L55:
        l5 r13 = this.f;
        if (r13 == null) goto L59;
        r13.c(this.e, "==== CHECKPOINT REACHED - IMPRESSION FIRED ====");
    L59:
        l5 r14 = this.f;
        if (r14 == null) goto L66;
        r14.b();
        return;
    L66:
        return;
    L54:
        r12.a(r10);
        goto L55
    L47:
        if (r5.a(3) == false) goto L49;
        List<Integer> r15 = xc.g;
        r15.set(2, Integer.valueOf(Math.min(r15.get(2).intValue() + 1, Integer.MAX_VALUE)));
        goto L49
    }
}
