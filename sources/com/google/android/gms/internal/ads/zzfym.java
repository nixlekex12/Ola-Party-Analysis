package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfym extends zzfyr {
    final /* synthetic */ zzfyn zza;

    zzfym(zzfyn r1, zzfyt r2, CharSequence r3) {
        this.zza = r1;
        super(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzfyr
    final int zzc(int r1) {
        return r1 + 1;
    }

    @Override // com.google.android.gms.internal.ads.zzfyr
    final int zzd(int r5) {
        CharSequence r0 = this.zzb;
        int r1 = r0.length();
        zzfyg.zzb(r5, r1, "index");
    L3:
        if (r5 >= r1) goto L8;
        zzfyn r2 = this.zza;
        char r3 = r0.charAt(r5);
        if (r2.zza.zzb(r3) == true) goto L12;
        r5 = r5 + 1;
        goto L3
    L12:
        return r5;
    L8:
        return -1;
    }
}
