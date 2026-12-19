package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(24)
public class zzv extends zzu {
    public zzv() {
    }

    @VisibleForTesting
    static final boolean zze(int r0, int r1, int r2) {
        if (Math.abs(r0 - r1) > r2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    public final boolean zzd(Activity r10, Configuration r11) {
        zzbeg r0 = zzbep.zzeO;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return false;
    L5:
        zzbeg r1 = zzbep.zzeQ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L8;
        com.google.android.gms.ads.internal.client.zzay.zzb();
        int r2 = com.google.android.gms.ads.internal.util.client.zzf.zzy(r10, r11.screenHeightDp);
        int r12 = com.google.android.gms.ads.internal.util.client.zzf.zzy(r10, r11.screenWidthDp);
        WindowManager r3 = (WindowManager) r10.getApplicationContext().getSystemService("window");
        com.google.android.gms.ads.internal.zzu.zzp();
        DisplayMetrics r4 = zzt.zzt(r3);
        int r5 = r4.heightPixels;
        int r6 = r4.widthPixels;
        int r7 = r10.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (r7 <= 0) goto L12;
        int r8 = r10.getResources().getDimensionPixelSize(r7);
    L13:
        int r13 = (int) Math.round(((double) r10.getResources().getDisplayMetrics().density) + 0.5d);
        zzbeg r9 = zzbep.zzeM;
        int r14 = r13 * ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).intValue();
        if (zze(r5, r2 + r8, r14) == true) goto L16;
        return true;
    L16:
        if (zze(r6, r12, r14) == true) goto L21;
        return true;
    L21:
        return false;
    L12:
        r8 = 0;
        goto L13
    L8:
        return d.a(r10);
    }
}
