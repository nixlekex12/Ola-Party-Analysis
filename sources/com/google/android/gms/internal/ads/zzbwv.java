package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@SafeParcelable.Class(creator = "AdsServiceInputParcelCreator")
public final class zzbwv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbwv> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final ApplicationInfo zza;

    @SafeParcelable.Field(id = 2)
    public final String zzb;

    @Nullable
    @SafeParcelable.Field(id = 3)
    public final PackageInfo zzc;

    @SafeParcelable.Field(id = 4)
    public final String zzd;

    @SafeParcelable.Field(id = 5)
    public final int zze;

    @SafeParcelable.Field(id = 6)
    public final String zzf;

    @SafeParcelable.Field(id = 7)
    public final List zzg;

    @SafeParcelable.Field(id = 8)
    public final boolean zzh;

    @SafeParcelable.Field(id = 9)
    public final boolean zzi;

    static {
        CREATOR = new zzbww();
    }

    @SafeParcelable.Constructor
    public zzbwv(@SafeParcelable.Param(id = 1) ApplicationInfo r1, @SafeParcelable.Param(id = 2) String r2, @Nullable @SafeParcelable.Param(id = 3) PackageInfo r3, @SafeParcelable.Param(id = 4) String r4, @SafeParcelable.Param(id = 5) int r5, @SafeParcelable.Param(id = 6) String r6, @SafeParcelable.Param(id = 7) List r7, @SafeParcelable.Param(id = 8) boolean r8, @SafeParcelable.Param(id = 9) boolean r9) {
        this.zzb = r2;
        this.zza = r1;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        ApplicationInfo r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 1, r0, r6, false);
        SafeParcelWriter.writeString(r5, 2, this.zzb, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.zzc, r6, false);
        SafeParcelWriter.writeString(r5, 4, this.zzd, false);
        SafeParcelWriter.writeInt(r5, 5, this.zze);
        SafeParcelWriter.writeString(r5, 6, this.zzf, false);
        SafeParcelWriter.writeStringList(r5, 7, this.zzg, false);
        SafeParcelWriter.writeBoolean(r5, 8, this.zzh);
        SafeParcelWriter.writeBoolean(r5, 9, this.zzi);
        SafeParcelWriter.finishObjectHeader(r5, r1);
    }
}
