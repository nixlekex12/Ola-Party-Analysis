package com.google.android.gms.location;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "RemoveGeofencingRequestCreator")
@SafeParcelable.Reserved({1000})
public final class zzbx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbx> CREATOR = null;

    @SafeParcelable.Field(getter = "getGeofenceIds", id = 1)
    private final List zza;

    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntent", id = 2)
    private final PendingIntent zzb;

    @SafeParcelable.Field(defaultValue = "", getter = "getTag", id = 3)
    private final String zzc;

    static {
        CREATOR = new zzby();
    }

    @SafeParcelable.Constructor
    zzbx(@Nullable @SafeParcelable.Param(id = 1) List r1, @Nullable @SafeParcelable.Param(id = 2) PendingIntent r2, @SafeParcelable.Param(id = 3) String r3) {
        if (r1 != null) goto L5;
        com.google.android.gms.internal.location.zzbx r4 = com.google.android.gms.internal.location.zzbx.zzk();
    L6:
        this.zza = r4;
        this.zzb = r2;
        this.zzc = r3;
        return;
    L5:
        r4 = com.google.android.gms.internal.location.zzbx.zzj(r1);
        goto L6
    }

    public static zzbx zza(List r3) {
        Preconditions.checkNotNull(r3, "geofence can't be null.");
        Preconditions.checkArgument(!r3.isEmpty(), "Geofences must contains at least one id.");
        return new zzbx(r3, null, "");
    }

    public static zzbx zzb(PendingIntent r3) {
        Preconditions.checkNotNull(r3, "PendingIntent can not be null.");
        return new zzbx(null, r3, "");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeStringList(r5, 1, this.zza, false);
        SafeParcelWriter.writeParcelable(r5, 2, this.zzb, r6, false);
        SafeParcelWriter.writeString(r5, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
