package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbxx {
    private final List zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final boolean zze;
    private final boolean zzf;
    private final String zzg;
    private final String zzh;
    private final String zzi;
    private final int zzj;
    private final JSONObject zzk;
    private final String zzl;
    private final String zzm;
    private final long zzn;
    private final long zzo;

    public zzbxx(JSONObject r3) {
        this.zzi = r3.optString(RemoteMessageConst.Notification.URL);
        this.zzb = r3.optString("base_uri");
        this.zzc = r3.optString("post_parameters");
        this.zze = zzm(r3.optString("drt_include"));
        this.zzf = zzm(r3.optString("cookies_include", "true"));
        this.zzg = r3.optString("request_id");
        this.zzd = r3.optString("type");
        String r0 = r3.optString("errors");
        if (r0 != null) goto L5;
        List r1 = null;
    L6:
        this.zza = r1;
        int r2 = 1;
        if (r3.optInt("valid", 0) != 1) goto L9;
        r2 = -2;
    L9:
        this.zzj = r2;
        this.zzh = r3.optString("fetched_ad");
        r3.optBoolean("render_test_ad_label");
        JSONObject r4 = r3.optJSONObject("preprocessor_flags");
        if (r4 != null) goto L12;
        r4 = new JSONObject();
    L12:
        this.zzk = r4;
        this.zzl = r3.optString("analytics_query_ad_event_id");
        r3.optBoolean("is_analytics_logging_enabled");
        this.zzm = r3.optString("pool_key");
        this.zzn = zzl(r3.optString("start_time")).longValue();
        this.zzo = zzl(r3.optString("end_time")).longValue();
        return;
    L5:
        r1 = Arrays.asList(r0.split(","));
        goto L6
    }

    private static Long zzl(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return -1L;
    L8:
        return Long.valueOf(r3);
    L7:
        return -1L;
    }

    private static boolean zzm(String r3) {
        if (r3 != null) goto L5;
    L10:
        return false;
    L5:
        if (r3.equals("1") == false) goto L7;
        return true;
    L7:
        if (r3.equals("true") == false) goto L10;
        return true;
    }

    public final int zza() {
        return this.zzj;
    }

    public final long zzb() {
        return this.zzo;
    }

    public final long zzc() {
        return this.zzn;
    }

    public final String zzd() {
        return this.zzb;
    }

    public final String zze() {
        return this.zzm;
    }

    public final String zzf() {
        return this.zzc;
    }

    public final String zzg() {
        return this.zzi;
    }

    public final List zzh() {
        return this.zza;
    }

    public final JSONObject zzi() {
        return this.zzk;
    }

    public final boolean zzj() {
        return this.zzf;
    }

    public final boolean zzk() {
        return this.zze;
    }
}
