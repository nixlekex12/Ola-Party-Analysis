package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes3.dex */
final class zzfr extends BroadcastReceiver {
    final /* synthetic */ zzfs zza;

    /* synthetic */ zzfr(zzfs r1, zzfq r2) {
        this.zza = r1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r9, Intent r10) {
        ConnectivityManager r11 = (ConnectivityManager) r9.getSystemService("connectivity");
        int r0 = 2;
        if (r11 != null) goto L44;
    L4:
        r0 = 0;
    L31:
        if (zzgd.zza < 31) goto L40;
        if (r0 != 5) goto L40;
        zzfs r12 = this.zza;
        TelephonyManager r1 = (TelephonyManager) r9.getSystemService("phone");     // Catch: RuntimeException -> L38
        r1.getClass();
        zzfp r2 = new zzfp(r12);     // Catch: RuntimeException -> L38
        o.a(r1, androidx.core.content.i.a(r9), r2);     // Catch: RuntimeException -> L38
        p.a(r1, r2);     // Catch: RuntimeException -> L38
        return;
    L38:
        zzfs.zzc(r12, 5);
        return;
    L40:
        zzfs.zzc(this.zza, r0);
        return;
    L44:
        NetworkInfo r13 = r11.getActiveNetworkInfo();     // Catch: SecurityException -> L29
        if (r13 != null) goto L8;
    L28:
        r0 = 1;
        goto L31
    L8:
        if (r13.isConnected() == false) goto L28;
        int r7 = r13.getType();
        if (r7 == 0) goto L21;
        if (r7 == 1) goto L31;
        if (r7 == 4) goto L21;
        if (r7 == 5) goto L21;
        if (r7 == 6) goto L19;
        if (r7 == 9) goto L18;
        r0 = 8;
        goto L31
    L18:
        r0 = 7;
    L19:
        r0 = 5;
    L21:
        switch(r13.getSubtype()) {
            case 1: goto L27;
            case 2: goto L27;
            case 3: goto L26;
            case 4: goto L26;
            case 5: goto L26;
            case 6: goto L26;
            case 7: goto L26;
            case 8: goto L26;
            case 9: goto L26;
            case 10: goto L26;
            case 11: goto L26;
            case 12: goto L26;
            case 13: goto L19;
            case 14: goto L26;
            case 15: goto L26;
            case 16: goto L22;
            case 17: goto L26;
            case 18: goto L31;
            case 19: goto L22;
            case 20: goto L24;
            default: goto L22;
        };
    L22:
        r0 = 6;
        goto L31
    L26:
        r0 = 4;
        goto L31
    L27:
        r0 = 3;
        goto L31
    L24:
        if (zzgd.zza < 29) goto L4;
        r0 = 9;
        goto L31
    }
}
