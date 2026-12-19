package com.google.android.gms.ads.internal.util;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.ads.zzfiq;
import com.google.android.gms.internal.ads.zzfyv;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "ExceptionParcelCreator")
public final class zzbb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbb> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    public final String zza;

    @SafeParcelable.Field(id = 2)
    public final int zzb;

    static {
        CREATOR = new zzbc();
    }

    @SafeParcelable.Constructor
    zzbb(@Nullable @SafeParcelable.Param(id = 1) String r1, @SafeParcelable.Param(id = 2) int r2) {
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzbb zzb(Throwable r2) {
        com.google.android.gms.ads.internal.client.zze r0 = zzfiq.zza(r2);
        if (zzfyv.zzd(r2.getMessage()) == false) goto L5;
        String r3 = r0.zzb;
    L7:
        return new zzbb(r3, r0.zza);
    L5:
        r3 = r2.getMessage();
        goto L7
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        String r6 = this.zza;
        int r0 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 1, r6, false);
        SafeParcelWriter.writeInt(r4, 2, this.zzb);
        SafeParcelWriter.finishObjectHeader(r4, r0);
    }

    public final zzba zza() {
        return new zzba(this.zza, this.zzb);
    }
}
