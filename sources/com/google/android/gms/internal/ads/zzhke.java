package com.google.android.gms.internal.ads;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhke extends zzhkh {
    final Logger zza;

    public zzhke(String r1) {
        this.zza = Logger.getLogger(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhkh
    public final void zza(String r5) {
        Level r0 = Level.FINE;
        this.zza.logp(r0, "com.googlecode.mp4parser.util.JuliLogger", "logDebug", r5);
    }
}
