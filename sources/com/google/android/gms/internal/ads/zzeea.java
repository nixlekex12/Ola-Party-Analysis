package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeea extends zzbxg {
    private final Context zza;
    private final zzezl zzb;
    private final zzezj zzc;
    private final zzeei zzd;
    private final zzgge zze;
    private final zzeef zzf;
    private final zzbyd zzg;

    zzeea(Context r1, zzezl r2, zzezj r3, zzeef r4, zzeei r5, zzgge r6, zzbyd r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzf = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzg = r7;
    }

    private final void zzc(com.google.common.util.concurrent.m r3, zzbxk r4) {
        zzgft.zzr(zzgft.zzn(zzgfk.zzu(r3), new zzedx(this), zzcci.zza), new zzedz(this, r4), zzcci.zzf);
    }

    public final com.google.common.util.concurrent.m zzb(zzbwz r9, int r10) {
        HashMap r3 = new HashMap();
        Bundle r0 = r9.zzc;
        if (r0 == null) goto L10;
        Iterator<String> r1 = r0.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        String r2 = r1.next();
        String r4 = r0.getString(r2);
        if (r4 == null) goto L6;
        r3.put(r2, r4);
    L10:
        int r5 = r9.zzb;
        final zzeec r7 = new zzeec(r9.zza, r5, r3, r9.zzd, "", r9.zze);
        zzezj r6 = this.zzc;
        r6.zza(new zzfar(r9));
        boolean r8 = r7.zzf;
        zzezk r11 = r6.zzb();
        if (r8 == false) goto L23;
        String r12 = r9.zza;
        String r13 = (String) zzbgr.zzb.zze();
        if (TextUtils.isEmpty(r13) == true) goto L23;
        String r14 = Uri.parse(r12).getHost();
        if (TextUtils.isEmpty(r14) == true) goto L23;
        Iterator r15 = zzfyt.zzc(zzfxr.zzc(';')).zzd(r13).iterator();
    L19:
        if (r15.hasNext() == false) goto L23;
        if (r14.endsWith((String) r15.next()) == false) goto L19;
        com.google.common.util.concurrent.m r16 = zzgft.zzm(r11.zza().zza(new JSONObject(), new Bundle()), new zzeds(r7), this.zze);
    L24:
        zzflt r17 = r11.zzb();
        zzeee r18 = new zzeee(this.zza, "", this.zzg, r10);
        return zzgft.zzn(r17.zzb(zzfln.zzi, r16).zze(r18).zza(), new zzedt(), this.zze);
    L23:
        r16 = zzgft.zzh(r7);
        goto L24
    }

    @Override // com.google.android.gms.internal.ads.zzbxh
    public final void zze(zzbwz r2, zzbxk r3) {
        zzc(zzb(r2, Binder.getCallingUid()), r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbxh
    public final void zzf(zzbwv r6, zzbxk r7) {
        zzeza r1 = new zzeza(r6, Binder.getCallingUid());
        zzezl r8 = this.zzb;
        r8.zza(r1);
        final zzezm r9 = r8.zzb();
        zzflt r0 = r9.zzb();
        zzgfa r2 = new zzedu();
        zzfkw r3 = new zzedv();
        zzfky r10 = r0.zzb(zzfln.zze, zzgft.zzi()).zzf(new zzedw(r9)).zze(r3).zzf(r2).zza();
        zzc(r10, r7);
        if (((Boolean) zzbgk.zzf.zze()).booleanValue() == false) goto L6;
        final zzeei r11 = this.zzd;
        Objects.requireNonNull(r11);
        r10.addListener(new zzedy(r11), this.zze);
        return;
    }
}
