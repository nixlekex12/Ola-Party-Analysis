package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.PlatformVersion;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzekf implements zzejz {
    private final zzdkd zza;
    private final zzgge zzb;
    private final zzdoj zzc;
    private final zzfin zzd;
    private final zzdqy zze;

    public zzekf(zzdkd r1, zzgge r2, zzdoj r3, zzfin r4, zzdqy r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    private final com.google.common.util.concurrent.m zzg(final zzfhf r10, final zzfgt r11, final JSONObject r12) {
        zzdoj r0 = this.zzc;
        final com.google.common.util.concurrent.m r5 = this.zzd.zza();
        final com.google.common.util.concurrent.m r4 = r0.zza(r10, r11, r12);
        return zzgft.zzc(new com.google.common.util.concurrent.m[]{r5, r4}).zza(new zzeka(this, r4, r5, r10, r11, r12), this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(final zzfhf r4, final zzfgt r5) {
        return zzgft.zzn(zzgft.zzn(this.zzd.zza(), new zzekc(this, r5), this.zzb), new zzekd(this, r4, r5), this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final boolean zzb(zzfhf r1, zzfgt r2) {
        zzfgy r3 = r2.zzt;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.zzc == null) goto L10;
        return true;
    L10:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ zzdlo zzc(com.google.common.util.concurrent.m r3, com.google.common.util.concurrent.m r4, zzfhf r5, zzfgt r6, JSONObject r7) throws Exception {
        zzdlt r8 = (zzdlt) r3.get();
        zzdqs r9 = (zzdqs) r4.get();
        zzcvf r0 = new zzcvf(r5, r6, null);
        zzdmf r10 = new zzdmf(r8);
        zzdks r11 = new zzdks(r7, r9);
        zzdlu r12 = this.zza.zzd(r0, r10, r11);
        r12.zzh().zzb();
        r12.zzi().zza(r9);
        r12.zzg().zza(r8.zzs());
        zzdqx r13 = r12.zzl();
        zzchd r14 = r8.zzq();
        r13.zza(this.zze, r14);
        return r12.zza();
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzd(zzdqs r2, JSONObject r3) throws Exception {
        this.zzd.zzb(zzgft.zzh(r2));
        if (r3.optBoolean("success") == false) goto L7;
        return zzgft.zzh(r3.getJSONObject("json").getJSONArray("ads"));
    L7:
        throw new zzbpw("process json failed");
    }

    final /* synthetic */ com.google.common.util.concurrent.m zze(zzfgt r5, final zzdqs r6) throws Exception {
        JSONObject r0 = new JSONObject();
        r0.put("isNonagon", true);
        zzbeg r1 = zzbep.zziH;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L5;
    L7:
        JSONObject r2 = new JSONObject();
        r2.put("response", r5.zzt.zzc);
        r2.put("sdk_params", r0);
        return zzgft.zzn(r6.zzg("google.afma.nativeAds.preProcessJson", r2), new zzekb(this, r6), this.zzb);
    L5:
        if (PlatformVersion.isAtLeastR() == false) goto L7;
        r0.put("skipDeepLinkValidation", true);
        goto L7
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzf(zzfhf r6, zzfgt r7, JSONArray r8) throws Exception {
        if (r8.length() == 0) goto L20;
        int r2 = 0;
        if (r6.zza.zza.zzk <= 1) goto L16;
        int r0 = r8.length();
        this.zzd.zzc(Math.min(r0, r6.zza.zza.zzk));
        ArrayList r3 = new ArrayList(r6.zza.zza.zzk);
    L9:
        if (r2 >= r6.zza.zza.zzk) goto L21;
        if (r2 >= r0) goto L12;
        com.google.common.util.concurrent.m r4 = zzg(r6, r7, r8.getJSONObject(r2));
    L13:
        r3.add(r4);
        r2 = r2 + 1;
        goto L9
    L12:
        r4 = zzgft.zzg(new zzdzd(3));
        goto L13
    L21:
        return zzgft.zzh(r3);
    L16:
        return zzgft.zzm(zzg(r6, r7, r8.getJSONObject(0)), new zzeke(), this.zzb);
    L20:
        return zzgft.zzg(new zzdzd(3));
    }
}
