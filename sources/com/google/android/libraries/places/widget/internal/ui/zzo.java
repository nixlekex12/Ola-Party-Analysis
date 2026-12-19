package com.google.android.libraries.places.widget.internal.ui;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.interpolator.view.animation.b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.google.android.libraries.places.internal.zzgt;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzo extends g {
    private final List zza;
    private final List zzb;
    private final List zzc;
    private final int zzd;

    public zzo(Resources r2) {
        this.zza = new ArrayList();
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
        this.zzd = r2.getDimensionPixelSize(R.dimen.places_autocomplete_vertical_dropdown);
    }

    static /* bridge */ /* synthetic */ List zza(zzo r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ void zzb(zzo r0) {
        r0.zze();
    }

    static /* bridge */ /* synthetic */ void zzc(View r0) {
        zzf(r0);
    }

    private final void zzd(RecyclerView.a0 r8) {
        View r0 = r8.itemView;
        this.zzc.add(r8);
        long r1 = getMoveDuration() + ((long) (r8.getLayoutPosition() * 67));
        r0.setTranslationY(-this.zzd);
        r0.setAlpha(0.0f);
        ViewPropertyAnimator r4 = r0.animate();
        r4.cancel();
        r4.translationY(0.0f).alpha(1.0f).setDuration(133).setInterpolator(new b()).setStartDelay(r1);
        r4.setListener(new zzn(this, r0, r8, r4)).start();
    }

    private final void zze() {
        if (isRunning() == true) goto L6;
        dispatchAnimationsFinished();
        return;
    }

    private static void zzf(View r1) {
        r1.setAlpha(1.0f);
        r1.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.y
    public final boolean animateAdd(RecyclerView.a0 r3) {
        endAnimation(r3);     // Catch: RuntimeException -> L10 Throwable -> L12
        r3.itemView.setAlpha(0.0f);     // Catch: RuntimeException -> L10 Throwable -> L12
        if (((zzt) r3).zzb() == false) goto L6;
        List r0 = this.zza;     // Catch: RuntimeException -> L10 Throwable -> L12
    L5:
        r0.add(r3);     // Catch: RuntimeException -> L10 Throwable -> L12
        return true;
    L6:
        r0 = this.zzb;     // Catch: RuntimeException -> L10 Throwable -> L12
    L12:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.a0 r2) {
        super.endAnimation(r2);     // Catch: Throwable -> L7 Error -> L9
        if (this.zza.remove(r2) == false) goto L5;
        zzf(r2.itemView);     // Catch: Throwable -> L7 Error -> L9
        dispatchAddFinished(r2);     // Catch: Throwable -> L7 Error -> L9
    L5:
        zze();     // Catch: Throwable -> L7 Error -> L9
        return;
    L7:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        int r0 = this.zza.size();     // Catch: RuntimeException -> L12 Throwable -> L14
    L3:
        r0 = r0 - 1;     // Catch: RuntimeException -> L12 Throwable -> L14
        if (r0 < 0) goto L6;
        RecyclerView.a0 r1 = (RecyclerView.a0) this.zza.get(r0);     // Catch: RuntimeException -> L12 Throwable -> L14
        zzf(r1.itemView);     // Catch: RuntimeException -> L12 Throwable -> L14
        dispatchAddFinished(r1);     // Catch: RuntimeException -> L12 Throwable -> L14
        this.zza.remove(r0);     // Catch: RuntimeException -> L12 Throwable -> L14
        goto L3
    L6:
        List r2 = this.zzc;     // Catch: RuntimeException -> L12 Throwable -> L14
        int r3 = r2.size();     // Catch: RuntimeException -> L12 Throwable -> L14
    L7:
        r3 = r3 - 1;     // Catch: RuntimeException -> L12 Throwable -> L14
        if (r3 < 0) goto L10;
        ((RecyclerView.a0) r2.get(r3)).itemView.animate().cancel();     // Catch: RuntimeException -> L12 Throwable -> L14
        goto L7
    L10:
        super.endAnimations();     // Catch: RuntimeException -> L12 Throwable -> L14
        return;
    L14:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
    L15:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    L3:
        if (super.isRunning() == false) goto L5;
        return true;
    L5:
        if (this.zzb.isEmpty() == true) goto L7;
        return true;
    L7:
        if (this.zza.isEmpty() == false) goto L23;
        if (this.zzc.isEmpty() == false) goto L24;
        return false;
    L24:
        return true;
    L23:
        return true;
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        Iterator r0 = this.zzb.iterator();     // Catch: Throwable -> L14 Error -> L16
    L4:
        if (r0.hasNext() == false) goto L6;
        super.animateAdd((RecyclerView.a0) r0.next());     // Catch: Throwable -> L14 Error -> L16
        goto L4
    L6:
        this.zzb.clear();     // Catch: Throwable -> L14 Error -> L16
        super.runPendingAnimations();     // Catch: Throwable -> L14 Error -> L16
        if (this.zza.isEmpty() == true) goto L13;
        ArrayList r1 = new ArrayList(this.zza);     // Catch: Throwable -> L14 Error -> L16
        this.zza.clear();     // Catch: Throwable -> L14 Error -> L16
        Iterator r2 = r1.iterator();     // Catch: Throwable -> L14 Error -> L16
    L9:
        if (r2.hasNext() == false) goto L23;
        RecyclerView.a0 r3 = (RecyclerView.a0) r2.next();     // Catch: Throwable -> L14 Error -> L16
        View r4 = r3.itemView;     // Catch: Throwable -> L14 Error -> L16
        this.zzc.add(r3);     // Catch: Throwable -> L14 Error -> L16
        long r5 = getMoveDuration() + ((long) (r3.getLayoutPosition() * 67));     // Catch: Throwable -> L14 Error -> L16
        r4.setTranslationY(-this.zzd);     // Catch: Throwable -> L14 Error -> L16
        r4.setAlpha(0.0f);     // Catch: Throwable -> L14 Error -> L16
        ViewPropertyAnimator r6 = r4.animate();     // Catch: Throwable -> L14 Error -> L16
        r6.cancel();     // Catch: Throwable -> L14 Error -> L16
        r6.translationY(0.0f).alpha(1.0f).setDuration(133).setInterpolator(new b()).setStartDelay(r5);     // Catch: Throwable -> L14 Error -> L16
        r6.setListener(new zzn(this, r4, r3, r6)).start();     // Catch: Throwable -> L14 Error -> L16
        goto L9
    L23:
        return;
    L13:
        return;
    L14:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }
}
