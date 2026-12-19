package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzx implements Parcelable.Creator {
    public zzx() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r11) {
        int r0 = SafeParcelReader.validateObjectHeader(r11);
        HashSet r2 = new HashSet();
        String r4 = null;
        byte[] r6 = null;
        PendingIntent r7 = null;
        DeviceMetaData r8 = null;
        int r3 = 0;
        int r5 = 0;
    L4:
        if (r11.dataPosition() >= r0) goto L16;
        int r1 = SafeParcelReader.readHeader(r11);
        switch(SafeParcelReader.getFieldId(r1)) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L7;
        };
    L8:
        r8 = (DeviceMetaData) SafeParcelReader.createParcelable(r11, r1, DeviceMetaData.CREATOR);
        int r9 = 6;
    L14:
        r2.add(Integer.valueOf(r9));
        goto L4
    L9:
        r7 = (PendingIntent) SafeParcelReader.createParcelable(r11, r1, PendingIntent.CREATOR);
        r9 = 5;
        goto L14
    L10:
        r6 = SafeParcelReader.createByteArray(r11, r1);
        r9 = 4;
        goto L14
    L11:
        r5 = SafeParcelReader.readInt(r11, r1);
        r9 = 3;
        goto L14
    L12:
        r4 = SafeParcelReader.createString(r11, r1);
        r9 = 2;
        goto L14
    L13:
        r3 = SafeParcelReader.readInt(r11, r1);
        r9 = 1;
        goto L14
    L7:
        SafeParcelReader.skipUnknownField(r11, r1);
        goto L4
    L16:
        if (r11.dataPosition() != r0) goto L20;
        return new zzw(r2, r3, r4, r5, r6, r7, r8);
    L20:
        throw new SafeParcelReader.ParseException("Overread allowed size end=" + r0, r11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzw[r1];
    }
}
