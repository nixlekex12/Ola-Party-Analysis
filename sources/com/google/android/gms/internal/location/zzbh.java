package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LocationRequestUpdateDataCreator")
@SafeParcelable.Reserved({1000})
public final class zzbh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbh> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "LocationRequestUpdateData.OPERATION_UNKNOWN", getter = "getOperation", id = 1)
    private final int zza;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getLocationRequest", id = 2)
    private final zzbf zzb;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getLocationListenerAsBinder", id = 3, type = "android.os.IBinder")
    private final com.google.android.gms.location.zzbl zzc;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getLocationCallbackAsBinder", id = 5, type = "android.os.IBinder")
    private final com.google.android.gms.location.zzbi zzd;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getPendingIntent", id = 4)
    private final PendingIntent zze;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getFusedLocationProviderCallbackAsBinder", id = 6, type = "android.os.IBinder")
    private final zzai zzf;

    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getListenerId", id = 8)
    private final String zzg;

    static {
        CREATOR = new zzbi();
    }

    @SafeParcelable.Constructor
    zzbh(@SafeParcelable.Param(id = 1) int r1, @Nullable @SafeParcelable.Param(id = 2) zzbf r2, @Nullable @SafeParcelable.Param(id = 3) IBinder r3, @Nullable @SafeParcelable.Param(id = 5) IBinder r4, @Nullable @SafeParcelable.Param(id = 4) PendingIntent r5, @Nullable @SafeParcelable.Param(id = 6) IBinder r6, @Nullable @SafeParcelable.Param(id = 8) String r7) {
        this.zza = r1;
        this.zzb = r2;
        zzai r8 = null;
        if (r3 == null) goto L5;
        com.google.android.gms.location.zzbl r9 = com.google.android.gms.location.zzbk.zzb(r3);
    L6:
        this.zzc = r9;
        this.zze = r5;
        if (r4 == null) goto L9;
        com.google.android.gms.location.zzbi r10 = com.google.android.gms.location.zzbh.zzb(r4);
    L10:
        this.zzd = r10;
        if (r6 == null) goto L16;
        IInterface r11 = r6.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
        if ((r11 instanceof zzai) == false) goto L15;
        r8 = (zzai) r11;
        goto L16
    L15:
        r8 = new zzag(r6);
    L16:
        this.zzf = r8;
        this.zzg = r7;
        return;
    L9:
        r10 = null;
        goto L10
    L5:
        r9 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.os.IBinder, com.google.android.gms.location.zzbi] */
    public static zzbh zza(com.google.android.gms.location.zzbi r9, @Nullable zzai r10) {
        if (r10 != null) goto L6;
        r10 = null;
    L6:
        return new zzbh(2, null, null, r9, null, r10, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.os.IBinder, com.google.android.gms.location.zzbl] */
    public static zzbh zzb(com.google.android.gms.location.zzbl r9, @Nullable zzai r10) {
        if (r10 != null) goto L6;
        r10 = null;
    L6:
        return new zzbh(2, null, r9, null, null, r10, null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r0 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeInt(r6, 1, this.zza);
        SafeParcelWriter.writeParcelable(r6, 2, this.zzb, r7, false);
        com.google.android.gms.location.zzbl r1 = this.zzc;
        IBinder r2 = null;
        if (r1 != null) goto L5;
        IBinder r3 = null;
    L6:
        SafeParcelWriter.writeIBinder(r6, 3, r3, false);
        SafeParcelWriter.writeParcelable(r6, 4, this.zze, r7, false);
        com.google.android.gms.location.zzbi r8 = this.zzd;
        if (r8 != null) goto L9;
        IBinder r9 = null;
    L10:
        SafeParcelWriter.writeIBinder(r6, 5, r9, false);
        zzai r10 = this.zzf;
        if (r10 == null) goto L14;
        r2 = r10.asBinder();
    L14:
        SafeParcelWriter.writeIBinder(r6, 6, r2, false);
        SafeParcelWriter.writeString(r6, 8, this.zzg, false);
        SafeParcelWriter.finishObjectHeader(r6, r0);
        return;
    L9:
        r9 = r8.asBinder();
        goto L10
    L5:
        r3 = r1.asBinder();
        goto L6
    }
}
