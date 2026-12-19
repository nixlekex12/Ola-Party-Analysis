package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdsl implements zzdag {

    @Nullable
    private final zzchd zza;

    zzdsl(@Nullable zzchd r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzdag
    public final void zzdj(@Nullable Context r1) {
        zzchd r2 = this.zza;
        if (r2 == null) goto L6;
        r2.destroy();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdag
    public final void zzdl(@Nullable Context r1) {
        zzchd r2 = this.zza;
        if (r2 == null) goto L6;
        r2.onPause();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdag
    public final void zzdm(@Nullable Context r1) {
        zzchd r2 = this.zza;
        if (r2 == null) goto L6;
        r2.onResume();
        return;
    }
}
