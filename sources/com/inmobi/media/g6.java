package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class g6 extends ae<Boolean> {

    @NotNull
    public final WeakReference<k6> d;

    @NotNull
    public final WeakReference<com.inmobi.ads.controllers.a.AbstractC0556a> e;
    public short f;

    public g6(@NotNull k6 r2, @NotNull com.inmobi.ads.controllers.a.AbstractC0556a r3) {
        Intrinsics.checkNotNullParameter(r2, "adUnit");
        Intrinsics.checkNotNullParameter(r3, "eventListener");
        super(r2, (byte) 5);
        this.d = new WeakReference(r2);
        this.e = new WeakReference(r3);
    }

    @Override // com.inmobi.media.m1
    public void a() {
        k6 r0 = this.d.get();
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = this.e.get();
        if (r0 == null) goto L16;
        if (r1 == null) goto L16;
        if (r0.G0() == false) goto L13;
        short r2 = r0.c(r1);
        this.f = r2;
        if (r2 != 0) goto L11;
        boolean r3 = true;
    L12:
        Boolean r4 = Boolean.valueOf(r3);
    L14:
        b(r4);
        return;
    L11:
        r3 = false;
        goto L12
    L13:
        r4 = Boolean.FALSE;
    L16:
        b(Boolean.FALSE);
    }

    @Override // com.inmobi.media.ae
    public void a(Boolean r5) {
        boolean r6 = r5.booleanValue();
        k6 r0 = this.d.get();
        if (r0 == null) goto L23;
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = this.e.get();
        if (r1 == null) goto L24;
        if (r6 == false) goto L16;
        i r7 = r0.r();
        ub r2 = r0.F();
        if (r2 != null) goto L12;
    L15:
        r0.h(r1);
        return;
    L12:
        if ((r7 instanceof i8) == false) goto L14;
        i8 r8 = (i8) r7;
        r8.G = r2;
        r8.f847J = r0.Y();
        goto L15
    L14:
        r0.b(r1, 84);
        goto L15
    L16:
        short r9 = this.f;
        if (r9 == 0) goto L19;
        r0.a(this.e, r9, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        return;
    L19:
        r0.b(r1, 85);
        return;
    L24:
        return;
    }

    @Override // com.inmobi.media.m1
    public void c() {
        super.c();
        k6 r0 = this.d.get();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.e.get() == null) goto L9;
        r0.a(this.e, 40, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        return;
    }
}
