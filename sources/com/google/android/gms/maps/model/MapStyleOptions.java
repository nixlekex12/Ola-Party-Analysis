package com.google.android.gms.maps.model;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.IOUtils;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "MapStyleOptionsCreator")
@SafeParcelable.Reserved({1})
public final class MapStyleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MapStyleOptions> CREATOR = null;
    private static final String TAG = null;

    @SafeParcelable.Field(getter = "getJson", id = 2)
    private String zzdl;

    static {
        TAG = MapStyleOptions.class.getSimpleName();
        CREATOR = new zzg();
    }

    @SafeParcelable.Constructor
    public MapStyleOptions(@SafeParcelable.Param(id = 2) String r1) {
        this.zzdl = r1;
    }

    public static MapStyleOptions loadRawResourceStyle(Context r3, int r4) throws Resources.NotFoundException {
        return new MapStyleOptions(new String(IOUtils.readInputStreamFully(r3.getResources().openRawResource(r4)), "UTF-8"));
    L5:
        e = move-exception;
        String r5 = String.valueOf(e);
        StringBuilder r2 = new StringBuilder(r5.length() + 37);
        r2.append("Failed to read resource ");
        r2.append(r4);
        r2.append(": ");
        r2.append(r5);
        throw new Resources.NotFoundException(r2.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, this.zzdl, false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
