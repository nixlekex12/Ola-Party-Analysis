package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeyh implements zzexw {
    private final zzgge zza;
    private final Context zzb;

    public zzeyh(zzgge r1, Context r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 39;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzeyg(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ zzeyf zzc() throws Exception {
        TelephonyManager r0 = (TelephonyManager) this.zzb.getSystemService("phone");
        String r2 = r0.getNetworkOperator();
        int r5 = r0.getPhoneType();
        com.google.android.gms.ads.internal.zzu.zzp();
        int r1 = -1;
        if (com.google.android.gms.ads.internal.util.zzt.zzA(this.zzb, "android.permission.ACCESS_NETWORK_STATE") == false) goto L9;
        ConnectivityManager r3 = (ConnectivityManager) this.zzb.getSystemService("connectivity");
        NetworkInfo r4 = r3.getActiveNetworkInfo();
        if (r4 == null) goto L7;
        int r6 = r4.getType();
        int r7 = r4.getDetailedState().ordinal();
        int r8 = r6;
        r1 = r7;
    L8:
        boolean r9 = r3.isActiveNetworkMetered();
        int r10 = r1;
    L10:
        Context r11 = this.zzb;
        return new zzeyf(r2, r8, com.google.android.gms.ads.internal.zzu.zzq().zzm(r11), r5, r9, r10);
    L7:
        r8 = -1;
        goto L8
    L9:
        r8 = -2;
        r9 = false;
        r10 = -1;
        goto L10
    }
}
