package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcij {
    private final zzcik zza;
    private final zzcii zzb;

    public zzcij(zzcik r1, zzcii r2) {
        this.zzb = r2;
        this.zza = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.zzcik, com.google.android.gms.internal.ads.zzciq] */
    @JavascriptInterface
    public String getClickSignals(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L7;
        String r6 = "Click string is empty, not proceeding.";
    L5:
        com.google.android.gms.ads.internal.util.zze.zza(r6);
        return "";
    L7:
        ?? r0 = this.zza;
        zzaxd r2 = r0.zzI();
        if (r2 != null) goto L10;
        r6 = "Signal utils is empty, ignoring.";
        goto L5
    L10:
        zzawz r3 = r2.zzc();
        if (r3 != null) goto L14;
        r6 = "Signals object is empty, ignoring.";
        goto L5
    L14:
        if (r0.getContext() != null) goto L16;
        r6 = "Context is null, ignoring.";
        goto L5
    L16:
        zzcik r1 = this.zza;
        Context r4 = r1.getContext();
        Activity r7 = r1.zzi();
        return r3.zzf(r4, r5, (View) r1, r7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.zzcik, com.google.android.gms.internal.ads.zzciq] */
    @JavascriptInterface
    public String getViewSignals() {
        ?? r0 = this.zza;
        zzaxd r1 = r0.zzI();
        if (r1 != null) goto L7;
        String r2 = "Signal utils is empty, ignoring.";
    L5:
        com.google.android.gms.ads.internal.util.zze.zza(r2);
        return "";
    L7:
        zzawz r3 = r1.zzc();
        if (r3 != null) goto L11;
        r2 = "Signals object is empty, ignoring.";
        goto L5
    L11:
        if (r0.getContext() != null) goto L13;
        r2 = "Context is null, ignoring.";
        goto L5
    L13:
        zzcik r4 = this.zza;
        Context r5 = r4.getContext();
        Activity r6 = r4.zzi();
        return r3.zzh(r5, (View) r4, r6);
    }

    @JavascriptInterface
    public void notify(final String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("URL is empty, ignoring message");
        return;
    L6:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcih(this, r3));
    }

    final /* synthetic */ void zza(String r2) {
        Uri r3 = Uri.parse(r2);
        zzchl r0 = ((zzcic) this.zzb.zza).zzaO();
        if (r0 != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
        return;
    L6:
        r0.zzj(r3);
    }
}
