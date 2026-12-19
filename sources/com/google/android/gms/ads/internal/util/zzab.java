package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.telephony.TelephonyManager;
import android.webkit.CookieManager;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbdm;
import com.google.android.gms.internal.ads.zzbdv;
import com.google.android.gms.internal.ads.zzchd;
import com.google.android.gms.internal.ads.zzchl;
import com.google.android.gms.internal.ads.zzegk;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zzab {
    /* synthetic */ zzab(zzaa r1) {
    }

    @Nullable
    public CookieManager zza(Context r1) {
        throw null;
    }

    public WebResourceResponse zzb(String r1, String r2, int r3, String r4, Map r5, InputStream r6) {
        throw null;
    }

    public zzchl zzc(zzchd r1, zzbdm r2, boolean r3, @Nullable zzegk r4) {
        throw null;
    }

    public boolean zzd(Activity r1, Configuration r2) {
        return false;
    }

    @Nullable
    public Intent zzf(Activity r4) {
        Intent r0 = new Intent();
        r0.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        r0.putExtra("app_package", r4.getPackageName());
        r0.putExtra("app_uid", r4.getApplicationInfo().uid);
        return r0;
    }

    public zzbdv.zzq zzg(Context r1, TelephonyManager r2) {
        return zzbdv.zzq.zzc;
    }

    public void zzh(Context r1, String r2, String r3) {
    }

    public boolean zzi(Context r1, String r2) {
        return false;
    }

    public int zzj(AudioManager r1) {
        return 0;
    }

    public void zzk(Activity r1) {
    }

    public int zzm(Context r2) {
        return ((TelephonyManager) r2.getSystemService("phone")).getNetworkType();
    }
}
