package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzji extends zzjl {
    zzji(Comparable r1) {
        r1.getClass();
        super(r1);
    }

    @Override // com.google.android.libraries.places.internal.zzjl
    public final int hashCode() {
        return ~this.zza.hashCode();
    }

    public final String toString() {
        return "/" + this.zza.toString() + "\\";
    }

    @Override // com.google.android.libraries.places.internal.zzjl
    final void zzc(StringBuilder r2) {
        r2.append('(');
        r2.append(this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzjl
    final void zzd(StringBuilder r2) {
        r2.append(this.zza);
        r2.append(']');
    }

    @Override // com.google.android.libraries.places.internal.zzjl
    final boolean zze(Comparable r3) {
        Comparable r0 = this.zza;
        int r1 = zzkc.zzc;
        if (r0.compareTo(r3) >= 0) goto L6;
        return true;
    L6:
        return false;
    }
}
