package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcd implements Parcelable {
    public static final Parcelable.Creator<zzcd> CREATOR = null;
    public final long zza;
    private final zzcc[] zzb;

    static {
        CREATOR = new zzcb();
    }

    public zzcd(long r1, zzcc... r3) {
        this.zza = r1;
        this.zzb = r3;
    }

    zzcd(Parcel r4) {
        this.zzb = new zzcc[r4.readInt()];
        int r0 = 0;
    L3:
        zzcc[] r1 = this.zzb;
        if (r0 >= r1.length) goto L6;
        r1[r0] = (zzcc) r4.readParcelable(zzcc.class.getClassLoader());
        r0 = r0 + 1;
        goto L3
    L6:
        this.zza = r4.readLong();
    }

    public zzcd(List r3) {
        this(-9223372036854775807L, (zzcc[]) r3.toArray(new zzcc[0]));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzcd.class != r7.getClass()) goto L15;
        zzcd r8 = (zzcd) r7;
        if (Arrays.equals(this.zzb, r8.zzb) == false) goto L15;
        if (this.zza != r8.zza) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = Arrays.hashCode(this.zzb) * 31;
        long r1 = this.zza;
        return r0 + ((int) (r1 ^ (r1 >>> 32)));
    }

    public final String toString() {
        long r0 = this.zza;
        String r2 = Arrays.toString(this.zzb);
        if (r0 != (-9223372036854775807L)) goto L5;
        String r1 = "";
    L7:
        return "entries=" + r2 + r1;
    L5:
        r1 = ", presentationTimeUs=" + r0;
        goto L7
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        r5.writeInt(this.zzb.length);
        zzcc[] r7 = this.zzb;
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r5.writeParcelable(r7[r2], 0);
        r2 = r2 + 1;
        goto L3
    L5:
        r5.writeLong(this.zza);
    }

    public final int zza() {
        return this.zzb.length;
    }

    public final zzcc zzb(int r2) {
        return this.zzb[r2];
    }

    public final zzcd zzc(zzcc... r9) {
        int r0 = r9.length;
        if (r0 != 0) goto L5;
        return this;
    L5:
        long r1 = this.zza;
        zzcc[] r3 = this.zzb;
        int r5 = zzgd.zza;
        int r6 = r3.length;
        Object[] r4 = Arrays.copyOf(r3, r6 + r0);
        System.arraycopy(r9, 0, r4, r6, r0);
        return new zzcd(r1, (zzcc[]) r4);
    }

    public final zzcd zzd(@Nullable zzcd r1) {
        if (r1 != null) goto L5;
        return this;
    L5:
        return zzc(r1.zzb);
    }
}
