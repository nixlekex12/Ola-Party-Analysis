package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzahg extends zzahr {
    public static final Parcelable.Creator<zzahg> CREATOR = null;
    public final String zza;
    public final int zzb;
    public final int zzc;
    public final long zzd;
    public final long zze;
    private final zzahr[] zzg;

    static {
        CREATOR = new zzahf();
    }

    zzahg(Parcel r5) {
        super("CHAP");
        String r0 = r5.readString();
        int r1 = zzgd.zza;
        this.zza = r0;
        this.zzb = r5.readInt();
        this.zzc = r5.readInt();
        this.zzd = r5.readLong();
        this.zze = r5.readLong();
        int r2 = r5.readInt();
        this.zzg = new zzahr[r2];
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        this.zzg[r3] = (zzahr) r5.readParcelable(zzahr.class.getClassLoader());
        r3 = r3 + 1;
        goto L3
    }

    public zzahg(String r2, int r3, int r4, long r5, long r7, zzahr[] r9) {
        super("CHAP");
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r7;
        this.zzg = r9;
    }

    @Override // com.google.android.gms.internal.ads.zzahr, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L23:
        return false;
    L8:
        if (zzahg.class != r8.getClass()) goto L23;
        zzahg r9 = (zzahg) r8;
        if (this.zzb != r9.zzb) goto L23;
        if (this.zzc != r9.zzc) goto L23;
        if (this.zzd != r9.zzd) goto L23;
        if (this.zze != r9.zze) goto L23;
        if (zzgd.zzG(this.zza, r9.zza) == false) goto L23;
        if (Arrays.equals(this.zzg, r9.zzg) == false) goto L23;
        return true;
    }

    public final int hashCode() {
        String r0 = this.zza;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L6:
        int r2 = this.zzb;
        int r3 = this.zzc;
        long r4 = this.zzd;
        return ((((((((r2 + 527) * 31) + r3) * 31) + ((int) r4)) * 31) + ((int) this.zze)) * 31) + r1;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        r5.writeString(this.zza);
        r5.writeInt(this.zzb);
        r5.writeInt(this.zzc);
        r5.writeLong(this.zzd);
        r5.writeLong(this.zze);
        r5.writeInt(this.zzg.length);
        zzahr[] r7 = this.zzg;
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r5.writeParcelable(r7[r2], 0);
        r2 = r2 + 1;
        goto L3
    }
}
