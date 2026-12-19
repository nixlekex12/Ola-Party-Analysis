package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcaw {
    @VisibleForTesting
    static Uri zza(String r3, String r4, String r5) {
        int r0 = r3.indexOf("&adurl");
        if (r0 != (-1)) goto L5;
        r0 = r3.indexOf("?adurl");
    L5:
        if (r0 == (-1)) goto L9;
        int r1 = r0 + 1;
        return Uri.parse(r3.substring(0, r1) + r4 + ContainerUtils.KEY_VALUE_DELIMITER + r5 + ContainerUtils.FIELD_DELIMITER + r3.substring(r1));
    L9:
        return Uri.parse(r3).buildUpon().appendQueryParameter(r4, r5).build();
    }

    public static String zzb(Uri r5, Context r6, Map r7) {
        if (com.google.android.gms.ads.internal.zzu.zzn().zzp(r6) == false) goto L5;
        String r0 = com.google.android.gms.ads.internal.zzu.zzn().zza(r6);
        if (r0 == null) goto L9;
        zzbeg r1 = zzbep.zzaf;
        String r2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1);
        String r3 = r5.toString();
        zzbeg r4 = zzbep.zzae;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L16;
        if (r3.contains(r2) == false) goto L16;
        com.google.android.gms.ads.internal.zzu.zzn().zzj(r6, r0, (Map) r7.get("_ac"));
        return zzd(r3, r6).replace(r2, r0);
    L16:
        if (TextUtils.isEmpty(r5.getQueryParameter("fbs_aeid")) == false) goto L23;
        zzbeg r8 = zzbep.zzad;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == true) goto L24;
        String r9 = zza(zzd(r3, r6), "fbs_aeid", r0).toString();
        com.google.android.gms.ads.internal.zzu.zzn().zzj(r6, r0, (Map) r7.get("_ac"));
        return r9;
    L24:
        return r3;
    L23:
        return r3;
    L9:
        return r5.toString();
    L5:
        return r5.toString();
    }

    public static String zzc(String r5, Context r6, boolean r7, Map r8) {
        zzbeg r0 = zzbep.zzam;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        if (r7 == true) goto L6;
        return r5;
    L6:
        if (com.google.android.gms.ads.internal.zzu.zzn().zzp(r6) == true) goto L8;
        return r5;
    L8:
        if (TextUtils.isEmpty(r5) == true) goto L43;
        String r9 = com.google.android.gms.ads.internal.zzu.zzn().zza(r6);
        if (r9 == null) goto L38;
        zzbeg r1 = zzbep.zzaf;
        String r2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1);
        zzbeg r3 = zzbep.zzae;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L25;
        if (r5.contains(r2) == false) goto L25;
        if (com.google.android.gms.ads.internal.zzu.zzp().zzi(r5) == false) goto L21;
        com.google.android.gms.ads.internal.zzu.zzn().zzj(r6, r9, (Map) r8.get("_ac"));
        return zzd(r5, r6).replace(r2, r9);
    L21:
        if (com.google.android.gms.ads.internal.zzu.zzp().zzj(r5) == false) goto L39;
        com.google.android.gms.ads.internal.zzu.zzn().zzk(r6, r9, (Map) r8.get("_ai"));
        return zzd(r5, r6).replace(r2, r9);
    L39:
        return r5;
    L25:
        if (r5.contains("fbs_aeid") == true) goto L40;
        zzbeg r4 = zzbep.zzad;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L29;
        return r5;
    L29:
        if (com.google.android.gms.ads.internal.zzu.zzp().zzi(r5) == false) goto L33;
        com.google.android.gms.ads.internal.zzu.zzn().zzj(r6, r9, (Map) r8.get("_ac"));
        return zza(zzd(r5, r6), "fbs_aeid", r9).toString();
    L33:
        if (com.google.android.gms.ads.internal.zzu.zzp().zzj(r5) == false) goto L42;
        com.google.android.gms.ads.internal.zzu.zzn().zzk(r6, r9, (Map) r8.get("_ai"));
        return zza(zzd(r5, r6), "fbs_aeid", r9).toString();
    L42:
        return r5;
    L40:
        return r5;
    L38:
        return r5;
    L43:
        return r5;
    }

    private static String zzd(String r3, Context r4) {
        String r0 = com.google.android.gms.ads.internal.zzu.zzn().zzd(r4);
        String r5 = com.google.android.gms.ads.internal.zzu.zzn().zzb(r4);
        if (r3.contains("gmp_app_id") == true) goto L8;
        if (TextUtils.isEmpty(r0) == true) goto L8;
        r3 = zza(r3, "gmp_app_id", r0).toString();
    L8:
        if (r3.contains("fbs_aiid") == false) goto L10;
        return r3;
    L10:
        if (TextUtils.isEmpty(r5) == false) goto L12;
        return r3;
    L12:
        return zza(r3, "fbs_aiid", r5).toString();
    }
}
