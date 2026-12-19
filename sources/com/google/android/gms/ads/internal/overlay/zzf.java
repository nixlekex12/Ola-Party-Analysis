package com.google.android.gms.ads.internal.overlay;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
final class zzf implements View.OnClickListener {
    final /* synthetic */ zzm zza;

    zzf(zzm r1) {
        this.zza = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View r2) {
        zzm r3 = this.zza;
        r3.zzn = 2;
        r3.zzb.finish();
    }
}
