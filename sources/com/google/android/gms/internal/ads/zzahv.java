package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzahv extends zzahr {
    public static final Parcelable.Creator<zzahv> CREATOR = null;
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int[] zzd;
    public final int[] zze;

    static {
        CREATOR = new zzahu();
    }

    public zzahv(int r2, int r3, int r4, int[] r5, int[] r6) {
        super("MLLT");
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
    }

    zzahv(Parcel r3) {
        super("MLLT");
        this.zza = r3.readInt();
        this.zzb = r3.readInt();
        this.zzc = r3.readInt();
        int[] r0 = r3.createIntArray();
        int r1 = zzgd.zza;
        this.zzd = r0;
        this.zze = r3.createIntArray();
    }

    @Override // com.google.android.gms.internal.ads.zzahr, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L21:
        return false;
    L8:
        if (zzahv.class != r5.getClass()) goto L21;
        zzahv r6 = (zzahv) r5;
        if (this.zza != r6.zza) goto L21;
        if (this.zzb != r6.zzb) goto L21;
        if (this.zzc != r6.zzc) goto L21;
        if (Arrays.equals(this.zzd, r6.zzd) == false) goto L21;
        if (Arrays.equals(this.zze, r6.zze) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zza + 527;
        int[] r1 = this.zzd;
        int r2 = (((((r0 * 31) + this.zzb) * 31) + this.zzc) * 31) + Arrays.hashCode(r1);
        return (r2 * 31) + Arrays.hashCode(this.zze);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeInt(this.zza);
        r1.writeInt(this.zzb);
        r1.writeInt(this.zzc);
        r1.writeIntArray(this.zzd);
        r1.writeIntArray(this.zze);
    }
}
