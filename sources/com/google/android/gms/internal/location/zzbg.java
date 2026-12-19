package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbg implements Parcelable.Creator {
    public zzbg() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r21) {
        int r1 = SafeParcelReader.validateObjectHeader(r21);
        List r9 = zzbf.zza;
        LocationRequest r8 = null;
        String r10 = null;
        String r14 = null;
        String r17 = null;
        long r18 = Long.MAX_VALUE;
        boolean r11 = false;
        boolean r12 = false;
        boolean r13 = false;
        boolean r15 = false;
        boolean r16 = false;
    L4:
        if (r21.dataPosition() >= r1) goto L20;
        int r2 = SafeParcelReader.readHeader(r21);
        int r3 = SafeParcelReader.getFieldId(r2);
        if (r3 != 1) goto L7;
        r8 = (LocationRequest) SafeParcelReader.createParcelable(r21, r2, LocationRequest.CREATOR);
        goto L4
    L7:
        switch(r3) {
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
            default: goto L8;
        };
    L9:
        r18 = SafeParcelReader.readLong(r21, r2);
        goto L4
    L10:
        r17 = SafeParcelReader.createString(r21, r2);
        goto L4
    L11:
        r16 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L12:
        r15 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L13:
        r14 = SafeParcelReader.createString(r21, r2);
        goto L4
    L14:
        r13 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L15:
        r12 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L16:
        r11 = SafeParcelReader.readBoolean(r21, r2);
        goto L4
    L17:
        r10 = SafeParcelReader.createString(r21, r2);
        goto L4
    L18:
        r9 = SafeParcelReader.createTypedList(r21, r2, ClientIdentity.CREATOR);
        goto L4
    L8:
        SafeParcelReader.skipUnknownField(r21, r2);
        goto L4
    L20:
        SafeParcelReader.ensureAtEnd(r21, r1);
        return new zzbf(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbf[r1];
    }
}
