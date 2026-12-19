package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpw extends zzfps {
    private WebView zza;
    private Long zzb;
    private final Map zzc;

    public zzfpw(String r1, Map r2, String r3) {
        super(r1);
        this.zzc = r2;
    }

    static /* bridge */ /* synthetic */ WebView zzo(zzfpw r0) {
        return r0.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfps
    public final void zzc() {
        super.zzc();
        if (this.zzb != null) goto L5;
        long r3 = 4000;
    L6:
        new Handler().postDelayed(new zzfpv(this), Math.max(4000 - r3, 2000));
        this.zza = null;
        return;
    L5:
        r3 = TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.zzb.longValue(), TimeUnit.NANOSECONDS);
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzfps
    public final void zzi(zzfon r5, zzfol r6) {
        JSONObject r0 = new JSONObject();
        Map r1 = r6.zzi();
        Iterator r2 = r1.keySet().iterator();
        if (r2.hasNext() == true) goto L6;
        zzj(r5, r6, r0);
        return;
    L6:
        zzfox r7 = (zzfox) r1.get((String) r2.next());
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzfps
    public final void zzn() {
        WebView r0 = new WebView(zzfpj.zzb().zza());
        this.zza = r0;
        r0.getSettings().setJavaScriptEnabled(true);
        this.zza.getSettings().setAllowContentAccess(false);
        this.zza.getSettings().setAllowFileAccess(false);
        this.zza.setWebViewClient(new zzfpu(this));
        zzm(this.zza);
        zzfpl.zzj(this.zza, null);
        Iterator r1 = this.zzc.keySet().iterator();
        if (r1.hasNext() == true) goto L6;
        this.zzb = Long.valueOf(System.nanoTime());
        return;
    L6:
        String r2 = (String) r1.next();
        zzfox r3 = (zzfox) this.zzc.get(r2);
        throw null;
    }
}
