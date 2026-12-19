package com.google.android.gms.internal.ads;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class zzcil extends zzchl {
    public zzcil(zzchd r8, zzbdm r9, boolean r10, @Nullable zzegk r11) {
        super(r8, r9, r10, new zzbui(r8, r8.zzE(), new zzbdx(r8.getContext())), null, r11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    protected final WebResourceResponse zzS(WebView r3, String r4, @Nullable Map r5) {
        if ((r3 instanceof zzchd) == true) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Tried to intercept request from a WebView that wasn't an AdWebView.");
        return null;
    L6:
        zzchd r6 = (zzchd) r3;
        zzcaf r0 = this.zza;
        if (r0 == null) goto L9;
        r0.zzd(r4, r5, 1);
    L9:
        zzftu.zza();
        zzftz r1 = zzftz.zza;
        if ("mraid.js".equalsIgnoreCase(new File(r4).getName()) == true) goto L16;
        if (r5 != null) goto L14;
        r5 = Collections.emptyMap();
    L14:
        return super.zzc(r4, r5);
    L16:
        if (r6.zzN() == null) goto L19;
        r6.zzN().zzF();
    L19:
        if (r6.zzO().zzi() == false) goto L23;
        zzbeg r7 = zzbep.zzN;
    L21:
        String r8 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7);
        com.google.android.gms.ads.internal.zzu.zzp();
        return com.google.android.gms.ads.internal.util.zzt.zzx(r6.getContext(), r6.zzn().afmaVersion, r8);
    L23:
        if (r6.zzaF() == false) goto L25;
        r7 = zzbep.zzM;
        goto L21
    L25:
        r7 = zzbep.zzL;
        goto L21
    }
}
