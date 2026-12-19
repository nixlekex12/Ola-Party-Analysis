package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "HttpResponseParcelCreator")
public final class zzbnc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbnc> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final boolean zza;

    @SafeParcelable.Field(id = 2)
    public final String zzb;

    @SafeParcelable.Field(id = 3)
    public final int zzc;

    @SafeParcelable.Field(id = 4)
    public final byte[] zzd;

    @SafeParcelable.Field(id = 5)
    public final String[] zze;

    @SafeParcelable.Field(id = 6)
    public final String[] zzf;

    @SafeParcelable.Field(id = 7)
    public final boolean zzg;

    @SafeParcelable.Field(id = 8)
    public final long zzh;

    static {
        CREATOR = new zzbnd();
    }

    @SafeParcelable.Constructor
    zzbnc(@SafeParcelable.Param(id = 1) boolean r1, @SafeParcelable.Param(id = 2) String r2, @SafeParcelable.Param(id = 3) int r3, @SafeParcelable.Param(id = 4) byte[] r4, @SafeParcelable.Param(id = 5) String[] r5, @SafeParcelable.Param(id = 6) String[] r6, @SafeParcelable.Param(id = 7) boolean r7, @SafeParcelable.Param(id = 8) long r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        boolean r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBoolean(r4, 1, r6);
        SafeParcelWriter.writeString(r4, 2, this.zzb, false);
        SafeParcelWriter.writeInt(r4, 3, this.zzc);
        SafeParcelWriter.writeByteArray(r4, 4, this.zzd, false);
        SafeParcelWriter.writeStringArray(r4, 5, this.zze, false);
        SafeParcelWriter.writeStringArray(r4, 6, this.zzf, false);
        SafeParcelWriter.writeBoolean(r4, 7, this.zzg);
        SafeParcelWriter.writeLong(r4, 8, this.zzh);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }
}
