package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzgsm implements zzghw {
    private final zzgqk zza;
    private final zzgtl zzb;
    private final zzgtl zzc;

    /* synthetic */ zzgsm(zzgqk r3, zzgsl r4) {
        this.zza = r3;
        if (r3.zzg() == false) goto L7;
        zzgtm r5 = zzgpg.zza().zzb();
        zzgtr r6 = zzgoy.zza(r3);
        this.zzb = r5.zza(r6, "mac", "compute");
        zzgtl r7 = r5.zza(r6, "mac", "verify");
    L5:
        this.zzc = r7;
        return;
    L7:
        r7 = zzgoy.zza;
        this.zzb = r7;
        goto L5
    }
}
