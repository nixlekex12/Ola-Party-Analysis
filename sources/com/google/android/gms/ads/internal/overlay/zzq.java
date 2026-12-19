package com.google.android.gms.ads.internal.overlay;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
final class zzq extends AnimatorListenerAdapter {
    final /* synthetic */ zzs zza;

    zzq(zzs r1) {
        this.zza = r1;
    }

    private final void zza(boolean r2) {
        this.zza.setEnabled(r2);
        zzs.zza(this.zza).setEnabled(r2);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r1) {
        zza(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r1) {
        zza(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r1) {
        zza(false);
    }
}
