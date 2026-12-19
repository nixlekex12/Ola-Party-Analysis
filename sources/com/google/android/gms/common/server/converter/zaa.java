package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "ConverterWrapperCreator")
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @SafeParcelable.Field(getter = "getStringToIntConverter", id = 2)
    private final StringToIntConverter zab;

    static {
        CREATOR = new zab();
    }

    @SafeParcelable.Constructor
    zaa(@SafeParcelable.Param(id = 1) int r1, @SafeParcelable.Param(id = 2) StringToIntConverter r2) {
        this.zaa = r1;
        this.zab = r2;
    }

    private zaa(StringToIntConverter r2) {
        this.zaa = 1;
        this.zab = r2;
    }

    public static zaa zaa(FastJsonResponse.FieldConverter r1) {
        if ((r1 instanceof StringToIntConverter) == false) goto L7;
        return new zaa((StringToIntConverter) r1);
    L7:
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeInt(r5, 1, this.zaa);
        SafeParcelWriter.writeParcelable(r5, 2, this.zab, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final FastJsonResponse.FieldConverter zab() {
        StringToIntConverter r0 = this.zab;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }
}
