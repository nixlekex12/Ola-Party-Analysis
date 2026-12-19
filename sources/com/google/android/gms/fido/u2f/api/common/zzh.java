package com.google.android.gms.fido.u2f.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzh implements Parcelable.Creator {
    public zzh() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r0 = SafeParcelReader.validateObjectHeader(r11);
        Integer r3 = null;
        Double r4 = null;
        Uri r5 = null;
        ArrayList r6 = null;
        ArrayList r7 = null;
        ChannelIdValue r8 = null;
        String r9 = null;
    L4:
        if (r11.dataPosition() >= r0) goto L15;
        int r1 = SafeParcelReader.readHeader(r11);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        r9 = SafeParcelReader.createString(r11, r1);
        goto L4
    L9:
        r8 = (ChannelIdValue) SafeParcelReader.createParcelable(r11, r1, ChannelIdValue.CREATOR);
        goto L4
    L10:
        r7 = SafeParcelReader.createTypedList(r11, r1, RegisteredKey.CREATOR);
        goto L4
    L11:
        r6 = SafeParcelReader.createTypedList(r11, r1, RegisterRequest.CREATOR);
        goto L4
    L12:
        r5 = (Uri) SafeParcelReader.createParcelable(r11, r1, Uri.CREATOR);
        goto L4
    L13:
        r4 = SafeParcelReader.readDoubleObject(r11, r1);
        goto L4
    L14:
        r3 = SafeParcelReader.readIntegerObject(r11, r1);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r11, r1);
        goto L4
    L15:
        SafeParcelReader.ensureAtEnd(r11, r0);
        return new RegisterRequestParams(r3, r4, r5, r6, r7, r8, r9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new RegisterRequestParams[r1];
    }
}
