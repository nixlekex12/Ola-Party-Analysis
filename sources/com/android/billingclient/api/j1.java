package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzbn;
import com.google.android.gms.internal.play_billing.zzfb;
import com.google.android.gms.internal.play_billing.zzu;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
final class j1 extends BroadcastReceiver {
    private final m a;
    private final m0 b;
    private final c c;
    private final e0 d;
    private boolean e;
    final /* synthetic */ k1 f;

    /* synthetic */ j1(k1 r1, m0 r2, e0 r3, h1 r4) {
        this.f = r1;
        this.d = r3;
    }

    /* synthetic */ j1(k1 r1, m r2, c r3, e0 r4, h1 r5) {
        this.f = r1;
        this.a = r2;
        this.d = r4;
        this.c = r3;
    }

    static /* bridge */ /* synthetic */ m0 a(j1 r0) {
        m0 r1 = r0.b;
        return null;
    }

    static /* bridge */ /* synthetic */ m b(j1 r0) {
        return r0.a;
    }

    private final void d(Bundle r3, g r4, int r5) {
        if (r3.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) goto L10;
        this.d.b(d0.a(23, r5, r4));
        return;
    L10:
        this.d.b(zzfb.zzx(r3.getByteArray("FAILURE_LOGGING_PAYLOAD"), zzbn.zza()));     // Catch: Throwable -> L6
        return;
    L6:
        zzb.zzj("BillingBroadcastManager", "Failed parsing Api failure.");
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final void c(Context r3, IntentFilter r4) {
        if (this.e == false) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 33) goto L7;
        i1.a(r3, k1.a(this.f), r4, 2);
    L8:
        this.e = true;
        return;
    L7:
        r3.registerReceiver(k1.a(this.f), r4);
        goto L8
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r7, Intent r8) {
        Bundle r9 = r8.getExtras();
        if (r9 != null) goto L8;
        zzb.zzj("BillingBroadcastManager", "Bundle is null.");
        e0 r10 = this.d;
        g r1 = g0.j;
        r10.b(d0.a(11, 1, r1));
        m r11 = this.a;
        if (r11 == null) goto L44;
        r11.onPurchasesUpdated(r1, null);
        return;
    L44:
        return;
    L8:
        g r2 = zzb.zzd(r8, "BillingBroadcastManager");
        String r12 = r8.getAction();
        String r3 = r9.getString("INTENT_SOURCE");
        int r5 = 2;
        if (r3 == "LAUNCH_BILLING_FLOW") goto L16;
        if (r3 != null) goto L12;
    L14:
        r5 = 1;
        goto L16
    L12:
        if (r3.equals("LAUNCH_BILLING_FLOW") == false) goto L14;
    L16:
        if (r12.equals("com.android.vending.billing.PURCHASES_UPDATED") == false) goto L24;
        List<Purchase> r13 = zzb.zzh(r9);
        if (r2.b() != 0) goto L20;
        this.d.c(d0.b(r5));
    L21:
        this.a.onPurchasesUpdated(r2, r13);
        return;
    L20:
        d(r9, r2, r5);
        goto L21
    L24:
        if (r12.equals("com.android.vending.billing.ALTERNATIVE_BILLING") == true) goto L26;
        return;
    L26:
        if (r2.b() == 0) goto L30;
        d(r9, r2, r5);
        this.a.onPurchasesUpdated(r2, zzu.zzk());
        return;
    L30:
        if (this.c != null) goto L33;
        zzb.zzj("BillingBroadcastManager", "AlternativeBillingListener is null.");
        e0 r14 = this.d;
        g r0 = g0.j;
        r14.b(d0.a(15, r5, r0));
        this.a.onPurchasesUpdated(r0, zzu.zzk());
        return;
    L33:
        String r15 = r9.getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
        if (r15 != null) goto L42;
        zzb.zzj("BillingBroadcastManager", "Couldn't find alternative billing user choice data in bundle.");
        e0 r16 = this.d;
        g r4 = g0.j;
        r16.b(d0.a(16, r5, r4));
        this.a.onPurchasesUpdated(r4, zzu.zzk());
        return;
    L42:
        d r17 = new d(r15);     // Catch: JSONException -> L40
        this.d.c(d0.b(r5));
        this.c.a(r17);
        return;
    L40:
        zzb.zzj("BillingBroadcastManager", String.format("Error when parsing invalid alternative choice data: [%s]", new Object[]{r15}));
        e0 r18 = this.d;
        g r6 = g0.j;
        r18.b(d0.a(17, r5, r6));
        this.a.onPurchasesUpdated(r6, zzu.zzk());
    }
}
