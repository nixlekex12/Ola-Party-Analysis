package com.inmobi.media;

import com.inmobi.adquality.models.AdQualityResult;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends Lambda implements Function1<ca, Unit> {
    public final /* synthetic */ b0 a;
    public final /* synthetic */ AdQualityResult b;

    public a0(b0 r1, AdQualityResult r2) {
        this.a = r1;
        this.b = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(ca r3) {
        ca r4 = r3;
        if (g4.d.equals(r4) == false) goto L5;
        h0.a("AdQualityBeaconExecutor", "no network... skipping cleanup");
    L34:
        return Unit.a;
    L5:
        h0.a("AdQualityBeaconExecutor", "beacon hit completed... cleaning up");
        if (r4 != null) goto L14;
        WeakReference<e0> r5 = this.a.d.get(this.b.getBeaconUrl());
        if (r5 == null) goto L21;
        e0 r6 = r5.get();
        if (r6 == null) goto L21;
        r6.b();
    L21:
        b0 r7 = this.a;
        AdQualityResult r0 = this.b;
        r7.getClass();
        Intrinsics.checkNotNullParameter(r0, "result");
        c0.a.b().a(r0);     // Catch: Exception -> L31
        if (r0.getImageLocation().length() != 0) goto L25;
        boolean r8 = true;
    L26:
        if (r8 == false) goto L29;
        String r9 = "no image to clear. clean up done.";
    L28:
        h0.a("AdQualityBeaconExecutor", r9);     // Catch: Exception -> L31
        goto L34
    L29:
        File r10 = new File(r0.getImageLocation());     // Catch: Exception -> L31
        h0.a("AdQualityBeaconExecutor", "deleting file");     // Catch: Exception -> L31
        r9 = Intrinsics.o("delete file result - ", Boolean.valueOf(r10.delete()));     // Catch: Exception -> L31
        goto L28
    L25:
        r8 = false;
    L31:
        e = move-exception;
        h0.a("AdQualityBeaconExecutor", "exception while cleanup", e);
        goto L34
    L14:
        WeakReference<e0> r11 = this.a.d.get(this.b.getBeaconUrl());
        if (r11 == null) goto L21;
        e0 r12 = r11.get();
        if (r12 == null) goto L21;
        r12.a();
        goto L21
    }
}
