package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk implements Parcelable.Creator<PolygonOptions> {
    public zzk() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PolygonOptions createFromParcel(Parcel r15) {
        int r0 = SafeParcelReader.validateObjectHeader(r15);
        ArrayList r3 = new ArrayList();
        ArrayList r2 = null;
        ArrayList r12 = null;
        float r4 = 0.0f;
        int r5 = 0;
        int r6 = 0;
        float r7 = 0.0f;
        boolean r8 = false;
        boolean r9 = false;
        boolean r10 = false;
        int r11 = 0;
    L4:
        if (r15.dataPosition() >= r0) goto L19;
        int r1 = SafeParcelReader.readHeader(r15);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 2: goto L18;
            case 3: goto L17;
            case 4: goto L16;
            case 5: goto L15;
            case 6: goto L14;
            case 7: goto L13;
            case 8: goto L12;
            case 9: goto L11;
            case 10: goto L10;
            case 11: goto L9;
            case 12: goto L8;
            default: goto L7;
        };
    L8:
        r12 = SafeParcelReader.createTypedList(r15, r1, PatternItem.CREATOR);
        goto L4
    L9:
        r11 = SafeParcelReader.readInt(r15, r1);
        goto L4
    L10:
        r10 = SafeParcelReader.readBoolean(r15, r1);
        goto L4
    L11:
        r9 = SafeParcelReader.readBoolean(r15, r1);
        goto L4
    L12:
        r8 = SafeParcelReader.readBoolean(r15, r1);
        goto L4
    L13:
        r7 = SafeParcelReader.readFloat(r15, r1);
        goto L4
    L14:
        r6 = SafeParcelReader.readInt(r15, r1);
        goto L4
    L15:
        r5 = SafeParcelReader.readInt(r15, r1);
        goto L4
    L16:
        r4 = SafeParcelReader.readFloat(r15, r1);
        goto L4
    L17:
        SafeParcelReader.readList(r15, r1, r3, zzk.class.getClassLoader());
        goto L4
    L18:
        r2 = SafeParcelReader.createTypedList(r15, r1, LatLng.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r15, r1);
        goto L4
    L19:
        SafeParcelReader.ensureAtEnd(r15, r0);
        return new PolygonOptions(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PolygonOptions[] newArray(int r1) {
        return new PolygonOptions[r1];
    }
}
