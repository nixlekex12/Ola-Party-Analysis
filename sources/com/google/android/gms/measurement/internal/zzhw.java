package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes3.dex */
final class zzhw implements Runnable {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ zzin zzb;

    zzhw(zzin r1, Bundle r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzin r2 = this.zzb;
        Bundle r3 = this.zza;
        r2.zzg();
        r2.zza();
        Preconditions.checkNotNull(r3);
        String r6 = r3.getString("name");
        String r4 = r3.getString("origin");
        Preconditions.checkNotEmpty(r6);
        Preconditions.checkNotEmpty(r4);
        Preconditions.checkNotNull(r3.get("value"));
        if (r2.zzs.zzJ() == true) goto L6;
        r2.zzs.zzaz().zzj().zza("Conditional property not set since app measurement is disabled");
        return;
    L6:
        zzll r16 = new zzll(r6, r3.getLong("triggered_timestamp"), r3.get("value"), r4);
        zzav r18 = r2.zzs.zzv().zzz(r3.getString(HiAnalyticsConstant.BI_KEY_APP_ID), r3.getString("triggered_event_name"), r3.getBundle("triggered_event_params"), r4, 0, true, true);     // Catch: IllegalArgumentException -> L10
        zzav r5 = r2.zzs.zzv().zzz(r3.getString(HiAnalyticsConstant.BI_KEY_APP_ID), r3.getString("timed_out_event_name"), r3.getBundle("timed_out_event_params"), r4, 0, true, true);     // Catch: IllegalArgumentException -> L10
        zzav r21 = r2.zzs.zzv().zzz(r3.getString(HiAnalyticsConstant.BI_KEY_APP_ID), r3.getString("expired_event_name"), r3.getBundle("expired_event_params"), r4, 0, true, true);     // Catch: IllegalArgumentException -> L10
        zzab r7 = new zzab(r3.getString(HiAnalyticsConstant.BI_KEY_APP_ID), r4, r16, r3.getLong("creation_timestamp"), false, r3.getString("trigger_event_name"), r5, r3.getLong("trigger_timeout"), r18, r3.getLong("time_to_live"), r21);
        r2.zzs.zzt().zzE(r7);
        return;
    }
}
