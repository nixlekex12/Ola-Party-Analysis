package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqb implements zzexv {
    private final boolean zza;

    public zzeqb(boolean r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        if (true == this.zza) goto L5;
        String r0 = "0";
    L6:
        r4.putString("adid_p", r0);
        return;
    L5:
        r0 = "1";
        goto L6
    }
}
