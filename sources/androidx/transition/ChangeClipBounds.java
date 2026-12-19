package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class ChangeClipBounds extends Transition {
    private static final String[] a = null;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ View a;
        final /* synthetic */ ChangeClipBounds b;

        a(ChangeClipBounds r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            ViewCompat.F0(this.a, null);
        }
    }

    static {
        a = new String[]{"android:clipBounds:clip"};
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    private void captureValues(b0 r5) {
        View r0 = r5.b;
        if (r0.getVisibility() != 8) goto L5;
        return;
    L5:
        Rect r1 = ViewCompat.y(r0);
        r5.a.put("android:clipBounds:clip", r1);
        if (r1 != null) goto L9;
        Rect r2 = new Rect(0, 0, r0.getWidth(), r0.getHeight());
        r5.a.put("android:clipBounds:bounds", r2);
        return;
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
    public Animator createAnimator(@NonNull ViewGroup r8, b0 r9, b0 r10) {
        ObjectAnimator r11 = null;
        if (r9 == null) goto L28;
        if (r10 == null) goto L28;
        if (r9.a.containsKey("android:clipBounds:clip") == false) goto L28;
        if (r10.a.containsKey("android:clipBounds:clip") == false) goto L28;
        Rect r0 = (Rect) r9.a.get("android:clipBounds:clip");
        Rect r1 = (Rect) r10.a.get("android:clipBounds:clip");
        if (r1 != null) goto L13;
        boolean r4 = true;
    L14:
        if (r0 != null) goto L18;
        if (r1 != null) goto L18;
        return null;
    L18:
        if (r0 != null) goto L20;
        r0 = (Rect) r9.a.get("android:clipBounds:bounds");
    L23:
        if (r0.equals(r1) == false) goto L25;
        return null;
    L25:
        ViewCompat.F0(r10.b, r0);
        s r12 = new s(new Rect());
        r11 = ObjectAnimator.ofObject(r10.b, l0.c, r12, new Rect[]{r0, r1});
        if (r4 == false) goto L28;
        r11.addListener(new a(this, r10.b));
        goto L28
    L20:
        if (r1 != null) goto L23;
        r1 = (Rect) r10.a.get("android:clipBounds:bounds");
        goto L23
    L13:
        r4 = false;
    L28:
        return r11;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return a;
    }
}
