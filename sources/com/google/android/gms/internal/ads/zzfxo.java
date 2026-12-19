package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfxo extends zzfxn {
    private final char zza;

    zzfxo(char r1) {
        this.zza = r1;
    }

    public final String toString() {
        char[] r0 = {'\\', 'u', 0, 0, 0, 0};
        int r1 = this.zza;
        int r2 = 0;
    L4:
        if (r2 >= 4) goto L7;
        r0[5 - r2] = "0123456789ABCDEF".charAt(r1 & 15);
        r1 = r1 >> 4;
        r2 = r2 + 1;
        goto L4
    L7:
        return "CharMatcher.is('" + String.copyValueOf(r0) + "')";
    }

    @Override // com.google.android.gms.internal.ads.zzfxr
    public final boolean zzb(char r2) {
        if (r2 != this.zza) goto L6;
        return true;
    L6:
        return false;
    }
}
