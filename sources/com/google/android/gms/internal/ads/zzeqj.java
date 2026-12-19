package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqj implements zzexv {
    final zzfho zza;
    private final long zzb;

    public zzeqj(zzfho r2, long r3) {
        Preconditions.checkNotNull(r2, "the targeting must not be null");
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r15) {
        Bundle r16 = (Bundle) r15;
        com.google.android.gms.ads.internal.client.zzl r0 = this.zza.zzd;
        r16.putInt("http_timeout_millis", r0.zzw);
        r16.putString("slotname", this.zza.zzf);
        int r1 = this.zza.zzo.zza;
        if (r1 == 0) goto L54;
        int r2 = r1 - 1;
        boolean r4 = true;
        if (r2 == 1) goto L9;
        if (r2 != 2) goto L11;
        String r3 = "is_rewarded_interstitial";
    L10:
        r16.putBoolean(r3, true);
    L11:
        r16.putLong("start_signals_timestamp", this.zzb);
        String r5 = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(r0.zzb));
        if (r0.zzb == (-1)) goto L14;
        boolean r6 = true;
    L15:
        zzfic.zzf(r16, "cust_age", r5, r6);
        zzfic.zzb(r16, "extras", r0.zzc);
        int r7 = r0.zzd;
        if (r7 == (-1)) goto L18;
        boolean r8 = true;
    L19:
        zzfic.zze(r16, "cust_gender", r7, r8);
        zzfic.zzd(r16, "kw", r0.zze);
        int r9 = r0.zzg;
        if (r9 == (-1)) goto L22;
        boolean r10 = true;
    L23:
        zzfic.zze(r16, "tag_for_child_directed_treatment", r9, r10);
        if (r0.zzf == false) goto L26;
        r16.putBoolean("test_request", true);
    L26:
        r16.putInt("ppt_p13n", r0.zzy);
        if (r0.zza >= 2) goto L29;
    L31:
        boolean r11 = false;
    L32:
        zzfic.zze(r16, "d_imp_hdr", 1, r11);
        String r12 = r0.zzi;
        if (r0.zza >= 2) goto L35;
    L37:
        boolean r13 = false;
    L38:
        zzfic.zzf(r16, "ppid", r12, r13);
        Location r14 = r0.zzk;
        if (r14 == null) goto L41;
        float r17 = r14.getAccuracy() * 1000.0f;
        long r18 = r14.getTime() * 1000;
        double r19 = r14.getLatitude() * 1.0E7d;
        double r110 = r14.getLongitude() * 1.0E7d;
        Bundle r20 = new Bundle();
        r20.putFloat("radius", r17);
        r20.putLong("lat", (long) r19);
        r20.putLong("long", (long) r110);
        r20.putLong(CrashHianalyticsData.TIME, r18);
        r16.putBundle("uule", r20);
    L41:
        zzfic.zzc(r16, RemoteMessageConst.Notification.URL, r0.zzl);
        zzfic.zzd(r16, "neighboring_content_urls", r0.zzv);
        zzfic.zzb(r16, "custom_targeting", r0.zzn);
        zzfic.zzd(r16, "category_exclusions", r0.zzo);
        zzfic.zzc(r16, "request_agent", r0.zzp);
        zzfic.zzc(r16, "request_pkg", r0.zzq);
        boolean r21 = r0.zzr;
        if (r0.zza < 7) goto L44;
        boolean r22 = true;
    L45:
        zzfic.zzg(r16, "is_designed_for_families", r21, r22);
        if (r0.zza < 8) goto L55;
        int r23 = r0.zzt;
        if (r23 != (-1)) goto L51;
        r4 = false;
    L51:
        zzfic.zze(r16, "tag_for_under_age_of_consent", r23, r4);
        zzfic.zzc(r16, "max_ad_content_rating", r0.zzu);
        return;
    L55:
        return;
    L44:
        r22 = false;
        goto L45
    L35:
        if (TextUtils.isEmpty(r12) == true) goto L37;
        r13 = true;
        goto L38
    L29:
        if (r0.zzh == false) goto L31;
        r11 = true;
        goto L32
    L22:
        r10 = false;
        goto L23
    L18:
        r8 = false;
        goto L19
    L14:
        r6 = false;
        goto L15
    L9:
        r3 = "is_new_rewarded";
        goto L10
    L54:
        throw null;
    }
}
