package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzeku implements zzehl {
    public zzeku() {
    }

    private static Bundle zzd(Bundle r1) {
        if (r1 != null) goto L5;
        return new Bundle();
    L5:
        return new Bundle(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(zzfhf r36, zzfgt r37) {
        String r2 = r37.zzw.optString("pubid", "");
        zzfho r3 = r36.zza.zza;
        zzfhm r4 = new zzfhm();
        r4.zzq(r3);
        r4.zzt(r2);
        Bundle r5 = zzd(r3.zzd.zzm);
        Bundle r9 = zzd(r5.getBundle("com.google.ads.mediation.admob.AdMobAdapter"));
        r9.putInt("gw", 1);
        String r6 = r37.zzw.optString("mad_hac", null);
        if (r6 == null) goto L5;
        r9.putString("mad_hac", r6);
    L5:
        String r7 = r37.zzw.optString("adJson", null);
        if (r7 == null) goto L8;
        r9.putString("_ad", r7);
    L8:
        r9.putBoolean("_noRefresh", true);
        Iterator<String> r8 = r37.zzE.keys();
    L10:
        if (r8.hasNext() == false) goto L14;
        String r10 = r8.next();
        String r11 = r37.zzE.optString(r10, null);
        if (r10 == null) goto L10;
        r9.putString(r10, r11);
        goto L10
    L14:
        r5.putBundle("com.google.ads.mediation.admob.AdMobAdapter", r9);
        com.google.android.gms.ads.internal.client.zzl r12 = r3.zzd;
        Bundle r13 = r12.zzn;
        List r14 = r12.zzo;
        String r15 = r12.zzp;
        String r16 = r12.zzq;
        int r17 = r12.zzd;
        boolean r18 = r12.zzr;
        List r19 = r12.zze;
        com.google.android.gms.ads.internal.client.zzc r20 = r12.zzs;
        boolean r110 = r12.zzf;
        int r21 = r12.zzt;
        int r111 = r12.zzg;
        String r22 = r12.zzu;
        boolean r112 = r12.zzh;
        List r23 = r12.zzv;
        String r113 = r12.zzi;
        int r24 = r12.zzw;
        com.google.android.gms.ads.internal.client.zzfh r25 = r12.zzj;
        String r26 = r12.zzx;
        r4.zzH(new com.google.android.gms.ads.internal.client.zzl(r12.zza, r12.zzb, r9, r17, r19, r110, r111, r112, r113, r25, r12.zzk, r12.zzl, r5, r13, r14, r15, r16, r18, r20, r21, r22, r23, r24, r26, r12.zzy, r12.zzz));
        zzfho r0 = r4.zzJ();
        Bundle r1 = new Bundle();
        zzfgw r27 = r36.zzb.zzb;
        Bundle r28 = new Bundle();
        r28.putStringArrayList("nofill_urls", new ArrayList(r27.zza));
        r28.putInt("refresh_interval", r27.zzc);
        r28.putString("gws_query_id", r27.zzb);
        r1.putBundle("parent_common_config", r28);
        zzfho r29 = r36.zza.zza;
        Bundle r30 = new Bundle();
        r30.putString("initial_ad_unit_id", r29.zzf);
        r30.putString("allocation_id", r37.zzx);
        r30.putString("ad_source_name", r37.zzG);
        r30.putStringArrayList("click_urls", new ArrayList(r37.zzc));
        r30.putStringArrayList("imp_urls", new ArrayList(r37.zzd));
        r30.putStringArrayList("manual_tracking_urls", new ArrayList(r37.zzq));
        r30.putStringArrayList("fill_urls", new ArrayList(r37.zzn));
        r30.putStringArrayList("video_start_urls", new ArrayList(r37.zzh));
        r30.putStringArrayList("video_reward_urls", new ArrayList(r37.zzi));
        r30.putStringArrayList("video_complete_urls", new ArrayList(r37.zzj));
        r30.putString(CommonCode.MapKey.TRANSACTION_ID, r37.zzk);
        r30.putString("valid_from_timestamp", r37.zzl);
        r30.putBoolean("is_closable_area_disabled", r37.zzQ);
        r30.putString("recursive_server_response_data", r37.zzap);
        if (r37.zzm == null) goto L17;
        Bundle r31 = new Bundle();
        r31.putInt("rb_amount", r37.zzm.zzb);
        r31.putString("rb_type", r37.zzm.zza);
        r30.putParcelableArray("rewards", new Bundle[]{r31});
    L17:
        r1.putBundle("parent_ad_config", r30);
        return zzc(r0, r1, r37, r36);
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final boolean zzb(zzfhf r2, zzfgt r3) {
        if (TextUtils.isEmpty(r3.zzw.optString("pubid", "")) == true) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract com.google.common.util.concurrent.m zzc(zzfho r1, Bundle r2, zzfgt r3, zzfhf r4);
}
