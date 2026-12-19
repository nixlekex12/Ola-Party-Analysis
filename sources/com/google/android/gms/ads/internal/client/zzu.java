package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AdapterResponseInfoParcelCreator")
public final class zzu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzu> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final String zza;

    @SafeParcelable.Field(id = 2)
    public long zzb;

    @Nullable
    @SafeParcelable.Field(id = 3)
    public zze zzc;

    @SafeParcelable.Field(id = 4)
    public final Bundle zzd;

    @SafeParcelable.Field(id = 5)
    public final String zze;

    @SafeParcelable.Field(id = 6)
    public final String zzf;

    @SafeParcelable.Field(id = 7)
    public final String zzg;

    @SafeParcelable.Field(id = 8)
    public final String zzh;

    static {
        CREATOR = new zzv();
    }

    @SafeParcelable.Constructor
    public zzu(@SafeParcelable.Param(id = 1) String r1, @SafeParcelable.Param(id = 2) long r2, @Nullable @SafeParcelable.Param(id = 3) zze r4, @SafeParcelable.Param(id = 4) Bundle r5, @SafeParcelable.Param(id = 5) String r6, @SafeParcelable.Param(id = 6) String r7, @SafeParcelable.Param(id = 7) String r8, @SafeParcelable.Param(id = 8) String r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r7, int r8) {
        String r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeString(r7, 1, r0, false);
        SafeParcelWriter.writeLong(r7, 2, this.zzb);
        SafeParcelWriter.writeParcelable(r7, 3, this.zzc, r8, false);
        SafeParcelWriter.writeBundle(r7, 4, this.zzd, false);
        SafeParcelWriter.writeString(r7, 5, this.zze, false);
        SafeParcelWriter.writeString(r7, 6, this.zzf, false);
        SafeParcelWriter.writeString(r7, 7, this.zzg, false);
        SafeParcelWriter.writeString(r7, 8, this.zzh, false);
        SafeParcelWriter.finishObjectHeader(r7, r1);
    }
}
