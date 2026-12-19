package com.bytedance.adsdk.lottie.sUS;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public abstract class pvs extends ValueAnimator {
    private final Set<Animator.AnimatorListener> icD;
    private final Set<ValueAnimator.AnimatorUpdateListener> pvs;
    private final Set<Animator.AnimatorPauseListener> vG;

    public pvs() {
        this.pvs = new CopyOnWriteArraySet();
        this.icD = new CopyOnWriteArraySet();
        this.vG = new CopyOnWriteArraySet();
    }

    void Jd() {
        Iterator<Animator.AnimatorPauseListener> r0 = this.vG.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onAnimationPause(this);
        goto L4
    }

    void NB() {
        Iterator<Animator.AnimatorPauseListener> r0 = this.vG.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onAnimationResume(this);
        goto L4
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener r2) {
        this.icD.add(r2);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener r2) {
        this.vG.add(r2);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener r2) {
        this.pvs.add(r2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    void icD() {
        Iterator<Animator.AnimatorListener> r0 = this.icD.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onAnimationCancel(this);
        goto L4
    }

    void icD(boolean r5) {
        Iterator<Animator.AnimatorListener> r0 = this.icD.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        Animator.AnimatorListener r1 = r0.next();
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        r1.onAnimationEnd(this);
        goto L4
    L7:
        b.a(r1, this, r5);
        goto L4
    }

    void pvs() {
        Iterator<Animator.AnimatorListener> r0 = this.icD.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onAnimationRepeat(this);
        goto L4
    }

    void pvs(boolean r5) {
        Iterator<Animator.AnimatorListener> r0 = this.icD.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        Animator.AnimatorListener r1 = r0.next();
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        r1.onAnimationStart(this);
        goto L4
    L7:
        a.a(r1, this, r5);
        goto L4
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.icD.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.pvs.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener r2) {
        this.icD.remove(r2);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener r2) {
        this.vG.remove(r2);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener r2) {
        this.pvs.remove(r2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public /* bridge */ /* synthetic */ Animator setDuration(long r1) {
        return setDuration(r1);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long r1) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator r2) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long r1) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    void vG() {
        Iterator<ValueAnimator.AnimatorUpdateListener> r0 = this.pvs.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onAnimationUpdate(this);
        goto L4
    }
}
