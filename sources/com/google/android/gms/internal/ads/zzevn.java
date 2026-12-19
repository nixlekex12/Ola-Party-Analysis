package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevn implements zzexv {
    public final zzfgs zza;

    public zzevn(zzfgs r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        if (this.zza == null) goto L8;
        zzbeg r0 = zzbep.zzlS;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L9;
        r4.putBoolean("render_in_browser", this.zza.zzd());
        r4.putBoolean("disable_ml", this.zza.zzc());
        return;
    L9:
        return;
    }
}
