package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.internal.ads.zzfiq;

/* JADX INFO: loaded from: classes2.dex */
final class zzn extends WebViewClient {
    final /* synthetic */ zzt zza;

    zzn(zzt r1) {
        this.zza = r1;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r2, WebResourceRequest r3, WebResourceError r4) {
        zzt r5 = this.zza;
        if (zzt.zzh(r5) != null) goto L17;
    L8:
        zzt r6 = this.zza;
        if (zzt.zzh(r6) == null) goto L19;
        zzt.zzh(r6).zze(0);     // Catch: RemoteException -> L12
        return;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        return;
    L19:
        return;
    L17:
        zzt.zzh(r5).zzf(zzfiq.zzd(1, null, null));     // Catch: RemoteException -> L6
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L8
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView r6, String r7) {
        if (r7.startsWith(this.zza.zzq()) == false) goto L6;
        return false;
    L6:
        if (r7.startsWith("gmsg://noAdLoaded") == false) goto L22;
        zzt r8 = this.zza;
        if (zzt.zzh(r8) != null) goto L66;
    L13:
        zzt r9 = this.zza;
        if (zzt.zzh(r9) != null) goto L60;
    L19:
        this.zza.zzV(0);
        return true;
    L60:
        zzt.zzh(r9).zze(3);     // Catch: RemoteException -> L17
    L17:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L19
    L66:
        zzt.zzh(r8).zzf(zzfiq.zzd(3, null, null));     // Catch: RemoteException -> L11
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L13
    L22:
        if (r7.startsWith("gmsg://scriptLoadFailed") == false) goto L38;
        zzt r10 = this.zza;
        if (zzt.zzh(r10) != null) goto L68;
    L29:
        zzt r11 = this.zza;
        if (zzt.zzh(r11) != null) goto L62;
    L35:
        this.zza.zzV(0);
        return true;
    L62:
        zzt.zzh(r11).zze(0);     // Catch: RemoteException -> L33
    L33:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L35
    L68:
        zzt.zzh(r10).zzf(zzfiq.zzd(1, null, null));     // Catch: RemoteException -> L27
    L27:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L29
    L38:
        if (r7.startsWith("gmsg://adResized") == false) goto L48;
        zzt r12 = this.zza;
        if (zzt.zzh(r12) != null) goto L64;
    L45:
        int r13 = this.zza.zzb(r7);
        this.zza.zzV(r13);
        return true;
    L64:
        zzt.zzh(r12).zzi();     // Catch: RemoteException -> L43
    L43:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L45
    L48:
        if (r7.startsWith("gmsg://") == false) goto L50;
        return true;
    L50:
        zzt r14 = this.zza;
        if (zzt.zzh(r14) != null) goto L58;
    L56:
        String r15 = zzt.zzo(this.zza, r7);
        zzt.zzw(this.zza, r15);
        return true;
    L58:
        zzt.zzh(r14).zzc();     // Catch: RemoteException -> L54
        zzt.zzh(this.zza).zzh();     // Catch: RemoteException -> L54
    L54:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzl("#007 Could not call remote method.", e);
        goto L56
    }
}
