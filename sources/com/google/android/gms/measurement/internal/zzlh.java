package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzlh {
    final String zza;
    long zzb;

    /* synthetic */ zzlh(zzli r1, zzlg r2) {
        this(r1, r1.zzv().zzC());
    }

    private zzlh(zzli r1, String r2) {
        this.zza = r2;
        this.zzb = r1.zzaw().elapsedRealtime();
    }

    /* synthetic */ zzlh(zzli r1, String r2, zzlg r3) {
        this(r1, r2);
    }
}
