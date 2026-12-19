package com.google.android.gms.internal.ads;

import android.app.Activity;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzefo extends zzegl {
    private Activity zza;
    private com.google.android.gms.ads.internal.overlay.zzm zzb;
    private String zzc;
    private String zzd;

    zzefo() {
    }

    @Override // com.google.android.gms.internal.ads.zzegl
    public final zzegl zza(Activity r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null activity");
    }

    @Override // com.google.android.gms.internal.ads.zzegl
    public final zzegl zzb(@Nullable com.google.android.gms.ads.internal.overlay.zzm r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzegl
    public final zzegl zzc(@Nullable String r1) {
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzegl
    public final zzegl zzd(@Nullable String r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzegl
    public final zzegm zze() {
        Activity r1 = this.zza;
        if (r1 == null) goto L7;
        return new zzefq(r1, this.zzb, this.zzc, this.zzd, null);
    L7:
        throw new IllegalStateException("Missing required properties: activity");
    }
}
