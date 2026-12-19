package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ContentFrameLayout extends FrameLayout {
    private TypedValue a;
    private TypedValue b;
    private TypedValue c;
    private TypedValue d;
    private TypedValue f;
    private TypedValue g;
    private final Rect h;
    private a i;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(@NonNull Context r2) {
        this(r2, null);
    }

    public ContentFrameLayout(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ContentFrameLayout(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.h = new Rect();
    }

    @RestrictTo
    public void a(int r2, int r3, int r4, int r5) {
        this.h.set(r2, r3, r4, r5);
        if (ViewCompat.b0(this) == false) goto L6;
        requestLayout();
        return;
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f != null) goto L6;
        this.f = new TypedValue();
    L6:
        return this.f;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.g != null) goto L6;
        this.g = new TypedValue();
    L6:
        return this.g;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.c != null) goto L6;
        this.c = new TypedValue();
    L6:
        return this.c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.d != null) goto L6;
        this.d = new TypedValue();
    L6:
        return this.d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.a != null) goto L6;
        this.a = new TypedValue();
    L6:
        return this.a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.b != null) goto L6;
        this.b = new TypedValue();
    L6:
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a r0 = this.i;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a r0 = this.i;
        if (r0 == null) goto L6;
        r0.onDetachedFromWindow();
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r14, int r15) {
        DisplayMetrics r0 = getContext().getResources().getDisplayMetrics();
        boolean r3 = true;
        if (r0.widthPixels >= r0.heightPixels) goto L5;
        boolean r1 = true;
    L6:
        int r2 = View.MeasureSpec.getMode(r14);
        int r5 = View.MeasureSpec.getMode(r15);
        if (r2 != Integer.MIN_VALUE) goto L22;
        if (r1 == false) goto L10;
        TypedValue r10 = this.d;
    L11:
        if (r10 == null) goto L22;
        int r11 = r10.type;
        if (r11 == 0) goto L22;
        if (r11 != 5) goto L17;
        float r12 = r10.getDimension(r0);
    L16:
        int r13 = (int) r12;
    L20:
        if (r13 <= 0) goto L22;
        Rect r16 = this.h;
        r14 = View.MeasureSpec.makeMeasureSpec(Math.min(r13 - (r16.left + r16.right), View.MeasureSpec.getSize(r14)), 1073741824);
        boolean r17 = true;
    L23:
        if (r5 != Integer.MIN_VALUE) goto L38;
        if (r1 == false) goto L26;
        TypedValue r6 = this.f;
    L27:
        if (r6 == null) goto L38;
        int r18 = r6.type;
        if (r18 == 0) goto L38;
        if (r18 != 5) goto L33;
        float r7 = r6.getDimension(r0);
    L32:
        int r8 = (int) r7;
    L36:
        if (r8 <= 0) goto L38;
        Rect r19 = this.h;
        r15 = View.MeasureSpec.makeMeasureSpec(Math.min(r8 - (r19.top + r19.bottom), View.MeasureSpec.getSize(r15)), 1073741824);
        goto L38
    L33:
        if (r18 != 6) goto L35;
        int r110 = r0.heightPixels;
        r7 = r6.getFraction(r110, r110);
        goto L32
    L35:
        r8 = 0;
        goto L36
    L26:
        r6 = this.g;
    L38:
        super.onMeasure(r14, r15);
        int r111 = getMeasuredWidth();
        int r9 = View.MeasureSpec.makeMeasureSpec(r111, 1073741824);
        if (r17 == true) goto L57;
        if (r2 != Integer.MIN_VALUE) goto L57;
        if (r1 == false) goto L43;
        TypedValue r4 = this.b;
    L44:
        if (r4 == null) goto L57;
        int r20 = r4.type;
        if (r20 == 0) goto L57;
        if (r20 != 5) goto L50;
        float r21 = r4.getDimension(r0);
    L49:
        int r22 = (int) r21;
    L53:
        if (r22 <= 0) goto L55;
        Rect r23 = this.h;
        r22 = r22 - (r23.left + r23.right);
    L55:
        if (r111 >= r22) goto L57;
        r9 = View.MeasureSpec.makeMeasureSpec(r22, 1073741824);
    L58:
        if (r3 == false) goto L61;
        super.onMeasure(r9, r15);
        return;
    L61:
        return;
    L50:
        if (r20 != 6) goto L52;
        int r24 = r0.widthPixels;
        r21 = r4.getFraction(r24, r24);
        goto L49
    L52:
        r22 = 0;
        goto L53
    L43:
        r4 = this.a;
    L57:
        r3 = false;
        goto L58
    L17:
        if (r11 != 6) goto L19;
        int r112 = r0.widthPixels;
        r12 = r10.getFraction(r112, r112);
        goto L16
    L19:
        r13 = 0;
        goto L20
    L10:
        r10 = this.c;
    L22:
        r17 = false;
        goto L23
    L5:
        r1 = false;
        goto L6
    }

    public void setAttachListener(a r1) {
        this.i = r1;
    }
}
