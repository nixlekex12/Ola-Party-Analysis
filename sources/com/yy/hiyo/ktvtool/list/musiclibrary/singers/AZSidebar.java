package com.yy.hiyo.ktvtool.list.musiclibrary.singers;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes8.dex */
public class AZSidebar extends YYView {
    public static final String[] r = null;
    public static final String[] s = null;
    private float f;
    private float g;
    private a h;
    private String[] i;
    private int j;
    private Paint k;
    private TextView l;
    private int m;
    private int n;
    private Bitmap o;
    private Bitmap p;
    private int q;

    public interface a {
        void a(String r1);

        void b();
    }

    static {
        r = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};
        s = new String[]{"*", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};
    }

    public AZSidebar(Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        this.i = r;
        this.j = -1;
        this.k = new Paint();
        this.q = -1;
        d(r2);
    }

    public AZSidebar(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.i = r;
        this.j = -1;
        this.k = new Paint();
        this.q = -1;
        d(r1);
    }

    private void b(String r3) {
        Paint.FontMetrics r0 = this.k.getFontMetrics();
        this.f = this.k.measureText(r3);
        this.g = r0.descent - r0.ascent;
    }

    private int c(float r1) {
        return w0.d(r1);
    }

    private void d(Context r1) {
        this.n = w0.d(10.0f);
        this.m = w0.d(14.0f);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent r4) {
        float r0 = r4.getY();
        int r1 = this.j;
        int r2 = (int) (r0 / this.m);
        if (r4.getAction() == 1) goto L15;
        if (r1 == r2) goto L21;
        if (r2 < 0) goto L21;
        String[] r5 = this.i;
        if (r2 >= r5.length) goto L21;
        this.q = r2;
        a r3 = this.h;
        if (r3 == null) goto L11;
        r3.a(r5[r2]);
    L11:
        TextView r6 = this.l;
        if (r6 == null) goto L14;
        r6.setText(this.i[r2]);
        this.l.setVisibility(0);
    L14:
        this.j = r2;
        invalidate();
    L21:
        return true;
    L15:
        this.q = -1;
        invalidate();
        TextView r7 = this.l;
        if (r7 == null) goto L18;
        r7.setVisibility(4);
    L18:
        a r8 = this.h;
        if (r8 == null) goto L21;
        r8.b();
        goto L21
    }

    public void e(int r2, int r3) {
        this.o = com.yy.base.memoryrecycle.b.l(getResources(), r2);
        this.p = com.yy.base.memoryrecycle.b.l(getResources(), r3);
        setLetters(s);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r13) {
        super.onDraw(r13);
        String[] r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length == 0) goto L32;
        int r1 = getWidth();
        int r2 = 0;
    L9:
        if (r2 >= this.i.length) goto L33;
        this.k.setAntiAlias(true);
        this.k.setTextSize(this.n);
        b(this.i[r2]);
        if (r2 != this.q) goto L13;
        this.k.setColor(Color.parseColor("#ffb504"));
        int r3 = this.m;
        float r4 = (r2 + 1) * r3;
        float r5 = (r3 - this.g) / 2.0f;
        r13.drawRect(c(2.0f), (c(r5) + r4) - this.m, r1 - c(2.0f), r4 + c(r5), this.k);
        Paint r6 = this.k;
        String r7 = "#ffffff";
    L14:
        r6.setColor(Color.parseColor(r7));
        if (this.o != null) goto L17;
    L26:
        r13.drawText(this.i[r2], (r1 / 2) - (this.f / 2.0f), this.m * (r2 + 1), this.k);
    L27:
        this.k.reset();
        r2 = r2 + 1;
        goto L9
    L17:
        if (this.p == null) goto L26;
        if (r2 != 0) goto L26;
        String[] r8 = this.i;
        if (r8.length <= 0) goto L26;
        int r9 = r2 + 1;
        float r10 = (r1 / 2) - (this.k.measureText(r8[r9]) / 2.0f);
        float r11 = (this.m * r9) - this.o.getHeight();
        if (r2 != this.q) goto L24;
        Bitmap r12 = this.p;
    L25:
        r13.drawBitmap(r12, r10, r11, this.k);
        goto L27
    L24:
        r12 = this.o;
        goto L25
    L13:
        r6 = this.k;
        r7 = "#9b9b9b";
        goto L14
    L33:
        return;
    }

    public void setLetters(String[] r1) {
        this.i = r1;
    }

    public void setOnTouchingLetterChangedListener(a r1) {
        this.h = r1;
    }

    public void setTipView(TextView r1) {
        this.l = r1;
    }
}
