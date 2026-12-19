package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "TileCreator")
@SafeParcelable.Reserved({1})
public final class Tile extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Tile> CREATOR = null;

    @SafeParcelable.Field(id = 4)
    public final byte[] data;

    @SafeParcelable.Field(id = 3)
    public final int height;

    @SafeParcelable.Field(id = 2)
    public final int width;

    static {
        CREATOR = new zzr();
    }

    @SafeParcelable.Constructor
    public Tile(@SafeParcelable.Param(id = 2) int r1, @SafeParcelable.Param(id = 3) int r2, @SafeParcelable.Param(id = 4) byte[] r3) {
        this.width = r1;
        this.height = r2;
        this.data = r3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeInt(r4, 2, this.width);
        SafeParcelWriter.writeInt(r4, 3, this.height);
        SafeParcelWriter.writeByteArray(r4, 4, this.data, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
