package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "DeviceOrientationRequestUpdateDataCreator")
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = null;

    @SafeParcelable.Field(defaultValueUnchecked = "DeviceOrientationRequestUpdateData.OPERATION_ADD", id = 1)
    final int zza;

    @SafeParcelable.Field(defaultValueUnchecked = "null", id = 2)
    final zzh zzb;

    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getDeviceOrientationListenerBinder", id = 3, type = "android.os.IBinder")
    final com.google.android.gms.location.zzbf zzc;

    @SafeParcelable.Field(defaultValueUnchecked = "null", getter = "getFusedLocationProviderCallbackBinder", id = 4, type = "android.os.IBinder")
    final zzai zzd;

    static {
        CREATOR = new zzk();
    }

    @SafeParcelable.Constructor
    zzj(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) zzh r2, @SafeParcelable.Param(id = 3) IBinder r3, @SafeParcelable.Param(id = 4) IBinder r4) {
        this.zza = r1;
        this.zzb = r2;
        zzai r5 = null;
        if (r3 != null) goto L5;
        com.google.android.gms.location.zzbf r6 = null;
    L6:
        this.zzc = r6;
        if (r4 == null) goto L13;
        IInterface r7 = r4.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
        if ((r7 instanceof zzai) == false) goto L12;
        r5 = (zzai) r7;
        goto L13
    L12:
        r5 = new zzag(r4);
    L13:
        this.zzd = r5;
        return;
    L5:
        r6 = com.google.android.gms.location.zzbe.zzb(r3);
        goto L6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zza);
        SafeParcelWriter.writeParcelable(r5, 2, this.zzb, r6, false);
        com.google.android.gms.location.zzbf r7 = this.zzc;
        IBinder r1 = null;
        if (r7 != null) goto L5;
        IBinder r8 = null;
    L6:
        SafeParcelWriter.writeIBinder(r5, 3, r8, false);
        zzai r9 = this.zzd;
        if (r9 == null) goto L10;
        r1 = r9.asBinder();
    L10:
        SafeParcelWriter.writeIBinder(r5, 4, r1, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
        return;
    L5:
        r8 = r7.asBinder();
        goto L6
    }
}
