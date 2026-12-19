package androidx.recyclerview.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class i extends RecyclerView.l {
    private static final int[] d = null;
    private Drawable a;
    private int b;
    private final Rect c;

    static {
        d = new int[]{R.attr.listDivider};
    }

    public i(Context r3, int r4) {
        this.c = new Rect();
        TypedArray r5 = r3.obtainStyledAttributes(d);
        Drawable r0 = r5.getDrawable(0);
        this.a = r0;
        if (r0 != null) goto L5;
        Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
    L5:
        r5.recycle();
        setOrientation(r4);
    }

    private void b(Canvas r8, RecyclerView r9) {
        r8.save();
        int r1 = 0;
        if (r9.getClipToPadding() == false) goto L5;
        int r0 = r9.getPaddingTop();
        int r2 = r9.getHeight() - r9.getPaddingBottom();
        r8.clipRect(r9.getPaddingLeft(), r0, r9.getWidth() - r9.getPaddingRight(), r2);
    L6:
        int r3 = r9.getChildCount();
    L7:
        if (r1 >= r3) goto L9;
        View r4 = r9.getChildAt(r1);
        r9.getLayoutManager().getDecoratedBoundsWithMargins(r4, this.c);
        int r5 = this.c.right + Math.round(r4.getTranslationX());
        int r6 = r5 - this.a.getIntrinsicWidth();
        this.a.setBounds(r6, r0, r5, r2);
        this.a.draw(r8);
        r1 = r1 + 1;
        goto L7
    L9:
        r8.restore();
        return;
    L5:
        r2 = r9.getHeight();
        r0 = 0;
        goto L6
    }

    private void d(Canvas r8, RecyclerView r9) {
        r8.save();
        int r1 = 0;
        if (r9.getClipToPadding() == false) goto L5;
        int r0 = r9.getPaddingLeft();
        int r2 = r9.getWidth() - r9.getPaddingRight();
        r8.clipRect(r0, r9.getPaddingTop(), r2, r9.getHeight() - r9.getPaddingBottom());
    L6:
        int r3 = r9.getChildCount();
    L7:
        if (r1 >= r3) goto L9;
        View r4 = r9.getChildAt(r1);
        r9.getDecoratedBoundsWithMargins(r4, this.c);
        int r5 = this.c.bottom + Math.round(r4.getTranslationY());
        int r6 = r5 - this.a.getIntrinsicHeight();
        this.a.setBounds(r0, r6, r2, r5);
        this.a.draw(r8);
        r1 = r1 + 1;
        goto L7
    L9:
        r8.restore();
        return;
    L5:
        r2 = r9.getWidth();
        r0 = 0;
        goto L6
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void getItemOffsets(Rect r2, View r3, RecyclerView r4, RecyclerView.x r5) {
        Drawable r6 = this.a;
        if (r6 != null) goto L7;
        r2.set(0, 0, 0, 0);
        return;
    L7:
        if (this.b != 1) goto L9;
        r2.set(0, 0, 0, r6.getIntrinsicHeight());
        return;
    L9:
        r2.set(0, 0, r6.getIntrinsicWidth(), 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void onDraw(Canvas r2, RecyclerView r3, RecyclerView.x r4) {
        if (r3.getLayoutManager() != null) goto L5;
        return;
    L5:
        if (this.a != null) goto L8;
        return;
    L8:
        if (this.b != 1) goto L10;
        d(r2, r3);
        return;
    L10:
        b(r2, r3);
    }

    public void setDrawable(@NonNull Drawable r2) {
        if (r2 == null) goto L6;
        this.a = r2;
        return;
    L6:
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void setOrientation(int r2) {
        if (r2 != 0) goto L4;
    L8:
        this.b = r2;
        return;
    L4:
        if (r2 == 1) goto L8;
        throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
    }
}
