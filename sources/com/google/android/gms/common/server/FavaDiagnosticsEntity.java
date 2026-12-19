package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "FavaDiagnosticsEntityCreator")
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @NonNull
    @SafeParcelable.Field(id = 2)
    public final String zab;

    @SafeParcelable.Field(id = 3)
    public final int zac;

    static {
        CREATOR = new zaa();
    }

    @SafeParcelable.Constructor
    public FavaDiagnosticsEntity(@SafeParcelable.Param(id = 1) int r1, @NonNull @SafeParcelable.Param(id = 2) String r2, @SafeParcelable.Param(id = 3) int r3) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
    }

    @KeepForSdk
    public FavaDiagnosticsEntity(@NonNull String r2, int r3) {
        this.zaa = 1;
        this.zab = r2;
        this.zac = r3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 1, this.zaa);
        SafeParcelWriter.writeString(r4, 2, this.zab, false);
        SafeParcelWriter.writeInt(r4, 3, this.zac);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
