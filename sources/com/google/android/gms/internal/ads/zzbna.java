package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "HttpRequestParcelCreator")
public final class zzbna extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbna> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final String zza;

    @SafeParcelable.Field(id = 2)
    public final String[] zzb;

    @SafeParcelable.Field(id = 3)
    public final String[] zzc;

    static {
        CREATOR = new zzbnb();
    }

    @SafeParcelable.Constructor
    zzbna(@SafeParcelable.Param(id = 1) String r1, @SafeParcelable.Param(id = 2) String[] r2, @SafeParcelable.Param(id = 3) String[] r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        String r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, r6, false);
        SafeParcelWriter.writeStringArray(r4, 2, this.zzb, false);
        SafeParcelWriter.writeStringArray(r4, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }
}
