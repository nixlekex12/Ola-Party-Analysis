package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzblo {
    public static final zzblp zzA = null;
    public static final zzblp zzB = null;
    public static final zzblp zzC = null;
    public static final zzblp zza = null;
    public static final zzblp zzb = null;
    public static final zzblp zzc = null;
    public static final zzblp zzd = null;
    public static final zzblp zze = null;
    public static final zzblp zzf = null;
    public static final zzblp zzg = null;
    public static final zzblp zzh = null;
    public static final zzblp zzi = null;
    public static final zzblp zzj = null;
    public static final zzblp zzk = null;
    public static final zzblp zzl = null;
    public static final zzblp zzm = null;
    public static final zzblp zzn = null;
    public static final zzbmf zzo = null;
    public static final zzblp zzp = null;
    public static final zzblp zzq = null;
    public static final zzblp zzr = null;
    public static final zzblp zzs = null;
    public static final zzblp zzt = null;
    public static final zzblp zzu = null;
    public static final zzblp zzv = null;
    public static final zzblp zzw = null;
    public static final zzblp zzx = null;
    public static final zzblp zzy = null;
    public static final zzblp zzz = null;

    static {
        zza = new zzbkm();
        zzb = new zzbko();
        zzc = new zzbkr();
        zzd = new zzblg();
        zze = new zzblh();
        zzf = new zzbks();
        zzg = new zzbli();
        zzh = new zzblj();
        zzi = new zzbkq();
        zzj = new zzblk();
        zzk = new zzbll();
        zzl = new zzcfd();
        zzm = new zzcfe();
        zzn = new zzbki();
        zzo = new zzbmf();
        zzp = new zzblm();
        zzq = new zzbln();
        zzr = new zzbkt();
        zzs = new zzbku();
        zzt = new zzbkv();
        zzu = new zzbkw();
        zzv = new zzbkx();
        zzw = new zzbky();
        zzx = new zzbkz();
        zzy = new zzbla();
        zzz = new zzblb();
        zzA = new zzblc();
        zzB = new zzble();
        zzC = new zzblf();
    }

    public static com.google.common.util.concurrent.m zza(zzchd r5, String r6) {
        Uri r0 = Uri.parse(r6);
        zzaxd r1 = r5.zzI();     // Catch: zzaxe -> L15
        zzfhs r2 = r5.zzS();     // Catch: zzaxe -> L15
        zzbeg r3 = zzbep.zzlW;     // Catch: zzaxe -> L15
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L10;
        if (r2 == null) goto L10;
        if (r1 != null) goto L8;
    L27:
    L16:
        Map r7 = new HashMap();
        if (r5.zzD() == null) goto L19;
        r7 = r5.zzD().zzax;
    L19:
        final String r8 = zzcaw.zzb(r0, r5.getContext(), r7);
        long r4 = ((Long) zzbgj.zze.zze()).longValue();
        if (r4 <= 0) goto L26;
        if (r4 > 241806202) goto L26;
        zzgfk r9 = zzgfk.zzu(r5.zzT());
        zzfxu r10 = new zzbkj();
        zzgge r11 = zzcci.zzf;
        return zzgft.zze(zzgft.zzm(zzgft.zze(r9, Throwable.class, r10, r11), new zzbkk(r8), r11), Throwable.class, new zzbkl(r8), r11);
    L26:
        return zzgft.zzh(r8);
    L8:
        if (r1.zzf(r0) == false) goto L27;
        r0 = r2.zza(r0, r5.getContext(), r5.zzF(), r5.zzi());     // Catch: zzaxe -> L15
    L10:
        if (r1 == null) goto L27;
        if (r1.zzf(r0) == false) goto L27;
        r0 = r1.zza(r0, r5.getContext(), r5.zzF(), r5.zzi());     // Catch: zzaxe -> L15
    L15:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Unable to append parameter to URL: ".concat(r6));
        goto L16
    }

    static /* synthetic */ void zzb(zzcik r16, Map r17) {
        PackageManager r2 = r16.getContext().getPackageManager();
        JSONArray r3 = new JSONObject((String) r17.get(RemoteMessageConst.DATA)).getJSONArray("intents");     // Catch: JSONException -> L53
        JSONObject r4 = new JSONObject();
        int r6 = 0;
    L7:
        if (r6 >= r3.length()) goto L51;
        JSONObject r0 = r3.getJSONObject(r6);     // Catch: JSONException -> L47
        String r7 = r0.optString("id");
        String r8 = r0.optString("u");
        String r9 = r0.optString("i");
        String r10 = r0.optString("m");
        String r11 = r0.optString("p");
        String r12 = r0.optString("c");
        String r13 = r0.optString("intent_url");
        ResolveInfo r14 = null;
        if (TextUtils.isEmpty(r13) == false) goto L67;
    L15:
        Intent r1 = null;
    L16:
        boolean r15 = true;
        if (r1 != null) goto L35;
        r1 = new Intent();
        if (TextUtils.isEmpty(r8) == true) goto L22;
        r1.setData(Uri.parse(r8));
    L22:
        if (TextUtils.isEmpty(r9) == true) goto L25;
        r1.setAction(r9);
    L25:
        if (TextUtils.isEmpty(r10) == true) goto L28;
        r1.setType(r10);
    L28:
        if (TextUtils.isEmpty(r11) == true) goto L31;
        r1.setPackage(r11);
    L31:
        if (TextUtils.isEmpty(r12) == true) goto L35;
        String[] r18 = r12.split("/", 2);
        if (r18.length != 2) goto L35;
        r1.setComponent(new ComponentName(r18[0], r18[1]));
    L35:
        Intent r19 = r1;
        r14 = r2.resolveActivity(r19, 65536);     // Catch: NullPointerException -> L38
    L40:
        if (r14 != null) goto L65;
        r15 = false;
    L65:
        r4.put(r7, r15);     // Catch: JSONException -> L45
    L50:
        r6 = r6 + 1;
    L45:
        e = move-exception;
        JSONException r20 = e;
        String r5 = "Error constructing openable urls response.";
    L49:
        com.google.android.gms.ads.internal.util.client.zzm.zzh(r5, r20);
    L38:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, r19.toString());
        goto L40
    L67:
        r1 = Intent.parseUri(r13, 0);     // Catch: URISyntaxException -> L13
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error parsing the url: ".concat(String.valueOf(r13)), e);
    L47:
        e = move-exception;
        r20 = e;
        r5 = "Error parsing the intent data.";
        goto L49
    L51:
        ((zzbok) r16).zze("openableIntents", r4);
        return;
    L53:
        ((zzbok) r16).zze("openableIntents", new JSONObject());
        return;
    L55:
        ((zzbok) r16).zze("openableIntents", new JSONObject());
    }

    public static void zzc(Map r2, zzdhi r3) {
        zzbeg r0 = zzbep.zzkL;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        if (r2.containsKey("sc") == true) goto L7;
        return;
    L7:
        if (((String) r2.get("sc")).equals("1") == false) goto L13;
        if (r3 == null) goto L14;
        r3.zzdG();
        return;
    L14:
        return;
    }
}
