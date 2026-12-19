package com.google.android.gms.ads.internal.overlay;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzo implements Parcelable.Creator {
    public zzo() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r29) {
        int r1 = SafeParcelReader.validateObjectHeader(r29);
        zzc r5 = null;
        IBinder r6 = null;
        IBinder r7 = null;
        IBinder r8 = null;
        IBinder r9 = null;
        String r10 = null;
        String r12 = null;
        IBinder r13 = null;
        String r16 = null;
        VersionInfoParcel r17 = null;
        String r18 = null;
        com.google.android.gms.ads.internal.zzk r19 = null;
        IBinder r20 = null;
        String r21 = null;
        String r22 = null;
        String r23 = null;
        IBinder r24 = null;
        IBinder r25 = null;
        IBinder r26 = null;
        boolean r11 = false;
        int r14 = 0;
        int r15 = 0;
        boolean r27 = false;
    L4:
        if (r29.dataPosition() >= r1) goto L31;
        int r2 = SafeParcelReader.readHeader(r29);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 2: goto L30;
            case 3: goto L29;
            case 4: goto L28;
            case 5: goto L27;
            case 6: goto L26;
            case 7: goto L25;
            case 8: goto L24;
            case 9: goto L23;
            case 10: goto L22;
            case 11: goto L21;
            case 12: goto L20;
            case 13: goto L19;
            case 14: goto L18;
            case 15: goto L7;
            case 16: goto L17;
            case 17: goto L16;
            case 18: goto L15;
            case 19: goto L14;
            case 20: goto L7;
            case 21: goto L7;
            case 22: goto L7;
            case 23: goto L7;
            case 24: goto L13;
            case 25: goto L12;
            case 26: goto L11;
            case 27: goto L10;
            case 28: goto L9;
            case 29: goto L8;
            default: goto L7;
        };
    L8:
        r27 = SafeParcelReader.readBoolean(r29, r2);
        goto L4
    L9:
        r26 = SafeParcelReader.readIBinder(r29, r2);
        goto L4
    L10:
        r25 = SafeParcelReader.readIBinder(r29, r2);
        goto L4
    L11:
        r24 = SafeParcelReader.readIBinder(r29, r2);
        goto L4
    L12:
        r23 = SafeParcelReader.createString(r29, r2);
        goto L4
    L13:
        r22 = SafeParcelReader.createString(r29, r2);
        goto L4
    L14:
        r21 = SafeParcelReader.createString(r29, r2);
        goto L4
    L15:
        r20 = SafeParcelReader.readIBinder(r29, r2);
        goto L4
    L16:
        r19 = (com.google.android.gms.ads.internal.zzk) SafeParcelReader.createParcelable(r29, r2, com.google.android.gms.ads.internal.zzk.CREATOR);
        goto L4
    L17:
        r18 = SafeParcelReader.createString(r29, r2);
        goto L4
    L18:
        r17 = (VersionInfoParcel) SafeParcelReader.createParcelable(r29, r2, VersionInfoParcel.CREATOR);
        goto L4
    L19:
        r16 = SafeParcelReader.createString(r29, r2);
        goto L4
    L20:
        r15 = SafeParcelReader.readInt(r29, r2);
        goto L4
    L21:
        r14 = SafeParcelReader.readInt(r29, r2);
        goto L4
    L22:
        r13 = SafeParcelReader.readIBinder(r29, r2);
        goto L4
    L23:
        r12 = SafeParcelReader.createString(r29, r2);
        goto L4
    L24:
        r11 = SafeParcelReader.readBoolean(r29, r2);
        goto L4
    L25:
        r10 = SafeParcelReader.createString(r29, r2);
        goto L4
    L26:
        r9 = SafeParcelReader.readIBinder(r29, r2);
        goto L4
    L27:
        r8 = SafeParcelReader.readIBinder(r29, r2);
        goto L4
    L28:
        r7 = SafeParcelReader.readIBinder(r29, r2);
        goto L4
    L29:
        r6 = SafeParcelReader.readIBinder(r29, r2);
        goto L4
    L30:
        r5 = (zzc) SafeParcelReader.createParcelable(r29, r2, zzc.CREATOR);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r29, r2);
        goto L4
    L31:
        SafeParcelReader.ensureAtEnd(r29, r1);
        return new AdOverlayInfoParcel(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new AdOverlayInfoParcel[r1];
    }
}
