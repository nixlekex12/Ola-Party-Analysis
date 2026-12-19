package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class Explode extends Visibility {
    private static final TimeInterpolator b = null;
    private static final TimeInterpolator c = null;
    private int[] a;

    static {
        b = new DecelerateInterpolator();
        c = new AccelerateInterpolator();
    }

    public Explode() {
        this.a = new int[2];
        setPropagation(new e());
    }

    public Explode(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = new int[2];
        setPropagation(new e());
    }

    private static float b(float r0, float r1) {
        return (float) Math.sqrt((r0 * r0) + (r1 * r1));
    }

    private static float c(View r1, int r2, int r3) {
        return b(Math.max(r2, r1.getWidth() - r2), Math.max(r3, r1.getHeight() - r3));
    }

    private void captureValues(b0 r6) {
        View r0 = r6.b;
        r0.getLocationOnScreen(this.a);
        int[] r1 = this.a;
        int r2 = r1[0];
        int r3 = r1[1];
        int r4 = r0.getWidth() + r2;
        int r5 = r0.getHeight() + r3;
        r6.a.put("android:explode:screenBounds", new Rect(r2, r3, r4, r5));
    }

    private void e(View r16, Rect r17, int[] r18) {
        r16.getLocationOnScreen(this.a);
        int[] r2 = this.a;
        int r4 = r2[0];
        int r3 = r2[1];
        Rect r6 = getEpicenter();
        if (r6 != null) goto L5;
        int r7 = ((r16.getWidth() / 2) + r4) + Math.round(r16.getTranslationX());
        int r8 = ((r16.getHeight() / 2) + r3) + Math.round(r16.getTranslationY());
    L6:
        float r9 = r17.centerX() - r7;
        float r10 = r17.centerY() - r8;
        if (r9 == 0.0f) goto L9;
    L11:
        float r11 = b(r9, r10);
        float r1 = c(r16, r7 - r4, r8 - r3);
        r18[0] = Math.round((r9 / r11) * r1);
        r18[1] = Math.round(r1 * (r10 / r11));
        return;
    L9:
        if (r10 != 0.0f) goto L11;
        r9 = ((float) (Math.random() * 2.0d)) - 1.0f;
        r10 = ((float) (Math.random() * 2.0d)) - 1.0f;
        goto L11
    L5:
        int r12 = r6.centerX();
        r8 = r6.centerY();
        r7 = r12;
        goto L6
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureEndValues(@NonNull b0 r1) {
        super.captureEndValues(r1);
        captureValues(r1);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(@NonNull b0 r1) {
        super.captureStartValues(r1);
        captureValues(r1);
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup r11, View r12, b0 r13, b0 r14) {
        if (r14 != null) goto L5;
        return null;
    L5:
        Rect r15 = (Rect) r14.a.get("android:explode:screenBounds");
        float r6 = r12.getTranslationX();
        float r7 = r12.getTranslationY();
        e(r11, r15, this.a);
        int[] r16 = this.a;
        return d0.a(r12, r14, r15.left, r15.top, r6 + r16[0], r7 + r16[1], r6, r7, b, this);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup r11, View r12, b0 r13, b0 r14) {
        if (r13 != null) goto L5;
        return null;
    L5:
        Rect r15 = (Rect) r13.a.get("android:explode:screenBounds");
        int r2 = r15.left;
        int r3 = r15.top;
        float r4 = r12.getTranslationX();
        float r5 = r12.getTranslationY();
        int[] r0 = (int[]) r13.b.getTag(R.id.transition_position);
        if (r0 == null) goto L8;
        int r7 = r0[0];
        float r8 = (r7 - r15.left) + r4;
        int r1 = r0[1];
        float r9 = (r1 - r15.top) + r5;
        r15.offsetTo(r7, r1);
    L9:
        e(r11, r15, this.a);
        int[] r16 = this.a;
        return d0.a(r12, r13, r2, r3, r4, r5, r8 + r16[0], r9 + r16[1], c, this);
    L8:
        r8 = r4;
        r9 = r5;
        goto L9
    }
}
