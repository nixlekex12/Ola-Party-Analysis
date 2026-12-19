package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.webkit.WebViewFeature;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzduj implements zzdcg, zzdaz, zzczo, zzdhu {
    private final zzdux zza;
    private final zzdvh zzb;

    public zzduj(zzdux r1, zzdvh r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    private final void zzc(@Nullable Bundle r8) {
        if (r8 == null) goto L10;
        Iterator<String> r0 = r8.keySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        String r1 = r0.next();
        long r2 = r8.getLong(r1);
        if (r2 < 0) goto L6;
        this.zza.zzc(r1, String.valueOf(r2));
        goto L6
    L16:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzd(Bundle r11, zzgbc r12) {
        int r0 = r12.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L10;
        zzdum r2 = (zzdum) r12.get(r1);
        long r6 = r11.getLong(r2.zza().zza(), -1);
        long r3 = r11.getLong(r2.zzb().zza(), -1);
        if (r6 <= 0) goto L9;
        if (r3 <= 0) goto L9;
        this.zza.zzc(r2.zzc(), String.valueOf(r3 - r6));
    L9:
        r1 = r1 + 1;
        goto L3
    L10:
        zzc(r11.getBundle("client_sig_latency_key"));
        zzc(r11.getBundle("gms_sig_latency_key"));
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final void zzdB(com.google.android.gms.ads.internal.client.zze r4) {
        this.zza.zzb().put("action", "ftl");
        String r0 = String.valueOf(r4.zza);
        this.zza.zzc("ftl", r0);
        this.zza.zzc("ed", r4.zzc);
        zzdux r5 = this.zza;
        this.zzb.zzf(r5.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r2) {
        this.zza.zze(r2.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdo(zzfhf r2) {
        this.zza.zzd(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdhu
    public final void zze(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzax r7) {
        zzbeg r0 = zzbep.zzhj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
        return;
    L6:
        if (r7 != null) goto L11;
        this.zza.zzb().put("action", "sgs");
        Map r8 = this.zza.zzb();
        String r1 = "request_id";
        String r2 = "-1";
    L8:
        r8.put(r1, r2);
    L9:
        this.zzb.zzf(this.zza.zzb());
        return;
    L11:
        zzbxu r3 = r7.zzc;
        zzbeg r4 = zzbep.zzcd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L33;
        if (r3 == null) goto L33;
        Bundle r5 = r3.zzm;
        if (r5 == null) goto L33;
        r5.putLong(zzdul.zzn.zza(), com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());
        zzd(r5, zzdum.zza);
    L33:
        JSONObject r6 = new JSONObject(r7.zzb);     // Catch: JSONException -> L32
        this.zza.zzb().put("action", "sgs");
        Map r9 = this.zza.zzb();
        zzbeg r10 = zzbep.zzjG;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue() == true) goto L35;
    L28:
        String r11 = "na";
    L29:
        r9.put("tpc", r11);
        zzbxu r12 = r7.zzc;
        if (r12 == null) goto L9;
        this.zza.zze(r12.zza);
        goto L9
    L35:
        if (r6.getJSONObject("extras").getBoolean("accept_3p_cookie") == false) goto L24;
        r11 = "1";
        goto L29
    L24:
        r11 = "0";
    L26:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error retrieving JSONObject from the requestJson, ", e);
    L32:
        this.zza.zzb().put("action", "sgf");
        r8 = this.zza.zzb();
        r1 = "sgf_reason";
        r2 = "request_invalid";
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzdhu
    public final void zzf(@Nullable String r4) {
        zzbeg r0 = zzbep.zzhj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        this.zza.zzb().put("action", "sgf");
        this.zza.zzc("sgf_reason", r4);
        this.zzb.zzf(this.zza.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final void zzs() {
        this.zza.zzb().put("action", "loaded");
        zzbeg r0 = zzbep.zzcd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        this.zza.zza().putLong(zzdul.zzn.zza(), com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());
        zzd(this.zza.zza(), zzdum.zzb);
    L5:
        zzbeg r1 = zzbep.zzmB;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L12;
        zzdux r2 = this.zza;
        if (true == WebViewFeature.a("MUTE_AUDIO")) goto L10;
        String r3 = "0";
    L11:
        r2.zzb().put("mafe", r3);
        goto L12
    L10:
        r3 = "1";
    L12:
        this.zzb.zzf(this.zza.zzb());
    }
}
