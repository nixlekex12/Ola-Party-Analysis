package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzagt implements zzcc {
    public static final Parcelable.Creator<zzagt> CREATOR = null;
    private static final zzan zzf = null;
    private static final zzan zzg = null;
    public final String zza;
    public final String zzb;
    public final long zzc;
    public final long zzd;
    public final byte[] zze;
    private int zzh;

    static {
        zzal r0 = new zzal();
        r0.zzX("application/id3");
        zzf = r0.zzad();
        zzal r1 = new zzal();
        r1.zzX("application/x-scte35");
        zzg = r1.zzad();
        CREATOR = new zzags();
    }

    zzagt(Parcel r3) {
        String r0 = r3.readString();
        int r1 = zzgd.zza;
        this.zza = r0;
        this.zzb = r3.readString();
        this.zzc = r3.readLong();
        this.zzd = r3.readLong();
        this.zze = r3.createByteArray();
    }

    public zzagt(String r1, String r2, long r3, long r5, byte[] r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r5;
        this.zze = r7;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L21:
        return false;
    L8:
        if (zzagt.class != r8.getClass()) goto L21;
        zzagt r9 = (zzagt) r8;
        if (this.zzc != r9.zzc) goto L21;
        if (this.zzd != r9.zzd) goto L21;
        if (zzgd.zzG(this.zza, r9.zza) == false) goto L21;
        if (zzgd.zzG(this.zzb, r9.zzb) == false) goto L21;
        if (Arrays.equals(this.zze, r9.zze) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzh;
        if (r0 != 0) goto L13;
        String r1 = this.zza;
        int r2 = 0;
        if (r1 == null) goto L7;
        int r3 = r1.hashCode();
    L8:
        String r4 = this.zzb;
        if (r4 == null) goto L11;
        r2 = r4.hashCode();
    L11:
        long r5 = this.zzc;
        long r6 = this.zzd;
        int r7 = ((((((((r3 + 527) * 31) + r2) * 31) + ((int) (r5 ^ (r5 >>> 32)))) * 31) + ((int) (r6 ^ (r6 >>> 32)))) * 31) + Arrays.hashCode(this.zze);
        this.zzh = r7;
        return r7;
    L7:
        r3 = 0;
        goto L8
    L13:
        return r0;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.zza + ", id=" + this.zzd + ", durationMs=" + this.zzc + ", value=" + this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.zza);
        r3.writeString(this.zzb);
        r3.writeLong(this.zzc);
        r3.writeLong(this.zzd);
        r3.writeByteArray(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final /* synthetic */ void zza(zzby r1) {
    }
}
