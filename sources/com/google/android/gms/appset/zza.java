package com.google.android.gms.appset;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AppSetIdRequestParamsCreator")
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = null;

    @Nullable
    @SafeParcelable.Field(getter = "getVersion", id = 1)
    private final String zza;

    @Nullable
    @SafeParcelable.Field(getter = "getClientAppPackageName", id = 2)
    private final String zzb;

    static {
        CREATOR = new zzb();
    }

    @SafeParcelable.Constructor
    public zza(@Nullable @SafeParcelable.Param(id = 1) String r1, @Nullable @SafeParcelable.Param(id = 2) String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, this.zza, false);
        SafeParcelWriter.writeString(r4, 2, this.zzb, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
