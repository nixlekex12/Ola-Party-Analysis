package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaie implements zzcc {
    public static final Parcelable.Creator<zzaie> CREATOR = null;
    public final long zza;
    public final long zzb;
    public final long zzc;
    public final long zzd;
    public final long zze;

    static {
        CREATOR = new zzaic();
    }

    public zzaie(long r1, long r3, long r5, long r7, long r9) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r5;
        this.zzd = r7;
        this.zze = r9;
    }

    /* synthetic */ zzaie(Parcel r3, zzaid r4) {
        this.zza = r3.readLong();
        this.zzb = r3.readLong();
        this.zzc = r3.readLong();
        this.zzd = r3.readLong();
        this.zze = r3.readLong();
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
        if (zzaie.class != r8.getClass()) goto L21;
        zzaie r9 = (zzaie) r8;
        if (this.zza != r9.zza) goto L21;
        if (this.zzb != r9.zzb) goto L21;
        if (this.zzc != r9.zzc) goto L21;
        if (this.zzd != r9.zzd) goto L21;
        if (this.zze != r9.zze) goto L21;
        return true;
    }

    public final int hashCode() {
        long r0 = this.zza;
        int r1 = (int) (r0 ^ (r0 >>> 32));
        long r3 = this.zze;
        long r5 = this.zzd;
        long r7 = this.zzc;
        long r9 = this.zzb;
        long r4 = r3 ^ (r3 >>> 32);
        long r6 = r5 ^ (r5 >>> 32);
        long r8 = r7 ^ (r7 >>> 32);
        return ((((((((r1 + 527) * 31) + ((int) (r9 ^ (r9 >>> 32)))) * 31) + ((int) r8)) * 31) + ((int) r6)) * 31) + ((int) r4);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.zza + ", photoSize=" + this.zzb + ", photoPresentationTimestampUs=" + this.zzc + ", videoStartPosition=" + this.zzd + ", videoSize=" + this.zze;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.zza);
        r3.writeLong(this.zzb);
        r3.writeLong(this.zzc);
        r3.writeLong(this.zzd);
        r3.writeLong(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final /* synthetic */ void zza(zzby r1) {
    }
}
