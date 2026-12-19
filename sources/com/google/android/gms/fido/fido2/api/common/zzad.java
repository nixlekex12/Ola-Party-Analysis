package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "GoogleSilentVerificationExtensionCreator")
public final class zzad extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzad> CREATOR = null;

    @NonNull
    @SafeParcelable.Field(getter = "getSilentVerification", id = 1)
    private final boolean zza;

    static {
        CREATOR = new zzae();
    }

    @SafeParcelable.Constructor
    public zzad(@NonNull @SafeParcelable.Param(id = 1) boolean r1) {
        this.zza = ((Boolean) Preconditions.checkNotNull(Boolean.valueOf(r1))).booleanValue();
    }

    public final boolean equals(@Nullable Object r3) {
        if ((r3 instanceof zzad) == true) goto L6;
        return false;
    L6:
        if (this.zza != ((zzad) r3).zza) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Boolean.valueOf(this.zza)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeBoolean(r3, 1, this.zza);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
