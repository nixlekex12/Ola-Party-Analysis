package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "ConditionalUserPropertyParcelCreator")
public final class zzab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzab> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(id = 2)
    public String zza;

    @SafeParcelable.Field(id = 3)
    public String zzb;

    @SafeParcelable.Field(id = 4)
    public zzll zzc;

    @SafeParcelable.Field(id = 5)
    public long zzd;

    @SafeParcelable.Field(id = 6)
    public boolean zze;

    @Nullable
    @SafeParcelable.Field(id = 7)
    public String zzf;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final zzav zzg;

    @SafeParcelable.Field(id = 9)
    public long zzh;

    @Nullable
    @SafeParcelable.Field(id = 10)
    public zzav zzi;

    @SafeParcelable.Field(id = 11)
    public final long zzj;

    @Nullable
    @SafeParcelable.Field(id = 12)
    public final zzav zzk;

    static {
        CREATOR = new zzac();
    }

    zzab(zzab r3) {
        Preconditions.checkNotNull(r3);
        this.zza = r3.zza;
        this.zzb = r3.zzb;
        this.zzc = r3.zzc;
        this.zzd = r3.zzd;
        this.zze = r3.zze;
        this.zzf = r3.zzf;
        this.zzg = r3.zzg;
        this.zzh = r3.zzh;
        this.zzi = r3.zzi;
        this.zzj = r3.zzj;
        this.zzk = r3.zzk;
    }

    @SafeParcelable.Constructor
    zzab(@Nullable @SafeParcelable.Param(id = 2) String r1, @SafeParcelable.Param(id = 3) String r2, @SafeParcelable.Param(id = 4) zzll r3, @SafeParcelable.Param(id = 5) long r4, @SafeParcelable.Param(id = 6) boolean r6, @Nullable @SafeParcelable.Param(id = 7) String r7, @Nullable @SafeParcelable.Param(id = 8) zzav r8, @SafeParcelable.Param(id = 9) long r9, @Nullable @SafeParcelable.Param(id = 10) zzav r11, @SafeParcelable.Param(id = 11) long r12, @Nullable @SafeParcelable.Param(id = 12) zzav r14) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r11;
        this.zzj = r12;
        this.zzk = r14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r0 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeString(r6, 2, this.zza, false);
        SafeParcelWriter.writeString(r6, 3, this.zzb, false);
        SafeParcelWriter.writeParcelable(r6, 4, this.zzc, r7, false);
        SafeParcelWriter.writeLong(r6, 5, this.zzd);
        SafeParcelWriter.writeBoolean(r6, 6, this.zze);
        SafeParcelWriter.writeString(r6, 7, this.zzf, false);
        SafeParcelWriter.writeParcelable(r6, 8, this.zzg, r7, false);
        SafeParcelWriter.writeLong(r6, 9, this.zzh);
        SafeParcelWriter.writeParcelable(r6, 10, this.zzi, r7, false);
        SafeParcelWriter.writeLong(r6, 11, this.zzj);
        SafeParcelWriter.writeParcelable(r6, 12, this.zzk, r7, false);
        SafeParcelWriter.finishObjectHeader(r6, r0);
    }
}
