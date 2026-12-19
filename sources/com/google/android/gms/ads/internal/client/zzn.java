package com.google.android.gms.ads.internal.client;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class zzn implements Parcelable.Creator {
    public zzn() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r36) {
        int r1 = SafeParcelReader.validateObjectHeader(r36);
        long r8 = 0;
        long r33 = 0;
        Bundle r10 = null;
        ArrayList<String> r12 = null;
        String r16 = null;
        zzfh r17 = null;
        Location r18 = null;
        String r19 = null;
        Bundle r20 = null;
        Bundle r21 = null;
        ArrayList<String> r22 = null;
        String r23 = null;
        String r24 = null;
        zzc r26 = null;
        String r28 = null;
        ArrayList<String> r29 = null;
        String r31 = null;
        int r7 = 0;
        int r11 = 0;
        boolean r13 = false;
        int r14 = 0;
        boolean r15 = false;
        boolean r25 = false;
        int r27 = 0;
        int r30 = 0;
        int r32 = 0;
    L4:
        if (r36.dataPosition() >= r1) goto L34;
        int r2 = SafeParcelReader.readHeader(r36);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 1: goto L33;
            case 2: goto L32;
            case 3: goto L31;
            case 4: goto L30;
            case 5: goto L29;
            case 6: goto L28;
            case 7: goto L27;
            case 8: goto L26;
            case 9: goto L25;
            case 10: goto L24;
            case 11: goto L23;
            case 12: goto L22;
            case 13: goto L21;
            case 14: goto L20;
            case 15: goto L19;
            case 16: goto L18;
            case 17: goto L17;
            case 18: goto L16;
            case 19: goto L15;
            case 20: goto L14;
            case 21: goto L13;
            case 22: goto L12;
            case 23: goto L11;
            case 24: goto L10;
            case 25: goto L9;
            case 26: goto L8;
            default: goto L7;
        };
    L8:
        r33 = SafeParcelReader.readLong(r36, r2);
        goto L4
    L9:
        r32 = SafeParcelReader.readInt(r36, r2);
        goto L4
    L10:
        r31 = SafeParcelReader.createString(r36, r2);
        goto L4
    L11:
        r30 = SafeParcelReader.readInt(r36, r2);
        goto L4
    L12:
        r29 = SafeParcelReader.createStringList(r36, r2);
        goto L4
    L13:
        r28 = SafeParcelReader.createString(r36, r2);
        goto L4
    L14:
        r27 = SafeParcelReader.readInt(r36, r2);
        goto L4
    L15:
        r26 = (zzc) SafeParcelReader.createParcelable(r36, r2, zzc.CREATOR);
        goto L4
    L16:
        r25 = SafeParcelReader.readBoolean(r36, r2);
        goto L4
    L17:
        r24 = SafeParcelReader.createString(r36, r2);
        goto L4
    L18:
        r23 = SafeParcelReader.createString(r36, r2);
        goto L4
    L19:
        r22 = SafeParcelReader.createStringList(r36, r2);
        goto L4
    L20:
        r21 = SafeParcelReader.createBundle(r36, r2);
        goto L4
    L21:
        r20 = SafeParcelReader.createBundle(r36, r2);
        goto L4
    L22:
        r19 = SafeParcelReader.createString(r36, r2);
        goto L4
    L23:
        r18 = (Location) SafeParcelReader.createParcelable(r36, r2, Location.CREATOR);
        goto L4
    L24:
        r17 = (zzfh) SafeParcelReader.createParcelable(r36, r2, zzfh.CREATOR);
        goto L4
    L25:
        r16 = SafeParcelReader.createString(r36, r2);
        goto L4
    L26:
        r15 = SafeParcelReader.readBoolean(r36, r2);
        goto L4
    L27:
        r14 = SafeParcelReader.readInt(r36, r2);
        goto L4
    L28:
        r13 = SafeParcelReader.readBoolean(r36, r2);
        goto L4
    L29:
        r12 = SafeParcelReader.createStringList(r36, r2);
        goto L4
    L30:
        r11 = SafeParcelReader.readInt(r36, r2);
        goto L4
    L31:
        r10 = SafeParcelReader.createBundle(r36, r2);
        goto L4
    L32:
        r8 = SafeParcelReader.readLong(r36, r2);
        goto L4
    L33:
        r7 = SafeParcelReader.readInt(r36, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r36, r2);
        goto L4
    L34:
        SafeParcelReader.ensureAtEnd(r36, r1);
        return new zzl(r7, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzl[r1];
    }
}
