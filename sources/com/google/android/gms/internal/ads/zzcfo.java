package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzcfo implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzcfp zze;

    zzcfo(zzcfp r1, String r2, String r3, String r4, String r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap r0 = new HashMap();
        r0.put("event", "precacheCanceled");
        r0.put("src", this.zza);
        if (TextUtils.isEmpty(this.zzb) == true) goto L5;
        r0.put("cachedSrc", this.zzb);
    L5:
        String r1 = this.zzc;
        switch(r1.hashCode()) {
            case -1947652542: goto L42;
            case -1396664534: goto L39;
            case -1347010958: goto L36;
            case -918817863: goto L33;
            case -659376217: goto L30;
            case -642208130: goto L27;
            case -354048396: goto L24;
            case -32082395: goto L21;
            case 3387234: goto L18;
            case 96784904: goto L15;
            case 580119100: goto L12;
            case 725497484: goto L9;
            default: goto L44;
        };
    L44:
        byte r2 = -1;
    L45:
        String r3 = "internal";
        switch(r2) {
            case 0: goto L51;
            case 1: goto L51;
            case 2: goto L51;
            case 3: goto L51;
            case 4: goto L51;
            case 5: goto L51;
            case 6: goto L50;
            case 7: goto L50;
            case 8: goto L49;
            case 9: goto L49;
            case 10: goto L48;
            case 11: goto L48;
            default: goto L51;
        };
    L48:
        r3 = "policy";
        goto L51
    L49:
        r3 = "network";
        goto L51
    L50:
        r3 = "io";
    L51:
        r0.put("type", r3);
        r0.put("reason", this.zzc);
        if (TextUtils.isEmpty(this.zzd) == true) goto L54;
        r0.put(CrashHianalyticsData.MESSAGE, this.zzd);
    L54:
        zzcfp.zze(this.zze, "onPrecacheEvent", r0);
        return;
    L9:
        if (r1.equals("noCacheDir") == false) goto L44;
        r2 = 7;
        goto L45
    L12:
        if (r1.equals("expireFailed") == false) goto L44;
        r2 = 6;
        goto L45
    L15:
        if (r1.equals("error") == false) goto L44;
        r2 = 1;
        goto L45
    L18:
        if (r1.equals("noop") == false) goto L44;
        r2 = 4;
        goto L45
    L21:
        if (r1.equals("externalAbort") == false) goto L44;
        r2 = 10;
        goto L45
    L24:
        if (r1.equals("sizeExceeded") == false) goto L44;
        r2 = 11;
        goto L45
    L27:
        if (r1.equals("playerFailed") == false) goto L44;
        r2 = 5;
        goto L45
    L30:
        if (r1.equals("contentLengthMissing") == false) goto L44;
        r2 = 0;
        goto L45
    L33:
        if (r1.equals("downloadTimeout") == false) goto L44;
        r2 = 9;
        goto L45
    L36:
        if (r1.equals("inProgress") == false) goto L44;
        r2 = 2;
        goto L45
    L39:
        if (r1.equals("badUrl") == false) goto L44;
        r2 = 8;
        goto L45
    L42:
        if (r1.equals("interrupted") == false) goto L44;
        r2 = 3;
        goto L45
    }
}
