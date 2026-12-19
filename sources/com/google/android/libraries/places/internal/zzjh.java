package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzjh extends zzjl {
    private static final zzjh zzb = null;

    static {
        zzb = new zzjh();
    }

    private zzjh() {
        super("");
    }

    static /* bridge */ /* synthetic */ zzjh zzb() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzjl, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return zza((zzjl) r1);
    }

    @Override // com.google.android.libraries.places.internal.zzjl
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "+∞";
    }

    @Override // com.google.android.libraries.places.internal.zzjl
    public final int zza(zzjl r1) {
        if (r1 != this) goto L5;
        return 0;
    L5:
        return 1;
    }

    @Override // com.google.android.libraries.places.internal.zzjl
    final void zzc(StringBuilder r1) {
        throw new AssertionError();
    }

    @Override // com.google.android.libraries.places.internal.zzjl
    final void zzd(StringBuilder r2) {
        r2.append("+∞)");
    }

    @Override // com.google.android.libraries.places.internal.zzjl
    final boolean zze(Comparable r1) {
        return false;
    }
}
