package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzo extends zzp {
    private final int zza;
    private final long zzb;

    zzo(int r1, long r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzp) == false) goto L12;
        zzp r9 = (zzp) r8;
        if (this.zza != r9.zza()) goto L12;
        if (this.zzb != r9.zzb()) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zza ^ 1000003;
        long r2 = this.zzb;
        return (r0 * 1000003) ^ ((int) (r2 ^ (r2 >>> 32)));
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.zza + ", eventTimestamp=" + this.zzb + "}";
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzp
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzp
    public final long zzb() {
        return this.zzb;
    }
}
