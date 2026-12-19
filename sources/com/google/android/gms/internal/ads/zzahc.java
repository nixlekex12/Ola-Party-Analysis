package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzahc extends zzahr {
    public static final Parcelable.Creator<zzahc> CREATOR = null;
    public final String zza;

    @Nullable
    public final String zzb;
    public final int zzc;
    public final byte[] zzd;

    static {
        CREATOR = new zzahb();
    }

    zzahc(Parcel r3) {
        super("APIC");
        String r0 = r3.readString();
        int r1 = zzgd.zza;
        this.zza = r0;
        this.zzb = r3.readString();
        this.zzc = r3.readInt();
        this.zzd = r3.createByteArray();
    }

    public zzahc(String r2, @Nullable String r3, int r4, byte[] r5) {
        super("APIC");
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
        if (zzahc.class != r5.getClass()) goto L19;
        zzahc r6 = (zzahc) r5;
        if (this.zzc != r6.zzc) goto L19;
        if (zzgd.zzG(this.zza, r6.zza) == false) goto L19;
        if (zzgd.zzG(this.zzb, r6.zzb) == false) goto L19;
        if (Arrays.equals(this.zzd, r6.zzd) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        String r0 = this.zza;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = this.zzc;
        String r4 = this.zzb;
        if (r4 == null) goto L9;
        r1 = r4.hashCode();
    L9:
        int r5 = ((r3 + 527) * 31) + r2;
        return (((r5 * 31) + r1) * 31) + Arrays.hashCode(this.zzd);
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final String toString() {
        return this.zzf + ": mimeType=" + this.zza + ", description=" + this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.zza);
        r1.writeString(this.zzb);
        r1.writeInt(this.zzc);
        r1.writeByteArray(this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzahr, com.google.android.gms.internal.ads.zzcc
    public final void zza(zzby r3) {
        r3.zza(this.zzd, this.zzc);
    }
}
