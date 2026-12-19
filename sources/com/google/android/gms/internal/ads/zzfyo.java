package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfyo extends zzfyr {
    final /* synthetic */ zzfyp zza;

    zzfyo(zzfyp r1, zzfyt r2, CharSequence r3) {
        this.zza = r1;
        super(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzfyr
    public final int zzc(int r1) {
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfyr
    public final int zzd(int r2) {
        int r3 = r2 + 4000;
        if (r3 >= this.zzb.length()) goto L5;
        return r3;
    L5:
        return -1;
    }
}
