package com.google.android.libraries.places.widget.internal.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.internal.zzgt;

/* JADX INFO: loaded from: classes3.dex */
final class zzn extends AnimatorListenerAdapter {
    final /* synthetic */ View zza;
    final /* synthetic */ RecyclerView.a0 zzb;
    final /* synthetic */ ViewPropertyAnimator zzc;
    final /* synthetic */ zzo zzd;

    zzn(zzo r1, View r2, RecyclerView.a0 r3, ViewPropertyAnimator r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator r1) {
        zzo.zzc(this.zza);     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator r3) {
        this.zzc.setListener(null);     // Catch: Throwable -> L4 Error -> L6
        this.zzd.dispatchAddFinished(this.zzb);     // Catch: Throwable -> L4 Error -> L6
        zzo.zza(this.zzd).remove(this.zzb);     // Catch: Throwable -> L4 Error -> L6
        zzo.zzb(this.zzd);     // Catch: Throwable -> L4 Error -> L6
        this.zzc.setStartDelay(0);     // Catch: Throwable -> L4 Error -> L6
        return;
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator r2) {
        this.zza.setAlpha(0.0f);     // Catch: RuntimeException -> L4 Throwable -> L6
        this.zzd.dispatchAddStarting(this.zzb);     // Catch: RuntimeException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }
}
