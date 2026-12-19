package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import java.nio.charset.Charset;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ma {

    @NotNull
    public final com.inmobi.ads.controllers.a a;

    public ma(@NotNull com.inmobi.ads.controllers.a r2) {
        Intrinsics.checkNotNullParameter(r2, "adUnit");
        this.a = r2;
    }

    @WorkerThread
    @NotNull
    public final byte[] a() throws o {
        com.inmobi.ads.controllers.a r0 = this.a;
        Intrinsics.checkNotNullParameter(r0, "adUnit");
        v r1 = r0.m0();
        boolean r2 = true;
        r1.b(kotlin.collections.j0.j(new Pair[]{kotlin.o.a("h-user-agent", vc.k())}));
        r1.f();
        RootConfig r6 = null;
        Config r3 = u2.a.a("root", vc.b(), null);
        if ((r3 instanceof RootConfig) == false) goto L5;
        r6 = (RootConfig) r3;
    L5:
        if (r6 != null) goto L8;
    L10:
        r2 = false;
    L11:
        if (r2 == true) goto L23;
        if (r1.d == false) goto L21;
        String r4 = r1.c();
        Charset r5 = kotlin.text.b.b;
        if (r4 == null) goto L19;
        byte[] r7 = r4.getBytes(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.String).getBytes(charset)");
        return r7;
    L19:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    L21:
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), 2141);
    L23:
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), 2012);
    L8:
        if (r6.isMonetizationDisabled() != true) goto L10;
        goto L10
    }
}
