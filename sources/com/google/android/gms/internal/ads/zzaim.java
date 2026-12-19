package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaim implements zzcc {
    public static final Parcelable.Creator<zzaim> CREATOR = null;
    public final float zza;
    public final int zzb;

    static {
        CREATOR = new zzaik();
    }

    public zzaim(float r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    /* synthetic */ zzaim(Parcel r1, zzail r2) {
        this.zza = r1.readFloat();
        this.zzb = r1.readInt();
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
        if (zzaim.class != r5.getClass()) goto L15;
        zzaim r6 = (zzaim) r5;
        if (this.zza != r6.zza) goto L15;
        if (this.zzb != r6.zzb) goto L15;
        return true;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.zza).hashCode() + 527) * 31) + this.zzb;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.zza + ", svcTemporalLayerCount=" + this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        r1.writeFloat(this.zza);
        r1.writeInt(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final /* synthetic */ void zza(zzby r1) {
    }
}
