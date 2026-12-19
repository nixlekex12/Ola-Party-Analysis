package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.live.party.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class Visibility extends Transition {
    private static final String[] sTransitionProperties = null;
    private int mMode;

    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Mode {
    }

    class a extends w {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ View b;
        final /* synthetic */ View c;
        final /* synthetic */ Visibility d;

        a(Visibility r1, ViewGroup r2, View r3, View r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionEnd(@NonNull Transition r4) {
            this.c.setTag(R.id.save_overlay_view, null);
            i0.b(this.a).remove(this.b);
            r4.removeListener(this);
        }

        @Override // androidx.transition.w, androidx.transition.Transition.g
        public void onTransitionPause(@NonNull Transition r2) {
            i0.b(this.a).remove(this.b);
        }

        @Override // androidx.transition.w, androidx.transition.Transition.g
        public void onTransitionResume(@NonNull Transition r2) {
            if (this.b.getParent() != null) goto L5;
            i0.b(this.a).add(this.b);
            return;
        L5:
            this.d.cancel();
        }
    }

    private static class b extends AnimatorListenerAdapter implements Transition.g {
        private final View a;
        private final int b;
        private final ViewGroup c;
        private final boolean d;
        private boolean f;
        boolean g;

        b(View r1, int r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = (ViewGroup) r1.getParent();
            this.d = r3;
            b(true);
        }

        private void a() {
            if (this.g == true) goto L7;
            l0.i(this.a, this.b);
            ViewGroup r0 = this.c;
            if (r0 == null) goto L7;
            r0.invalidate();
        L7:
            b(false);
        }

        private void b(boolean r2) {
            if (this.d == true) goto L5;
            return;
        L5:
            if (this.f == r2) goto L11;
            ViewGroup r0 = this.c;
            if (r0 == null) goto L12;
            this.f = r2;
            i0.d(r0, r2);
            return;
        L12:
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
            this.g = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator r2) {
            if (this.g == true) goto L6;
            l0.i(this.a, this.b);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator r2) {
            if (this.g == true) goto L6;
            l0.i(this.a, 0);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionCancel(@NonNull Transition r1) {
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionEnd(@NonNull Transition r1) {
            a();
            r1.removeListener(this);
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionPause(@NonNull Transition r1) {
            b(false);
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionResume(@NonNull Transition r1) {
            b(true);
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionStart(@NonNull Transition r1) {
        }
    }

    private static class c {
        boolean a;
        boolean b;
        int c;
        int d;
        ViewGroup e;
        ViewGroup f;

        c() {
        }
    }

    static {
        sTransitionProperties = new String[]{"android:visibility:visibility", "android:visibility:parent"};
    }

    public Visibility() {
        this.mMode = 3;
    }

    @SuppressLint({"RestrictedApi"})
    public Visibility(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mMode = 3;
        TypedArray r5 = r3.obtainStyledAttributes(r4, v.e);
        int r6 = androidx.core.content.res.m.g(r5, (XmlResourceParser) r4, "transitionVisibilityMode", 0, 0);
        r5.recycle();
        if (r6 == 0) goto L6;
        setMode(r6);
        return;
    }

    private void captureValues(b0 r4) {
        int r0 = r4.b.getVisibility();
        r4.a.put("android:visibility:visibility", Integer.valueOf(r0));
        r4.a.put("android:visibility:parent", r4.b.getParent());
        int[] r1 = new int[2];
        r4.b.getLocationOnScreen(r1);
        r4.a.put("android:visibility:screenLocation", r1);
    }

    private c getVisibilityChangeInfo(b0 r8, b0 r9) {
        c r0 = new c();
        r0.a = false;
        r0.b = false;
        if (r8 != null) goto L5;
    L7:
        r0.c = -1;
        r0.e = null;
    L8:
        if (r9 != null) goto L10;
    L12:
        r0.d = -1;
        r0.f = null;
    L14:
        if (r8 == null) goto L32;
        if (r9 == null) goto L32;
        int r10 = r0.c;
        int r11 = r0.d;
        if (r10 == r11) goto L19;
    L21:
        if (r10 == r11) goto L27;
        if (r10 == 0) goto L40;
        if (r11 == 0) goto L35;
    L41:
        return r0;
    L35:
        r0.b = true;
    L36:
        r0.a = true;
    L40:
        r0.b = false;
        goto L36
    L27:
        if (r0.f == null) goto L40;
        if (r0.e != null) goto L41;
    L19:
        if (r0.e != r0.f) goto L21;
        return r0;
    L32:
        if (r8 == null) goto L34;
    L37:
        if (r9 != null) goto L41;
        if (r0.c != 0) goto L41;
    L34:
        if (r0.d != 0) goto L37;
    L10:
        if (r9.a.containsKey("android:visibility:visibility") == false) goto L12;
        r0.d = ((Integer) r9.a.get("android:visibility:visibility")).intValue();
        r0.f = (ViewGroup) r9.a.get("android:visibility:parent");
        goto L14
    L5:
        if (r8.a.containsKey("android:visibility:visibility") == false) goto L7;
        r0.c = ((Integer) r8.a.get("android:visibility:visibility")).intValue();
        r0.e = (ViewGroup) r8.a.get("android:visibility:parent");
        goto L8
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(@NonNull b0 r1) {
        captureValues(r1);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(@NonNull b0 r1) {
        captureValues(r1);
    }

    @Override // androidx.transition.Transition
    @Nullable
    public Animator createAnimator(@NonNull ViewGroup r9, @Nullable b0 r10, @Nullable b0 r11) {
        c r0 = getVisibilityChangeInfo(r10, r11);
        if (r0.a == true) goto L5;
        return null;
    L5:
        if (r0.e != null) goto L9;
        if (r0.f != null) goto L9;
        return null;
    L9:
        if (r0.b == false) goto L13;
        return onAppear(r9, r10, r0.c, r11, r0.d);
    L13:
        return onDisappear(r9, r10, r0.c, r11, r0.d);
    }

    public int getMode() {
        return this.mMode;
    }

    @Override // androidx.transition.Transition
    @Nullable
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // androidx.transition.Transition
    public boolean isTransitionRequired(b0 r5, b0 r6) {
        if (r5 != null) goto L6;
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r5 == null) goto L11;
        if (r6 == null) goto L11;
        if (r6.a.containsKey("android:visibility:visibility") == r5.a.containsKey("android:visibility:visibility")) goto L11;
        return false;
    L11:
        c r7 = getVisibilityChangeInfo(r5, r6);
        if (r7.a == true) goto L14;
        return false;
    L14:
        if (r7.c != 0) goto L16;
    L17:
        return true;
    L16:
        if (r7.d == 0) goto L17;
        return false;
    }

    public boolean isVisible(b0 r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        int r1 = ((Integer) r4.a.get("android:visibility:visibility")).intValue();
        View r5 = (View) r4.a.get("android:visibility:parent");
        if (r1 != 0) goto L10;
        if (r5 == null) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public Animator onAppear(ViewGroup r1, View r2, b0 r3, b0 r4) {
        return null;
    }

    public Animator onAppear(ViewGroup r3, b0 r4, int r5, b0 r6, int r7) {
        if ((this.mMode & 1) != 1) goto L12;
        if (r6 == null) goto L12;
        if (r4 != null) goto L11;
        View r8 = (View) r6.b.getParent();
        if (getVisibilityChangeInfo(getMatchedTransitionValues(r8, false), getTransitionValues(r8, false)).a == false) goto L11;
        return null;
    L11:
        return onAppear(r3, r6.b, r4, r6);
    L12:
        return null;
    }

    public Animator onDisappear(ViewGroup r1, View r2, b0 r3, b0 r4) {
        return null;
    }

    public Animator onDisappear(ViewGroup r18, b0 r19, int r20, b0 r21, int r22) {
        if ((this.mMode & 2) == 2) goto L5;
        return null;
    L5:
        if (r19 != null) goto L7;
        return null;
    L7:
        View r5 = r19.b;
        if (r21 == null) goto L10;
        View r8 = r21.b;
    L11:
        View r10 = (View) r5.getTag(R.id.save_overlay_view);
        if (r10 == null) goto L14;
        View r9 = null;
        boolean r13 = true;
    L45:
        if (r10 == null) goto L54;
        if (r13 == true) goto L48;
        int[] r4 = (int[]) r19.a.get("android:visibility:screenLocation");
        int r7 = r4[0];
        int r6 = r4[1];
        int[] r11 = new int[2];
        r18.getLocationOnScreen(r11);
        r10.offsetLeftAndRight((r7 - r11[0]) - r10.getLeft());
        r10.offsetTopAndBottom((r6 - r11[1]) - r10.getTop());
        i0.b(r18).add(r10);
    L48:
        Animator r2 = onDisappear(r18, r10, r19, r21);
        if (r13 == true) goto L53;
        if (r2 != null) goto L52;
        i0.b(r18).remove(r10);
        goto L53
    L52:
        r5.setTag(R.id.save_overlay_view, r10);
        addListener(new a(this, r18, r10, r5));
    L53:
        return r2;
    L54:
        if (r9 == null) goto L60;
        int r12 = r9.getVisibility();
        l0.i(r9, 0);
        Animator r1 = onDisappear(r18, r9, r19, r21);
        if (r1 == null) goto L58;
        b r3 = new b(r9, r22, true);
        r1.addListener(r3);
        androidx.transition.a.a(r1, r3);
        addListener(r3);
    L59:
        return r1;
    L58:
        l0.i(r9, r12);
        goto L59
    L60:
        return null;
    L14:
        if (r8 != null) goto L16;
    L23:
        if (r8 == null) goto L25;
        View r14 = null;
        boolean r15 = false;
    L26:
        if (r15 == true) goto L28;
    L44:
        r13 = false;
        View r16 = r14;
        r10 = r8;
        r9 = r16;
        goto L45
    L28:
        if (r5.getParent() != null) goto L31;
    L43:
        r9 = r14;
        r13 = false;
        r10 = r5;
        goto L45
    L31:
        if ((r5.getParent() instanceof View) == false) goto L44;
        View r17 = (View) r5.getParent();
        if (getVisibilityChangeInfo(getTransitionValues(r17, true), getMatchedTransitionValues(r17, true)).a == true) goto L35;
        r8 = a0.a(r18, r5, r17);
        goto L44
    L35:
        int r110 = r17.getId();
        if (r17.getParent() != null) goto L44;
        if (r110 == (-1)) goto L44;
        if (r18.findViewById(r110) == null) goto L44;
        if (this.mCanRemoveViews == false) goto L44;
    L25:
        r8 = null;
        r14 = null;
        r15 = true;
        goto L26
    L16:
        if (r8.getParent() == null) goto L23;
        if (r22 == 4) goto L22;
        if (r5 != r8) goto L25;
    L22:
        r14 = r8;
        r15 = false;
        r8 = null;
        goto L26
    L10:
        r8 = null;
        goto L11
    }

    public void setMode(int r2) {
        if ((r2 & (-4)) != 0) goto L7;
        this.mMode = r2;
        return;
    L7:
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }
}
