package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzagw implements zzcc {
    public static final Parcelable.Creator<zzagw> CREATOR = null;
    public final int zza;
    public final String zzb;
    public final String zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final byte[] zzh;

    static {
        CREATOR = new zzagv();
    }

    public zzagw(int r1, String r2, String r3, int r4, int r5, int r6, int r7, byte[] r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    zzagw(Parcel r3) {
        this.zza = r3.readInt();
        String r0 = r3.readString();
        int r1 = zzgd.zza;
        this.zzb = r0;
        this.zzc = r3.readString();
        this.zzd = r3.readInt();
        this.zze = r3.readInt();
        this.zzf = r3.readInt();
        this.zzg = r3.readInt();
        this.zzh = r3.createByteArray();
    }

    public static zzagw zzb(zzfu r10) {
        int r1 = r10.zzg();
        String r2 = zzcg.zze(r10.zzA(r10.zzg(), zzfxs.zza));
        String r3 = r10.zzA(r10.zzg(), zzfxs.zzc);
        int r4 = r10.zzg();
        int r5 = r10.zzg();
        int r6 = r10.zzg();
        int r7 = r10.zzg();
        int r0 = r10.zzg();
        byte[] r8 = new byte[r0];
        r10.zzG(r8, 0, r0);
        return new zzagw(r1, r2, r3, r4, r5, r6, r7, r8);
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
    L27:
        return false;
    L8:
        if (zzagw.class != r5.getClass()) goto L27;
        zzagw r6 = (zzagw) r5;
        if (this.zza != r6.zza) goto L27;
        if (this.zzb.equals(r6.zzb) == false) goto L27;
        if (this.zzc.equals(r6.zzc) == false) goto L27;
        if (this.zzd != r6.zzd) goto L27;
        if (this.zze != r6.zze) goto L27;
        if (this.zzf != r6.zzf) goto L27;
        if (this.zzg != r6.zzg) goto L27;
        if (Arrays.equals(this.zzh, r6.zzh) == false) goto L27;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zza + 527;
        int r1 = (r0 * 31) + this.zzb.hashCode();
        int r2 = (r1 * 31) + this.zzc.hashCode();
        byte[] r3 = this.zzh;
        return (((((((((r2 * 31) + this.zzd) * 31) + this.zze) * 31) + this.zzf) * 31) + this.zzg) * 31) + Arrays.hashCode(r3);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.zzb + ", description=" + this.zzc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.zza);
        r1.writeString(this.zzb);
        r1.writeString(this.zzc);
        r1.writeInt(this.zzd);
        r1.writeInt(this.zze);
        r1.writeInt(this.zzf);
        r1.writeInt(this.zzg);
        r1.writeByteArray(this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final void zza(zzby r3) {
        r3.zza(this.zzh, this.zza);
    }
}
