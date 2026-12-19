package androidx.transition;

import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class TransitionSet extends Transition {
    private ArrayList<Transition> a;
    private boolean b;
    int c;
    boolean d;
    private int f;

    class a extends w {
        final /* synthetic */ Transition a;
        final /* synthetic */ TransitionSet b;

        a(TransitionSet r1, Transition r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionEnd(@NonNull Transition r2) {
            this.a.runAnimators();
            r2.removeListener(this);
        }
    }

    static class b extends w {
        TransitionSet a;

        b(TransitionSet r1) {
            this.a = r1;
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionEnd(@NonNull Transition r3) {
            TransitionSet r0 = this.a;
            int r1 = r0.c - 1;
            r0.c = r1;
            if (r1 != 0) goto L5;
            r0.d = false;
            r0.end();
        L5:
            r3.removeListener(this);
        }

        @Override // androidx.transition.w, androidx.transition.Transition.g
        public void onTransitionStart(@NonNull Transition r2) {
            TransitionSet r3 = this.a;
            if (r3.d == true) goto L6;
            r3.start();
            this.a.d = true;
            return;
        }
    }

    public TransitionSet() {
        this.a = new ArrayList();
        this.b = true;
        this.d = false;
        this.f = 0;
    }

    @SuppressLint({"RestrictedApi"})
    public TransitionSet(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.a = new ArrayList();
        this.b = true;
        this.d = false;
        this.f = 0;
        TypedArray r5 = r3.obtainStyledAttributes(r4, v.i);
        t(androidx.core.content.res.m.g(r5, (XmlResourceParser) r4, "transitionOrdering", 0, 0));
        r5.recycle();
    }

    private void i(@NonNull Transition r2) {
        this.a.add(r2);
        r2.mParent = this;
    }

    private void w() {
        b r0 = new b(this);
        Iterator<Transition> r1 = this.a.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().addListener(r0);
        goto L4
    L6:
        this.c = this.a.size();
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition addListener(@NonNull Transition.g r1) {
        return b(r1);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition addTarget(@IdRes int r1) {
        return c(r1);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition addTarget(@NonNull View r1) {
        return e(r1);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition addTarget(@NonNull Class r1) {
        return f(r1);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition addTarget(@NonNull String r1) {
        return g(r1);
    }

    @NonNull
    public TransitionSet b(@NonNull Transition.g r1) {
        return (TransitionSet) super.addListener(r1);
    }

    @NonNull
    public TransitionSet c(@IdRes int r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).addTarget(r3);
        r0 = r0 + 1;
        goto L4
    L7:
        return (TransitionSet) super.addTarget(r3);
    }

    @Override // androidx.transition.Transition
    @RestrictTo
    protected void cancel() {
        super.cancel();
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.a.get(r1).cancel();
        r1 = r1 + 1;
        goto L3
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(@NonNull b0 r4) {
        if (isValidTarget(r4.b) == false) goto L10;
        Iterator<Transition> r0 = this.a.iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        Transition r1 = r0.next();
        if (r1.isValidTarget(r4.b) == false) goto L6;
        r1.captureEndValues(r4);
        r4.c.add(r1);
        goto L6
    L16:
        return;
    }

    @Override // androidx.transition.Transition
    void capturePropagationValues(b0 r4) {
        super.capturePropagationValues(r4);
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.a.get(r1).capturePropagationValues(r4);
        r1 = r1 + 1;
        goto L3
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(@NonNull b0 r4) {
        if (isValidTarget(r4.b) == false) goto L10;
        Iterator<Transition> r0 = this.a.iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        Transition r1 = r0.next();
        if (r1.isValidTarget(r4.b) == false) goto L6;
        r1.captureStartValues(r4);
        r4.c.add(r1);
        goto L6
    L16:
        return;
    }

    @Override // androidx.transition.Transition
    public Transition clone() {
        TransitionSet r0 = (TransitionSet) super.clone();
        r0.a = new ArrayList();
        int r1 = this.a.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.i(this.a.get(r2).clone());
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo1clone() throws CloneNotSupportedException {
        return clone();
    }

    @Override // androidx.transition.Transition
    @RestrictTo
    protected void createAnimators(ViewGroup r13, c0 r14, c0 r15, ArrayList<b0> r16, ArrayList<b0> r17) {
        long r1 = getStartDelay();
        int r3 = this.a.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L14;
        Transition r6 = this.a.get(r4);
        if (r1 <= 0) goto L13;
        if (this.b == true) goto L9;
        if (r4 != 0) goto L13;
    L9:
        long r9 = r6.getStartDelay();
        if (r9 <= 0) goto L12;
        r6.setStartDelay(r9 + r1);
        goto L13
    L12:
        r6.setStartDelay(r1);
    L13:
        r6.createAnimators(r13, r14, r15, r16, r17);
        r4 = r4 + 1;
        goto L3
    }

    @NonNull
    public TransitionSet e(@NonNull View r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).addTarget(r3);
        r0 = r0 + 1;
        goto L4
    L7:
        return (TransitionSet) super.addTarget(r3);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public Transition excludeTarget(int r3, boolean r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).excludeTarget(r3, r4);
        r0 = r0 + 1;
        goto L4
    L7:
        return super.excludeTarget(r3, r4);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public Transition excludeTarget(@NonNull View r3, boolean r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).excludeTarget(r3, r4);
        r0 = r0 + 1;
        goto L4
    L7:
        return super.excludeTarget(r3, r4);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public Transition excludeTarget(@NonNull Class<?> r3, boolean r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).excludeTarget(r3, r4);
        r0 = r0 + 1;
        goto L4
    L7:
        return super.excludeTarget(r3, r4);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public Transition excludeTarget(@NonNull String r3, boolean r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).excludeTarget(r3, r4);
        r0 = r0 + 1;
        goto L4
    L7:
        return super.excludeTarget(r3, r4);
    }

    @NonNull
    public TransitionSet f(@NonNull Class<?> r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).addTarget(r3);
        r0 = r0 + 1;
        goto L4
    L7:
        return (TransitionSet) super.addTarget(r3);
    }

    @Override // androidx.transition.Transition
    @RestrictTo
    void forceToEnd(ViewGroup r4) {
        super.forceToEnd(r4);
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.a.get(r1).forceToEnd(r4);
        r1 = r1 + 1;
        goto L3
    }

    @NonNull
    public TransitionSet g(@NonNull String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).addTarget(r3);
        r0 = r0 + 1;
        goto L4
    L7:
        return (TransitionSet) super.addTarget(r3);
    }

    @NonNull
    public TransitionSet h(@NonNull Transition r6) {
        i(r6);
        long r0 = this.mDuration;
        if (r0 < 0) goto L6;
        r6.setDuration(r0);
    L6:
        if ((this.f & 1) == 0) goto L9;
        r6.setInterpolator(getInterpolator());
    L9:
        if ((this.f & 2) == 0) goto L12;
        r6.setPropagation(getPropagation());
    L12:
        if ((this.f & 4) == 0) goto L15;
        r6.setPathMotion(getPathMotion());
    L15:
        if ((this.f & 8) == 0) goto L17;
        r6.setEpicenterCallback(getEpicenterCallback());
    L17:
        return this;
    }

    @Nullable
    public Transition j(int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 < this.a.size()) goto L7;
        return null;
    L7:
        return this.a.get(r2);
    }

    public int k() {
        return this.a.size();
    }

    @NonNull
    public TransitionSet l(@NonNull Transition.g r1) {
        return (TransitionSet) super.removeListener(r1);
    }

    @NonNull
    public TransitionSet m(@IdRes int r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).removeTarget(r3);
        r0 = r0 + 1;
        goto L4
    L7:
        return (TransitionSet) super.removeTarget(r3);
    }

    @NonNull
    public TransitionSet n(@NonNull View r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).removeTarget(r3);
        r0 = r0 + 1;
        goto L4
    L7:
        return (TransitionSet) super.removeTarget(r3);
    }

    @NonNull
    public TransitionSet o(@NonNull Class<?> r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).removeTarget(r3);
        r0 = r0 + 1;
        goto L4
    L7:
        return (TransitionSet) super.removeTarget(r3);
    }

    @NonNull
    public TransitionSet p(@NonNull String r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.a.size()) goto L7;
        this.a.get(r0).removeTarget(r3);
        r0 = r0 + 1;
        goto L4
    L7:
        return (TransitionSet) super.removeTarget(r3);
    }

    @Override // androidx.transition.Transition
    @RestrictTo
    public void pause(View r4) {
        super.pause(r4);
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.a.get(r1).pause(r4);
        r1 = r1 + 1;
        goto L3
    }

    @NonNull
    public TransitionSet q(@NonNull Transition r2) {
        this.a.remove(r2);
        r2.mParent = null;
        return this;
    }

    @NonNull
    public TransitionSet r(long r6) {
        super.setDuration(r6);
        if (this.mDuration < 0) goto L9;
        ArrayList<Transition> r0 = this.a;
        if (r0 == null) goto L9;
        int r1 = r0.size();
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L9;
        this.a.get(r2).setDuration(r6);
        r2 = r2 + 1;
    L9:
        return this;
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition removeListener(@NonNull Transition.g r1) {
        return l(r1);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition removeTarget(@IdRes int r1) {
        return m(r1);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition removeTarget(@NonNull View r1) {
        return n(r1);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition removeTarget(@NonNull Class r1) {
        return o(r1);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition removeTarget(@NonNull String r1) {
        return p(r1);
    }

    @Override // androidx.transition.Transition
    @RestrictTo
    public void resume(View r4) {
        super.resume(r4);
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.a.get(r1).resume(r4);
        r1 = r1 + 1;
        goto L3
    }

    @Override // androidx.transition.Transition
    @RestrictTo
    protected void runAnimators() {
        if (this.a.isEmpty() == false) goto L6;
        start();
        end();
        return;
    L6:
        w();
        if (this.b == true) goto L15;
        int r0 = 1;
    L10:
        if (r0 >= this.a.size()) goto L12;
        this.a.get(r0 - 1).addListener(new a(this, this.a.get(r0)));
        r0 = r0 + 1;
        goto L10
    L12:
        Transition r1 = this.a.get(0);
        if (r1 == null) goto L19;
        r1.runAnimators();
        return;
    L19:
        return;
    L15:
        Iterator<Transition> r2 = this.a.iterator();
    L17:
        if (r2.hasNext() == false) goto L23;
        r2.next().runAnimators();
        goto L17
    }

    @NonNull
    public TransitionSet s(@Nullable TimeInterpolator r4) {
        this.f |= 1;
        ArrayList<Transition> r0 = this.a;
        if (r0 == null) goto L8;
        int r1 = r0.size();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L8;
        this.a.get(r2).setInterpolator(r4);
        r2 = r2 + 1;
    L8:
        return (TransitionSet) super.setInterpolator(r4);
    }

    @Override // androidx.transition.Transition
    void setCanRemoveViews(boolean r4) {
        super.setCanRemoveViews(r4);
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.a.get(r1).setCanRemoveViews(r4);
        r1 = r1 + 1;
        goto L3
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition setDuration(long r1) {
        return r(r1);
    }

    @Override // androidx.transition.Transition
    public void setEpicenterCallback(Transition.f r4) {
        super.setEpicenterCallback(r4);
        this.f |= 8;
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.a.get(r1).setEpicenterCallback(r4);
        r1 = r1 + 1;
        goto L3
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition setInterpolator(@Nullable TimeInterpolator r1) {
        return s(r1);
    }

    @Override // androidx.transition.Transition
    public void setPathMotion(PathMotion r3) {
        super.setPathMotion(r3);
        this.f |= 4;
        if (this.a == null) goto L8;
        int r0 = 0;
    L6:
        if (r0 >= this.a.size()) goto L10;
        this.a.get(r0).setPathMotion(r3);
        r0 = r0 + 1;
        goto L6
    L10:
        return;
    }

    @Override // androidx.transition.Transition
    public void setPropagation(y r4) {
        super.setPropagation(r4);
        this.f |= 2;
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.a.get(r1).setPropagation(r4);
        r1 = r1 + 1;
        goto L3
    }

    @Override // androidx.transition.Transition
    /* bridge */ /* synthetic */ Transition setSceneRoot(ViewGroup r1) {
        return u(r1);
    }

    @Override // androidx.transition.Transition
    @NonNull
    public /* bridge */ /* synthetic */ Transition setStartDelay(long r1) {
        return v(r1);
    }

    @NonNull
    public TransitionSet t(int r4) {
        if (r4 == 0) goto L8;
        if (r4 != 1) goto L7;
        this.b = false;
    L9:
        return this;
    L7:
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + r4);
    L8:
        this.b = true;
        goto L9
    }

    @Override // androidx.transition.Transition
    String toString(String r6) {
        String r0 = super.toString(r6);
        int r1 = 0;
    L4:
        if (r1 >= this.a.size()) goto L6;
        StringBuilder r2 = new StringBuilder();
        r2.append(r0);
        r2.append("\n");
        r2.append(this.a.get(r1).toString(r6 + "  "));
        r0 = r2.toString();
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    TransitionSet u(ViewGroup r4) {
        super.setSceneRoot(r4);
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.a.get(r1).setSceneRoot(r4);
        r1 = r1 + 1;
        goto L3
    L5:
        return this;
    }

    @NonNull
    public TransitionSet v(long r1) {
        return (TransitionSet) super.setStartDelay(r1);
    }
}
