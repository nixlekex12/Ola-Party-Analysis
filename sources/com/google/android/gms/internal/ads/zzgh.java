package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgh implements zzcc {
    public static final Parcelable.Creator<zzgh> CREATOR = null;
    public final String zza;
    public final byte[] zzb;
    public final int zzc;
    public final int zzd;

    static {
        CREATOR = new zzgf();
    }

    /* synthetic */ zzgh(Parcel r2, zzgg r3) {
        String r4 = r2.readString();
        int r0 = zzgd.zza;
        this.zza = r4;
        this.zzb = r2.createByteArray();
        this.zzc = r2.readInt();
        this.zzd = r2.readInt();
    }

    public zzgh(String r1, byte[] r2, int r3, int r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (zzgh.class != r5.getClass()) goto L19;
        zzgh r6 = (zzgh) r5;
        if (this.zza.equals(r6.zza) == false) goto L19;
        if (Arrays.equals(this.zzb, r6.zzb) == false) goto L19;
        if (this.zzc != r6.zzc) goto L19;
        if (this.zzd != r6.zzd) goto L19;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() + 527;
        return (((((r0 * 31) + Arrays.hashCode(this.zzb)) * 31) + this.zzc) * 31) + this.zzd;
    }

    public final String toString() {
        int r0 = this.zzd;
        if (r0 != 1) goto L5;
        String r1 = zzgd.zzA(this.zzb);
    L17:
        return "mdta: key=" + this.zza + ", value=" + r1;
    L5:
        if (r0 != 23) goto L7;
        r1 = String.valueOf(Float.intBitsToFloat(zzgea.zzd(this.zzb)));
        goto L17
    L7:
        if (r0 == 67) goto L13;
        byte[] r2 = this.zzb;
        int r3 = r2.length;
        StringBuilder r4 = new StringBuilder(r3 + r3);
        int r5 = 0;
    L10:
        if (r5 >= r2.length) goto L12;
        r4.append(Character.forDigit((r2[r5] >> 4) & 15, 16));
        r4.append(Character.forDigit(r2[r5] & 15, 16));
        r5 = r5 + 1;
        goto L10
    L12:
        r1 = r4.toString();
        goto L17
    L13:
        r1 = String.valueOf(zzgea.zzd(this.zzb));
        goto L17
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeString(this.zza);
        r1.writeByteArray(this.zzb);
        r1.writeInt(this.zzc);
        r1.writeInt(this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final /* synthetic */ void zza(zzby r1) {
    }
}
