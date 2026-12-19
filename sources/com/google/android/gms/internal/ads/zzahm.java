package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzahm extends zzahr {
    public static final Parcelable.Creator<zzahm> CREATOR = null;
    public final String zza;
    public final String zzb;
    public final String zzc;
    public final byte[] zzd;

    static {
        CREATOR = new zzahl();
    }

    zzahm(Parcel r3) {
        super("GEOB");
        String r0 = r3.readString();
        int r1 = zzgd.zza;
        this.zza = r0;
        this.zzb = r3.readString();
        this.zzc = r3.readString();
        this.zzd = r3.createByteArray();
    }

    public zzahm(String r2, String r3, String r4, byte[] r5) {
        super("GEOB");
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (zzahm.class != r5.getClass()) goto L19;
        zzahm r6 = (zzahm) r5;
        if (zzgd.zzG(this.zza, r6.zza) == false) goto L19;
        if (zzgd.zzG(this.zzb, r6.zzb) == false) goto L19;
        if (zzgd.zzG(this.zzc, r6.zzc) == false) goto L19;
        if (Arrays.equals(this.zzd, r6.zzd) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        String r0 = this.zza;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        String r3 = this.zzb;
        if (r3 == null) goto L9;
        int r4 = r3.hashCode();
    L10:
        int r5 = r2 + 527;
        String r6 = this.zzc;
        if (r6 == null) goto L13;
        r1 = r6.hashCode();
    L13:
        int r7 = (r5 * 31) + r4;
        return (((r7 * 31) + r1) * 31) + Arrays.hashCode(this.zzd);
    L9:
        r4 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final String toString() {
        return this.zzf + ": mimeType=" + this.zza + ", filename=" + this.zzb + ", description=" + this.zzc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.zza);
        r1.writeString(this.zzb);
        r1.writeString(this.zzc);
        r1.writeByteArray(this.zzd);
    }
}
