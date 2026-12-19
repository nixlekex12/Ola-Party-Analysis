package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzl implements Parcelable.Creator<PolylineOptions> {
    public zzl() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PolylineOptions createFromParcel(Parcel r18) {
        int r1 = SafeParcelReader.validateObjectHeader(r18);
        ArrayList r6 = null;
        Cap r13 = null;
        Cap r14 = null;
        ArrayList r16 = null;
        float r7 = 0.0f;
        int r8 = 0;
        float r9 = 0.0f;
        boolean r10 = false;
        boolean r11 = false;
        boolean r12 = false;
        int r15 = 0;
    L4:
        if (r18.dataPosition() >= r1) goto L19;
        int r2 = SafeParcelReader.readHeader(r18);
        switch(SafeParcelReader.getFieldId(r2)) {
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
        r16 = SafeParcelReader.createTypedList(r18, r2, PatternItem.CREATOR);
        goto L4
    L9:
        r15 = SafeParcelReader.readInt(r18, r2);
        goto L4
    L10:
        r14 = (Cap) SafeParcelReader.createParcelable(r18, r2, Cap.CREATOR);
        goto L4
    L11:
        r13 = (Cap) SafeParcelReader.createParcelable(r18, r2, Cap.CREATOR);
        goto L4
    L12:
        r12 = SafeParcelReader.readBoolean(r18, r2);
        goto L4
    L13:
        r11 = SafeParcelReader.readBoolean(r18, r2);
        goto L4
    L14:
        r10 = SafeParcelReader.readBoolean(r18, r2);
        goto L4
    L15:
        r9 = SafeParcelReader.readFloat(r18, r2);
        goto L4
    L16:
        r8 = SafeParcelReader.readInt(r18, r2);
        goto L4
    L17:
        r7 = SafeParcelReader.readFloat(r18, r2);
        goto L4
    L18:
        r6 = SafeParcelReader.createTypedList(r18, r2, LatLng.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r18, r2);
        goto L4
    L19:
        SafeParcelReader.ensureAtEnd(r18, r1);
        return new PolylineOptions(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ PolylineOptions[] newArray(int r1) {
        return new PolylineOptions[r1];
    }
}
