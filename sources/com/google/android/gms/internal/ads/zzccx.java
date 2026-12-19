package com.google.android.gms.internal.ads;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzccx extends zzccy implements ViewTreeObserver.OnScrollChangedListener {
    private final WeakReference zza;

    public zzccx(View r1, ViewTreeObserver.OnScrollChangedListener r2) {
        super(r1);
        this.zza = new WeakReference(r2);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        ViewTreeObserver.OnScrollChangedListener r0 = (ViewTreeObserver.OnScrollChangedListener) this.zza.get();
        if (r0 == null) goto L6;
        r0.onScrollChanged();
        return;
    L6:
        zze();
    }

    @Override // com.google.android.gms.internal.ads.zzccy
    protected final void zza(ViewTreeObserver r1) {
        r1.addOnScrollChangedListener(this);
    }

    @Override // com.google.android.gms.internal.ads.zzccy
    protected final void zzb(ViewTreeObserver r1) {
        r1.removeOnScrollChangedListener(this);
    }
}
