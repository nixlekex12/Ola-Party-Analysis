package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaib extends zzahr {
    public static final Parcelable.Creator<zzaib> CREATOR = null;

    @Nullable
    public final String zza;
    public final String zzb;

    static {
        CREATOR = new zzaia();
    }

    zzaib(Parcel r3) {
        String r0 = r3.readString();
        int r1 = zzgd.zza;
        super(r0);
        this.zza = r3.readString();
        this.zzb = r3.readString();
    }

    public zzaib(String r1, @Nullable String r2, String r3) {
        super(r1);
        this.zza = r2;
        this.zzb = r3;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (zzaib.class != r5.getClass()) goto L17;
        zzaib r6 = (zzaib) r5;
        if (this.zzf.equals(r6.zzf) == false) goto L17;
        if (zzgd.zzG(this.zza, r6.zza) == false) goto L17;
        if (zzgd.zzG(this.zzb, r6.zzb) == false) goto L17;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzf.hashCode() + 527;
        String r1 = this.zza;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = r0 * 31;
        String r5 = this.zzb;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        return ((r4 + r3) * 31) + r2;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final String toString() {
        return this.zzf + ": url=" + this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.zzf);
        r1.writeString(this.zza);
        r1.writeString(this.zzb);
    }
}
