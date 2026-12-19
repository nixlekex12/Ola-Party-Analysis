package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes3.dex */
public final class zzh implements Parcelable.Creator<MarkerOptions> {
    public zzh() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MarkerOptions createFromParcel(Parcel r23) {
        int r1 = SafeParcelReader.validateObjectHeader(r23);
        LatLng r8 = null;
        String r9 = null;
        String r10 = null;
        IBinder r11 = null;
        float r12 = 0.0f;
        float r13 = 0.0f;
        boolean r14 = false;
        boolean r15 = false;
        boolean r16 = false;
        float r17 = 0.0f;
        float r18 = 0.5f;
        float r19 = 0.0f;
        float r20 = 1.0f;
        float r21 = 0.0f;
    L4:
        if (r23.dataPosition() >= r1) goto L22;
        int r2 = SafeParcelReader.readHeader(r23);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 2: goto L21;
            case 3: goto L20;
            case 4: goto L19;
            case 5: goto L18;
            case 6: goto L17;
            case 7: goto L16;
            case 8: goto L15;
            case 9: goto L14;
            case 10: goto L13;
            case 11: goto L12;
            case 12: goto L11;
            case 13: goto L10;
            case 14: goto L9;
            case 15: goto L8;
            default: goto L7;
        };
    L8:
        r21 = SafeParcelReader.readFloat(r23, r2);
        goto L4
    L9:
        r20 = SafeParcelReader.readFloat(r23, r2);
        goto L4
    L10:
        r19 = SafeParcelReader.readFloat(r23, r2);
        goto L4
    L11:
        r18 = SafeParcelReader.readFloat(r23, r2);
        goto L4
    L12:
        r17 = SafeParcelReader.readFloat(r23, r2);
        goto L4
    L13:
        r16 = SafeParcelReader.readBoolean(r23, r2);
        goto L4
    L14:
        r15 = SafeParcelReader.readBoolean(r23, r2);
        goto L4
    L15:
        r14 = SafeParcelReader.readBoolean(r23, r2);
        goto L4
    L16:
        r13 = SafeParcelReader.readFloat(r23, r2);
        goto L4
    L17:
        r12 = SafeParcelReader.readFloat(r23, r2);
        goto L4
    L18:
        r11 = SafeParcelReader.readIBinder(r23, r2);
        goto L4
    L19:
        r10 = SafeParcelReader.createString(r23, r2);
        goto L4
    L20:
        r9 = SafeParcelReader.createString(r23, r2);
        goto L4
    L21:
        r8 = (LatLng) SafeParcelReader.createParcelable(r23, r2, LatLng.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r23, r2);
        goto L4
    L22:
        SafeParcelReader.ensureAtEnd(r23, r1);
        return new MarkerOptions(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ MarkerOptions[] newArray(int r1) {
        return new MarkerOptions[r1];
    }
}
