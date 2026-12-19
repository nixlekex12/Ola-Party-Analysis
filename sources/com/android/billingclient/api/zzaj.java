package com.android.billingclient.api;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzaj implements b, f, i, l, m, q {
    private final long a;

    zzaj() {
    }

    public static native void nativeOnAcknowledgePurchaseResponse(int r0, String r1, long r2);

    public static native void nativeOnBillingServiceDisconnected();

    public static native void nativeOnBillingSetupFinished(int r0, String r1, long r2);

    public static native void nativeOnConsumePurchaseResponse(int r0, String r1, String r2, long r3);

    public static native void nativeOnPriceChangeConfirmationResult(int r0, String r1, long r2);

    public static native void nativeOnPurchaseHistoryResponse(int r0, String r1, PurchaseHistoryRecord[] r2, long r3);

    public static native void nativeOnPurchasesUpdated(int r0, String r1, Purchase[] r2);

    public static native void nativeOnQueryPurchasesResponse(int r0, String r1, Purchase[] r2, long r3);

    public static native void nativeOnSkuDetailsResponse(int r0, String r1, SkuDetails[] r2, long r3);

    @Override // com.android.billingclient.api.f
    public final void a(g r4) {
        nativeOnBillingSetupFinished(r4.b(), r4.a(), this.a);
    }

    @Override // com.android.billingclient.api.q
    public final void b(g r4, List<SkuDetails> r5) {
        if (r5 != null) goto L4;
        r5 = Collections.emptyList();
    L4:
        SkuDetails[] r6 = (SkuDetails[]) r5.toArray(new SkuDetails[r5.size()]);
        nativeOnSkuDetailsResponse(r4.b(), r4.a(), r6, this.a);
    }

    @Override // com.android.billingclient.api.l
    public final void c(g r4, List<Purchase> r5) {
        Purchase[] r6 = (Purchase[]) r5.toArray(new Purchase[r5.size()]);
        nativeOnQueryPurchasesResponse(r4.b(), r4.a(), r6, this.a);
    }

    @Override // com.android.billingclient.api.f
    public final void d() {
        nativeOnBillingServiceDisconnected();
    }

    @Override // com.android.billingclient.api.b
    public final void e(g r4) {
        nativeOnAcknowledgePurchaseResponse(r4.b(), r4.a(), this.a);
    }

    @Override // com.android.billingclient.api.i
    public final void f(g r4, String r5) {
        nativeOnConsumePurchaseResponse(r4.b(), r4.a(), r5, this.a);
    }

    @Override // com.android.billingclient.api.m
    public final void onPurchasesUpdated(g r2, List<Purchase> r3) {
        if (r3 != null) goto L4;
        r3 = Collections.emptyList();
    L4:
        Purchase[] r4 = (Purchase[]) r3.toArray(new Purchase[r3.size()]);
        nativeOnPurchasesUpdated(r2.b(), r2.a(), r4);
    }
}
