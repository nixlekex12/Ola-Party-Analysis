package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AdErrorParcelCreator")
public final class zze extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zze> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 2)
    public final String zzb;

    @SafeParcelable.Field(id = 3)
    public final String zzc;

    @Nullable
    @SafeParcelable.Field(id = 4)
    public zze zzd;

    @Nullable
    @SafeParcelable.Field(id = 5, type = "android.os.IBinder")
    public IBinder zze;

    static {
        CREATOR = new zzf();
    }

    @SafeParcelable.Constructor
    public zze(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) String r2, @SafeParcelable.Param(id = 3) String r3, @Nullable @SafeParcelable.Param(id = 4) zze r4, @Nullable @SafeParcelable.Param(id = 5) IBinder r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, r0);
        SafeParcelWriter.writeString(r5, 2, this.zzb, false);
        SafeParcelWriter.writeString(r5, 3, this.zzc, false);
        SafeParcelWriter.writeParcelable(r5, 4, this.zzd, r6, false);
        SafeParcelWriter.writeIBinder(r5, 5, this.zze, false);
        SafeParcelWriter.finishObjectHeader(r5, r1);
    }

    public final AdError zza() {
        zze r0 = this.zzd;
        if (r0 != null) goto L5;
        AdError r1 = null;
    L7:
        return new AdError(this.zza, this.zzb, this.zzc, r1);
    L5:
        String r2 = r0.zzc;
        String r3 = r0.zzb;
        r1 = new AdError(r0.zza, r3, r2);
        goto L7
    }

    public final LoadAdError zzb() {
        zze r0 = this.zzd;
        zzdn r1 = null;
        if (r0 != null) goto L5;
        AdError r9 = null;
    L6:
        int r6 = this.zza;
        String r7 = this.zzb;
        String r8 = this.zzc;
        IBinder r2 = this.zze;
        if (r2 == null) goto L14;
        IInterface r3 = r2.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
        if ((r3 instanceof zzdn) == false) goto L12;
        r1 = (zzdn) r3;
        goto L14
    L12:
        r1 = new zzdl(r2);
    L14:
        return new LoadAdError(r6, r7, r8, r9, ResponseInfo.zza(r1));
    L5:
        String r4 = r0.zzc;
        r9 = new AdError(r0.zza, r0.zzb, r4);
        goto L6
    }
}
