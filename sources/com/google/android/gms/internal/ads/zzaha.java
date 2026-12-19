package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaha implements zzcc {
    public static final Parcelable.Creator<zzaha> CREATOR = null;
    public final int zza;

    @Nullable
    public final String zzb;

    @Nullable
    public final String zzc;

    @Nullable
    public final String zzd;
    public final boolean zze;
    public final int zzf;

    static {
        CREATOR = new zzagz();
    }

    public zzaha(int r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, boolean r7, int r8) {
        boolean r0 = true;
        if (r8 == (-1)) goto L7;
        if (r8 > 0) goto L7;
        r0 = false;
    L7:
        zzeq.zzd(r0);
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
    }

    zzaha(Parcel r2) {
        this.zza = r2.readInt();
        this.zzb = r2.readString();
        this.zzc = r2.readString();
        this.zzd = r2.readString();
        int r0 = zzgd.zza;
        if (r2.readInt() == 0) goto L5;
        boolean r1 = true;
    L6:
        this.zze = r1;
        this.zzf = r2.readInt();
        return;
    L5:
        r1 = false;
        goto L6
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
    L23:
        return false;
    L8:
        if (zzaha.class != r5.getClass()) goto L23;
        zzaha r6 = (zzaha) r5;
        if (this.zza != r6.zza) goto L23;
        if (zzgd.zzG(this.zzb, r6.zzb) == false) goto L23;
        if (zzgd.zzG(this.zzc, r6.zzc) == false) goto L23;
        if (zzgd.zzG(this.zzd, r6.zzd) == false) goto L23;
        if (this.zze != r6.zze) goto L23;
        if (this.zzf != r6.zzf) goto L23;
        return true;
    }

    public final int hashCode() {
        String r0 = this.zzb;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = this.zza;
        String r4 = this.zzc;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = ((r3 + 527) * 31) + r2;
        String r7 = this.zzd;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        return (((((((r6 * 31) + r5) * 31) + r1) * 31) + (this.zze ? 1 : 0)) * 31) + this.zzf;
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.zzc + "\", genre=\"" + this.zzb + "\", bitrate=" + this.zza + ", metadataInterval=" + this.zzf;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.zza);
        r1.writeString(this.zzb);
        r1.writeString(this.zzc);
        r1.writeString(this.zzd);
        int r3 = zzgd.zza;
        r1.writeInt(this.zze ? 1 : 0);
        r1.writeInt(this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final void zza(zzby r2) {
        String r0 = this.zzc;
        if (r0 == null) goto L5;
        r2.zzp(r0);
    L5:
        String r1 = this.zzb;
        if (r1 == null) goto L9;
        r2.zzi(r1);
        return;
    }
}
