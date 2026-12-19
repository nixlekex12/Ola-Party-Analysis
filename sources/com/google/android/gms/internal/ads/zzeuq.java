package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeuq implements zzexv {
    public final String zza;
    public final boolean zzb;

    public zzeuq(String r1, boolean r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        r4.putString("gct", this.zza);
        if (this.zzb == false) goto L6;
        r4.putString("de", "1");
        return;
    }
}
