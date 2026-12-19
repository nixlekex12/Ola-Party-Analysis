package com.huawei.hms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes4.dex */
public final class DataHolderCreator implements Parcelable.Creator<DataHolder> {
    public DataHolderCreator() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public final DataHolder createFromParcel(Parcel r11) {
        int r0 = SafeParcelReader.validateObjectHeader(r11);
        int r2 = 0;
        String[] r5 = null;
        CursorWindow[] r6 = null;
        Bundle r8 = null;
        int r4 = 0;
        int r7 = 0;
    L3:
        if (r2 > r0) goto L22;
        if (r11.dataPosition() >= r0) goto L22;
        r2 = r2 + 1;
        int r1 = SafeParcelReader.readHeader(r11);
        int r3 = SafeParcelReader.getFieldId(r1);
        if (r3 != 1000) goto L9;
        r4 = SafeParcelReader.readInt(r11, r1);
        goto L3
    L9:
        if (r3 != 1) goto L11;
        r5 = SafeParcelReader.createStringArray(r11, r1);
        goto L3
    L11:
        if (r3 != 2) goto L13;
        r6 = (CursorWindow[]) SafeParcelReader.createTypedArray(r11, r1, CursorWindow.CREATOR);
        goto L3
    L13:
        if (r3 != 3) goto L15;
        r7 = SafeParcelReader.readInt(r11, r1);
        goto L3
    L15:
        if (r3 != 4) goto L16;
        r8 = SafeParcelReader.createBundle(r11, r1);
        goto L3
    L16:
        SafeParcelReader.skipUnknownField(r11, r1);
    L22:
        SafeParcelReader.ensureAtEnd(r11, r0);
        return new DataHolder(r4, r5, r6, r7, r8);
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ DataHolder createFromParcel(Parcel r1) {
        return createFromParcel(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public final DataHolder[] newArray(int r1) {
        return new DataHolder[r1];
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ DataHolder[] newArray(int r1) {
        return newArray(r1);
    }
}
