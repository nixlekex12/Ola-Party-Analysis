package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class zzeuh implements zzexv {
    private final String zza;
    private final String zzb;
    private final Bundle zzc;

    /* synthetic */ zzeuh(String r1, String r2, Bundle r3, zzeug r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        r4.putString("consent_string", this.zza);
        r4.putString("fc_consent", this.zzb);
        r4.putBundle("iab_consent_info", this.zzc);
    }
}
