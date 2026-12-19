package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzccw extends zzccy implements ViewTreeObserver.OnGlobalLayoutListener {
    private final WeakReference zza;

    public zzccw(View r1, ViewTreeObserver.OnGlobalLayoutListener r2) {
        super(r1);
        this.zza = new WeakReference(r2);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver.OnGlobalLayoutListener r0 = (ViewTreeObserver.OnGlobalLayoutListener) this.zza.get();
        if (r0 == null) goto L6;
        r0.onGlobalLayout();
        return;
    L6:
        zze();
    }

    @Override // com.google.android.gms.internal.ads.zzccy
    protected final void zza(ViewTreeObserver r1) {
        r1.addOnGlobalLayoutListener(this);
    }

    @Override // com.google.android.gms.internal.ads.zzccy
    protected final void zzb(ViewTreeObserver r1) {
        r1.removeOnGlobalLayoutListener(this);
    }
}
