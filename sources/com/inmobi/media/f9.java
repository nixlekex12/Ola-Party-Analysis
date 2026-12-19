package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class f9 extends ae<Short> {

    @NotNull
    public final WeakReference<n8> d;

    public f9(@NotNull n8 r2) {
        Intrinsics.checkNotNullParameter(r2, "adUnit");
        super(r2, (byte) 6);
        this.d = new WeakReference(r2);
    }

    @Override // com.inmobi.media.m1
    public void a() {
        n8 r0 = this.d.get();
        if (r0 != null) goto L6;
        short r1 = 13;
    L5:
        b(Short.valueOf(r1));
        return;
    L6:
        com.inmobi.ads.controllers.a.AbstractC0556a r2 = r0.y();
        if (r2 == null) goto L11;
        r1 = r0.c(r2);
        goto L5
    }

    @Override // com.inmobi.media.ae
    public void a(Short r7) {
        short r8 = r7.shortValue();
        n8 r0 = this.d.get();
        if (r0 == null) goto L22;
        if (r8 == 0) goto L7;
        r0.a(new WeakReference(r0.y()), r8, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        return;
    L7:
        if (2 != r0.V()) goto L17;
        r0.d((byte) 4);
        i r9 = r0.r();
        ub r1 = r0.F();
        com.inmobi.ads.controllers.a.AbstractC0556a r2 = r0.y();
        if ((r9 instanceof i8) == false) goto L13;
        i8 r10 = (i8) r9;
        r10.G = r1;
        r10.f847J = r0.Y();
        r0.y0();
        r0.D0();
        if (r2 == null) goto L18;
        int r11 = n8.P;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r0.f(r2);
        return;
    L18:
        return;
    L13:
        if (r2 == null) goto L20;
        int r12 = n8.P;
        Intrinsics.checkNotNullExpressionValue("n8", "TAG");
        r2.a(r0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        return;
    L20:
        return;
    L17:
        return;
    }

    @Override // com.inmobi.media.m1
    public void c() {
        super.c();
        n8 r0 = this.d.get();
        if (r0 != null) goto L5;
        return;
    L5:
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = r0.y();
        if (r1 == null) goto L10;
        r1.a(r0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        return;
    }
}
