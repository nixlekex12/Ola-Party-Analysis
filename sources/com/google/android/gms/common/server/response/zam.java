package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "FieldMapPairCreator")
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @SafeParcelable.Field(id = 2)
    final String zab;

    @SafeParcelable.Field(id = 3)
    final FastJsonResponse.Field zac;

    static {
        CREATOR = new zak();
    }

    @SafeParcelable.Constructor
    zam(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) String r2, @SafeParcelable.Param(id = 3) FastJsonResponse.Field r3) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
    }

    zam(String r2, FastJsonResponse.Field r3) {
        this.zaa = 1;
        this.zab = r2;
        this.zac = r3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zaa);
        SafeParcelWriter.writeString(r5, 2, this.zab, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.zac, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
