package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.CancellationTokenSource;

/* JADX INFO: loaded from: classes3.dex */
final class zzho extends zzht {
    private final CancellationTokenSource zza;
    private final String zzb;

    zzho(CancellationTokenSource r1, String r2) {
        this.zza = r1;
        if (r2 == null) goto L7;
        this.zzb = r2;
        return;
    L7:
        throw new NullPointerException("Null query");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzht) == false) goto L12;
        zzht r6 = (zzht) r5;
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
        return "AutocompleteRequest{source=" + this.zza.toString() + ", query=" + this.zzb + "}";
    }

    @Override // com.google.android.libraries.places.internal.zzhw
    public final CancellationTokenSource zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzht
    public final String zzb() {
        return this.zzb;
    }
}
