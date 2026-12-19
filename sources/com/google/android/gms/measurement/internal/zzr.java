package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr {
    private final zzgi zza;

    public zzr(zzgi r1) {
        this.zza = r1;
    }

    @WorkerThread
    final void zza(String r4, Bundle r5) {
        this.zza.zzaA().zzg();
        if (this.zza.zzJ() == false) goto L5;
        return;
    L5:
        if (r5.isEmpty() == false) goto L8;
        String r6 = null;
    L16:
        if (TextUtils.isEmpty(r6) == true) goto L21;
        this.zza.zzm().zzp.zzb(r6);
        this.zza.zzm().zzq.zzb(this.zza.zzaw().currentTimeMillis());
        return;
    L21:
        return;
    L8:
        if (true != r4.isEmpty()) goto L10;
        r4 = "auto";
    L10:
        Uri.Builder r0 = new Uri.Builder();
        r0.path(r4);
        Iterator<String> r7 = r5.keySet().iterator();
    L12:
        if (r7.hasNext() == false) goto L14;
        String r1 = r7.next();
        r0.appendQueryParameter(r1, r5.getString(r1));
        goto L12
    L14:
        r6 = r0.build().toString();
        goto L16
    }

    @WorkerThread
    final void zzb() {
        this.zza.zzaA().zzg();
        if (zzd() == true) goto L6;
        return;
    L6:
        if (zze() == false) goto L8;
        this.zza.zzm().zzp.zzb(null);
        Bundle r0 = new Bundle();
        r0.putString("source", "(not set)");
        r0.putString("medium", "(not set)");
        r0.putString("_cis", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        r0.putLong("_cc", 1);
        this.zza.zzq().zzH("auto", "_cmpx", r0);
    L21:
        this.zza.zzm().zzq.zzb(0);
        return;
    L8:
        String r1 = this.zza.zzm().zzp.zza();
        if (TextUtils.isEmpty(r1) == false) goto L11;
        this.zza.zzaz().zzh().zza("Cache still valid but referrer not found");
    L20:
        this.zza.zzm().zzp.zzb(null);
        goto L21
    L11:
        long r3 = ((this.zza.zzm().zzq.zza() / 3600000) - 1) * 3600000;
        Uri r2 = Uri.parse(r1);
        Bundle r5 = new Bundle();
        Pair r6 = new Pair(r2.getPath(), r5);
        Iterator<String> r7 = r2.getQueryParameterNames().iterator();
    L13:
        if (r7.hasNext() == false) goto L15;
        String r8 = r7.next();
        r5.putString(r8, r2.getQueryParameter(r8));
        goto L13
    L15:
        ((Bundle) r6.second).putLong("_cc", r3);
        Object r4 = r6.first;
        if (r4 != null) goto L18;
        String r9 = "app";
    L19:
        this.zza.zzq().zzH(r9, "_cmp", (Bundle) r6.second);
        goto L20
    L18:
        r9 = (String) r4;
        goto L19
    }

    final void zzc() {
        if (zzd() == true) goto L5;
        return;
    L5:
        if (zze() == false) goto L9;
        this.zza.zzm().zzp.zzb(null);
        return;
    }

    final boolean zzd() {
        if (this.zza.zzm().zzq.zza() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    final boolean zze() {
        if (zzd() == true) goto L6;
        return false;
    L6:
        if ((this.zza.zzaw().currentTimeMillis() - this.zza.zzm().zzq.zza()) <= this.zza.zzf().zzi(null, zzel.zzQ)) goto L9;
        return true;
    L9:
        return false;
    }
}
