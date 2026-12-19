package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzpt extends ContentObserver {
    final /* synthetic */ zzpw zza;
    private final ContentResolver zzb;
    private final Uri zzc;

    public zzpt(zzpw r1, Handler r2, ContentResolver r3, Uri r4) {
        this.zza = r1;
        super(r2);
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r3) {
        zzpw r4 = this.zza;
        zzpp r5 = zzpp.zzc(zzpw.zza(r4), zzpw.zzb(r4), zzpw.zzd(r4));
        zzpw.zzf(this.zza, r5);
    }

    public final void zza() {
        this.zzb.registerContentObserver(this.zzc, false, this);
    }

    public final void zzb() {
        this.zzb.unregisterContentObserver(this);
    }
}
