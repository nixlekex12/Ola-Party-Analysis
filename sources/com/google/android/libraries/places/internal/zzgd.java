package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzgd implements zzgh {
    private Context zza;
    private zzgk zzb;
    private zzgr zzc;

    private zzgd() {
    }

    /* synthetic */ zzgd(zzgc r1) {
    }

    @Override // com.google.android.libraries.places.internal.zzgh
    public final /* synthetic */ zzgh zza(zzgk r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzgh
    public final /* synthetic */ zzgh zzb(zzgr r1) {
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzgh
    public final /* synthetic */ zzgh zzc(Context r1) {
        r1.getClass();
        this.zza = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzgh
    public final zzgi zzd() {
        zzaje.zzb(this.zza, Context.class);
        zzaje.zzb(this.zzb, zzgk.class);
        zzaje.zzb(this.zzc, zzgr.class);
        return new zzgf(this.zza, this.zzb, this.zzc, null);
    }
}
