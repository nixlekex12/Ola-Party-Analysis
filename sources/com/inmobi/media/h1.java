package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class h1 extends ae<InMobiAdRequestStatus> {

    @NotNull
    public final JSONObject d;

    @Nullable
    public final l5 e;

    @NotNull
    public final WeakReference<com.inmobi.ads.controllers.a> f;

    public h1(@NotNull com.inmobi.ads.controllers.a r2, @NotNull JSONObject r3, @Nullable l5 r4) {
        Intrinsics.checkNotNullParameter(r2, "adUnit");
        Intrinsics.checkNotNullParameter(r3, "response");
        super(r2, (byte) 4);
        this.d = r3;
        this.e = r4;
        this.f = new WeakReference(r2);
    }

    @Override // com.inmobi.media.m1
    public void a() {
        com.inmobi.ads.controllers.a r0 = this.f.get();
        InMobiAdRequestStatus r1 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        if (r0 != null) goto L5;
        m0 r3 = null;
    L6:
        if (r3 != null) goto L19;
        b(r1);
        return;
    L19:
        AdConfig r4 = r0.q();     // Catch: Exception -> L17
        if (r4 == null) goto L15;
        m0 r2 = r0.G();     // Catch: Exception -> L17
        if (r2 == null) goto L15;
        r2.a(this.d, r4, this.e);     // Catch: Exception -> L17
    L15:
        b(null);     // Catch: Exception -> L17
        return;
    L17:
        com.inmobi.ads.controllers.a.k();
        b(r1);
        return;
    L5:
        r3 = r0.G();
        goto L6
    }

    @Override // com.inmobi.media.ae
    public void a(InMobiAdRequestStatus r5) {
        InMobiAdRequestStatus r6 = r5;
        com.inmobi.ads.controllers.a r0 = this.f.get();
        if (r0 == null) goto L17;
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = r0.y();
        if (r1 == null) goto L18;
        if (r6 != null) goto L14;
        r0.d((byte) 2);
        l5 r7 = this.e;
        if (r7 == null) goto L13;
        r7.e("AuctionCloseWorker", "AdUnit " + r0 + " state - AVAILABLE");
    L13:
        r0.e(r1);
        return;
    L14:
        r0.b(r6, true, 2182);
        return;
    L18:
        return;
    }

    @Override // com.inmobi.media.m1
    public void c() {
        super.c();
        com.inmobi.ads.controllers.a r0 = this.f.get();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, 2181);
    }
}
