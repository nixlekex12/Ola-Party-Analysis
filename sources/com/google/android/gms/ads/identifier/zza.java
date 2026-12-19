package com.google.android.gms.ads.identifier;

import android.net.Uri;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zza extends Thread {
    final /* synthetic */ Map zza;

    zza(AdvertisingIdClient r1, Map r2) {
        this.zza = r2;
        super("\u200bcom.google.android.gms.ads.identifier.zza");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map r0 = this.zza;
        Uri.Builder r1 = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        Iterator r2 = r0.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        String r3 = (String) r2.next();
        r1.appendQueryParameter(r3, (String) r0.get(r3));
        goto L4
    L6:
        zzc.zza(r1.build().toString());
    }
}
