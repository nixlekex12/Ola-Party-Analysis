package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "StreetViewSourceCreator")
@SafeParcelable.Reserved({1})
public final class StreetViewSource extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewSource> CREATOR = null;
    public static final StreetViewSource DEFAULT = null;
    public static final StreetViewSource OUTDOOR = null;
    private static final String TAG = null;

    @SafeParcelable.Field(getter = "getType", id = 2)
    private final int type;

    static {
        TAG = StreetViewSource.class.getSimpleName();
        CREATOR = new zzq();
        DEFAULT = new StreetViewSource(0);
        OUTDOOR = new StreetViewSource(1);
    }

    @SafeParcelable.Constructor
    public StreetViewSource(@SafeParcelable.Param(id = 2) int r1) {
        this.type = r1;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof StreetViewSource) == true) goto L9;
        return false;
    L9:
        if (this.type != ((StreetViewSource) r4).type) goto L11;
        return true;
    L11:
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.type)});
    }

    public final String toString() {
        int r0 = this.type;
        if (r0 == 0) goto L7;
        if (r0 == 1) goto L6;
        String r1 = String.format("UNKNOWN(%s)", new Object[]{Integer.valueOf(r0)});
    L9:
        return String.format("StreetViewSource:%s", new Object[]{r1});
    L6:
        r1 = "OUTDOOR";
        goto L9
    L7:
        r1 = "DEFAULT";
        goto L9
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeInt(r3, 2, this.type);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
