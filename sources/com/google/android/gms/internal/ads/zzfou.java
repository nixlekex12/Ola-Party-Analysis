package com.google.android.gms.internal.ads;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.webkit.WebViewFeature;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfou {
    private static final zzfqf zza = null;
    private final zzfow zzb;
    private final WebView zzc;
    private final HashMap zzd;
    private final zzfpi zze;

    static {
        zza = new zzfqf();
    }

    private zzfou(zzfow r2, WebView r3, boolean r4) {
        this.zzd = new HashMap();
        this.zze = new zzfpi();
        zzfqd.zza();
        this.zzb = r2;
        this.zzc = r3;
        if (WebViewFeature.a("WEB_MESSAGE_LISTENER") == false) goto L7;
        zzg();
        zzfot r5 = new zzfot(this);
        androidx.webkit.c.a(r3, "omidJsSessionService", new HashSet(Arrays.asList(new String[]{"*"})), r5);
        return;
    L7:
        throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
    }

    public static zzfou zza(zzfow r1, WebView r2, boolean r3) {
        return new zzfou(r1, r2, true);
    }

    static /* bridge */ /* synthetic */ void zzb(zzfou r1, String r2) {
        zzfoj r0 = (zzfoj) r1.zzd.get(r2);
        if (r0 == null) goto L6;
        r0.zzc();
        r1.zzd.remove(r2);
        return;
    }

    static /* bridge */ /* synthetic */ void zzc(zzfou r0) {
        r0.zzg();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* bridge */ /* synthetic */ void zzd(zzfou r5, String r6) {
        zzfoo r1 = zzfoo.zza;
        zzfor r2 = zzfor.zza;
        zzfov r3 = zzfov.zzb;
        zzfon r0 = new zzfon(zzfok.zza(r1, r2, r3, r3, false), zzfol.zzb(r5.zzb, r5.zzc, null, null), r6);
        r5.zzd.put(r6, r0);
        r0.zzd(r5.zzc);
        Iterator r7 = r5.zze.zza().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        zzfph r8 = (zzfph) r7.next();
        r0.zzb((View) r8.zzb().get(), r8.zza(), r8.zzc());
        goto L4
    L6:
        r0.zze();
    }

    private final void zzg() {
        androidx.webkit.c.h(this.zzc, "omidJsSessionService");
    }

    public final void zze(View r3, zzfoq r4, @Nullable String r5) {
        Iterator r6 = this.zzd.values().iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        ((zzfoj) r6.next()).zzb(r3, r4, "Ad overlay");
        goto L4
    L6:
        this.zze.zzb(r3, r4, "Ad overlay");
    }

    public final void zzf(zzchs r5) {
        Iterator r0 = this.zzd.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((zzfoj) r0.next()).zzc();
        goto L4
    L6:
        com.yy.base.taskexecutor.hook.h r1 = new com.yy.base.taskexecutor.hook.h("\u200bcom.google.android.gms.internal.ads.zzfou", "com.google.android.gms.internal.ads.zzfou#zzf");
        r1.schedule(new zzfos(this, r5, r1), 1000);
    }
}
