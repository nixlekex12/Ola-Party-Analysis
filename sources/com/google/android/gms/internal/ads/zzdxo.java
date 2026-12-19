package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdxo implements zzczo, zzdcg, zzdbd {
    private final zzdya zza;
    private final String zzb;
    private final String zzc;
    private int zzd;
    private zzdxn zze;
    private zzcze zzf;
    private com.google.android.gms.ads.internal.client.zze zzg;
    private String zzh;
    private String zzi;
    private String zzj;
    private JSONObject zzk;
    private JSONObject zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;

    zzdxo(zzdya r2, zzfho r3, String r4) {
        this.zzh = "";
        this.zzi = "";
        this.zzj = "";
        this.zza = r2;
        this.zzc = r4;
        this.zzb = r3.zzf;
        this.zze = zzdxn.zza;
    }

    private static JSONObject zzh(com.google.android.gms.ads.internal.client.zze r3) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("errorDomain", r3.zzc);
        r0.put("errorCode", r3.zza);
        r0.put("errorDescription", r3.zzb);
        com.google.android.gms.ads.internal.client.zze r4 = r3.zzd;
        if (r4 != null) goto L5;
        JSONObject r5 = null;
    L6:
        r0.put("underlyingError", r5);
        return r0;
    L5:
        r5 = zzh(r4);
        goto L6
    }

    private final JSONObject zzi(zzcze r8) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("winningAdapterClassName", r8.zzg());
        r0.put("responseSecsSinceEpoch", r8.zzc());
        r0.put("responseId", r8.zzi());
        zzbeg r1 = zzbep.zzjl;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L8;
        String r2 = r8.zzd();
        if (TextUtils.isEmpty(r2) == true) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Bidding data: ".concat(String.valueOf(r2)));
        r0.put("biddingData", new JSONObject(r2));
    L8:
        if (TextUtils.isEmpty(this.zzh) == true) goto L11;
        r0.put("adRequestUrl", this.zzh);
    L11:
        if (TextUtils.isEmpty(this.zzi) == true) goto L14;
        r0.put("postBody", this.zzi);
    L14:
        if (TextUtils.isEmpty(this.zzj) == true) goto L16;
        r0.put("adResponseBody", this.zzj);
    L16:
        Object r3 = this.zzk;
        if (r3 == null) goto L19;
        r0.put("adResponseHeaders", r3);
    L19:
        Object r4 = this.zzl;
        if (r4 == null) goto L22;
        r0.put("transactionExtras", r4);
    L22:
        zzbeg r5 = zzbep.zzjo;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L25;
        r0.put("hasExceededMemoryLimit", this.zzo);
    L25:
        JSONArray r6 = new JSONArray();
        Iterator r9 = r8.zzj().iterator();
    L27:
        if (r9.hasNext() == false) goto L36;
        com.google.android.gms.ads.internal.client.zzu r7 = (com.google.android.gms.ads.internal.client.zzu) r9.next();
        JSONObject r10 = new JSONObject();
        r10.put("adapterClassName", r7.zza);
        r10.put("latencyMillis", r7.zzb);
        zzbeg r11 = zzbep.zzjm;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r11)).booleanValue() == false) goto L31;
        r10.put("credentials", com.google.android.gms.ads.internal.client.zzay.zzb().zzi(r7.zzd));
    L31:
        com.google.android.gms.ads.internal.client.zze r12 = r7.zzc;
        if (r12 != null) goto L34;
        JSONObject r13 = null;
    L35:
        r10.put("error", r13);
        r6.put(r10);
        goto L27
    L34:
        r13 = zzh(r12);
        goto L35
    L36:
        r0.put("adNetworks", r6);
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzdbd
    public final void zza(zzcup r2) {
        if (this.zza.zzq() == false) goto L10;
        this.zzf = r2.zzl();
        this.zze = zzdxn.zzb;
        zzbeg r3 = zzbep.zzjs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L9;
        this.zza.zzf(this.zzb, this);
        return;
    L9:
        return;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final JSONObject zzd() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("state", this.zze);
        r0.put("format", zzfgt.zza(this.zzd));
        zzbeg r1 = zzbep.zzjs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L7;
        r0.put("isOutOfContext", this.zzm);
        if (this.zzm == false) goto L7;
        r0.put("shown", this.zzn);
    L7:
        zzcze r2 = this.zzf;
        JSONObject r3 = null;
        if (r2 == null) goto L10;
        r3 = zzi(r2);
    L17:
        r0.put("responseInfo", r3);
        return r0;
    L10:
        com.google.android.gms.ads.internal.client.zze r4 = this.zzg;
        if (r4 == null) goto L17;
        IBinder r5 = r4.zze;
        if (r5 == null) goto L17;
        zzcze r6 = (zzcze) r5;
        r3 = zzi(r6);
        if (r6.zzj().isEmpty() == false) goto L17;
        JSONArray r7 = new JSONArray();
        r7.put(zzh(this.zzg));
        r3.put("errors", r7);
        goto L17
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final void zzdB(com.google.android.gms.ads.internal.client.zze r2) {
        if (this.zza.zzq() == false) goto L10;
        this.zze = zzdxn.zzc;
        this.zzg = r2;
        zzbeg r3 = zzbep.zzjs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L9;
        this.zza.zzf(this.zzb, this);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r2) {
        zzbeg r3 = zzbep.zzjs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L5;
        return;
    L5:
        if (this.zza.zzq() == false) goto L9;
        this.zza.zzf(this.zzb, this);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdo(zzfhf r4) {
        if (this.zza.zzq() == false) goto L38;
        int r1 = 0;
        if (r4.zzb.zza.isEmpty() == true) goto L9;
        this.zzd = ((zzfgt) r4.zzb.zza.get(0)).zzb;
    L9:
        if (TextUtils.isEmpty(r4.zzb.zzb.zzk) == true) goto L12;
        this.zzh = r4.zzb.zzb.zzk;
    L12:
        if (TextUtils.isEmpty(r4.zzb.zzb.zzl) == true) goto L15;
        this.zzi = r4.zzb.zzb.zzl;
    L15:
        if (r4.zzb.zzb.zzo.length() <= 0) goto L18;
        this.zzl = r4.zzb.zzb.zzo;
    L18:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjo)).booleanValue() == true) goto L20;
        return;
    L20:
        if (this.zza.zzs() == true) goto L24;
        this.zzo = true;
        return;
    L24:
        if (TextUtils.isEmpty(r4.zzb.zzb.zzm) == true) goto L27;
        this.zzj = r4.zzb.zzb.zzm;
    L27:
        if (r4.zzb.zzb.zzn.length() <= 0) goto L29;
        this.zzk = r4.zzb.zzb.zzn;
    L29:
        zzdya r5 = this.zza;
        JSONObject r0 = this.zzk;
        if (r0 == null) goto L33;
        r1 = r0.toString().length();
    L33:
        if (TextUtils.isEmpty(this.zzj) == true) goto L35;
        r1 = r1 + this.zzj.length();
    L35:
        r5.zzk(r1);
        return;
    }

    public final void zze() {
        this.zzm = true;
    }

    public final void zzf() {
        this.zzn = true;
    }

    public final boolean zzg() {
        if (this.zze == zzdxn.zza) goto L6;
        return true;
    L6:
        return false;
    }
}
