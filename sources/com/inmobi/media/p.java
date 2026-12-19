package com.inmobi.media;

import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.RootConfig;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends ae<m0> {

    @Nullable
    public final l5 d;

    @NotNull
    public final WeakReference<com.inmobi.ads.controllers.a> e;

    @Nullable
    public o f;

    public p(@NotNull com.inmobi.ads.controllers.a r2, @Nullable l5 r3) {
        Intrinsics.checkNotNullParameter(r2, "adUnit");
        super(r2, (byte) 0);
        this.d = r3;
        this.e = new WeakReference(r2);
    }

    @Override // com.inmobi.media.m1
    @WorkerThread
    public void a() {
        l5 r0 = this.d;
        if (r0 == null) goto L6;
        r0.a("AdFetcherTask", Intrinsics.o("executeTask ", this));
    L6:
        com.inmobi.ads.controllers.a r1 = this.e.get();
        if (r1 != null) goto L15;
        l5 r2 = this.d;
        if (r2 == null) goto L12;
        r2.b("AdFetcherTask", "adUnit is null. fail");
    L12:
        this.f = new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 2111);
        b(null);
        return;
    L15:
        if (((RootConfig) u2.a.a("root", vc.b(), null)).isMonetizationDisabled() == true) goto L25;
        p0 r3 = r1.z();
        r3.getClass();
        r3.f = SystemClock.elapsedRealtime();
        l5 r4 = this.d;     // Catch: o -> L23
        if (r4 == null) goto L21;
        r4.c("AdFetcherTask", "getting ad from store");     // Catch: o -> L23
    L21:
        b(r1.w().a(r1.m0(), r1.N()));     // Catch: o -> L23
        return;
    L23:
        o e = e;
        Intrinsics.checkNotNullExpressionValue(com.inmobi.ads.controllers.a.k(), "AdUnit.TAG");
    L30:
        this.f = e;
        b(null);
        return;
    L25:
        l5 r5 = this.d;
        if (r5 == null) goto L29;
        r5.b("AdFetcherTask", "SDK will not perform this load operation as monetization has been disabled. Please contact InMobi for further info.");
    L29:
        e = new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), 2012);
        goto L30
    }

    @Override // com.inmobi.media.ae
    public void a(m0 r5) {
        m0 r6 = r5;
        com.inmobi.ads.controllers.a r0 = this.e.get();
        if (r0 == null) goto L18;
        r0.c((byte) 0);
        if (this.f != null) goto L13;
        if (r6 != null) goto L10;
        r0.a(r0.Q(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
        return;
    L10:
        if (r6.m() == false) goto L12;
        r0.c(r6);
        return;
    L12:
        r0.d(r6);
        return;
    L13:
        x r7 = r0.Q();
        o r1 = this.f;
        Intrinsics.e(r1);
        InMobiAdRequestStatus r2 = r1.a;
        o r3 = this.f;
        Intrinsics.e(r3);
        r0.a(r7, r2, r3.b);
        return;
    }

    @Override // com.inmobi.media.m1
    public void c() {
        super.c();
        com.inmobi.ads.controllers.a r0 = this.e.get();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.c((byte) 0);
        r0.a(r0.Q(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), 2117);
    }
}
