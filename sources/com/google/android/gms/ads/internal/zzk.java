package com.google.android.gms.ads.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "InterstitialAdParameterParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final boolean zza;

    @SafeParcelable.Field(id = 3)
    public final boolean zzb;

    @SafeParcelable.Field(id = 4)
    public final String zzc;

    @SafeParcelable.Field(id = 5)
    public final boolean zzd;

    @SafeParcelable.Field(id = 6)
    public final float zze;

    @SafeParcelable.Field(id = 7)
    public final int zzf;

    @SafeParcelable.Field(id = 8)
    public final boolean zzg;

    @SafeParcelable.Field(id = 9)
    public final boolean zzh;

    @SafeParcelable.Field(id = 10)
    public final boolean zzi;

    static {
        CREATOR = new zzl();
    }

    @SafeParcelable.Constructor
    zzk(@SafeParcelable.Param(id = 2) boolean r1, @SafeParcelable.Param(id = 3) boolean r2, @SafeParcelable.Param(id = 4) String r3, @SafeParcelable.Param(id = 5) boolean r4, @SafeParcelable.Param(id = 6) float r5, @SafeParcelable.Param(id = 7) int r6, @SafeParcelable.Param(id = 8) boolean r7, @SafeParcelable.Param(id = 9) boolean r8, @SafeParcelable.Param(id = 10) boolean r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    public zzk(boolean r11, boolean r12, boolean r13, float r14, int r15, boolean r16, boolean r17, boolean r18) {
        this(r11, r12, null, r13, r14, -1, r16, r17, r18);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        boolean r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBoolean(r4, 2, r6);
        SafeParcelWriter.writeBoolean(r4, 3, this.zzb);
        SafeParcelWriter.writeString(r4, 4, this.zzc, false);
        SafeParcelWriter.writeBoolean(r4, 5, this.zzd);
        SafeParcelWriter.writeFloat(r4, 6, this.zze);
        SafeParcelWriter.writeInt(r4, 7, this.zzf);
        SafeParcelWriter.writeBoolean(r4, 8, this.zzg);
        SafeParcelWriter.writeBoolean(r4, 9, this.zzh);
        SafeParcelWriter.writeBoolean(r4, 10, this.zzi);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }
}
