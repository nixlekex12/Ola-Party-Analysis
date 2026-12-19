package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgk implements zzcc {
    public static final Parcelable.Creator<zzgk> CREATOR = null;
    public final float zza;
    public final float zzb;

    static {
        CREATOR = new zzgi();
    }

    public zzgk(@FloatRange float r3, @FloatRange float r4) {
        boolean r0 = false;
        if (r3 >= (-90.0f)) goto L5;
    L11:
        zzeq.zze(r0, "Invalid latitude or longitude");
        this.zza = r3;
        this.zzb = r4;
        return;
    L5:
        if (r3 > 90.0f) goto L11;
        if (r4 < (-180.0f)) goto L11;
        if (r4 > 180.0f) goto L11;
        r0 = true;
        goto L11
    }

    /* synthetic */ zzgk(Parcel r1, zzgj r2) {
        this.zza = r1.readFloat();
        this.zzb = r1.readFloat();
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
    L15:
        return false;
    L8:
        if (zzgk.class != r5.getClass()) goto L15;
        zzgk r6 = (zzgk) r5;
        if (this.zza != r6.zza) goto L15;
        if (this.zzb != r6.zzb) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = Float.valueOf(this.zza).hashCode() + 527;
        int r1 = r0 * 31;
        return r1 + Float.valueOf(this.zzb).hashCode();
    }

    public final String toString() {
        return "xyz: latitude=" + this.zza + ", longitude=" + this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeFloat(this.zza);
        r1.writeFloat(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final /* synthetic */ void zza(zzby r1) {
    }
}
