package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class zzfps {
    private final String zza;
    private zzfqw zzb;
    private long zzc;
    private int zzd;

    public zzfps(String r2) {
        zzb();
        this.zza = r2;
        this.zzb = new zzfqw(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView zza() {
        return (WebView) this.zzb.get();
    }

    public final void zzb() {
        this.zzc = System.nanoTime();
        this.zzd = 1;
    }

    public void zzc() {
        this.zzb.clear();
    }

    public final void zzd(String r4, long r5) {
        if (r5 >= this.zzc) goto L5;
        return;
    L5:
        if (this.zzd == 3) goto L9;
        this.zzd = 3;
        zzfpl.zza().zzg(zza(), this.zza, r4);
        return;
    }

    public final void zze() {
        zzfpl.zza().zzc(zza(), this.zza);
    }

    public final void zzf(zzfok r4) {
        zzfpl.zza().zzd(zza(), this.zza, r4.zzb());
    }

    public final void zzg(@NonNull Date r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        JSONObject r0 = new JSONObject();
        zzfpy.zze(r0, "timestamp", Long.valueOf(r4.getTime()));
        zzfpl.zza().zzf(zza(), r0);
    }

    public final void zzh(String r4, long r5) {
        if (r5 < this.zzc) goto L6;
        this.zzd = 2;
        zzfpl.zza().zzg(zza(), this.zza, r4);
        return;
    }

    public void zzi(zzfon r2, zzfol r3) {
        zzj(r2, r3, null);
    }

    protected final void zzj(zzfon r7, zzfol r8, JSONObject r9) {
        String r2 = r7.zzh();
        JSONObject r3 = new JSONObject();
        zzfpy.zze(r3, "environment", "app");
        zzfpy.zze(r3, "adSessionType", r8.zzd());
        JSONObject r10 = new JSONObject();
        zzfpy.zze(r10, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        zzfpy.zze(r10, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        zzfpy.zze(r10, "os", "Android");
        zzfpy.zze(r3, "deviceInfo", r10);
        zzfpy.zze(r3, "deviceCategory", zzfpx.zza().toString());
        JSONArray r11 = new JSONArray();
        r11.put("clid");
        r11.put("vlid");
        zzfpy.zze(r3, "supports", r11);
        JSONObject r12 = new JSONObject();
        zzfpy.zze(r12, "partnerName", r8.zze().zzb());
        zzfpy.zze(r12, "partnerVersion", r8.zze().zzc());
        zzfpy.zze(r3, "omidNativeInfo", r12);
        JSONObject r13 = new JSONObject();
        zzfpy.zze(r13, "libraryVersion", "1.4.10-google_20240110");
        zzfpy.zze(r13, "appId", zzfpj.zzb().zza().getApplicationContext().getPackageName());
        zzfpy.zze(r3, "app", r13);
        if (r8.zzf() == null) goto L6;
        zzfpy.zze(r3, "contentUrl", r8.zzf());
    L6:
        if (r8.zzg() == null) goto L8;
        zzfpy.zze(r3, "customReferenceData", r8.zzg());
    L8:
        JSONObject r4 = new JSONObject();
        Iterator r14 = r8.zzh().iterator();
        if (r14.hasNext() == true) goto L12;
        zzfpl.zza().zzi(zza(), r2, r3, r4, r9);
        return;
    L12:
        zzfox r15 = (zzfox) r14.next();
        throw null;
    }

    public final void zzk(boolean r4) {
        if (this.zzb.get() != 0) goto L5;
        return;
    L5:
        if (true == r4) goto L7;
        String r5 = "backgrounded";
    L8:
        zzfpl.zza().zzh(zza(), this.zza, r5);
        return;
    L7:
        r5 = "foregrounded";
        goto L8
    }

    public final void zzl(float r4) {
        zzfpl.zza().zze(zza(), this.zza, r4);
    }

    final void zzm(WebView r2) {
        this.zzb = new zzfqw(r2);
    }

    public void zzn() {
    }
}
