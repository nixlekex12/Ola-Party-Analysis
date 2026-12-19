package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzdux;
import com.google.android.gms.internal.ads.zzdvh;
import com.google.android.gms.internal.ads.zzfho;
import com.google.android.gms.internal.ads.zzfnc;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp {
    public static zzfnc zza(Bundle r1) {
        Bundle r0 = r1.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (r0 == null) goto L5;
        r1 = r0;
    L5:
        String r2 = r1.getString("query_info_type");
        if (TextUtils.isEmpty(r2) == false) goto L10;
        return zzfnc.zzb;
    L10:
        switch(r2.hashCode()) {
            case 1743582862: goto L37;
            case 1743582863: goto L34;
            case 1743582864: goto L31;
            case 1743582865: goto L28;
            case 1743582866: goto L25;
            case 1743582867: goto L22;
            case 1743582868: goto L19;
            case 1743582869: goto L16;
            case 1743582870: goto L13;
            default: goto L39;
        };
    L39:
        byte r3 = -1;
    L40:
        switch(r3) {
            case 0: goto L60;
            case 1: goto L58;
            case 2: goto L56;
            case 3: goto L54;
            case 4: goto L52;
            case 5: goto L50;
            case 6: goto L48;
            case 7: goto L46;
            case 8: goto L44;
            default: goto L42;
        };
    L42:
        return zzfnc.zzb;
    L44:
        return zzfnc.zzj;
    L46:
        return zzfnc.zzi;
    L48:
        return zzfnc.zzh;
    L50:
        return zzfnc.zzg;
    L52:
        return zzfnc.zzf;
    L54:
        return zzfnc.zze;
    L56:
        return zzfnc.zzd;
    L58:
        return zzfnc.zzc;
    L60:
        return zzfnc.zza;
    L13:
        if (r2.equals("requester_type_8") == false) goto L39;
        r3 = 8;
        goto L40
    L16:
        if (r2.equals("requester_type_7") == false) goto L39;
        r3 = 7;
        goto L40
    L19:
        if (r2.equals("requester_type_6") == false) goto L39;
        r3 = 6;
        goto L40
    L22:
        if (r2.equals("requester_type_5") == false) goto L39;
        r3 = 5;
        goto L40
    L25:
        if (r2.equals("requester_type_4") == false) goto L39;
        r3 = 4;
        goto L40
    L28:
        if (r2.equals("requester_type_3") == false) goto L39;
        r3 = 3;
        goto L40
    L31:
        if (r2.equals("requester_type_2") == false) goto L39;
        r3 = 2;
        goto L40
    L34:
        if (r2.equals("requester_type_1") == false) goto L39;
        r3 = 1;
        goto L40
    L37:
        if (r2.equals("requester_type_0") == false) goto L39;
        r3 = 0;
        goto L40
    }

    public static String zzb(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return "unspecified";
    L7:
        switch(r1.hashCode()) {
            case 1743582862: goto L34;
            case 1743582863: goto L31;
            case 1743582864: goto L28;
            case 1743582865: goto L25;
            case 1743582866: goto L22;
            case 1743582867: goto L19;
            case 1743582868: goto L16;
            case 1743582869: goto L13;
            case 1743582870: goto L10;
            default: goto L36;
        };
    L36:
        byte r0 = -1;
    L37:
        switch(r0) {
            case 0: goto L55;
            case 1: goto L53;
            case 2: goto L51;
            case 3: goto L49;
            case 4: goto L47;
            case 5: goto L45;
            case 6: goto L43;
            case 7: goto L41;
            case 8: goto L39;
            default: goto L38;
        };
    L38:
        return r1;
    L39:
        return "8";
    L41:
        return "7";
    L43:
        return "6";
    L45:
        return "5";
    L47:
        return "4";
    L49:
        return "3";
    L51:
        return "2";
    L53:
        return "1";
    L55:
        return "0";
    L10:
        if (r1.equals("requester_type_8") == false) goto L36;
        r0 = 8;
        goto L37
    L13:
        if (r1.equals("requester_type_7") == false) goto L36;
        r0 = 7;
        goto L37
    L16:
        if (r1.equals("requester_type_6") == false) goto L36;
        r0 = 6;
        goto L37
    L19:
        if (r1.equals("requester_type_5") == false) goto L36;
        r0 = 5;
        goto L37
    L22:
        if (r1.equals("requester_type_4") == false) goto L36;
        r0 = 4;
        goto L37
    L25:
        if (r1.equals("requester_type_3") == false) goto L36;
        r0 = 3;
        goto L37
    L28:
        if (r1.equals("requester_type_2") == false) goto L36;
        r0 = 2;
        goto L37
    L31:
        if (r1.equals("requester_type_1") == false) goto L36;
        r0 = 1;
        goto L37
    L34:
        if (r1.equals("requester_type_0") == false) goto L36;
        r0 = 0;
        goto L37
    }

    @Nullable
    public static String zzc(com.google.android.gms.ads.internal.client.zzl r1) {
        if (r1 == null) goto L8;
        Bundle r2 = r1.zzc;
        if (r2 != null) goto L7;
        return "unspecified";
    L7:
        return r2.getString("query_info_type");
    L8:
        return "unspecified";
    }

    public static void zzd(final zzdvh r2, @Nullable zzdux r3, final String r4, final Pair... r5) {
        zzbeg r6 = zzbep.zzhj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == true) goto L5;
        return;
    L5:
        final zzdux r1 = null;
        zzcci.zza.execute(new zzo(r2, r1, r4, r5));
    }

    @VisibleForTesting
    static void zze(zzdvh r2, @Nullable zzdux r3, String r4, Pair... r5) {
        ConcurrentHashMap r6 = r2.zzc();
        zzg(r6, "action", r4);
        int r7 = 0;
    L4:
        if (r7 >= r5.length) goto L6;
        Pair r0 = r5[r7];
        zzg(r6, (String) r0.first, (String) r0.second);
        r7 = r7 + 1;
        goto L4
    L6:
        r2.zzf(r6);
    }

    public static int zzf(zzfho r2) {
        if (r2.zzr == false) goto L6;
        return 2;
    L6:
        com.google.android.gms.ads.internal.client.zzl r3 = r2.zzd;
        com.google.android.gms.ads.internal.client.zzc r0 = r3.zzs;
        if (r0 == null) goto L9;
    L13:
        if (r0 != null) goto L15;
    L19:
        if (r0 == null) goto L22;
        return 3;
    L22:
        return 4;
    L15:
        if (r3.zzx == null) goto L19;
        return 5;
    L9:
        if (r3.zzx != null) goto L13;
        return 1;
    }

    private static void zzg(Map r1, String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L10;
        r1.put(r2, r3);
        return;
    }
}
