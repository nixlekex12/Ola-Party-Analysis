package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzq implements Parcelable.Creator {
    public zzq() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r42) {
        int r1 = SafeParcelReader.validateObjectHeader(r42);
        String r38 = "";
        String r39 = r38;
        long r15 = 0;
        long r17 = 0;
        long r25 = 0;
        long r27 = 0;
        long r34 = 0;
        String r11 = null;
        String r12 = null;
        String r13 = null;
        String r14 = null;
        String r19 = null;
        String r24 = null;
        String r32 = null;
        Boolean r33 = null;
        ArrayList<String> r36 = null;
        String r37 = null;
        String r40 = null;
        long r22 = -2147483648L;
        boolean r20 = true;
        boolean r21 = false;
        int r29 = 0;
        boolean r30 = true;
        boolean r31 = false;
    L4:
        if (r42.dataPosition() >= r1) goto L32;
        int r2 = SafeParcelReader.readHeader(r42);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 2: goto L31;
            case 3: goto L30;
            case 4: goto L29;
            case 5: goto L28;
            case 6: goto L27;
            case 7: goto L26;
            case 8: goto L25;
            case 9: goto L24;
            case 10: goto L23;
            case 11: goto L22;
            case 12: goto L21;
            case 13: goto L20;
            case 14: goto L19;
            case 15: goto L18;
            case 16: goto L17;
            case 17: goto L7;
            case 18: goto L16;
            case 19: goto L15;
            case 20: goto L7;
            case 21: goto L14;
            case 22: goto L13;
            case 23: goto L12;
            case 24: goto L11;
            case 25: goto L10;
            case 26: goto L9;
            case 27: goto L8;
            default: goto L7;
        };
    L8:
        r40 = SafeParcelReader.createString(r42, r2);
        goto L4
    L9:
        r39 = SafeParcelReader.createString(r42, r2);
        goto L4
    L10:
        r38 = SafeParcelReader.createString(r42, r2);
        goto L4
    L11:
        r37 = SafeParcelReader.createString(r42, r2);
        goto L4
    L12:
        r36 = SafeParcelReader.createStringList(r42, r2);
        goto L4
    L13:
        r34 = SafeParcelReader.readLong(r42, r2);
        goto L4
    L14:
        r33 = SafeParcelReader.readBooleanObject(r42, r2);
        goto L4
    L15:
        r32 = SafeParcelReader.createString(r42, r2);
        goto L4
    L16:
        r31 = SafeParcelReader.readBoolean(r42, r2);
        goto L4
    L17:
        r30 = SafeParcelReader.readBoolean(r42, r2);
        goto L4
    L18:
        r29 = SafeParcelReader.readInt(r42, r2);
        goto L4
    L19:
        r27 = SafeParcelReader.readLong(r42, r2);
        goto L4
    L20:
        r25 = SafeParcelReader.readLong(r42, r2);
        goto L4
    L21:
        r24 = SafeParcelReader.createString(r42, r2);
        goto L4
    L22:
        r22 = SafeParcelReader.readLong(r42, r2);
        goto L4
    L23:
        r21 = SafeParcelReader.readBoolean(r42, r2);
        goto L4
    L24:
        r20 = SafeParcelReader.readBoolean(r42, r2);
        goto L4
    L25:
        r19 = SafeParcelReader.createString(r42, r2);
        goto L4
    L26:
        r17 = SafeParcelReader.readLong(r42, r2);
        goto L4
    L27:
        r15 = SafeParcelReader.readLong(r42, r2);
        goto L4
    L28:
        r14 = SafeParcelReader.createString(r42, r2);
        goto L4
    L29:
        r13 = SafeParcelReader.createString(r42, r2);
        goto L4
    L30:
        r12 = SafeParcelReader.createString(r42, r2);
        goto L4
    L31:
        r11 = SafeParcelReader.createString(r42, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r42, r2);
        goto L4
    L32:
        SafeParcelReader.ensureAtEnd(r42, r1);
        return new zzp(r11, r12, r13, r14, r15, r17, r19, r20, r21, r22, r24, r25, r27, r29, r30, r31, r32, r33, r34, r36, r37, r38, r39, r40);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzp[r1];
    }
}
