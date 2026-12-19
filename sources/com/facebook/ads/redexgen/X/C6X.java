package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C6X implements Callable<Boolean> {
    public final BlockingQueue<Boolean> A00;
    public final /* synthetic */ C30856c A01;

    public C6X(C30856c r3, C6Y r4) {
        this.A01 = r3;
        this.A00 = new LinkedBlockingQueue();
        new Handler(Looper.getMainLooper()).post(new C3783Yq(this, r3, r4));
    }

    private final Boolean A00() throws Exception {
        return this.A00.take();
    }

    public static /* synthetic */ BlockingQueue A01(C6X r0) {
        return r0.A00;
    }

    public static /* synthetic */ void A02(C6X r0, C6Y r1) {
        r0.A03(r1);
    }

    private void A03(C6Y r13) {
        long r10 = System.currentTimeMillis();
        R0 r4 = R0.A05(C30856c.A07(this.A01).A01());
        Uri r3 = AbstractC3431Ky.A00(r13.A08);
        long r8 = r13.A00;
        if (r8 != (-1)) goto L5;
        r8 = C3369Ih.A0O(C30856c.A07(this.A01));
    L5:
        r4.A0G(r3, new C3782Yp(this, r13, r8, r10), r8);
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
        return A00();
    }
}
