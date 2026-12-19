package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "InitializationParamsCreator")
public final class zzcl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcl> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final long zza;

    @SafeParcelable.Field(id = 2)
    public final long zzb;

    @SafeParcelable.Field(id = 3)
    public final boolean zzc;

    @Nullable
    @SafeParcelable.Field(id = 4)
    public final String zzd;

    @Nullable
    @SafeParcelable.Field(id = 5)
    public final String zze;

    @Nullable
    @SafeParcelable.Field(id = 6)
    public final String zzf;

    @Nullable
    @SafeParcelable.Field(id = 7)
    public final Bundle zzg;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final String zzh;

    static {
        CREATOR = new zzcm();
    }

    @SafeParcelable.Constructor
    public zzcl(@SafeParcelable.Param(id = 1) long r1, @SafeParcelable.Param(id = 2) long r3, @SafeParcelable.Param(id = 3) boolean r5, @Nullable @SafeParcelable.Param(id = 4) String r6, @Nullable @SafeParcelable.Param(id = 5) String r7, @Nullable @SafeParcelable.Param(id = 6) String r8, @Nullable @SafeParcelable.Param(id = 7) Bundle r9, @Nullable @SafeParcelable.Param(id = 8) String r10) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeLong(r4, 1, this.zza);
        SafeParcelWriter.writeLong(r4, 2, this.zzb);
        SafeParcelWriter.writeBoolean(r4, 3, this.zzc);
        SafeParcelWriter.writeString(r4, 4, this.zzd, false);
        SafeParcelWriter.writeString(r4, 5, this.zze, false);
        SafeParcelWriter.writeString(r4, 6, this.zzf, false);
        SafeParcelWriter.writeBundle(r4, 7, this.zzg, false);
        SafeParcelWriter.writeString(r4, 8, this.zzh, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
