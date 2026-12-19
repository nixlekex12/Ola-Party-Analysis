package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdow {
    private final Context zza;
    private final zzdof zzb;
    private final zzaxd zzc;
    private final VersionInfoParcel zzd;
    private final com.google.android.gms.ads.internal.zza zze;
    private final zzbdm zzf;
    private final Executor zzg;
    private final zzbhk zzh;
    private final zzdpo zzi;
    private final zzdsd zzj;
    private final ScheduledExecutorService zzk;
    private final zzdqy zzl;
    private final zzdvc zzm;
    private final zzfoe zzn;
    private final zzefz zzo;
    private final zzegk zzp;
    private final zzfhs zzq;

    public zzdow(Context r3, zzdof r4, zzaxd r5, VersionInfoParcel r6, com.google.android.gms.ads.internal.zza r7, zzbdm r8, Executor r9, zzfho r10, zzdpo r11, zzdsd r12, ScheduledExecutorService r13, zzdvc r14, zzfoe r15, zzefz r16, zzdqy r17, zzegk r18, zzfhs r19) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10.zzi;
        this.zzi = r11;
        this.zzj = r12;
        this.zzk = r13;
        this.zzm = r14;
        this.zzn = r15;
        this.zzo = r16;
        this.zzl = r17;
        this.zzp = r18;
        this.zzq = r19;
    }

    @Nullable
    public static final com.google.android.gms.ads.internal.client.zzel zzi(JSONObject r1) {
        JSONObject r2 = r1.optJSONObject("mute");
        if (r2 == null) goto L11;
        JSONObject r3 = r2.optJSONObject("default_reason");
        if (r3 != null) goto L8;
        return null;
    L8:
        return zzr(r3);
    L11:
        return null;
    }

    public static final List zzj(JSONObject r3) {
        JSONObject r4 = r3.optJSONObject("mute");
        if (r4 == null) goto L5;
        JSONArray r5 = r4.optJSONArray("reasons");
        if (r5 == null) goto L21;
        if (r5.length() <= 0) goto L21;
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L13:
        if (r1 >= r5.length()) goto L19;
        com.google.android.gms.ads.internal.client.zzel r2 = zzr(r5.optJSONObject(r1));
        if (r2 == null) goto L17;
        r0.add(r2);
    L17:
        r1 = r1 + 1;
        goto L13
    L19:
        return zzgbc.zzk(r0);
    L21:
        return zzgbc.zzm();
    L5:
        return zzgbc.zzm();
    }

    private final com.google.android.gms.ads.internal.client.zzq zzk(int r4, int r5) {
        if (r4 != 0) goto L8;
        if (r5 == 0) goto L6;
        r4 = 0;
        goto L8
    L6:
        return com.google.android.gms.ads.internal.client.zzq.zzc();
    L8:
        return new com.google.android.gms.ads.internal.client.zzq(this.zza, new AdSize(r4, r5));
    }

    private static com.google.common.util.concurrent.m zzl(com.google.common.util.concurrent.m r2, Object r3) {
        final Object r0 = null;
        return zzgft.zzf(r2, Exception.class, new zzdou(r0), zzcci.zzf);
    }

    private static com.google.common.util.concurrent.m zzm(boolean r0, final com.google.common.util.concurrent.m r1, Object r2) {
        if (r0 == false) goto L5;
        return zzgft.zzn(r1, new zzdov(r1), zzcci.zzf);
    L5:
        return zzl(r1, null);
    }

    private final com.google.common.util.concurrent.m zzn(@Nullable JSONObject r13, boolean r14) {
        if (r13 == null) goto L5;
        final String r3 = r13.optString(RemoteMessageConst.Notification.URL);
        if (TextUtils.isEmpty(r3) == true) goto L9;
        final double r8 = r13.optDouble("scale", 1.0d);
        boolean r1 = r13.optBoolean("is_transparent", true);
        final int r10 = r13.optInt("width", -1);
        final int r11 = r13.optInt("height", -1);
        if (r14 == true) goto L13;
        com.google.common.util.concurrent.m r15 = zzgft.zzm(this.zzb.zzb(r3, r8, r1), new zzdom(r3, r8, r10, r11), this.zzg);
        return zzm(r13.optBoolean("require"), r15, null);
    L13:
        return zzgft.zzh(new zzbhi(null, Uri.parse(r3), r8, r10, r11));
    L9:
        return zzgft.zzh(null);
    L5:
        return zzgft.zzh(null);
    }

    private final com.google.common.util.concurrent.m zzo(@Nullable JSONArray r4, boolean r5, boolean r6) {
        if (r4 == null) goto L16;
        if (r4.length() <= 0) goto L16;
        ArrayList r0 = new ArrayList();
        if (r6 == false) goto L9;
        int r7 = r4.length();
    L10:
        int r1 = 0;
    L11:
        if (r1 >= r7) goto L14;
        r0.add(zzn(r4.optJSONObject(r1), r5));
        r1 = r1 + 1;
        goto L11
    L14:
        return zzgft.zzm(zzgft.zzd(r0), new zzdor(), this.zzg);
    L9:
        r7 = 1;
    L16:
        return zzgft.zzh(Collections.emptyList());
    }

    private final com.google.common.util.concurrent.m zzp(JSONObject r8, zzfgt r9, zzfgw r10) {
        String r2 = r8.optString("base_url");
        String r3 = r8.optString("html");
        com.google.android.gms.ads.internal.client.zzq r6 = zzk(r8.optInt("width", 0), r8.optInt("height", 0));
        final com.google.common.util.concurrent.m r11 = this.zzi.zzb(r2, r3, r9, r10, r6);
        return zzgft.zzn(r11, new zzdon(r11), zzcci.zzf);
    }

    @Nullable
    private static Integer zzq(JSONObject r2, String r3) {
        JSONObject r4 = r2.getJSONObject(r3);     // Catch: JSONException -> L4
        return Integer.valueOf(Color.rgb(r4.getInt("r"), r4.getInt("g"), r4.getInt("b")));
    L4:
        return null;
    }

    @Nullable
    private static final com.google.android.gms.ads.internal.client.zzel zzr(@Nullable JSONObject r2) {
        if (r2 == null) goto L13;
        String r0 = r2.optString("reason");
        String r3 = r2.optString("ping_url");
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return null;
    L7:
        if (TextUtils.isEmpty(r3) == false) goto L9;
        return null;
    L9:
        return new com.google.android.gms.ads.internal.client.zzel(r0, r3);
    L13:
        return null;
    }

    final /* synthetic */ zzbhf zza(JSONObject r13, List r14) {
        Integer r0 = null;
        if (r14 != null) goto L5;
        return null;
    L5:
        if (r14.isEmpty() == true) goto L13;
        String r3 = r13.optString("text");
        Integer r5 = zzq(r13, "bg_color");
        Integer r6 = zzq(r13, "text_color");
        int r1 = r13.optInt("text_size", -1);
        boolean r10 = r13.optBoolean("allow_pub_rendering");
        int r2 = r13.optInt("animation_ms", 1000);
        int r15 = r13.optInt("presentation_ms", 4000);
        if (r1 <= 0) goto L11;
        r0 = Integer.valueOf(r1);
    L11:
        return new zzbhf(r3, r14, r5, r6, r0, r15 + r2, this.zzh.zze, r10);
    L13:
        return null;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzb(com.google.android.gms.ads.internal.client.zzq r25, zzfgt r26, zzfgw r27, String r28, String r29, Object r30) throws Exception {
        zzchd r1 = this.zzj.zza(r25, r26, r27);
        final zzccm r2 = zzccm.zza(r1);
        zzdqv r9 = this.zzl.zzb();
        r1.zzN().zzR(r9, r9, r9, r9, r9, false, null, new com.google.android.gms.ads.internal.zzb(this.zza, null, null), null, null, this.zzo, this.zzn, this.zzm, null, r9, null, null, null, null);
        r1.zzag("/getNativeAdViewSignals", zzblo.zzs);
        r1.zzag("/getNativeClickMeta", zzblo.zzt);
        r1.zzN().zzB(new zzdoq(r2));
        r1.zzae(r28, r29, null);
        return r2;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(String r19, Object r20) throws Exception {
        com.google.android.gms.ads.internal.zzu.zzz();
        Context r1 = this.zza;
        zzcix r2 = zzcix.zza();
        zzaxd r6 = this.zzc;
        com.google.android.gms.ads.internal.zza r11 = this.zze;
        zzegk r15 = this.zzp;
        zzchd r3 = zzchq.zza(r1, r2, "native-omid", false, false, r6, null, this.zzd, null, null, r11, this.zzf, null, null, r15, this.zzq);
        final zzccm r4 = zzccm.zza(r3);
        r3.zzN().zzB(new zzdos(r4));
        zzbeg r5 = zzbep.zzff;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L5;
        r3.loadData(Base64.encodeToString(r19.getBytes(), 1), "text/html", "base64");
    L6:
        return r4;
    L5:
        r3.loadData(r19, "text/html", "UTF-8");
        goto L6
    }

    public final com.google.common.util.concurrent.m zzd(JSONObject r4, String r5) {
        final JSONObject r6 = r4.optJSONObject("attribution");
        if (r6 == null) goto L5;
        JSONArray r0 = r6.optJSONArray("images");
        JSONObject r1 = r6.optJSONObject("image");
        if (r0 != null) goto L10;
        if (r1 == null) goto L10;
        r0 = new JSONArray();
        r0.put(r1);
    L10:
        com.google.common.util.concurrent.m r2 = zzgft.zzm(zzo(r0, false, true), new zzdot(this, r6), this.zzg);
        return zzm(r6.optBoolean("require"), r2, null);
    L5:
        return zzgft.zzh(null);
    }

    public final com.google.common.util.concurrent.m zze(JSONObject r2, String r3) {
        zzbhk r0 = this.zzh;
        return zzn(r2.optJSONObject(r3), r0.zzb);
    }

    public final com.google.common.util.concurrent.m zzf(JSONObject r2, String r3) {
        zzbhk r4 = this.zzh;
        return zzo(r2.optJSONArray("images"), r4.zzb, r4.zzd);
    }

    public final com.google.common.util.concurrent.m zzg(JSONObject r10, String r11, final zzfgt r12, final zzfgw r13) {
        zzbeg r14 = zzbep.zzjZ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r14)).booleanValue() == false) goto L5;
        JSONArray r15 = r10.optJSONArray("images");
        if (r15 == null) goto L22;
        if (r15.length() <= 0) goto L22;
        JSONObject r16 = r15.optJSONObject(0);
        if (r16 == null) goto L14;
        final String r7 = r16.optString("base_url");
        final String r8 = r16.optString("html");
        final com.google.android.gms.ads.internal.client.zzq r4 = zzk(r16.optInt("width", 0), r16.optInt("height", 0));
        if (TextUtils.isEmpty(r8) == true) goto L18;
        final com.google.common.util.concurrent.m r17 = zzgft.zzn(zzgft.zzh(null), new zzdoo(this, r4, r12, r13, r7, r8), zzcci.zze);
        return zzgft.zzn(r17, new zzdop(r17), zzcci.zzf);
    L18:
        return zzgft.zzh(null);
    L14:
        return zzgft.zzh(null);
    L22:
        return zzgft.zzh(null);
    L5:
        return zzgft.zzh(null);
    }

    public final com.google.common.util.concurrent.m zzh(JSONObject r5, zzfgt r6, zzfgw r7) {
        JSONObject r0 = com.google.android.gms.ads.internal.util.zzbw.zzh(r5, new String[]{"html_containers", "instream"});
        if (r0 != null) goto L22;
        JSONObject r8 = r5.optJSONObject("video");
        if (r8 == null) goto L23;
        String r1 = r8.optString("vast_xml");
        boolean r3 = false;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjY)).booleanValue() == false) goto L13;
        if (r8.has("html") == false) goto L13;
        r3 = true;
    L13:
        if (TextUtils.isEmpty(r1) == false) goto L16;
        if (r3 == true) goto L18;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Required field 'vast_xml' or 'html' is missing");
    L18:
        com.google.common.util.concurrent.m r9 = zzp(r8, r6, r7);
    L20:
        return zzl(zzgft.zzo(r9, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdN)).intValue(), TimeUnit.SECONDS, this.zzk), null);
    L16:
        if (r3 == true) goto L18;
        r9 = this.zzi.zza(r8);
    L23:
        return zzgft.zzh(null);
    L22:
        return zzp(r0, r6, r7);
    }
}
