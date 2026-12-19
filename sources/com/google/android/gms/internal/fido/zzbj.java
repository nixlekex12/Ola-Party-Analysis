package com.google.android.gms.internal.fido;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbj extends zzbk {
    private final String zza;

    zzbj(String r1) {
        this.zza = r1;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r4) {
        zzbk r5 = (zzbk) r4;
        r5.zza();
        String r0 = this.zza;
        int r1 = r0.length();
        String r6 = ((zzbj) r5).zza;
        if (r1 == r6.length()) goto L6;
        return r0.length() - r6.length();
    L6:
        return r0.compareTo(r6);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (zzbj.class == r4.getClass()) goto L12;
        return false;
    L12:
        return this.zza.equals(((zzbj) r4).zza);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{3, this.zza});
    }

    public final String toString() {
        return "\"" + this.zza + "\"";
    }

    @Override // com.google.android.gms.internal.fido.zzbk
    protected final int zza() {
        return 3;
    }
}
