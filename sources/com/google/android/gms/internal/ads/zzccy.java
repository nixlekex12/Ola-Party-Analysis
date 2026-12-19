package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzccy {
    private final WeakReference zza;

    public zzccy(View r2) {
        this.zza = new WeakReference(r2);
    }

    protected abstract void zza(ViewTreeObserver r1);

    protected abstract void zzb(ViewTreeObserver r1);

    @Nullable
    protected final ViewTreeObserver zzc() {
        View r0 = (View) this.zza.get();
        if (r0 != null) goto L5;
        return null;
    L5:
        ViewTreeObserver r1 = r0.getViewTreeObserver();
        if (r1 != null) goto L8;
    L11:
        return null;
    L8:
        if (r1.isAlive() == false) goto L11;
        return r1;
    }

    public final void zzd() {
        ViewTreeObserver r0 = zzc();
        if (r0 == null) goto L6;
        zza(r0);
        return;
    }

    public final void zze() {
        ViewTreeObserver r0 = zzc();
        if (r0 == null) goto L6;
        zzb(r0);
        return;
    }
}
