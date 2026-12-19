package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes3.dex */
final class zzhx implements Runnable {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ zzin zzb;

    zzhx(zzin r1, Bundle r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzin r3 = this.zzb;
        Bundle r4 = this.zza;
        r3.zzg();
        r3.zza();
        Preconditions.checkNotNull(r4);
        String r7 = Preconditions.checkNotEmpty(r4.getString("name"));
        if (r3.zzs.zzJ() == true) goto L6;
        r3.zzs.zzaz().zzj().zza("Conditional property not cleared since app measurement is disabled");
        return;
    L6:
        zzll r12 = new zzll(r7, 0, null, "");
        zzav r18 = r3.zzs.zzv().zzz(r4.getString(HiAnalyticsConstant.BI_KEY_APP_ID), r4.getString("expired_event_name"), r4.getBundle("expired_event_params"), "", r4.getLong("creation_timestamp"), true, true);     // Catch: IllegalArgumentException -> L10
        zzab r15 = new zzab(r4.getString(HiAnalyticsConstant.BI_KEY_APP_ID), "", r12, r4.getLong("creation_timestamp"), r4.getBoolean("active"), r4.getString("trigger_event_name"), null, r4.getLong("trigger_timeout"), null, r4.getLong("time_to_live"), r18);
        r3.zzs.zzt().zzE(r15);
        return;
    }
}
