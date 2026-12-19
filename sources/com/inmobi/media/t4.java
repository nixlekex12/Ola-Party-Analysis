package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class t4 extends ae<byte[]> {
    public final long d;

    @Nullable
    public final l5 e;

    @NotNull
    public final WeakReference<com.inmobi.ads.controllers.a> f;

    @Nullable
    public o g;

    public t4(@NotNull com.inmobi.ads.controllers.a r2, long r3, @Nullable l5 r5) {
        Intrinsics.checkNotNullParameter(r2, "adUnit");
        super(r2, (byte) 2);
        this.d = r3;
        this.e = r5;
        this.f = new WeakReference(r2);
    }

    @Override // com.inmobi.media.m1
    @WorkerThread
    public void a() {
        com.inmobi.ads.controllers.a r0 = this.f.get();
        if (r0 != null) goto L5;
        ma r2 = null;
    L7:
        if (r2 != null) goto L15;
        l5 r1 = this.e;
        if (r1 == null) goto L12;
        r1.b("GetSignalsWorker", "OAManager is null");
    L12:
        b(null);
        return;
    L15:
        if (r0.y() != null) goto L31;
        l5 r3 = this.e;
        if (r3 == null) goto L20;
        r3.b("GetSignalsWorker", "listener is null");
    L20:
        b(null);
        return;
    L31:
        ma r4 = r0.P();     // Catch: o -> L28
        if (r4 != null) goto L25;
        byte[] r5 = null;
    L26:
        b(r5);     // Catch: o -> L28
        return;
    L25:
        r5 = r4.a();     // Catch: o -> L28
    L28:
        e = move-exception;
        this.g = e;
        b(null);
        return;
    L5:
        r2 = r0.P();
        goto L7
    }

    @Override // com.inmobi.media.ae
    public void a(byte[] r8) {
        byte[] r9 = r8;
        com.inmobi.ads.controllers.a r0 = this.f.get();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.g == null) goto L12;
        l5 r1 = this.e;
        if (r1 == null) goto L11;
        r1.e("GetSignalsWorker", "AdUnit " + r0 + " state - FAILED");
    L11:
        r0.d((byte) 3);
    L12:
        com.inmobi.ads.controllers.a.AbstractC0556a r2 = r0.y();
        if (r2 == null) goto L40;
        o r6 = this.g;
        if (r6 != null) goto L31;
        if (r9 != null) goto L27;
        r0.d((byte) 3);
        l5 r10 = this.e;
        if (r10 == null) goto L22;
        r10.e("GetSignalsWorker", "AdUnit " + this + " state - FAILED");
    L22:
        l5 r11 = this.e;
        if (r11 == null) goto L26;
        r11.b("GetSignalsWorker", "no request created - fail");
    L26:
        r0.a(13, this.d);
        InMobiAdRequestStatus r12 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
    L36:
        r2.b(r12);
        return;
    L27:
        r0.b(this.d);
        r2.a(r9);
        l5 r13 = this.e;
        if (r13 == null) goto L41;
        r13.c("GetSignalsWorker", "callback - onRequestCreated");
        return;
    L41:
        return;
    L31:
        l5 r14 = this.e;
        if (r14 == null) goto L35;
        r14.a("GetSignalsWorker", "get signals failed", r6);
    L35:
        r0.a(r6.b, this.d);
        r12 = new InMobiAdRequestStatus(r6.a.getStatusCode());
        goto L36
    }

    @Override // com.inmobi.media.m1
    public void c() {
        super.c();
        com.inmobi.ads.controllers.a r0 = this.f.get();
        if (r0 != null) goto L5;
        return;
    L5:
        com.inmobi.ads.controllers.a.AbstractC0556a r1 = r0.y();
        l5 r2 = this.e;
        if (r2 == null) goto L9;
        r2.c("GetSignalsWorker", "onOOM");
    L9:
        if (r1 == null) goto L13;
        r1.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        return;
    }
}
