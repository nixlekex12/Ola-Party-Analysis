package com.google.android.play.core.splitcompat;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
final class zzb extends zzt {
    private final File zza;
    private final String zzb;

    zzb(File r1, String r2) {
        if (r1 == null) goto L11;
        this.zza = r1;
        if (r2 == null) goto L9;
        this.zzb = r2;
        return;
    L9:
        throw new NullPointerException("Null splitId");
    L11:
        throw new NullPointerException("Null splitFile");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzt) == false) goto L12;
        zzt r6 = (zzt) r5;
        if (this.zza.equals(r6.zza()) == false) goto L12;
        if (this.zzb.equals(r6.zzb()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        int r1 = r0 * 1000003;
        return r1 ^ this.zzb.hashCode();
    }

    public final String toString() {
        return "SplitFileInfo{splitFile=" + this.zza.toString() + ", splitId=" + this.zzb + "}";
    }

    @Override // com.google.android.play.core.splitcompat.zzt
    @NonNull
    final File zza() {
        return this.zza;
    }

    @Override // com.google.android.play.core.splitcompat.zzt
    @NonNull
    final String zzb() {
        return this.zzb;
    }
}
