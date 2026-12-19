package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ChangeScroll extends Transition {
    private static final String[] a = null;

    static {
        a = new String[]{"android:changeScroll:x", "android:changeScroll:y"};
    }

    public ChangeScroll() {
    }

    public ChangeScroll(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    private void captureValues(b0 r4) {
        r4.a.put("android:changeScroll:x", Integer.valueOf(r4.b.getScrollX()));
        r4.a.put("android:changeScroll:y", Integer.valueOf(r4.b.getScrollY()));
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
    public Animator createAnimator(@NonNull ViewGroup r8, @Nullable b0 r9, @Nullable b0 r10) {
        ObjectAnimator r11 = null;
        if (r9 == null) goto L14;
        if (r10 == null) goto L15;
        View r0 = r10.b;
        int r1 = ((Integer) r9.a.get("android:changeScroll:x")).intValue();
        int r2 = ((Integer) r10.a.get("android:changeScroll:x")).intValue();
        int r12 = ((Integer) r9.a.get("android:changeScroll:y")).intValue();
        int r13 = ((Integer) r10.a.get("android:changeScroll:y")).intValue();
        if (r1 == r2) goto L9;
        r0.setScrollX(r1);
        ObjectAnimator r3 = ObjectAnimator.ofInt(r0, "scrollX", new int[]{r1, r2});
    L10:
        if (r12 == r13) goto L13;
        r0.setScrollY(r12);
        r11 = ObjectAnimator.ofInt(r0, "scrollY", new int[]{r12, r13});
    L13:
        return a0.c(r3, r11);
    L9:
        r3 = null;
        goto L10
    L15:
        return null;
    L14:
        return null;
    }

    @Override // androidx.transition.Transition
    @Nullable
    public String[] getTransitionProperties() {
        return a;
    }
}
