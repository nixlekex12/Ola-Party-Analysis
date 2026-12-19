package com.google.android.gms.ads.internal.overlay;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;

/* JADX INFO: loaded from: classes2.dex */
public final class zza {
    public zza() {
    }

    public static final boolean zza(Context r2, Intent r3, zzaa r4, @Nullable zzy r5, boolean r6) {
        if (r6 == true) goto L4;
        com.google.android.gms.ads.internal.util.zze.zza("Launching an intent: " + r3.toURI());     // Catch: ActivityNotFoundException -> L12
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: ActivityNotFoundException -> L12
        com.google.android.gms.ads.internal.util.zzt.zzT(r2, r3);     // Catch: ActivityNotFoundException -> L12
        if (r4 == null) goto L9;
        r4.zzg();     // Catch: ActivityNotFoundException -> L12
    L9:
        if (r5 == null) goto L11;
        r5.zza(true);     // Catch: ActivityNotFoundException -> L12
    L11:
        return true;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(e.getMessage());
        if (r5 == null) goto L16;
        r5.zza(false);
    L16:
        return false;
    L4:
        return zzc(r2, r3.getData(), r4, r5);
    }

    public static final boolean zzb(Context r6, @Nullable zzc r7, zzaa r8, @Nullable zzy r9) {
        int r0 = 0;
        if (r7 != null) goto L7;
        String r10 = "No intent data for launcher overlay.";
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r10);
        return false;
    L7:
        zzbep.zza(r6);
        Intent r1 = r7.zzh;
        if (r1 != null) goto L10;
        r1 = new Intent();
        if (TextUtils.isEmpty(r7.zzb) == false) goto L15;
        r10 = "Open GMSG did not contain a URL.";
        goto L5
    L15:
        if (TextUtils.isEmpty(r7.zzc) == true) goto L17;
        String r2 = r7.zzb;
        String r3 = r7.zzc;
        r1.setDataAndType(Uri.parse(r2), r3);
    L18:
        r1.setAction("android.intent.action.VIEW");
        if (TextUtils.isEmpty(r7.zzd) == true) goto L22;
        r1.setPackage(r7.zzd);
    L22:
        if (TextUtils.isEmpty(r7.zze) == true) goto L27;
        String[] r4 = r7.zze.split("/", 2);
        if (r4.length >= 2) goto L26;
        r10 = "Could not parse component name from open GMSG: ".concat(String.valueOf(r7.zze));
        goto L5
    L26:
        r1.setClassName(r4[0], r4[1]);
    L27:
        String r5 = r7.zzf;
        if (TextUtils.isEmpty(r5) == false) goto L39;
    L33:
        zzbeg r11 = zzbep.zzeA;
        if (((Boolean) zzba.zzc().zza(r11)).booleanValue() == false) goto L36;
        r1.addFlags(268435456);
        r1.putExtra("android.support.customtabs.extra.user_opt_out", true);
        goto L10
    L36:
        zzbeg r12 = zzbep.zzez;
        if (((Boolean) zzba.zzc().zza(r12)).booleanValue() == false) goto L10;
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzo(r6, r1);
        goto L10
    L39:
        r0 = Integer.parseInt(r5);     // Catch: NumberFormatException -> L31
    L32:
        r1.addFlags(r0);
    L31:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not parse intent flags.");
        goto L32
    L17:
        r1.setData(Uri.parse(r7.zzb));
    L10:
        return zza(r6, r1, r8, r9, r7.zzj);
    }

    private static final boolean zzc(Context r1, Uri r2, zzaa r3, zzy r4) {
        int r5 = com.google.android.gms.ads.internal.zzu.zzp().zzm(r1, r2);     // Catch: ActivityNotFoundException -> L6
        if (r3 == null) goto L8;
        r3.zzg();     // Catch: ActivityNotFoundException -> L6
    L8:
        if (r4 == null) goto L11;
        r4.zzb(r5);
    L11:
        if (r5 == 5) goto L14;
        return false;
    L14:
        return true;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzj(e.getMessage());
        r5 = 6;
        goto L8
    }
}
