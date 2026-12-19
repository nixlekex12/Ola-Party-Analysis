package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbmi implements zzblp {
    private final Context zza;

    public zzbmi(Context r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r3, Map r4) {
        if (r4.containsKey("text") == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty((CharSequence) r4.get("text")) == true) goto L18;
        com.google.android.gms.ads.internal.util.zze.zza("Opening Share Sheet with text: ".concat(String.valueOf((String) r4.get("text"))));
        Intent r0 = new Intent();
        r0.setAction("android.intent.action.SEND");
        r0.setType("text/plain");
        r0.putExtra("android.intent.extra.TEXT", (String) r4.get("text"));
        if (r4.containsKey("title") == false) goto L15;
        r0.putExtra("android.intent.extra.TITLE", (String) r4.get("title"));
    L15:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: RuntimeException -> L12
        com.google.android.gms.ads.internal.util.zzt.zzT(this.zza, r0);     // Catch: RuntimeException -> L12
        return;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to open Share Sheet", e);
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "ShareSheetGmsgHandler.onGmsg");
        return;
    }
}
