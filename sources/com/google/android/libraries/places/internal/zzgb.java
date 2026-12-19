package com.google.android.libraries.places.internal;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgb {
    private final zzfx zza;
    private final Map zzb;

    public zzgb(zzfx r1) {
        this.zza = r1;
        this.zzb = new HashMap();
    }

    public final boolean zza(final TaskCompletionSource r4, long r5, String r7) {
        if (this.zzb.containsKey(r4) == false) goto L6;
        return false;
    L6:
        b r8 = new b("timeoutHandlerThread", "\u200bcom.google.android.libraries.places.internal.zzgb", "com.google.android.libraries.places.internal.zzgb#zza");
        f.h(r8, "\u200bcom.google.android.libraries.places.internal.zzgb").start();
        this.zzb.put(r4, r8);
        final String r1 = "Location timeout.";
        return new Handler(r8.getLooper()).postDelayed(new zzfy(r4, r1), r5);
    }

    public final boolean zzb(TaskCompletionSource r2) {
        HandlerThread r3 = (HandlerThread) this.zzb.remove(r2);
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.quit();
    }
}
