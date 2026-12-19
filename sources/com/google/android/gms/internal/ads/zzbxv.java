package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbxv implements Parcelable.Creator {
    public zzbxv() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r19) {
        int r1 = SafeParcelReader.validateObjectHeader(r19);
        Bundle r5 = null;
        VersionInfoParcel r6 = null;
        ApplicationInfo r7 = null;
        String r8 = null;
        ArrayList<String> r9 = null;
        PackageInfo r10 = null;
        String r11 = null;
        String r12 = null;
        zzfjj r13 = null;
        String r14 = null;
        Bundle r17 = null;
        boolean r15 = false;
        boolean r16 = false;
    L4:
        if (r19.dataPosition() >= r1) goto L21;
        int r2 = SafeParcelReader.readHeader(r19);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 1: goto L20;
            case 2: goto L19;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L15;
            case 7: goto L14;
            case 8: goto L7;
            case 9: goto L13;
            case 10: goto L12;
            case 11: goto L11;
            case 12: goto L10;
            case 13: goto L9;
            case 14: goto L8;
            default: goto L7;
        };
    L8:
        r17 = SafeParcelReader.createBundle(r19, r2);
        goto L4
    L9:
        r16 = SafeParcelReader.readBoolean(r19, r2);
        goto L4
    L10:
        r15 = SafeParcelReader.readBoolean(r19, r2);
        goto L4
    L11:
        r14 = SafeParcelReader.createString(r19, r2);
        goto L4
    L12:
        r13 = (zzfjj) SafeParcelReader.createParcelable(r19, r2, zzfjj.CREATOR);
        goto L4
    L13:
        r12 = SafeParcelReader.createString(r19, r2);
        goto L4
    L14:
        r11 = SafeParcelReader.createString(r19, r2);
        goto L4
    L15:
        r10 = (PackageInfo) SafeParcelReader.createParcelable(r19, r2, PackageInfo.CREATOR);
        goto L4
    L16:
        r9 = SafeParcelReader.createStringList(r19, r2);
        goto L4
    L17:
        r8 = SafeParcelReader.createString(r19, r2);
        goto L4
    L18:
        r7 = (ApplicationInfo) SafeParcelReader.createParcelable(r19, r2, ApplicationInfo.CREATOR);
        goto L4
    L19:
        r6 = (VersionInfoParcel) SafeParcelReader.createParcelable(r19, r2, VersionInfoParcel.CREATOR);
        goto L4
    L20:
        r5 = SafeParcelReader.createBundle(r19, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r19, r2);
        goto L4
    L21:
        SafeParcelReader.ensureAtEnd(r19, r1);
        return new zzbxu(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbxu[r1];
    }
}
