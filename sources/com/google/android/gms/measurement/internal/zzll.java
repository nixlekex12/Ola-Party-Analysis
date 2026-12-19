package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "UserAttributeParcelCreator")
public final class zzll extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzll> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final int zza;

    @SafeParcelable.Field(id = 2)
    public final String zzb;

    @SafeParcelable.Field(id = 3)
    public final long zzc;

    @Nullable
    @SafeParcelable.Field(id = 4)
    public final Long zzd;

    @Nullable
    @SafeParcelable.Field(id = 6)
    public final String zze;

    @SafeParcelable.Field(id = 7)
    public final String zzf;

    @Nullable
    @SafeParcelable.Field(id = 8)
    public final Double zzg;

    static {
        CREATOR = new zzlm();
    }

    @SafeParcelable.Constructor
    zzll(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) String r2, @SafeParcelable.Param(id = 3) long r3, @Nullable @SafeParcelable.Param(id = 4) Long r5, @SafeParcelable.Param(id = 5) Float r6, @Nullable @SafeParcelable.Param(id = 6) String r7, @SafeParcelable.Param(id = 7) String r8, @Nullable @SafeParcelable.Param(id = 8) Double r9) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r5;
        if (r1 != 1) goto L8;
        if (r6 == null) goto L6;
        Double r4 = Double.valueOf(r6.doubleValue());
    L7:
        this.zzg = r4;
    L9:
        this.zze = r7;
        this.zzf = r8;
        return;
    L6:
        r4 = null;
        goto L7
    L8:
        this.zzg = r9;
        goto L9
    }

    zzll(zzln r7) {
        this(r7.zzc, r7.zzd, r7.zze, r7.zzb);
    }

    zzll(String r2, long r3, @Nullable Object r5, String r6) {
        Preconditions.checkNotEmpty(r2);
        this.zza = 2;
        this.zzb = r2;
        this.zzc = r3;
        this.zzf = r6;
        if (r5 != null) goto L7;
        this.zzd = null;
        this.zzg = null;
        this.zze = null;
        return;
    L7:
        if ((r5 instanceof Long) == false) goto L11;
        this.zzd = (Long) r5;
        this.zzg = null;
        this.zze = null;
        return;
    L11:
        if ((r5 instanceof String) == false) goto L15;
        this.zzd = null;
        this.zzg = null;
        this.zze = (String) r5;
        return;
    L15:
        if ((r5 instanceof Double) == false) goto L19;
        this.zzd = null;
        this.zzg = (Double) r5;
        this.zze = null;
        return;
    L19:
        throw new IllegalArgumentException("User attribute given of un-supported type");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r1, int r2) {
        zzlm.zza(this, r1, r2);
    }

    @Nullable
    public final Object zza() {
        Long r0 = this.zzd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Double r1 = this.zzg;
        if (r1 == null) goto L8;
        return r1;
    L8:
        String r2 = this.zze;
        if (r2 == null) goto L11;
        return r2;
    L11:
        return null;
    }
}
