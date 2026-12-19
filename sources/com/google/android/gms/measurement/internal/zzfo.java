package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.internal.measurement.zznw;

/* JADX INFO: loaded from: classes3.dex */
final class zzfo implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.zzbr zza;
    final /* synthetic */ ServiceConnection zzb;
    final /* synthetic */ zzfp zzc;

    zzfo(zzfp r1, com.google.android.gms.internal.measurement.zzbr r2, ServiceConnection r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfp r0 = this.zzc;
        zzfq r2 = r0.zza;
        String r3 = zzfp.zza(r0);
        com.google.android.gms.internal.measurement.zzbr r1 = this.zza;
        ServiceConnection r4 = this.zzb;
        r2.zza.zzaA().zzg();
        Bundle r5 = new Bundle();
        r5.putString("package_name", r3);
        Bundle r6 = r1.zzd(r5);     // Catch: Exception -> L7
        if (r6 != null) goto L10;
        r2.zza.zzaz().zzd().zza("Install Referrer Service returned a null response");     // Catch: Exception -> L7
    L9:
        r6 = null;
    L10:
        r2.zza.zzaA().zzg();
        zzgi.zzO();
        if (r6 == null) goto L42;
        long r9 = r6.getLong("install_begin_timestamp_seconds", 0) * 1000;
        if (r9 != 0) goto L17;
        zzew r7 = r2.zza.zzaz().zzk();
        String r8 = "Service response is missing Install Referrer install timestamp";
    L16:
        r7.zza(r8);
        goto L42
    L17:
        String r10 = r6.getString("install_referrer");
        if (r10 != null) goto L20;
    L41:
        r7 = r2.zza.zzaz().zzd();
        r8 = "No referrer defined in Install Referrer response";
        goto L16
    L20:
        if (r10.isEmpty() == true) goto L41;
        r2.zza.zzaz().zzj().zzb("InstallReferrer API result", r10);
        zzlp r13 = r2.zza.zzv();
        Uri r11 = Uri.parse("?".concat(r10));
        zznw.zzc();
        boolean r14 = r2.zza.zzf().zzs(null, zzel.zzau);
        zznw.zzc();
        Bundle r12 = r13.zzs(r11, r14, r2.zza.zzf().zzs(null, zzel.zzax));
        if (r12 != null) goto L25;
        r7 = r2.zza.zzaz().zzd();
        r8 = "No campaign params defined in Install Referrer result";
        goto L16
    L25:
        String r15 = r12.getString("medium");
        if (r15 == null) goto L36;
        if ("(not set)".equalsIgnoreCase(r15) == true) goto L36;
        if ("organic".equalsIgnoreCase(r15) == true) goto L36;
        long r16 = r6.getLong("referrer_click_timestamp_seconds", 0) * 1000;
        if (r16 != 0) goto L34;
        r7 = r2.zza.zzaz().zzd();
        r8 = "Install Referrer is missing click timestamp for ad campaign";
        goto L16
    L34:
        r12.putLong("click_timestamp", r16);
    L36:
        if (r9 != r2.zza.zzm().zzd.zza()) goto L39;
        r2.zza.zzaz().zzj().zza("Logging Install Referrer campaign from module while it may have already been logged.");
    L39:
        if (r2.zza.zzJ() == false) goto L42;
        r2.zza.zzm().zzd.zzb(r9);
        r2.zza.zzaz().zzj().zzb("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
        r12.putString("_cis", "referrer API v2");
        r2.zza.zzq().zzG("auto", "_cmp", r12, r3);
    L42:
        ConnectionTracker.getInstance().unbindService(r2.zza.zzav(), r4);
        return;
    L7:
        e = move-exception;
        r2.zza.zzaz().zzd().zzb("Exception occurred while retrieving the Install Referrer", e.getMessage());
        goto L9
    }
}
