package com.google.android.libraries.places.internal;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdb {

    @Nullable
    private final String zza;
    private final int zzb;
    private final zzda zzc;
    private final boolean zzd;
    private final int zze;

    public zzdb(@Nullable WifiInfo r6, ScanResult r7) {
        String r0 = r7.BSSID;
        String r1 = r7.capabilities;
        int r2 = r7.level;
        int r8 = r7.frequency;
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L4:
        zzda r3 = zzda.zzd;
    L17:
        boolean r4 = false;
        if (r6 != null) goto L20;
    L24:
        this.zza = r0;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r8;
        return;
    L20:
        if (TextUtils.isEmpty(r0) == true) goto L24;
        if (r0.equalsIgnoreCase(r6.getBSSID()) == false) goto L24;
        r4 = true;
        goto L24
    L5:
        String r5 = r1.toUpperCase();
        if (r5.equals("[ESS]") == false) goto L8;
    L16:
        r3 = zzda.zza;
        goto L17
    L8:
        if (r5.equals("[IBSS]") == true) goto L16;
        if (r5.matches(".*WPA[0-9]*-PSK.*") == false) goto L14;
        r3 = zzda.zzb;
        goto L17
    L14:
        if (r5.matches(".*WPA[0-9]*-EAP.*") == false) goto L4;
        r3 = zzda.zzc;
        goto L17
    }

    public final int zza() {
        return this.zze;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final zzda zzc() {
        return this.zzc;
    }

    @Nullable
    public final String zzd() {
        return this.zza;
    }

    public final boolean zze() {
        return this.zzd;
    }
}
