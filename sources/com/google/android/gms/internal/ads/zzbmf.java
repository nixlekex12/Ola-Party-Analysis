package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbmf implements zzblp {
    private final Object zza;
    private final Map zzb;

    public zzbmf() {
        this.zza = new Object();
        this.zzb = new HashMap();
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r6, Map r7) {
        String r8 = (String) r7.get("id");
        String r0 = (String) r7.get("fail");
        String r1 = (String) r7.get("fail_reason");
        String r2 = (String) r7.get("fail_stack");
        String r9 = (String) r7.get("result");
        if (true != TextUtils.isEmpty(r2)) goto L6;
        r1 = "Unknown Fail Reason.";
    L6:
        if (TextUtils.isEmpty(r2) == false) goto L8;
        String r3 = "";
    L9:
        Object r4 = this.zza;
        monitor-enter(r4);
        zzbme r5 = (zzbme) this.zzb.remove(r8);     // Catch: Throwable -> L34
        if (r5 != null) goto L17;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Received result for unexpected method invocation: " + r8);     // Catch: Throwable -> L34
        monitor-exit(r4);     // Catch: Throwable -> L34
        return;
    L17:
        if (TextUtils.isEmpty(r0) == true) goto L21;
        r5.zza(r1 + r3);     // Catch: Throwable -> L34
        monitor-exit(r4);     // Catch: Throwable -> L34
        return;
    L21:
        if (r9 != null) goto L37;
        r5.zzb(null);     // Catch: Throwable -> L34
        monitor-exit(r4);     // Catch: Throwable -> L34
        return;
    L37:
        JSONObject r10 = new JSONObject(r9);     // Catch: JSONException -> L30 Throwable -> L34
        if (com.google.android.gms.ads.internal.util.zze.zzc() == false) goto L28;
        com.google.android.gms.ads.internal.util.zze.zza("Result GMSG: " + r10.toString(2));     // Catch: JSONException -> L30 Throwable -> L34
    L28:
        r5.zzb(r10);     // Catch: JSONException -> L30 Throwable -> L34
    L32:
        monitor-exit(r4);     // Catch: Throwable -> L34
        return;
    L30:
        e = move-exception;
        r5.zza(e.getMessage());     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    L8:
        r3 = "\n".concat(String.valueOf(r2));
        goto L9
    }

    public final com.google.common.util.concurrent.m zzb(zzbox r5, String r6, JSONObject r7) {
        zzccn r0 = new zzccn();
        com.google.android.gms.ads.internal.zzu.zzp();
        String r1 = UUID.randomUUID().toString();
        zzc(r1, new zzbmd(this, r0));
        JSONObject r2 = new JSONObject();     // Catch: Exception -> L5
        r2.put("id", r1);     // Catch: Exception -> L5
        r2.put("args", r7);     // Catch: Exception -> L5
        r5.zzl(r6, r2);     // Catch: Exception -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        r0.zzd(e);
        goto L7
    }

    public final void zzc(String r3, zzbme r4) {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzb.put(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
