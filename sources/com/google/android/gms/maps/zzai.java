package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: loaded from: classes3.dex */
public final class zzai implements Parcelable.Creator<StreetViewPanoramaOptions> {
    public zzai() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaOptions createFromParcel(Parcel r15) {
        int r0 = SafeParcelReader.validateObjectHeader(r15);
        StreetViewPanoramaCamera r4 = null;
        String r5 = null;
        LatLng r6 = null;
        Integer r7 = null;
        StreetViewSource r13 = null;
        byte r8 = 0;
        byte r9 = 0;
        byte r10 = 0;
        byte r11 = 0;
        byte r12 = 0;
    L4:
        if (r15.dataPosition() >= r0) goto L18;
        int r1 = SafeParcelReader.readHeader(r15);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L13;
            case 7: goto L12;
            case 8: goto L11;
            case 9: goto L10;
            case 10: goto L9;
            case 11: goto L8;
            default: goto L7;
        };
    L8:
        r13 = (StreetViewSource) SafeParcelReader.createParcelable(r15, r1, StreetViewSource.CREATOR);
        goto L4
    L9:
        r12 = SafeParcelReader.readByte(r15, r1);
        goto L4
    L10:
        r11 = SafeParcelReader.readByte(r15, r1);
        goto L4
    L11:
        r10 = SafeParcelReader.readByte(r15, r1);
        goto L4
    L12:
        r9 = SafeParcelReader.readByte(r15, r1);
        goto L4
    L13:
        r8 = SafeParcelReader.readByte(r15, r1);
        goto L4
    L14:
        r7 = SafeParcelReader.readIntegerObject(r15, r1);
        goto L4
    L15:
        r6 = (LatLng) SafeParcelReader.createParcelable(r15, r1, LatLng.CREATOR);
        goto L4
    L16:
        r5 = SafeParcelReader.createString(r15, r1);
        goto L4
    L17:
        r4 = (StreetViewPanoramaCamera) SafeParcelReader.createParcelable(r15, r1, StreetViewPanoramaCamera.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r15, r1);
        goto L4
    L18:
        SafeParcelReader.ensureAtEnd(r15, r0);
        return new StreetViewPanoramaOptions(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaOptions[] newArray(int r1) {
        return new StreetViewPanoramaOptions[r1];
    }
}
