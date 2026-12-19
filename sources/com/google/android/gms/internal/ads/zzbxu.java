package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
@SafeParcelable.Class(creator = "NonagonRequestParcelCreator")
public final class zzbxu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbxu> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final Bundle zza;

    @SafeParcelable.Field(id = 2)
    public final VersionInfoParcel zzb;

    @SafeParcelable.Field(id = 3)
    public final ApplicationInfo zzc;

    @SafeParcelable.Field(id = 4)
    public final String zzd;

    @SafeParcelable.Field(id = 5)
    public final List zze;

    @Nullable
    @SafeParcelable.Field(id = 6)
    public final PackageInfo zzf;

    @SafeParcelable.Field(id = 7)
    public final String zzg;

    @SafeParcelable.Field(id = 9)
    public final String zzh;

    @Nullable
    @SafeParcelable.Field(id = 10)
    public zzfjj zzi;

    @Nullable
    @SafeParcelable.Field(id = 11)
    public String zzj;

    @SafeParcelable.Field(id = 12)
    public final boolean zzk;

    @SafeParcelable.Field(id = 13)
    public final boolean zzl;

    @SafeParcelable.Field(id = 14)
    public final Bundle zzm;

    static {
        CREATOR = new zzbxv();
    }

    @SafeParcelable.Constructor
    public zzbxu(@SafeParcelable.Param(id = 1) Bundle r1, @SafeParcelable.Param(id = 2) VersionInfoParcel r2, @SafeParcelable.Param(id = 3) ApplicationInfo r3, @SafeParcelable.Param(id = 4) String r4, @SafeParcelable.Param(id = 5) List r5, @Nullable @SafeParcelable.Param(id = 6) PackageInfo r6, @SafeParcelable.Param(id = 7) String r7, @SafeParcelable.Param(id = 9) String r8, @SafeParcelable.Param(id = 10) zzfjj r9, @SafeParcelable.Param(id = 11) String r10, @SafeParcelable.Param(id = 12) boolean r11, @SafeParcelable.Param(id = 13) boolean r12, @SafeParcelable.Param(id = 14) Bundle r13) {
        this.zza = r1;
        this.zzb = r2;
        this.zzd = r4;
        this.zzc = r3;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r12;
        this.zzm = r13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        Bundle r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeBundle(r5, 1, r0, false);
        SafeParcelWriter.writeParcelable(r5, 2, this.zzb, r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.zzc, r6, false);
        SafeParcelWriter.writeString(r5, 4, this.zzd, false);
        SafeParcelWriter.writeStringList(r5, 5, this.zze, false);
        SafeParcelWriter.writeParcelable(r5, 6, this.zzf, r6, false);
        SafeParcelWriter.writeString(r5, 7, this.zzg, false);
        SafeParcelWriter.writeString(r5, 9, this.zzh, false);
        SafeParcelWriter.writeParcelable(r5, 10, this.zzi, r6, false);
        SafeParcelWriter.writeString(r5, 11, this.zzj, false);
        SafeParcelWriter.writeBoolean(r5, 12, this.zzk);
        SafeParcelWriter.writeBoolean(r5, 13, this.zzl);
        SafeParcelWriter.writeBundle(r5, 14, this.zzm, false);
        SafeParcelWriter.finishObjectHeader(r5, r1);
    }
}
