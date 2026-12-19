package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaa implements Parcelable.Creator<GoogleMapOptions> {
    public zzaa() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleMapOptions createFromParcel(Parcel r24) {
        int r1 = SafeParcelReader.validateObjectHeader(r24);
        CameraPosition r9 = null;
        Float r19 = null;
        Float r20 = null;
        LatLngBounds r21 = null;
        byte r6 = -1;
        byte r7 = -1;
        int r8 = 0;
        byte r10 = -1;
        byte r11 = -1;
        byte r12 = -1;
        byte r13 = -1;
        byte r14 = -1;
        byte r15 = -1;
        byte r16 = -1;
        byte r17 = -1;
        byte r18 = -1;
        byte r22 = -1;
    L4:
        if (r24.dataPosition() >= r1) goto L25;
        int r2 = SafeParcelReader.readHeader(r24);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L20;
            case 7: goto L19;
            case 8: goto L18;
            case 9: goto L17;
            case 10: goto L16;
            case 11: goto L15;
            case 12: goto L14;
            case 13: goto L7;
            case 14: goto L13;
            case 15: goto L12;
            case 16: goto L11;
            case 17: goto L10;
            case 18: goto L9;
            case 19: goto L8;
            default: goto L7;
        };
    L8:
        r22 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L9:
        r21 = (LatLngBounds) SafeParcelReader.createParcelable(r24, r2, LatLngBounds.CREATOR);
        goto L4
    L10:
        r20 = SafeParcelReader.readFloatObject(r24, r2);
        goto L4
    L11:
        r19 = SafeParcelReader.readFloatObject(r24, r2);
        goto L4
    L12:
        r18 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L13:
        r17 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L14:
        r16 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L15:
        r15 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L16:
        r14 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L17:
        r13 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L18:
        r12 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L19:
        r11 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L20:
        r10 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L21:
        r9 = (CameraPosition) SafeParcelReader.createParcelable(r24, r2, CameraPosition.CREATOR);
        goto L4
    L22:
        r8 = SafeParcelReader.readInt(r24, r2);
        goto L4
    L23:
        r7 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L24:
        r6 = SafeParcelReader.readByte(r24, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r24, r2);
        goto L4
    L25:
        SafeParcelReader.ensureAtEnd(r24, r1);
        return new GoogleMapOptions(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleMapOptions[] newArray(int r1) {
        return new GoogleMapOptions[r1];
    }
}
