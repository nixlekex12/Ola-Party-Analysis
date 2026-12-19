package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends ae<Boolean> {

    @NotNull
    public final e d;

    @NotNull
    public final m0 e;

    @NotNull
    public InMobiAdRequestStatus f;

    @Nullable
    public final l5 g;

    @NotNull
    public final WeakReference<com.inmobi.ads.controllers.a> h;

    public ab(@NotNull com.inmobi.ads.controllers.a r2, @NotNull e r3, @NotNull m0 r4, @NotNull InMobiAdRequestStatus r5, @Nullable l5 r6) {
        Intrinsics.checkNotNullParameter(r2, "adUnit");
        Intrinsics.checkNotNullParameter(r3, "ad");
        Intrinsics.checkNotNullParameter(r4, "adSet");
        Intrinsics.checkNotNullParameter(r5, "status");
        super(r2, (byte) 1);
        this.d = r3;
        this.e = r4;
        this.f = r5;
        this.g = r6;
        this.h = new WeakReference(r2);
    }

    @Override // com.inmobi.media.m1
    public void a() {
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        r0.a("ParseAdResponseWorker", "execute task");
    L6:
        com.inmobi.ads.controllers.a r1 = this.h.get();
        if (r1 != null) goto L16;
        l5 r2 = this.g;
        if (r2 == null) goto L13;
        String r3 = "adUnit is null. fail.";
    L12:
        r2.b("ParseAdResponseWorker", r3);
    L13:
        Boolean r4 = Boolean.FALSE;
    L14:
        b(r4);
        return;
    L16:
        if (this.e.n() == false) goto L46;
        l5 r5 = this.g;
        if (r5 == null) goto L21;
        r5.a("ParseAdResponseWorker", "parsing for ad pods");
    L21:
        LinkedList<e> r6 = this.e.f();
        e r7 = r6.getFirst();
        Intrinsics.checkNotNullExpressionValue(r7, "topAd");
        if (r1.a(r7, 0, true) == false) goto L42;
        l5 r8 = this.g;
        if (r8 == null) goto L27;
        r8.a("ParseAdResponseWorker", "parse success for ad index 0");
    L27:
        ListIterator<e> r9 = r6.listIterator(1);
        Intrinsics.checkNotNullExpressionValue(r9, "ads.listIterator(1)");
    L29:
        if (r9.hasNext() == false) goto L41;
        e r10 = r9.next();
        if (r1.a(r10, r6.indexOf(r10), false) == false) goto L32;
        l5 r11 = this.g;
        if (r11 == null) goto L29;
        r11.a("ParseAdResponseWorker", Intrinsics.o("parseAdResponse success for index - ", Integer.valueOf(r6.indexOf(r10))));
        goto L29
    L32:
        l5 r12 = this.g;
        if (r12 == null) goto L36;
        r12.b("ParseAdResponseWorker", Intrinsics.o("parseAdResponse fail for index - ", Integer.valueOf(r6.indexOf(r10))));
    L36:
        r9.remove();
        goto L29
    L41:
        r4 = Boolean.TRUE;
        goto L14
    L42:
        r2 = this.g;
        if (r2 == null) goto L13;
        r3 = "didParseAdResponseAndExtractData failed";
        goto L12
    L46:
        l5 r13 = this.g;
        if (r13 == null) goto L50;
        r13.a("ParseAdResponseWorker", "parsing for single ad");
    L50:
        r4 = Boolean.valueOf(r1.a(this.d, 0, true));
        goto L14
    }

    @Override // com.inmobi.media.ae
    public /* bridge */ /* synthetic */ void a(Boolean r1) {
        a(r1.booleanValue());
    }

    public void a(boolean r5) {
        l5 r0 = this.g;
        if (r0 == null) goto L6;
        r0.a("ParseAdResponseWorker", Intrinsics.o("onComplete result - ", Boolean.valueOf(r5)));
    L6:
        com.inmobi.ads.controllers.a r1 = this.h.get();
        if (r1 == null) goto L13;
        l5 r2 = this.g;
        if (r2 == null) goto L12;
        r2.a("ParseAdResponseWorker", "updating vitals in logger");
    L12:
        r1.a(r5, this.f);
        return;
    L13:
        l5 r6 = this.g;
        if (r6 == null) goto L19;
        r6.b("ParseAdResponseWorker", "onComplete - adunit is null");
        return;
    }

    @Override // com.inmobi.media.m1
    public void c() {
        super.c();
        this.f = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY);
        a(false);
    }
}
