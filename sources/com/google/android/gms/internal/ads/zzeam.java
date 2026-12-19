package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeam {
    private final zzcjd zza;
    private final Context zzb;
    private final VersionInfoParcel zzc;
    private final zzfho zzd;
    private final Executor zze;
    private final String zzf;
    private final zzfmn zzg;
    private final zzfid zzh;
    private final zzdux zzi;

    public zzeam(zzcjd r1, Context r2, VersionInfoParcel r3, zzfho r4, Executor r5, String r6, zzfmn r7, zzdux r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r1.zzx();
        this.zzi = r8;
    }

    private final com.google.common.util.concurrent.m zzc(final String r6, final String r7) {
        zzfmc r0 = zzfmb.zza(this.zzb, zzfmu.zzs);
        r0.zzj();
        zzbpy r1 = com.google.android.gms.ads.internal.zzu.zzf();
        zzcjd r2 = this.zza;
        zzbqh r3 = r1.zza(this.zzb, this.zzc, r2.zzz());
        zzbqb r4 = zzbqe.zza;
        final zzbpx r5 = r3.zza("google.afma.response.normalize", r4, r4);
        com.google.common.util.concurrent.m r8 = zzgft.zzn(zzgft.zzn(zzgft.zzn(zzgft.zzh(""), new zzeaj(this, r6, r7), this.zze), new zzeak(r5), this.zze), new zzeal(this), this.zze);
        zzfmm.zzb(r8, this.zzg, r0);
        return r8;
    }

    private final String zzd(String r6) {
        JSONObject r1 = new JSONObject(r6);     // Catch: JSONException -> L10
        JSONArray r2 = r1.getJSONArray("ad_types");     // Catch: JSONException -> L10
        if (r2 != null) goto L6;
    L8:
        return r1.toString();
    L6:
        if ("unknown".equals(r2.getString(0)) == false) goto L8;
        r1.put("ad_types", new JSONArray().put(this.zzf));     // Catch: JSONException -> L10
    L10:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to update the ad types for rendering. ".concat(e.toString()));
        return r6;
    }

    private static final String zze(String r2) {
        return new JSONObject(r2).optString("request_id", "");
    L6:
        return "";
    }

    public final com.google.common.util.concurrent.m zza() {
        String r0 = this.zzd.zzd.zzx;
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L52:
        com.google.android.gms.ads.internal.client.zzc r1 = this.zzd.zzd.zzs;
        if (r1 == null) goto L66;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhe)).booleanValue() == false) goto L63;
        String r2 = r1.zza;
        String r3 = r1.zzb;
        String r4 = zze(r2);
        String r5 = zze(r3);
        if (TextUtils.isEmpty(r5) == false) goto L60;
    L64:
        this.zzi.zzb().put("ridmm", "true");
        goto L66
    L60:
        if (r4.equals(r5) == false) goto L64;
        this.zza.zzo().zzf(r4);
        this.zzi.zzb().put("request_id", r4);
    L63:
        return zzc(r1.zza, zzd(r1.zzb));
    L66:
        return zzgft.zzg(new zzelj(14, "Mismatch request IDs."));
    L5:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhg)).booleanValue() == false) goto L52;
        String r6 = zze(r0);
        zzbeg r7 = zzbep.zzhr;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L15;
        if (r6.isEmpty() == false) goto L15;
        int r8 = r0.lastIndexOf("&request_id=");
        if (r8 == (-1)) goto L13;
        r6 = r0.substring(r8 + 12);
        goto L15
    L13:
        r6 = "";
    L15:
        if (TextUtils.isEmpty(r6) == true) goto L17;
        zzcjd r9 = this.zza;
        String r10 = r9.zzo().zzb(r6, this.zzi);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L48;
        zzdux r11 = this.zzi;
        if (TextUtils.isEmpty(r10) == true) goto L48;
        if (new JSONObject(r10).optString("is_gbid").equals("true") == false) goto L26;
        Boolean r12 = Boolean.TRUE;     // Catch: JSONException -> L67
    L28:
        if (r12.booleanValue() == false) goto L48;
        int r13 = r0.lastIndexOf(ContainerUtils.FIELD_DELIMITER);
        String r14 = null;
        if (r13 == (-1)) goto L33;
        String r15 = r0.substring(0, r13);
    L35:
        if (TextUtils.isEmpty(r15) == true) goto L48;
        byte[] r16 = Base64.decode(r15, 11);     // Catch: UnsupportedEncodingException -> L45
        byte[] r17 = r6.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L45
        r14 = new JSONObject(r10).getString("arek");     // Catch: JSONException -> L41 UnsupportedEncodingException -> L45
    L43:
        r0 = zzfid.zzb(r16, r17, r14, r11);     // Catch: UnsupportedEncodingException -> L45
        goto L48
    L41:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zza("Failed to get key from QueryJSONMap".concat(e.toString()));     // Catch: UnsupportedEncodingException -> L45
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "CryptoUtils.getKeyFromQueryJsonMap");     // Catch: UnsupportedEncodingException -> L45
    L45:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zza("Failed to decode the adResponse. ".concat(e.toString()));
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "PreloadedLoader.decryptAdResponseIfNecessary");
        goto L48
    L33:
        r15 = null;
    L26:
        r12 = Boolean.FALSE;
    L48:
        if (TextUtils.isEmpty(r10) == true) goto L52;
        return zzc(r0, zzd(r10));
    L17:
        return zzgft.zzg(new zzelj(15, "Invalid ad string."));
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzb(JSONObject r4) throws Exception {
        return zzgft.zzh(new zzfhf(new zzfhc(this.zzd), zzfhe.zza(new StringReader(r4.toString()), null)));
    }
}
