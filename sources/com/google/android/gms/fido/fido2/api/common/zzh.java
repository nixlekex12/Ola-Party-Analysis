package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AuthenticationExtensionsPrfOutputsCreator")
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR = null;

    @SafeParcelable.Field(getter = "getSupported", id = 1)
    private final boolean zza;

    @Nullable
    @SafeParcelable.Field(getter = "getOutputs", id = 2)
    private final byte[] zzb;

    static {
        CREATOR = new zzi();
    }

    @SafeParcelable.Constructor
    public zzh(@NonNull @SafeParcelable.Param(id = 1) boolean r1, @Nullable @SafeParcelable.Param(id = 2) byte[] r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(@Nullable Object r4) {
        if ((r4 instanceof zzh) == true) goto L5;
        return false;
    L5:
        zzh r5 = (zzh) r4;
        if (this.zza == r5.zza) goto L8;
    L11:
        return false;
    L8:
        if (Arrays.equals(this.zzb, r5.zzb) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Boolean.valueOf(this.zza), this.zzb});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeBoolean(r4, 1, this.zza);
        SafeParcelWriter.writeByteArray(r4, 2, this.zzb, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
