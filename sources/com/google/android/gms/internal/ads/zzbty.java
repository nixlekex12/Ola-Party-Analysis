package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class zzbty implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbua zza;

    zzbty(zzbua r1) {
        this.zza = r1;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r1, int r2) {
        zzbua r3 = this.zza;
        Intent r4 = r3.zzb();
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzT(zzbua.zza(r3), r4);
    }
}
