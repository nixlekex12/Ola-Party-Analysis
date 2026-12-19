package com.google.android.libraries.places.api.model;

import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzr extends PhotoMetadata {
    private final String zza;
    private final int zzb;
    private final int zzc;
    private final String zzd;

    zzr(String r1, int r2, int r3, String r4) {
        if (r1 == null) goto L11;
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        if (r4 == null) goto L9;
        this.zzd = r4;
        return;
    L9:
        throw new NullPointerException("Null photoReference");
    L11:
        throw new NullPointerException("Null attributions");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PhotoMetadata) == false) goto L16;
        PhotoMetadata r6 = (PhotoMetadata) r5;
        if (this.zza.equals(r6.getAttributions()) == false) goto L16;
        if (this.zzb != r6.getHeight()) goto L16;
        if (this.zzc != r6.getWidth()) goto L16;
        if (this.zzd.equals(r6.zza()) == false) goto L16;
        return true;
    L16:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public String getAttributions() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    @IntRange
    public int getHeight() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    @IntRange
    public int getWidth() {
        return this.zzc;
    }

    public final int hashCode() {
        int r0 = ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc;
        int r1 = r0 * 1000003;
        return r1 ^ this.zzd.hashCode();
    }

    public final String toString() {
        return "PhotoMetadata{attributions=" + this.zza + ", height=" + this.zzb + ", width=" + this.zzc + ", photoReference=" + this.zzd + "}";
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final String zza() {
        return this.zzd;
    }
}
