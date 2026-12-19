package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcfq implements zzblp {
    public zzcfq() {
    }

    @Nullable
    private static final Integer zzb(Map r3, String r4) {
        if (r3.containsKey(r4) == true) goto L9;
        return null;
    L9:
        return Integer.valueOf(Integer.parseInt((String) r3.get(r4)));
    L7:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache invalid numeric parameter '" + r4 + "': " + ((String) r3.get(r4)));
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r17, Map r18) {
        zzcee r1 = (zzcee) r17;
        if (com.google.android.gms.ads.internal.util.client.zzm.zzm(3) == false) goto L5;
        JSONObject r2 = new JSONObject(r18);
        r2.remove("google.afma.Notify_dt");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Precache GMSG: ".concat(r2.toString()));
    L5:
        zzcfi r3 = com.google.android.gms.ads.internal.zzu.zzy();
        if (r18.containsKey("abort") == true) goto L8;
        String r4 = (String) r18.get("src");
        Integer r5 = zzb(r18, "periodicReportIntervalMs");
        Integer r6 = zzb(r18, "exoPlayerRenderingIntervalMs");
        Integer r7 = zzb(r18, "exoPlayerIdleIntervalMs");
        zzced r8 = new zzced((String) r18.get("flags"));
        boolean r9 = r8.zzl;
        if (r4 == null) goto L62;
        String[] r10 = {r4};
        String r12 = (String) r18.get("demuxed");
        if (r12 != null) goto L80;
    L22:
        if (r10 != null) goto L24;
        r10 = new String[]{r4};
    L24:
        if (r9 == false) goto L34;
        Iterator r11 = r3.iterator();
    L27:
        if (r11.hasNext() == false) goto L33;
        zzcfh r13 = (zzcfh) r11.next();
        if (r13.zza != r1) goto L27;
        if (r4.equals(r13.zze()) == false) goto L27;
        zzcfh r14 = r13;
    L35:
        if (r14 == null) goto L39;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache task is already running.");
        return;
    L39:
        if (r1.zzj() != null) goto L42;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache requires a dependency provider.");
        return;
    L42:
        Integer r15 = zzb(r18, "player");
        if (r15 != null) goto L45;
        r15 = 0;
    L45:
        if (r5 == null) goto L47;
        r1.zzA(r5.intValue());
    L47:
        if (r6 == null) goto L49;
        r1.zzy(r6.intValue());
    L49:
        if (r7 == null) goto L51;
        r1.zzx(r7.intValue());
    L51:
        int r16 = r15.intValue();
        zzcfb r19 = r1.zzj().zzb;
        if (r16 <= 0) goto L60;
        int r20 = r8.zzh;
        int r21 = zzcdv.zzu();
        if (r21 >= r20) goto L57;
        zzcfp r22 = new zzcfy(r1, r8);
    L61:
        new zzcfh(r1, r22, r4, r10).zzb();
    L65:
        Integer r23 = zzb(r18, "minBufferMs");
        if (r23 == null) goto L68;
        r22.zzs(r23.intValue());
    L68:
        Integer r24 = zzb(r18, "maxBufferMs");
        if (r24 == null) goto L71;
        r22.zzr(r24.intValue());
    L71:
        Integer r25 = zzb(r18, "bufferForPlaybackMs");
        if (r25 == null) goto L74;
        r22.zzp(r25.intValue());
    L74:
        Integer r0 = zzb(r18, "bufferForPlaybackAfterRebufferMs");
        if (r0 == null) goto L90;
        r22.zzq(r0.intValue());
        return;
    L90:
        return;
    L57:
        if (r21 >= r8.zzb) goto L59;
        r22 = new zzcfv(r1, r8);
        goto L61
    L59:
        r22 = new zzcft(r1);
        goto L61
    L60:
        r22 = new zzcfs(r1);
        goto L61
    L33:
        r14 = null;
        goto L35
    L34:
        r14 = r3.zza(r1);
        goto L35
    L80:
        JSONArray r110 = new JSONArray(r12);     // Catch: JSONException -> L21
        String[] r111 = new String[r110.length()];     // Catch: JSONException -> L21
        int r112 = 0;
    L17:
        if (r112 >= r110.length()) goto L20;
        r111[r112] = r110.getString(r112);     // Catch: JSONException -> L21
        r112 = r112 + 1;
        goto L17
    L20:
        r10 = r111;
    L21:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Malformed demuxed URL list for precache: ".concat(r12));
        r10 = null;
        goto L22
    L62:
        zzcfh r26 = r3.zza(r1);
        if (r26 == null) goto L78;
        r22 = r26.zzb;
        goto L65
    L78:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache must specify a source.");
        return;
    L8:
        if (r3.zzd(r1) == true) goto L89;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Precache abort but no precache task running.");
        return;
    }
}
