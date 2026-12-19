package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbqy {
    public final String zza;
    public final String zzb;
    public final List zzc;
    public final String zzd;
    public final String zze;
    public final List zzf;
    public final List zzg;
    public final List zzh;
    public final List zzi;
    public final List zzj;
    public final String zzk;
    public final List zzl;
    public final List zzm;
    public final List zzn;
    public final String zzo;
    public final String zzp;

    @Nullable
    public final String zzq;

    @Nullable
    public final String zzr;
    public final String zzs;

    @Nullable
    public final List zzt;
    public final String zzu;

    @Nullable
    public final String zzv;

    public zzbqy(JSONObject r5) throws JSONException {
        this.zzb = r5.optString("id");
        JSONArray r0 = r5.getJSONArray("adapters");
        ArrayList r1 = new ArrayList(r0.length());
        int r2 = 0;
    L4:
        if (r2 >= r0.length()) goto L6;
        r1.add(r0.getString(r2));
        r2 = r2 + 1;
        goto L4
    L6:
        this.zzc = Collections.unmodifiableList(r1);
        this.zzd = r5.optString("allocation_id", null);
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzf = zzbra.zza(r5, "clickurl");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzg = zzbra.zza(r5, "imp_urls");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzh = zzbra.zza(r5, "downloaded_imp_urls");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzj = zzbra.zza(r5, "fill_urls");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzl = zzbra.zza(r5, "video_start_urls");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzn = zzbra.zza(r5, "video_complete_urls");
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzm = zzbra.zza(r5, "video_reward_urls");
        this.zzo = r5.optString(CommonCode.MapKey.TRANSACTION_ID);
        this.zzp = r5.optString("valid_from_timestamp");
        JSONObject r3 = r5.optJSONObject("ad");
        if (r3 == null) goto L9;
        com.google.android.gms.ads.internal.zzu.zzg();
        List r4 = zzbra.zza(r3, "manual_impression_urls");
    L10:
        this.zzi = r4;
        if (r3 == null) goto L13;
        String r6 = r3.toString();
    L14:
        this.zza = r6;
        JSONObject r7 = r5.optJSONObject(RemoteMessageConst.DATA);
        if (r7 == null) goto L17;
        String r8 = r7.toString();
    L18:
        this.zzk = r8;
        if (r7 == null) goto L21;
        String r9 = r7.optString("class_name");
    L22:
        this.zze = r9;
        this.zzq = r5.optString("html_template", null);
        this.zzr = r5.optString("ad_base_url", null);
        JSONObject r10 = r5.optJSONObject("assets");
        if (r10 == null) goto L25;
        String r11 = r10.toString();
    L26:
        this.zzs = r11;
        com.google.android.gms.ads.internal.zzu.zzg();
        this.zzt = zzbra.zza(r5, "template_ids");
        JSONObject r12 = r5.optJSONObject("ad_loader_options");
        if (r12 == null) goto L29;
        String r13 = r12.toString();
    L30:
        this.zzu = r13;
        this.zzv = r5.optString("response_type", null);
        r5.optLong("ad_network_timeout_millis", -1);
        return;
    L29:
        r13 = null;
        goto L30
    L25:
        r11 = null;
        goto L26
    L21:
        r9 = null;
        goto L22
    L17:
        r8 = null;
        goto L18
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    }
}
