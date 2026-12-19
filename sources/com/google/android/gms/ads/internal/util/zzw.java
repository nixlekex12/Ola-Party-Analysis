package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.j0;
import com.google.android.gms.internal.ads.zzbdv;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.huawei.hms.adapter.internal.AvailableCode;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
public class zzw extends zzv {
    public zzw() {
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    @Nullable
    public final Intent zzf(Activity r3) {
        Intent r0 = new Intent();
        r0.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        r0.putExtra("android.provider.extra.APP_PACKAGE", r3.getPackageName());
        return r0;
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    public final zzbdv.zzq zzg(Context r2, TelephonyManager r3) {
        com.google.android.gms.ads.internal.zzu.zzp();
        if (zzt.zzA(r2, "android.permission.ACCESS_NETWORK_STATE") == false) goto L10;
        if (e.a(r3) == false) goto L8;
        return zzbdv.zzq.zzb;
    L8:
        return zzbdv.zzq.zza;
    L10:
        return zzbdv.zzq.zza;
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    public final void zzh(Context r3, String r4, String r5) {
        zzbeg r6 = zzbep.zziC;
        NotificationChannel r7 = new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).intValue());
        f.a(r7, false);
        androidx.browser.trusted.c.a((NotificationManager) j0.a(r3, NotificationManager.class), r7);
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    public final boolean zzi(Context r1, String r2) {
        NotificationChannel r3 = androidx.browser.trusted.d.a((NotificationManager) j0.a(r1, NotificationManager.class), "offline_notification_channel");
        if (r3 != null) goto L6;
        return false;
    L6:
        if (androidx.browser.trusted.e.a(r3) != 0) goto L9;
        return true;
    L9:
        return false;
    }
}
