package com.google.android.libraries.places.internal;

import android.content.Context;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.runtime.TransportRuntime;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgv {
    private final Transport zza;

    public zzgv(Context r4) {
        TransportRuntime.initialize(r4.getApplicationContext());
        this.zza = TransportRuntime.getInstance().newFactory("cct").getTransport("LE", zznf.class, zzgu.zza);
    }

    public final void zza(zznf r2) {
        this.zza.send(Event.ofData(r2));
    }
}
