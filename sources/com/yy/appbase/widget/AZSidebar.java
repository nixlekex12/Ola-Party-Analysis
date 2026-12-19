package com.yy.appbase.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes5.dex */
public class AZSidebar extends YYView {
    public static final String[] m = null;
    private a f;
    private String[] g;
    private int h;
    private Paint i;
    private TextView j;
    private int k;
    private int l;

    public interface a {
        void a(String r1);
    }

    static {
        m = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};
    }

    public AZSidebar(Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.g = m;
        this.h = -1;
        this.i = new Paint();
        b(r1);
    }

    public AZSidebar(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.g = m;
        this.h = -1;
        this.i = new Paint();
        b(r1);
    }

    private void b(Context r1) {
        this.l = w0.d(11.0f);
        this.k = w0.d(14.0f);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent r4) {
        float r0 = r4.getY();
        int r1 = this.h;
        int r2 = (int) (r0 / this.k);
        if (r4.getAction() == 1) goto L15;
        if (r1 == r2) goto L18;
        if (r2 < 0) goto L18;
        String[] r5 = this.g;
        if (r2 >= r5.length) goto L18;
        a r3 = this.f;
        if (r3 == null) goto L11;
        r3.a(r5[r2]);
    L11:
        TextView r6 = this.j;
        if (r6 == null) goto L14;
        r6.setText(this.g[r2]);
        this.j.setVisibility(0);
    L14:
        this.h = r2;
        invalidate();
    L18:
        return true;
    L15:
        invalidate();
        TextView r7 = this.j;
        if (r7 == null) goto L18;
        r7.setVisibility(4);
        goto L18
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r7) {
        super.onDraw(r7);
        String[] r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length == 0) goto L13;
        int r1 = getWidth();
        int r2 = 0;
    L9:
        if (r2 >= this.g.length) goto L14;
        this.i.setColor(-10066330);
        this.i.setAntiAlias(true);
        this.i.setTextSize(this.l);
        int r4 = r2 + 1;
        r7.drawText(this.g[r2], (r1 / 2) - (this.i.measureText(this.g[r2]) / 2.0f), this.k * r4, this.i);
        this.i.reset();
        r2 = r4;
        goto L9
    L14:
        return;
    }

    public void setLetters(String[] r1) {
        this.g = r1;
    }

    public void setOnTouchingLetterChangedListener(a r1) {
        this.f = r1;
    }

    public void setTipView(TextView r1) {
        this.j = r1;
    }
}
