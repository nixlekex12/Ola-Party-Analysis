package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ButtonBarLayout extends LinearLayout {
    private boolean a;
    private boolean b;
    private int c;

    public ButtonBarLayout(@NonNull Context r12, @Nullable AttributeSet r13) {
        super(r12, r13);
        this.c = -1;
        TypedArray r1 = r12.obtainStyledAttributes(r13, new int[]{R.attr.allowStacking});
        ViewCompat.v0(this, r12, new int[]{R.attr.allowStacking}, r13, r1, 0, 0);
        this.a = r1.getBoolean(0, true);
        r1.recycle();
        if (getOrientation() != 1) goto L6;
        setStacked(this.a);
        return;
    }

    private int a(int r3) {
        int r0 = getChildCount();
    L3:
        if (r3 >= r0) goto L8;
        if (getChildAt(r3).getVisibility() == 0) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return r3;
    L8:
        return -1;
    }

    private boolean b() {
        return this.b;
    }

    private void setStacked(boolean r2) {
        if (this.b == r2) goto L20;
        if (r2 == true) goto L6;
    L7:
        this.b = r2;
        setOrientation(r2 ? 1 : 0);
        if (r2 == false) goto L10;
        int r0 = 8388613;
    L11:
        setGravity(r0);
        View r1 = findViewById(R.id.spacer);
        if (r1 == null) goto L17;
        if (r2 == false) goto L15;
        int r3 = 8;
    L16:
        r1.setVisibility(r3);
        goto L17
    L15:
        r3 = 4;
    L17:
        int r4 = getChildCount() - 2;
    L18:
        if (r4 < 0) goto L23;
        bringChildToFront(getChildAt(r4));
        r4 = r4 - 1;
        goto L18
    L23:
        return;
    L10:
        r0 = 80;
        goto L11
    L6:
        if (this.a == true) goto L7;
        return;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r7, int r8) {
        int r0 = View.MeasureSpec.getSize(r7);
        int r2 = 0;
        if (this.a == false) goto L11;
        if (r0 > this.c) goto L7;
    L9:
        this.c = r0;
        goto L11
    L7:
        if (b() == false) goto L9;
        setStacked(false);
    L11:
        if (b() == false) goto L13;
    L15:
        int r1 = r7;
        boolean r3 = false;
    L16:
        super.onMeasure(r1, r8);
        if (this.a == true) goto L19;
    L26:
        if (r3 == false) goto L28;
        super.onMeasure(r7, r8);
    L28:
        int r4 = a(0);
        if (r4 < 0) goto L38;
        View r5 = getChildAt(r4);
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) r5.getLayoutParams();
        int r9 = (((getPaddingTop() + r5.getMeasuredHeight()) + r6.topMargin) + r6.bottomMargin) + 0;
        if (b() == false) goto L36;
        int r10 = a(r4 + 1);
        if (r10 < 0) goto L35;
        r9 = r9 + (getChildAt(r10).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)));
    L35:
        r2 = r9;
        goto L38
    L36:
        r2 = r9 + getPaddingBottom();
    L38:
        if (ViewCompat.H(this) == r2) goto L43;
        setMinimumHeight(r2);
        if (r8 != 0) goto L44;
        super.onMeasure(r7, r8);
        return;
    L44:
        return;
    L43:
        return;
    L19:
        if (b() == true) goto L26;
        if ((getMeasuredWidthAndState() & (-16777216)) != 16777216) goto L23;
        boolean r11 = true;
    L24:
        if (r11 == false) goto L26;
        setStacked(true);
        r3 = true;
        goto L26
    L23:
        r11 = false;
        goto L24
    L13:
        if (View.MeasureSpec.getMode(r7) != 1073741824) goto L15;
        r1 = View.MeasureSpec.makeMeasureSpec(r0, Integer.MIN_VALUE);
        r3 = true;
        goto L16
    }

    public void setAllowStacking(boolean r2) {
        if (this.a == r2) goto L11;
        this.a = r2;
        if (r2 == false) goto L7;
    L9:
        requestLayout();
        return;
    L7:
        if (b() == false) goto L9;
        setStacked(false);
        goto L9
    }
}
