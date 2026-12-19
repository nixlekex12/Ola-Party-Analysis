package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfr {
    private final zza zza;

    public interface zza {
        void doStartService(Context r1, Intent r2);
    }

    public zzfr(zza r1) {
        Preconditions.checkNotNull(r1);
        this.zza = r1;
    }

    @MainThread
    public final void zza(Context r4, Intent r5) {
        zzgi r0 = zzgi.zzp(r4, null, null);
        zzey r1 = r0.zzaz();
        if (r5 != null) goto L6;
        r1.zzk().zza("Receiver called with null intent");
        return;
    L6:
        r0.zzax();
        String r6 = r5.getAction();
        r1.zzj().zzb("Local receiver got", r6);
        if ("com.google.android.gms.measurement.UPLOAD".equals(r6) == false) goto L11;
        Intent r7 = new Intent().setClassName(r4, "com.google.android.gms.measurement.AppMeasurementService");
        r7.setAction("com.google.android.gms.measurement.UPLOAD");
        r1.zzj().zza("Starting wakeful intent.");
        this.zza.doStartService(r4, r7);
        return;
    L11:
        if ("com.android.vending.INSTALL_REFERRER".equals(r6) == false) goto L14;
        r1.zzk().zza("Install Referrer Broadcasts are deprecated");
        return;
    }
}
