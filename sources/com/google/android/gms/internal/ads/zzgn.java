package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgn implements zzcc {
    public static final Parcelable.Creator<zzgn> CREATOR = null;
    public final long zza;
    public final long zzb;
    public final long zzc;

    static {
        CREATOR = new zzgl();
    }

    public zzgn(long r1, long r3, long r5) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r5;
    }

    /* synthetic */ zzgn(Parcel r3, zzgm r4) {
        this.zza = r3.readLong();
        this.zzb = r3.readLong();
        this.zzc = r3.readLong();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzgn) == true) goto L8;
        return false;
    L8:
        zzgn r9 = (zzgn) r8;
        if (this.zza == r9.zza) goto L11;
    L15:
        return false;
    L11:
        if (this.zzb != r9.zzb) goto L15;
        if (this.zzc != r9.zzc) goto L15;
        return true;
    }

    public final int hashCode() {
        long r0 = this.zza;
        int r1 = (int) (r0 ^ (r0 >>> 32));
        long r3 = this.zzc;
        long r5 = this.zzb;
        long r4 = r3 ^ (r3 >>> 32);
        return ((((r1 + 527) * 31) + ((int) (r5 ^ (r5 >>> 32)))) * 31) + ((int) r4);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.zza + ", modification time=" + this.zzb + ", timescale=" + this.zzc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.zza);
        r3.writeLong(this.zzb);
        r3.writeLong(this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final /* synthetic */ void zza(zzby r1) {
    }
}
