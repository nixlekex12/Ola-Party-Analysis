package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class Placeholder extends View {
    private int a;
    private View b;
    private int c;

    public Placeholder(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = -1;
        this.c = 4;
        a(r2);
    }

    public Placeholder(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = -1;
        this.c = 4;
        a(r2);
    }

    private void a(AttributeSet r5) {
        super.setVisibility(this.c);
        this.a = -1;
        if (r5 == null) goto L19;
        TypedArray r6 = getContext().obtainStyledAttributes(r5, new int[]{R.attr.content, R.attr.placeholder_emptyVisibility});
        int r0 = r6.getIndexCount();
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L13;
        int r2 = r6.getIndex(r1);
        if (r2 != 0) goto L10;
        this.a = r6.getResourceId(r2, this.a);
    L12:
        r1 = r1 + 1;
        goto L5
    L10:
        if (r2 != 1) goto L12;
        this.c = r6.getInt(r2, this.c);
        goto L12
    L13:
        r6.recycle();
        return;
    }

    public void b(ConstraintLayout r5) {
        if (this.b != null) goto L5;
        return;
    L5:
        ConstraintLayout.LayoutParams r6 = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.b.getLayoutParams();
        r0.n0.X0(0);
        ConstraintWidget.DimensionBehaviour r1 = r6.n0.B();
        ConstraintWidget.DimensionBehaviour r2 = ConstraintWidget.DimensionBehaviour.FIXED;
        if (r1 == r2) goto L9;
        r6.n0.Y0(r0.n0.U());
    L9:
        if (r6.n0.R() == r2) goto L11;
        r6.n0.z0(r0.n0.y());
    L11:
        r0.n0.X0(8);
    }

    public void c(ConstraintLayout r3) {
        if (this.a == (-1)) goto L5;
    L7:
        View r4 = r3.findViewById(this.a);
        this.b = r4;
        if (r4 == null) goto L11;
        ((ConstraintLayout.LayoutParams) r4.getLayoutParams()).b0 = true;
        this.b.setVisibility(0);
        setVisibility(0);
        return;
    L11:
        return;
    L5:
        if (isInEditMode() == true) goto L7;
        setVisibility(this.c);
        goto L7
    }

    public View getContent() {
        return this.b;
    }

    public int getEmptyVisibility() {
        return this.c;
    }

    @Override // android.view.View
    public void onDraw(Canvas r8) {
        if (isInEditMode() == false) goto L6;
        r8.drawRGB(223, 223, 223);
        Paint r0 = new Paint();
        r0.setARGB(255, 210, 210, 210);
        r0.setTextAlign(Paint.Align.CENTER);
        r0.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        Rect r1 = new Rect();
        r8.getClipBounds(r1);
        r0.setTextSize(r1.height());
        int r3 = r1.height();
        int r4 = r1.width();
        r0.setTextAlign(Paint.Align.LEFT);
        r0.getTextBounds("?", 0, 1, r1);
        r8.drawText("?", ((r4 / 2.0f) - (r1.width() / 2.0f)) - r1.left, ((r3 / 2.0f) + (r1.height() / 2.0f)) - r1.bottom, r0);
        return;
    }

    public void setContentId(int r3) {
        if (this.a != r3) goto L5;
        return;
    L5:
        View r0 = this.b;
        if (r0 == null) goto L8;
        r0.setVisibility(0);
        ((ConstraintLayout.LayoutParams) this.b.getLayoutParams()).b0 = false;
        this.b = null;
    L8:
        this.a = r3;
        if (r3 == (-1)) goto L14;
        View r4 = ((View) getParent()).findViewById(r3);
        if (r4 == null) goto L15;
        r4.setVisibility(8);
        return;
    L15:
        return;
    }

    public void setEmptyVisibility(int r1) {
        this.c = r1;
    }
}
