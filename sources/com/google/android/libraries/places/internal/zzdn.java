package com.google.android.libraries.places.internal;

import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdn {
    private final RequestQueue zza;
    private final zzfb zzb;

    zzdn(RequestQueue r1, zzfb r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* synthetic */ void zzc(TaskCompletionSource r0, VolleyError r1) {
        r0.trySetException(zzdh.zza(r1));     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public final Task zza(zzdv r11, final Class r12) {
        String r3 = r11.zzc();
        Map r7 = r11.zzd();
        CancellationToken r13 = r11.zza();
        if (r13 == null) goto L5;
        final TaskCompletionSource r0 = new TaskCompletionSource(r13);
    L6:
        final zzdm r9 = new zzdm(this, 0, r3, null, new zzdj(this, r12, r0), new zzdk(r0), r7);
        if (r13 == null) goto L9;
        r13.onCanceledRequested(new zzdl(r9));
    L9:
        this.zza.a(r9);
        return r0.getTask();
    L5:
        r0 = new TaskCompletionSource();
        goto L6
    }

    final /* synthetic */ void zzb(Class r3, TaskCompletionSource r4, JSONObject r5) {
        r4.trySetResult((zzdw) this.zzb.zza(r5.toString(), r3));     // Catch: Throwable -> L4 Error -> L6 zzdx -> L8
        return;
    L8:
        e = move-exception;
        r4.trySetException(new ApiException(new Status(8, e.getMessage())));     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }
}
