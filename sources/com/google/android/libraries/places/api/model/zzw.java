package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzw extends PlusCode {
    private final String zza;
    private final String zzb;

    zzw(@Nullable String r1, @Nullable String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PlusCode) == false) goto L22;
        PlusCode r6 = (PlusCode) r5;
        String r1 = this.zza;
        if (r1 != null) goto L13;
        if (r6.getCompoundCode() != null) goto L22;
    L14:
        String r2 = this.zzb;
        String r7 = r6.getGlobalCode();
        if (r2 != null) goto L19;
        if (r7 != null) goto L22;
    L21:
        return true;
    L19:
        if (r2.equals(r7) == true) goto L21;
    L13:
        if (r1.equals(r6.getCompoundCode()) == true) goto L14;
    L22:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.PlusCode
    @Nullable
    public final String getCompoundCode() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.PlusCode
    @Nullable
    public final String getGlobalCode() {
        return this.zzb;
    }

    public final int hashCode() {
        String r0 = this.zza;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        String r3 = this.zzb;
        if (r3 == null) goto L11;
        r1 = r3.hashCode();
    L11:
        return ((r2 ^ 1000003) * 1000003) ^ r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final String toString() {
        return "PlusCode{compoundCode=" + this.zza + ", globalCode=" + this.zzb + "}";
    }
}
