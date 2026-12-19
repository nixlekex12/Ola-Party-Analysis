package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdnn {
    private final zzdsd zza;
    private final zzdqs zzb;
    private ViewTreeObserver.OnScrollChangedListener zzc;

    public zzdnn(zzdsd r1, zzdqs r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    private static final int zzf(Context r0, String r1, int r2) {
        r2 = Integer.parseInt(r1);     // Catch: NumberFormatException -> L5
    L3:
        com.google.android.gms.ads.internal.client.zzay.zzb();
        return com.google.android.gms.ads.internal.util.client.zzf.zzy(r0, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View zza(@NonNull final View r10, @NonNull final WindowManager r11) throws zzchp {
        zzchd r0 = this.zza.zza(com.google.android.gms.ads.internal.client.zzq.zzc(), null, null);
        View r1 = (View) r0;
        r1.setVisibility(4);
        r1.setContentDescription("policy_validator");
        r0.zzag("/sendMessageToSdk", new zzdnh(this));
        r0.zzag("/hideValidatorOverlay", new zzdni(this, r11, r10));
        r0.zzag("/open", new zzbmb(null, null, null, null, null));
        WeakReference r2 = new WeakReference(r0);
        zzblp r3 = new zzdnj(this, r10, r11);
        this.zzb.zzm(r2, "/loadNativeAdPolicyViolations", r3);
        WeakReference r12 = new WeakReference(r0);
        zzblp r13 = new zzdnk();
        this.zzb.zzm(r12, "/showValidatorOverlay", r13);
        return (View) r0;
    }

    final /* synthetic */ void zzb(zzchd r2, Map r3) {
        this.zzb.zzj("sendMessageToNativeJs", r3);
    }

    final /* synthetic */ void zzc(WindowManager r2, View r3, zzchd r4, Map r5) {
        com.google.android.gms.ads.internal.util.client.zzm.zze("Hide native ad policy validator overlay.");
        r4.zzF().setVisibility(8);
        if (r4.zzF().getWindowToken() == null) goto L5;
        r2.removeView(r4.zzF());
    L5:
        r4.destroy();
        ViewTreeObserver r6 = r3.getViewTreeObserver();
        if (this.zzc == null) goto L12;
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.isAlive() == false) goto L14;
        r6.removeOnScrollChangedListener(this.zzc);
        return;
    L14:
        return;
    }

    final /* synthetic */ void zzd(Map r1, boolean r2, int r3, String r4, String r5) {
        HashMap r6 = new HashMap();
        r6.put("messageType", "validatorHtmlLoaded");
        r6.put("id", (String) r1.get("id"));
        this.zzb.zzj("sendMessageToNativeJs", r6);
    }

    final /* synthetic */ void zze(final View r12, final WindowManager r13, final zzchd r14, final Map r15) {
        r14.zzN().zzB(new zzdnm(this, r15));
        if (r15 == null) goto L31;
        Context r0 = r12.getContext();
        String r1 = (String) r15.get("validator_width");
        zzbeg r2 = zzbep.zzig;
        int r3 = zzf(r0, r1, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue());
        String r4 = (String) r15.get("validator_height");
        zzbeg r5 = zzbep.zzih;
        int r6 = zzf(r0, r4, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).intValue());
        int r7 = zzf(r0, (String) r15.get("validator_x"), 0);
        int r8 = zzf(r0, (String) r15.get("validator_y"), 0);
        r14.zzaj(zzcix.zzb(r3, r6));
        WebSettings r9 = r14.zzG().getSettings();     // Catch: NullPointerException -> L8
        zzbeg r10 = zzbep.zzii;     // Catch: NullPointerException -> L8
        r9.setUseWideViewPort(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue());     // Catch: NullPointerException -> L8
        WebSettings r11 = r14.zzG().getSettings();     // Catch: NullPointerException -> L8
        zzbeg r16 = zzbep.zzij;     // Catch: NullPointerException -> L8
        r11.setLoadWithOverviewMode(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r16)).booleanValue());     // Catch: NullPointerException -> L8
    L9:
        final WindowManager.LayoutParams r17 = com.google.android.gms.ads.internal.util.zzbz.zzb();
        r17.x = r7;
        r17.y = r8;
        r13.updateViewLayout(r14.zzF(), r17);
        final String r18 = (String) r15.get("orientation");
        Rect r19 = new Rect();
        if (r12.getGlobalVisibleRect(r19) == true) goto L13;
    L24:
        String r110 = (String) r15.get("overlay_url");
        if (TextUtils.isEmpty(r110) == true) goto L30;
        r14.loadUrl(r110);
        return;
    L30:
        return;
    L13:
        if ("1".equals(r18) == false) goto L15;
    L18:
        int r20 = r19.bottom;
    L19:
        final int r21 = r20 - r8;
        this.zzc = new zzdnl(r12, r14, r18, r17, r21, r13);
        ViewTreeObserver r111 = r12.getViewTreeObserver();
        if (r111 == null) goto L24;
        if (r111.isAlive() == false) goto L24;
        r111.addOnScrollChangedListener(this.zzc);
        goto L24
    L15:
        if ("2".equals(r18) == true) goto L18;
        r20 = r19.top;
        goto L19
    }
}
