package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "RequestConfigurationParcelCreator")
public final class zzff extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzff> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 2)
    public final int zzb;

    static {
        CREATOR = new zzfg();
    }

    @SafeParcelable.Constructor
    public zzff(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public zzff(RequestConfiguration r2) {
        this.zza = r2.getTagForChildDirectedTreatment();
        this.zzb = r2.getTagForUnderAgeOfConsent();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        int r5 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 1, r5);
        SafeParcelWriter.writeInt(r3, 2, this.zzb);
        SafeParcelWriter.finishObjectHeader(r3, r0);
    }
}
