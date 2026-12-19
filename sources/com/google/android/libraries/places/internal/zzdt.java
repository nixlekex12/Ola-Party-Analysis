package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.h;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdt {
    private final RequestQueue zza;

    zzdt(RequestQueue r1) {
        this.zza = r1;
    }

    static /* synthetic */ void zza(TaskCompletionSource r3, VolleyError r4) {
        h r0 = r4.networkResponse;     // Catch: Throwable -> L14 Error -> L16
        if (r0 == null) goto L11;
        int r1 = r0.a;     // Catch: Throwable -> L14 Error -> L16
        if (r1 != 400) goto L7;
        ApiException r5 = new ApiException(new Status(9012, "The provided parameters are invalid (did you include a max width or height?)."));     // Catch: Throwable -> L14 Error -> L16
    L12:
        r3.trySetException(r5);     // Catch: Throwable -> L14 Error -> L16
        return;
    L7:
        if (r1 != 403) goto L11;
        r5 = new ApiException(new Status(9011, "The provided API key is invalid."));     // Catch: Throwable -> L14 Error -> L16
    L11:
        r5 = zzdh.zza(r4);     // Catch: Throwable -> L14 Error -> L16
    L14:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    static /* synthetic */ void zzc(zzek r0, TaskCompletionSource r1, Bitmap r2) {
        r0.zzb(r2);     // Catch: RuntimeException -> L4 Throwable -> L6
        r1.trySetResult(r0.zza());     // Catch: RuntimeException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    public final Task zzb(zzdv r13, final zzek r14) {
        String r2 = r13.zzc();
        Map r9 = r13.zzd();
        CancellationToken r15 = r13.zza();
        if (r15 == null) goto L5;
        final TaskCompletionSource r0 = new TaskCompletionSource(r15);
    L6:
        final zzds r11 = new zzds(this, r2, new zzdp(r14, r0), 0, 0, ImageView.ScaleType.CENTER, Bitmap.Config.ARGB_8888, new zzdq(r0), r9);
        if (r15 == null) goto L9;
        r15.onCanceledRequested(new zzdr(r11));
    L9:
        this.zza.a(r11);
        return r0.getTask();
    L5:
        r0 = new TaskCompletionSource();
        goto L6
    }
}
