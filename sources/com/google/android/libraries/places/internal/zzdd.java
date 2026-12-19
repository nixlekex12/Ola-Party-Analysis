package com.google.android.libraries.places.internal;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdd {
    public static final /* synthetic */ int zza = 0;
    private static final long zzb = 0;
    private final zzcn zzc;
    private final Context zzd;

    static {
        zzb = TimeUnit.MINUTES.toMicros(1);
    }

    zzdd(Context r1, zzcn r2) {
        this.zzd = r1;
        this.zzc = r2;
    }

    @RequiresPermission
    public final zzjq zza(@Nullable String r14) {
        WifiManager r15 = (WifiManager) this.zzd.getSystemService("wifi");
        if (r15 == null) goto L40;
        if (r15.isWifiEnabled() == false) goto L40;
        List<ScanResult> r0 = r15.getScanResults();
        if (r0 == null) goto L38;
        if (r0.isEmpty() == true) goto L38;
        zzjq r1 = zzjq.zzo(zzkb.zza(zzdc.zza), r0);
        ArrayList r2 = new ArrayList();
        WifiInfo r16 = r15.getConnectionInfo();
        int r3 = r1.size();
        int r4 = 0;
    L13:
        if (r4 >= r3) goto L36;
        ScanResult r5 = (ScanResult) r1.get(r4);
        if (r5 == null) goto L34;
        if (TextUtils.isEmpty(r5.SSID) == true) goto L34;
        long r6 = (this.zzc.zza() * 1000) - r5.timestamp;
        long r8 = zzb;
        String r10 = r5.SSID;
        if (r10 == null) goto L33;
        boolean r12 = true;
        if (r10.indexOf(95) >= 0) goto L24;
    L23:
        r12 = false;
    L29:
        if (r6 > r8) goto L34;
        if (r12 == true) goto L34;
        r2.add(new zzdb(r16, r5));
        goto L34
    L24:
        String r11 = r10.toLowerCase(Locale.ENGLISH);
        if (r11.contains("_nomap") == true) goto L29;
        if (r11.contains("_optout") == false) goto L23;
    L33:
        throw new IllegalArgumentException("Null SSID.");
    L34:
        r4 = r4 + 1;
        goto L13
    L36:
        return zzjq.zzj(r2);
    L38:
        return zzjq.zzl();
    L40:
        return zzjq.zzl();
    }
}
