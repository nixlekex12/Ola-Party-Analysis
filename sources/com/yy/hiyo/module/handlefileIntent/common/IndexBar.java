package com.yy.hiyo.module.handlefileIntent.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class IndexBar extends YYView {
    private float f;
    private b g;
    private List<String> h;
    private int i;
    private Paint j;
    private Paint k;
    private float l;

    class a implements b {
        final /* synthetic */ IndexBar a;

        a(IndexBar r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.module.handlefileIntent.common.IndexBar.b
        public void a(String r1) {
        }

        @Override // com.yy.hiyo.module.handlefileIntent.common.IndexBar.b
        public void b(String r1) {
        }

        @Override // com.yy.hiyo.module.handlefileIntent.common.IndexBar.b
        public void c(String r1) {
        }
    }

    public interface b {
        void a(String r1);

        void b(String r1);

        void c(String r1);
    }

    public IndexBar(Context r1, AttributeSet r2) {
        super(r1, r2);
        c(r1, r2);
    }

    public IndexBar(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        c(r1, r2);
    }

    private int b(float r2) {
        int r3 = (int) ((r2 / getHeight()) * this.h.size());
        if (r3 >= this.h.size()) goto L8;
        if (r3 >= 0) goto L9;
        return 0;
    L9:
        return r3;
    L8:
        return this.h.size() - 1;
    }

    private void c(Context r7, AttributeSet r8) {
        this.g = getDummyListener();
        this.h = new ArrayList(0);
        this.i = -1;
        TypedArray r9 = r7.obtainStyledAttributes(r8, new int[]{R.attr.focusLetterColor, R.attr.letterColor, R.attr.letterSize, R.attr.letterSpacingExtra});
        float r10 = r9.getDimension(2, 8.0f);
        int r0 = r9.getColor(1, ContextCompat.getColor(getContext(), android.R.color.white));
        this.f = r9.getFloat(3, 1.4f);
        int r1 = r9.getColor(0, ContextCompat.getColor(getContext(), android.R.color.white));
        r9.recycle();
        Paint r11 = new Paint();
        this.j = r11;
        r11.setTypeface(Typeface.DEFAULT_BOLD);
        this.j.setAntiAlias(true);
        this.j.setColor(r0);
        this.j.setTextSize(r10);
        Paint r12 = new Paint();
        this.k = r12;
        r12.setTypeface(Typeface.DEFAULT_BOLD);
        this.k.setAntiAlias(true);
        this.k.setFakeBoldText(true);
        this.k.setTextSize(r10);
        this.k.setColor(r1);
    }

    private int d(int r5) {
        int r0 = View.MeasureSpec.getMode(r5);
        int r6 = View.MeasureSpec.getSize(r5);
        if (r0 == 1073741824) goto L11;
        Paint.FontMetrics r1 = this.j.getFontMetrics();
        float r2 = r1.bottom;
        float r3 = r2 - r1.top;
        this.l = r2 * this.f;
        int r4 = (int) ((this.h.size() * r3) * this.f);
        if (r0 != Integer.MIN_VALUE) goto L9;
        return Math.min(r4, r6);
    L9:
        return r4;
    L11:
        return r6;
    }

    private int e(int r4) {
        int r0 = View.MeasureSpec.getMode(r4);
        int r5 = View.MeasureSpec.getSize(r4);
        if (r0 == 1073741824) goto L11;
        int r1 = getSuggestedMinWidth();
        if (r0 != Integer.MIN_VALUE) goto L9;
        return Math.min(r1, r5);
    L9:
        return r1;
    L11:
        return r5;
    }

    private b getDummyListener() {
        return new a(this);
    }

    private int getSuggestedMinWidth() {
        Iterator<String> r0 = this.h.iterator();
        String r1 = "";
    L4:
        if (r0.hasNext() == false) goto L9;
        String r2 = r0.next();
        if (r1.length() >= r2.length()) goto L4;
        r1 = r2;
        goto L4
    L9:
        return (int) (((double) this.j.measureText(r1)) + 0.5d);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent r6) {
        float r0 = r6.getY();
        int r1 = this.i;
        b r2 = this.g;
        int r3 = b(r0);
        int r7 = r6.getAction();
        if (r7 == 0) goto L13;
        if (r7 != 1) goto L6;
    L12:
        this.i = -1;
        invalidate();
        r2.c(this.h.get(r3));
    L14:
        return true;
    L6:
        if (r7 == 3) goto L12;
        if (r1 == r3) goto L14;
        if (r3 < 0) goto L14;
        if (r3 >= this.h.size()) goto L14;
        r2.a(this.h.get(r3));
        this.i = r3;
        invalidate();
        goto L14
    L13:
        r2.b(this.h.get(r3));
        goto L14
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r8) {
        super.onDraw(r8);
        int r0 = getHeight();
        int r1 = getWidth();
        if (r0 != 0) goto L5;
        return;
    L5:
        int r2 = r0 / this.h.size();
        int r3 = 0;
    L7:
        if (r3 >= this.h.size()) goto L13;
        float r4 = (r1 / 2) - (this.j.measureText(this.h.get(r3)) / 2.0f);
        int r5 = r3 + 1;
        float r6 = r2 * r5;
        if (r3 != this.i) goto L11;
        String r7 = this.h.get(r3);
        float r9 = r6 - this.l;
        Paint r10 = this.k;
    L12:
        r8.drawText(r7, r4, r9, r10);
        r3 = r5;
        goto L7
    L11:
        r7 = this.h.get(r3);
        r9 = r6 - this.l;
        r10 = this.j;
        goto L12
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        setMeasuredDimension(e(r1), d(r2));
    }

    public void setNavigators(@NonNull List<String> r1) {
        this.h = r1;
    }

    public void setOnTouchingLetterChangedListener(b r1) {
        this.g = r1;
    }
}
