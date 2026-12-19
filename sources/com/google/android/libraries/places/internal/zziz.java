package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zziz extends zzjb {
    final /* synthetic */ zzja zza;

    zziz(zzja r1, zzjc r2, CharSequence r3) {
        this.zza = r1;
        super(r2, "3.1.0");
    }

    @Override // com.google.android.libraries.places.internal.zzjb
    final int zzc(int r1) {
        return r1 + 1;
    }

    @Override // com.google.android.libraries.places.internal.zzjb
    final int zzd(int r5) {
        int r1 = "3.1.0".length();
        zziy.zzb(r5, r1, "index");
    L3:
        if (r5 >= r1) goto L8;
        if ("3.1.0".charAt(r5) == '.') goto L12;
        r5 = r5 + 1;
        goto L3
    L12:
        return r5;
    L8:
        return -1;
    }
}
