package com.android.billingclient.api;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzfz;

/* JADX INFO: loaded from: classes.dex */
final class l0 {
    private boolean a;
    private Transport b;

    l0(Context r5) {
        TransportRuntime.initialize(r5);     // Catch: Throwable -> L5
        this.b = TransportRuntime.getInstance().newFactory(CCTDestination.INSTANCE).getTransport("PLAY_BILLING_LIBRARY", zzfz.class, Encoding.of("proto"), k0.a);     // Catch: Throwable -> L5
        return;
    L5:
        this.a = true;
    }

    public final void a(zzfz r3) {
        if (this.a == false) goto L10;
        String r4 = "Skipping logging since initialization failed.";
    L5:
        zzb.zzj("BillingLogger", r4);
        return;
    L10:
        this.b.send(Event.ofData(r3));     // Catch: Throwable -> L9
        return;
    L9:
        r4 = "logging failed.";
        goto L5
    }
}
