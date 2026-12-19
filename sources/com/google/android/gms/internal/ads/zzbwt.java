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
public final class zzbwt implements Parcelable.Creator {
    public zzbwt() {
    }

    public static final zzbws zza(Parcel r68) {
        int r1 = SafeParcelReader.validateObjectHeader(r68);
        long r28 = 0;
        long r35 = 0;
        Bundle r9 = null;
        com.google.android.gms.ads.internal.client.zzl r10 = null;
        com.google.android.gms.ads.internal.client.zzq r11 = null;
        String r12 = null;
        ApplicationInfo r13 = null;
        PackageInfo r14 = null;
        String r15 = null;
        String r16 = null;
        String r17 = null;
        VersionInfoParcel r18 = null;
        Bundle r19 = null;
        ArrayList<String> r21 = null;
        Bundle r22 = null;
        String r27 = null;
        String r30 = null;
        ArrayList<String> r31 = null;
        String r32 = null;
        zzbhk r33 = null;
        ArrayList<String> r34 = null;
        String r37 = null;
        String r43 = null;
        String r44 = null;
        Bundle r47 = null;
        String r48 = null;
        com.google.android.gms.ads.internal.client.zzdu r49 = null;
        Bundle r51 = null;
        String r52 = null;
        String r53 = null;
        String r54 = null;
        ArrayList<Integer> r56 = null;
        String r57 = null;
        ArrayList<String> r58 = null;
        ArrayList<String> r63 = null;
        String r64 = null;
        zzbnz r65 = null;
        String r66 = null;
        Bundle r67 = null;
        int r8 = 0;
        int r20 = 0;
        boolean r23 = false;
        int r24 = 0;
        int r25 = 0;
        float r26 = 0.0f;
        float r38 = 0.0f;
        boolean r39 = false;
        int r40 = 0;
        int r41 = 0;
        boolean r42 = false;
        boolean r45 = false;
        int r46 = 0;
        boolean r50 = false;
        boolean r55 = false;
        int r59 = 0;
        boolean r60 = false;
        boolean r61 = false;
        boolean r62 = false;
    L4:
        if (r68.dataPosition() >= r1) goto L66;
        int r2 = SafeParcelReader.readHeader(r68);
        switch(SafeParcelReader.getFieldId(r2)) {
            case 1: goto L65;
            case 2: goto L64;
            case 3: goto L63;
            case 4: goto L62;
            case 5: goto L61;
            case 6: goto L60;
            case 7: goto L59;
            case 8: goto L58;
            case 9: goto L57;
            case 10: goto L56;
            case 11: goto L55;
            case 12: goto L54;
            case 13: goto L53;
            case 14: goto L52;
            case 15: goto L51;
            case 16: goto L50;
            case 17: goto L7;
            case 18: goto L49;
            case 19: goto L48;
            case 20: goto L47;
            case 21: goto L46;
            case 22: goto L7;
            case 23: goto L7;
            case 24: goto L7;
            case 25: goto L45;
            case 26: goto L44;
            case 27: goto L43;
            case 28: goto L42;
            case 29: goto L41;
            case 30: goto L40;
            case 31: goto L39;
            case 32: goto L7;
            case 33: goto L38;
            case 34: goto L37;
            case 35: goto L36;
            case 36: goto L35;
            case 37: goto L34;
            case 38: goto L7;
            case 39: goto L33;
            case 40: goto L32;
            case 41: goto L31;
            case 42: goto L30;
            case 43: goto L29;
            case 44: goto L28;
            case 45: goto L27;
            case 46: goto L26;
            case 47: goto L25;
            case 48: goto L24;
            case 49: goto L23;
            case 50: goto L22;
            case 51: goto L21;
            case 52: goto L20;
            case 53: goto L19;
            case 54: goto L18;
            case 55: goto L17;
            case 56: goto L16;
            case 57: goto L15;
            case 58: goto L14;
            case 59: goto L13;
            case 60: goto L12;
            case 61: goto L11;
            case 62: goto L7;
            case 63: goto L10;
            case 64: goto L9;
            case 65: goto L8;
            default: goto L7;
        };
    L8:
        r67 = SafeParcelReader.createBundle(r68, r2);
        goto L4
    L9:
        r66 = SafeParcelReader.createString(r68, r2);
        goto L4
    L10:
        r65 = (zzbnz) SafeParcelReader.createParcelable(r68, r2, zzbnz.CREATOR);
        goto L4
    L11:
        r64 = SafeParcelReader.createString(r68, r2);
        goto L4
    L12:
        r63 = SafeParcelReader.createStringList(r68, r2);
        goto L4
    L13:
        r62 = SafeParcelReader.readBoolean(r68, r2);
        goto L4
    L14:
        r61 = SafeParcelReader.readBoolean(r68, r2);
        goto L4
    L15:
        r60 = SafeParcelReader.readBoolean(r68, r2);
        goto L4
    L16:
        r59 = SafeParcelReader.readInt(r68, r2);
        goto L4
    L17:
        r58 = SafeParcelReader.createStringList(r68, r2);
        goto L4
    L18:
        r57 = SafeParcelReader.createString(r68, r2);
        goto L4
    L19:
        r56 = SafeParcelReader.createIntegerList(r68, r2);
        goto L4
    L20:
        r55 = SafeParcelReader.readBoolean(r68, r2);
        goto L4
    L21:
        r54 = SafeParcelReader.createString(r68, r2);
        goto L4
    L22:
        r53 = SafeParcelReader.createString(r68, r2);
        goto L4
    L23:
        r52 = SafeParcelReader.createString(r68, r2);
        goto L4
    L24:
        r51 = SafeParcelReader.createBundle(r68, r2);
        goto L4
    L25:
        r50 = SafeParcelReader.readBoolean(r68, r2);
        goto L4
    L26:
        r49 = (com.google.android.gms.ads.internal.client.zzdu) SafeParcelReader.createParcelable(r68, r2, com.google.android.gms.ads.internal.client.zzdu.CREATOR);
        goto L4
    L27:
        r48 = SafeParcelReader.createString(r68, r2);
        goto L4
    L28:
        r47 = SafeParcelReader.createBundle(r68, r2);
        goto L4
    L29:
        r46 = SafeParcelReader.readInt(r68, r2);
        goto L4
    L30:
        r45 = SafeParcelReader.readBoolean(r68, r2);
        goto L4
    L31:
        r44 = SafeParcelReader.createString(r68, r2);
        goto L4
    L32:
        r39 = SafeParcelReader.readBoolean(r68, r2);
        goto L4
    L33:
        r43 = SafeParcelReader.createString(r68, r2);
        goto L4
    L34:
        r42 = SafeParcelReader.readBoolean(r68, r2);
        goto L4
    L35:
        r41 = SafeParcelReader.readInt(r68, r2);
        goto L4
    L36:
        r40 = SafeParcelReader.readInt(r68, r2);
        goto L4
    L37:
        r38 = SafeParcelReader.readFloat(r68, r2);
        goto L4
    L38:
        r37 = SafeParcelReader.createString(r68, r2);
        goto L4
    L39:
        r35 = SafeParcelReader.readLong(r68, r2);
        goto L4
    L40:
        r34 = SafeParcelReader.createStringList(r68, r2);
        goto L4
    L41:
        r33 = (zzbhk) SafeParcelReader.createParcelable(r68, r2, zzbhk.CREATOR);
        goto L4
    L42:
        r32 = SafeParcelReader.createString(r68, r2);
        goto L4
    L43:
        r31 = SafeParcelReader.createStringList(r68, r2);
        goto L4
    L44:
        r30 = SafeParcelReader.createString(r68, r2);
        goto L4
    L45:
        r28 = SafeParcelReader.readLong(r68, r2);
        goto L4
    L46:
        r27 = SafeParcelReader.createString(r68, r2);
        goto L4
    L47:
        r26 = SafeParcelReader.readFloat(r68, r2);
        goto L4
    L48:
        r25 = SafeParcelReader.readInt(r68, r2);
        goto L4
    L49:
        r24 = SafeParcelReader.readInt(r68, r2);
        goto L4
    L50:
        r23 = SafeParcelReader.readBoolean(r68, r2);
        goto L4
    L51:
        r22 = SafeParcelReader.createBundle(r68, r2);
        goto L4
    L52:
        r21 = SafeParcelReader.createStringList(r68, r2);
        goto L4
    L53:
        r20 = SafeParcelReader.readInt(r68, r2);
        goto L4
    L54:
        r19 = SafeParcelReader.createBundle(r68, r2);
        goto L4
    L55:
        r18 = (VersionInfoParcel) SafeParcelReader.createParcelable(r68, r2, VersionInfoParcel.CREATOR);
        goto L4
    L56:
        r17 = SafeParcelReader.createString(r68, r2);
        goto L4
    L57:
        r16 = SafeParcelReader.createString(r68, r2);
        goto L4
    L58:
        r15 = SafeParcelReader.createString(r68, r2);
        goto L4
    L59:
        r14 = (PackageInfo) SafeParcelReader.createParcelable(r68, r2, PackageInfo.CREATOR);
        goto L4
    L60:
        r13 = (ApplicationInfo) SafeParcelReader.createParcelable(r68, r2, ApplicationInfo.CREATOR);
        goto L4
    L61:
        r12 = SafeParcelReader.createString(r68, r2);
        goto L4
    L62:
        r11 = (com.google.android.gms.ads.internal.client.zzq) SafeParcelReader.createParcelable(r68, r2, com.google.android.gms.ads.internal.client.zzq.CREATOR);
        goto L4
    L63:
        r10 = (com.google.android.gms.ads.internal.client.zzl) SafeParcelReader.createParcelable(r68, r2, com.google.android.gms.ads.internal.client.zzl.CREATOR);
        goto L4
    L64:
        r9 = SafeParcelReader.createBundle(r68, r2);
        goto L4
    L65:
        r8 = SafeParcelReader.readInt(r68, r2);
        goto L4
    L7:
        SafeParcelReader.skipUnknownField(r68, r2);
        goto L4
    L66:
        SafeParcelReader.ensureAtEnd(r68, r1);
        return new zzbws(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r34, r35, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel r1) {
        return zza(r1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int r1) {
        return new zzbws[r1];
    }
}
