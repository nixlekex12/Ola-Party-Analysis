package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd implements Parcelable.Creator<GroundOverlayOptions> {
    public zzd() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GroundOverlayOptions createFromParcel(Parcel r19) {
        int r1 = SafeParcelReader.validateObjectHeader(r19);
        IBinder r6 = null;
        LatLng r7 = null;
        LatLngBounds r10 = null;
        float r8 = 0.0f;
        float r9 = 0.0f;
        float r11 = 0.0f;
        float r12 = 0.0f;
        boolean r13 = false;
        float r14 = 0.0f;
        float r15 = 0.0f;
        float r16 = 0.0f;
        boolean r17 = false;
    L4:
        if (r19.dataPosition() >= r1) goto L20;
        int r2 = SafeParcelReader.readHeader(r19);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 2: goto L19;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L15;
            case 7: goto L14;
            case 8: goto L13;
            case 9: goto L12;
            case 10: goto L11;
            case 11: goto L10;
            case 12: goto L9;
            case 13: goto L8;
            default: goto L7;
        };
    L8:
        r17 = SafeParcelReader.readBoolean(r19, r2);
        goto L4
    L9:
        r16 = SafeParcelReader.readFloat(r19, r2);
        goto L4
    L10:
        r15 = SafeParcelReader.readFloat(r19, r2);
        goto L4
    L11:
        r14 = SafeParcelReader.readFloat(r19, r2);
        goto L4
    L12:
        r13 = SafeParcelReader.readBoolean(r19, r2);
        goto L4
    L13:
        r12 = SafeParcelReader.readFloat(r19, r2);
        goto L4
    L14:
        r11 = SafeParcelReader.readFloat(r19, r2);
        goto L4
    L15:
        r10 = (LatLngBounds) SafeParcelReader.createParcelable(r19, r2, LatLngBounds.CREATOR);
        goto L4
    L16:
        r9 = SafeParcelReader.readFloat(r19, r2);
        goto L4
    L17:
        r8 = SafeParcelReader.readFloat(r19, r2);
        goto L4
    L18:
        r7 = (LatLng) SafeParcelReader.createParcelable(r19, r2, LatLng.CREATOR);
        goto L4
    L19:
        r6 = SafeParcelReader.readIBinder(r19, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r19, r2);
        goto L4
    L20:
        SafeParcelReader.ensureAtEnd(r19, r1);
        return new GroundOverlayOptions(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GroundOverlayOptions[] newArray(int r1) {
        return new GroundOverlayOptions[r1];
    }
}
