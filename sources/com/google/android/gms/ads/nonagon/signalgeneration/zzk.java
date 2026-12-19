package com.google.android.gms.ads.nonagon.signalgeneration;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzdux;
import com.google.android.gms.internal.ads.zzdvh;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzk {
    private final int zza;
    private final long zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final Map zze;
    private final ArrayDeque zzf;
    private final ArrayDeque zzg;
    private final zzdvh zzh;
    private Map zzi;

    public zzk(zzdvh r3) {
        this.zzf = new ArrayDeque();
        this.zzg = new ArrayDeque();
        this.zzh = r3;
        zzbeg r4 = zzbep.zzhh;
        this.zza = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).intValue();
        zzbeg r5 = zzbep.zzhi;
        this.zzb = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).longValue();
        zzbeg r6 = zzbep.zzhn;
        this.zzc = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue();
        zzbeg r7 = zzbep.zzhl;
        this.zzd = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue();
        this.zze = Collections.synchronizedMap(new zzj(this));
    }

    static /* bridge */ /* synthetic */ int zza(zzk r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ ArrayDeque zzc(zzk r0) {
        return r0.zzf;
    }

    private final synchronized void zzg(final zzdux r5) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        ArrayDeque r0 = this.zzg;     // Catch: Throwable -> L10
        final ArrayDeque r1 = r0.clone();     // Catch: Throwable -> L10
        r0.clear();     // Catch: Throwable -> L10
        ArrayDeque r2 = this.zzf;     // Catch: Throwable -> L10
        final ArrayDeque r3 = r2.clone();     // Catch: Throwable -> L10
        r2.clear();     // Catch: Throwable -> L10
        zzcci.zza.execute(new zzi(this, r5, r1, r3));     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    private final void zzh(zzdux r5, ArrayDeque r6, String r7) {
    L3:
        if (r6.isEmpty() == true) goto L12;
        Pair r0 = (Pair) r6.poll();
        ConcurrentHashMap r1 = new ConcurrentHashMap(r5.zzb());
        this.zzi = r1;
        r1.put("action", "ev");
        this.zzi.put("e_r", r7);
        this.zzi.put("e_id", (String) r0.first);
        if (this.zzd == false) goto L11;
        JSONObject r2 = new JSONObject((String) r0.second);     // Catch: JSONException -> L9
        String r3 = r2.getString("request_agent");     // Catch: JSONException -> L9
        Pair r4 = new Pair(zzp.zzb(r2.getJSONObject("extras").getString("query_info_type")), r3);     // Catch: JSONException -> L9
    L10:
        zzj(this.zzi, "e_type", (String) r4.first);
        zzj(this.zzi, "e_agent", (String) r4.second);
    L9:
        r4 = new Pair("", "");
    L11:
        this.zzh.zzf(this.zzi);
        goto L3
    }

    private final synchronized void zzi() {
        monitor-enter(this);
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: Throwable -> L17
        Iterator r2 = this.zze.entrySet().iterator();     // Catch: ConcurrentModificationException -> L13 Throwable -> L17
    L6:
        if (r2.hasNext() == false) goto L11;
        Map.Entry r3 = (Map.Entry) r2.next();     // Catch: ConcurrentModificationException -> L13 Throwable -> L17
        if ((r0 - ((Long) ((Pair) r3.getValue()).first).longValue()) <= this.zzb) goto L11;
        this.zzg.add(new Pair((String) r3.getKey(), (String) ((Pair) r3.getValue()).second));     // Catch: ConcurrentModificationException -> L13 Throwable -> L17
        r2.remove();     // Catch: ConcurrentModificationException -> L13 Throwable -> L17
    L11:
        monitor-exit(this);
        return;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "QueryJsonMap.removeExpiredEntries");     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private static final void zzj(Map r1, String r2, String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        r1.put(r2, r3);
        return;
    }

    @Nullable
    public final synchronized String zzb(String r4, zzdux r5) {
        monitor-enter(this);
        Pair r0 = (Pair) this.zze.get(r4);     // Catch: Throwable -> L12
        r5.zzb().put("request_id", r4);     // Catch: Throwable -> L12
        if (r0 == null) goto L8;
        String r1 = (String) r0.second;     // Catch: Throwable -> L12
        this.zze.remove(r4);     // Catch: Throwable -> L12
        r5.zzb().put("mhit", "true");     // Catch: Throwable -> L12
        monitor-exit(this);
        return r1;
    L8:
        r5.zzb().put("mhit", "false");     // Catch: Throwable -> L12
        monitor-exit(this);
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(String r4, String r5, zzdux r6) {
        monitor-enter(this);
        Pair r0 = new Pair(Long.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis()), r5);     // Catch: Throwable -> L6
        this.zze.put(r4, r0);     // Catch: Throwable -> L6
        zzi();     // Catch: Throwable -> L6
        zzg(r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    final /* synthetic */ void zze(zzdux r2, ArrayDeque r3, ArrayDeque r4) {
        zzh(r2, r3, RemoteMessageConst.TO);
        zzh(r2, r4, "of");
    }

    public final synchronized void zzf(String r2) {
        monitor-enter(this);
        this.zze.remove(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
